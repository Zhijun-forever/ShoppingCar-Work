package com.Shopping;

import java.util.List;
import java.util.Scanner;

public class ShoppingCartApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductCatalog productCatalog = new ProductCatalog();
    private static final UserService userService = new UserService();
    private static User currentUser = null;

    public static void main(String[] args) {
        productCatalog.initProducts();
        System.out.println("====== 欢迎使用购物车系统 ======");
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n1. 登录");
        System.out.println("2. 注册");
        System.out.println("3. 退出系统");
        System.out.print("请选择: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": login(); break;
            case "2": register(); break;
            case "3":
                System.out.println("感谢使用，再见！");
                System.exit(0);
                break;
            default: System.out.println("无效输入，请重新选择。");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n====== 主菜单 ======");
        System.out.println("1. 浏览商品（分类/搜索/排序）");
        System.out.println("2. 查看我的购物车");
        System.out.println("3. 退出登录");
        System.out.print("请选择: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": browseProductsMenu(); break;
            case "2": shoppingCartMenu(); break;
            case "3":
                currentUser = null;
                System.out.println("已退出登录。");
                break;
            default: System.out.println("无效输入，请重新选择。");
        }
    }

    private static void browseProductsMenu() {
        while (true) {
            System.out.println("\n------ 商品浏览 ------");
            System.out.println("1. 按分类展示商品");
            System.out.println("2. 搜索商品（按名称/分类）");
            System.out.println("3. 商品排序（价格/名称）");
            System.out.println("4. 查看所有商品");
            System.out.println("5. 返回主菜单");
            System.out.print("请选择: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": showProductsByCategory(); break;
                case "2": searchProducts(); break;
                case "3": sortProducts(); break;
                case "4": productCatalog.displayAllProducts(); break;
                case "5": return;
                default: System.out.println("无效输入，请重新选择。");
            }
        }
    }

    private static void showProductsByCategory() {
        List<String> categories = productCatalog.getAllCategories();
        if (categories.isEmpty()) {
            System.out.println("暂无分类。");
            return;
        }
        System.out.println("商品分类:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        System.out.print("请选择分类序号: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx >= 0 && idx < categories.size()) {
                List<Product> products = productCatalog.getProductsByCategory(categories.get(idx));
                productCatalog.displayProductList(products, "分类【" + categories.get(idx) + "】的商品:");
            } else {
                System.out.println("序号无效。");
            }
        } catch (NumberFormatException e) {
            System.out.println("请输入数字。");
        }
    }

    private static void searchProducts() {
        System.out.println("\n1. 按商品名称搜索（模糊匹配）");
        System.out.println("2. 按分类搜索");
        System.out.print("请选择: ");
        String type = scanner.nextLine().trim();
        System.out.print("请输入关键词: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("关键词不能为空。");
            return;
        }
        List<Product> result;
        if ("1".equals(type)) {
            result = productCatalog.searchByName(keyword);
            productCatalog.displayProductList(result, "名称包含【" + keyword + "】的商品:");
        } else if ("2".equals(type)) {
            result = productCatalog.searchByCategory(keyword);
            productCatalog.displayProductList(result, "分类为【" + keyword + "】的商品:");
        } else {
            System.out.println("无效选项。");
        }
    }

    private static void sortProducts() {
        System.out.println("\n1. 按价格升序");
        System.out.println("2. 按价格降序");
        System.out.println("3. 按名称升序");
        System.out.println("4. 按名称降序");
        System.out.print("请选择: ");
        String choice = scanner.nextLine().trim();
        List<Product> sortedList = null;
        switch (choice) {
            case "1": sortedList = productCatalog.sortByPrice(true); break;
            case "2": sortedList = productCatalog.sortByPrice(false); break;
            case "3": sortedList = productCatalog.sortByName(true); break;
            case "4": sortedList = productCatalog.sortByName(false); break;
            default: System.out.println("无效选项。"); return;
        }
        productCatalog.displayProductList(sortedList, "排序结果:");
    }

    private static void shoppingCartMenu() {
        ShoppingCart cart = currentUser.getShoppingCart();
        while (true) {
            System.out.println("\n====== 我的购物车 ======");
            cart.displayCart();
            System.out.println("\n1. 添加商品");
            System.out.println("2. 修改商品数量（增加/减少/设置）");
            System.out.println("3. 删除商品");
            System.out.println("4. 清空购物车");
            System.out.println("5. 结算购物车");
            System.out.println("6. 返回主菜单");
            System.out.print("请选择: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addToCart(cart); break;
                case "2": updateCartItemQuantity(cart); break;
                case "3": removeFromCart(cart); break;
                case "4":
                    cart.clear();
                    System.out.println("购物车已清空。");
                    break;
                case "5": checkout(cart); break;
                case "6": return;
                default: System.out.println("无效输入，请重新选择。");
            }
        }
    }

    private static void addToCart(ShoppingCart cart) {
        System.out.println("\n------ 添加商品 ------");
        productCatalog.displayAllProducts();
        System.out.print("请输入要添加的商品编号: ");
        try {
            int productId = Integer.parseInt(scanner.nextLine().trim());
            Product product = productCatalog.getProductById(productId);
            if (product == null) {
                System.out.println("商品编号不存在。");
                return;
            }
            System.out.print("请输入数量: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity <= 0) {
                System.out.println("数量必须为正数。");
                return;
            }
            cart.addProduct(product, quantity);
            System.out.println("成功添加 " + quantity + " 件 【" + product.getName() + "】 到购物车。");
        } catch (NumberFormatException e) {
            System.out.println("请输入数字。");
        }
    }

    private static void updateCartItemQuantity(ShoppingCart cart) {
        if (cart.isEmpty()) {
            System.out.println("购物车为空，无法修改。");
            return;
        }
        cart.displayCartItemsWithIndex();
        System.out.print("请选择要修改的商品序号: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            Product product = cart.getProductByIndex(idx);
            if (product == null) {
                System.out.println("序号无效。");
                return;
            }
            System.out.print("请输入新的数量（输入0将移除该商品）: ");
            int newQuantity = Integer.parseInt(scanner.nextLine().trim());
            if (newQuantity < 0) {
                System.out.println("数量不能为负数。");
                return;
            }
            if (newQuantity == 0) {
                cart.removeProduct(product);
                System.out.println("商品【" + product.getName() + "】已从购物车移除。");
            } else {
                cart.updateQuantity(product, newQuantity);
                System.out.println("商品【" + product.getName() + "】数量已更新为 " + newQuantity);
            }
        } catch (NumberFormatException e) {
            System.out.println("请输入数字。");
        }
    }

    private static void removeFromCart(ShoppingCart cart) {
        if (cart.isEmpty()) {
            System.out.println("购物车为空，无法删除。");
            return;
        }
        cart.displayCartItemsWithIndex();
        System.out.print("请选择要删除的商品序号: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            Product product = cart.getProductByIndex(idx);
            if (product == null) {
                System.out.println("序号无效。");
                return;
            }
            cart.removeProduct(product);
            System.out.println("商品【" + product.getName() + "】已从购物车删除。");
        } catch (NumberFormatException e) {
            System.out.println("请输入数字。");
        }
    }

    private static void checkout(ShoppingCart cart) {
        if (cart.isEmpty()) {
            System.out.println("购物车为空，无法结算。");
            return;
        }
        System.out.println("\n------ 订单结算 ------");
        cart.displayCart();
        System.out.print("确认支付？（y/n）: ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if ("y".equals(confirm)) {
            double total = cart.getTotalPrice();
            System.out.printf("支付成功！共支付 %.2f 元。\n", total);
            cart.clear();
            System.out.println("购物车已清空，感谢购买！");
        } else {
            System.out.println("已取消结算。");
        }
    }

    private static void login() {
        System.out.print("请输入用户名: ");
        String username = scanner.nextLine().trim();
        System.out.print("请输入密码: ");
        String password = scanner.nextLine().trim();
        User user = userService.login(username, password);
        if (user != null) {
            currentUser = user;
            System.out.println("登录成功！欢迎 " + username);
        } else {
            System.out.println("用户名或密码错误。");
        }
    }

    private static void register() {
        System.out.print("请输入用户名（唯一）: ");
        String username = scanner.nextLine().trim();
        if (userService.userExists(username)) {
            System.out.println("用户名已存在，注册失败。");
            return;
        }
        System.out.print("请输入密码: ");
        String password = scanner.nextLine().trim();
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("用户名和密码不能为空。");
            return;
        }
        userService.register(username, password);
        System.out.println("注册成功！请登录。");
    }
}

