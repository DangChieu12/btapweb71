package business;

import java.io.Serializable;
import java.util.ArrayList;

public class Cart implements Serializable {
    private ArrayList<LineItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public ArrayList<LineItem> getItems() {
        return items;
    }

    // thêm hoặc cập nhật số lượng nếu sản phẩm đã có trong giỏ
    public void addItem(LineItem item) {
        String code = item.getProduct().getCode();
        for (LineItem lineItem : items) {
            if (lineItem.getProduct().getCode().equals(code)) {
                // ✅ cộng dồn quantity thay vì thêm mới
                lineItem.setQuantity(lineItem.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(item); // nếu chưa có thì thêm mới
    }

    // cập nhật số lượng (nếu quantity <= 0 thì xóa sản phẩm)
    public void updateItem(String productCode, int quantity) {
        for (LineItem lineItem : items) {
            if (lineItem.getProduct().getCode().equals(productCode)) {
                if (quantity > 0) {
                    lineItem.setQuantity(quantity);
                } else {
                    items.remove(lineItem);
                }
                break;
            }
        }
    }
}

