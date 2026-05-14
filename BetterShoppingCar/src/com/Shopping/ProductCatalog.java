package com.Shopping;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// 商品目录管理（含优化后的商品表格显示）
class ProductCatalog {
    private final List<Product> allProducts = new ArrayList<>();

    public void initProducts() {
        allProducts.add(new Product(1, "Java编程思想", 108.0, "书籍"));
        allProducts.add(new Product(2, "Effective Java", 89.0, "书籍"));
        allProducts.add(new Product(3, "设计模式", 69.0, "书籍"));
        allProducts.add(new Product(4, "重构", 79.0, "书籍"));
        allProducts.add(new Product(5, "代码大全", 128.0, "书籍"));
        allProducts.add(new Product(6, "人月神话", 56.0, "书籍"));
        allProducts.add(new Product(7, "算法导论", 118.0, "书籍"));
        allProducts.add(new Product(8, "深入理解Java虚拟机", 99.0, "书籍"));
        allProducts.add(new Product(9, "Python编程从入门到实践", 69.0, "书籍"));
        allProducts.add(new Product(10, "JavaScript高级程序设计", 85.0, "书籍"));
        allProducts.add(new Product(11, "CSS揭秘", 79.0, "书籍"));
        allProducts.add(new Product(12, "SQL必知必会", 45.0, "书籍"));

        // 电子产品类（12件）
        allProducts.add(new Product(13, "机械键盘", 299.0, "电子产品"));
        allProducts.add(new Product(14, "无线鼠标", 45.0, "电子产品"));
        allProducts.add(new Product(15, "小米手环", 199.0, "电子产品"));
        allProducts.add(new Product(16, "iPhone 15", 5999.0, "电子产品"));
        allProducts.add(new Product(17, "MacBook Pro", 12999.0, "电子产品"));
        allProducts.add(new Product(18, "降噪耳机", 499.0, "电子产品"));
        allProducts.add(new Product(19, "移动硬盘2TB", 549.0, "电子产品"));
        allProducts.add(new Product(20, "USB-C扩展坞", 129.0, "电子产品"));
        allProducts.add(new Product(21, "电竞显示器", 1599.0, "电子产品"));
        allProducts.add(new Product(22, "游戏手柄", 189.0, "电子产品"));
        allProducts.add(new Product(23, "智能音箱", 249.0, "电子产品"));
        allProducts.add(new Product(24, "无人机", 2999.0, "电子产品"));

        // 服装类（10件）
        allProducts.add(new Product(25, "T恤", 79.0, "服装"));
        allProducts.add(new Product(26, "牛仔裤", 159.0, "服装"));
        allProducts.add(new Product(27, "卫衣", 129.0, "服装"));
        allProducts.add(new Product(28, "羽绒服", 599.0, "服装"));
        allProducts.add(new Product(29, "运动鞋", 299.0, "服装"));
        allProducts.add(new Product(30, "夹克", 399.0, "服装"));
        allProducts.add(new Product(31, "连衣裙", 249.0, "服装"));
        allProducts.add(new Product(32, "衬衫", 99.0, "服装"));
        allProducts.add(new Product(33, "休闲裤", 139.0, "服装"));
        allProducts.add(new Product(34, "帽子", 49.0, "服装"));

        // 食品类（8件）
        allProducts.add(new Product(35, "巧克力礼盒", 88.0, "食品"));
        allProducts.add(new Product(36, "坚果大礼包", 128.0, "食品"));
        allProducts.add(new Product(37, "咖啡豆", 79.0, "食品"));
        allProducts.add(new Product(38, "进口牛奶", 65.0, "食品"));
        allProducts.add(new Product(39, "薯片组合", 29.9, "食品"));
        allProducts.add(new Product(40, "饼干礼盒", 49.0, "食品"));
        allProducts.add(new Product(41, "果酱", 25.0, "食品"));
        allProducts.add(new Product(42, "蜂蜜", 68.0, "食品"));

        // 家居用品类（6件）
        allProducts.add(new Product(43, "四件套", 199.0, "家居"));
        allProducts.add(new Product(44, "台灯", 89.0, "家居"));
        allProducts.add(new Product(45, "收纳箱", 59.0, "家居"));
        allProducts.add(new Product(46, "保温杯", 49.0, "家居"));
        allProducts.add(new Product(47, "香薰机", 129.0, "家居"));
        allProducts.add(new Product(48, "扫地机器人", 1299.0, "家居"));

        // 美妆类（4件）
        allProducts.add(new Product(49, "口红", 199.0, "美妆"));
        allProducts.add(new Product(50, "粉底液", 259.0, "美妆"));
        allProducts.add(new Product(51, "眼影盘", 169.0, "美妆"));
        allProducts.add(new Product(52, "面膜套装", 99.0, "美妆"));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(allProducts);
    }

    public Product getProductById(int id) {
        for (Product p : allProducts) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public List<String> getAllCategories() {
        return allProducts.stream()
                .map(Product::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Product> getProductsByCategory(String category) {
        return allProducts.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> searchByName(String keyword) {
        return allProducts.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> searchByCategory(String category) {
        return allProducts.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> sortByPrice(boolean asc) {
        List<Product> sorted = new ArrayList<>(allProducts);
        if (asc) {
            sorted.sort(Comparator.comparingDouble(Product::getPrice));
        } else {
            sorted.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
        }
        return sorted;
    }

    public List<Product> sortByName(boolean asc) {
        List<Product> sorted = new ArrayList<>(allProducts);
        if (asc) {
            sorted.sort(Comparator.comparing(Product::getName));
        } else {
            sorted.sort((a, b) -> b.getName().compareTo(a.getName()));
        }
        return sorted;
    }

    public void displayAllProducts() {
        displayProductList(allProducts, "====== 全部商品 ======");
    }


    public void displayProductList(List<Product> products, String title) {
        if (products.isEmpty()) {
            System.out.println("没有找到相关商品。");
            return;
        }
        System.out.println(title);
        System.out.printf("%-4s %-35s %-14s %8s%n", "编号", "商品名", "分类", "价格(元)");
        System.out.printf("%-4s %-28s %-14s %8s%n", "----", "----------------------------", "--------------", "--------");
        for (Product p : products) {
            System.out.printf("%-4d %-35s %-14s %8.2f%n", p.getId(), p.getName(), p.getCategory(), p.getPrice());
        }
    }
}