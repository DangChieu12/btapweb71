package cart;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import business.*;

public class CartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
        }

        String action = request.getParameter("action");
        if (action == null) action = "cart";

        if (action.equals("add to cart")) {
            String productCode = request.getParameter("productCode");
            String quantityStr = request.getParameter("quantity");
            int quantity = 1;
            try {
                quantity = Integer.parseInt(quantityStr);
            } catch (NumberFormatException e) {
                quantity = 1;
            }

            @SuppressWarnings("unchecked")
            java.util.ArrayList<Product> products = (java.util.ArrayList<Product>) session.getAttribute("products");
            Product product = null;
            for (Product p : products) {
                if (p.getCode().equals(productCode)) {
                    product = p;
                    break;
                }
            }

            if (product != null) {
                cart.addItem(new LineItem(product, quantity));
            }
        }
        else if (action.equals("Update")) {
            String productCode = request.getParameter("productCode");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            cart.updateItem(productCode, quantity);
        }
        else if (action.equals("Remove")) {
            String productCode = request.getParameter("productCode");
            cart.updateItem(productCode, 0);
        }

        session.setAttribute("cart", cart);
        String url = "/cart.jsp";
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
}
