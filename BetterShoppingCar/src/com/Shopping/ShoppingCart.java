package com.Shopping;

import java.util.LinkedHashMap;
import java.util.Map;

// 购物车（自动合并相同商品）
class ShoppingCart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) return;
        items.put(product, items.getOrDefault(product, 0) + quantity);
    }

    public void removeProduct(Product product) {
        items.remove(product);
    }

    public void updateQuantity(Product product, int newQuantity) {
        if (newQuantity <= 0) {
            items.remove(product);
        } else {
            items.put(product, newQuantity);
        }
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getTotalPrice() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    // 优化后的购物车显示格式（更整齐）
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("购物车空空如也～");
            return;
        }
        System.out.printf("%-4s %-28s %8s %6s %10s%n", "序号", "商品名", "单价(元)", "数量", "小计(元)");
        System.out.printf("%-4s %-28s %8s %6s %10s%n", "----", "----------------------------", "--------", "------", "----------");
        int index = 1;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double subtotal = p.getPrice() * qty;
            System.out.printf("%-4d %-28s %8.2f %6d %10.2f%n",
                    index++, p.getName(), p.getPrice(), qty, subtotal);
        }
        System.out.printf("总计: %.2f 元%n", getTotalPrice());
    }

    // 带序号展示，用于修改/删除
    public void displayCartItemsWithIndex() {
        if (items.isEmpty()) {
            System.out.println("购物车为空。");
            return;
        }
        int idx = 1;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            System.out.printf("%d. %s 数量:%d 单价:%.2f 小计:%.2f%n",
                    idx++, p.getName(), qty, p.getPrice(), p.getPrice() * qty);
        }
    }

    public Product getProductByIndex(int index) {
        if (index < 0 || index >= items.size()) return null;
        int i = 0;
        for (Product p : items.keySet()) {
            if (i == index) return p;
            i++;
        }
        return null;
    }

    public Map<Product, Integer> getItems() {
        return new LinkedHashMap<>(items);
    }
}

