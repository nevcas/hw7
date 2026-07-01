public class ProductDB {
    public static Product getProduct(String code) {
        Product p = new Product();

        if (code.equalsIgnoreCase("java")) {
            p.setCode("java");
            p.setDescription("Murach's Java Programming");
            p.setPrice(57.50);
        } else if (code.equalsIgnoreCase("jsp")) {
            p.setCode("jsp");
            p.setDescription("Murach's Java Servlets and JSP");
            p.setPrice(57.50);
        } else if (code.equalsIgnoreCase("mysql")) {
            p.setCode("mysql");
            p.setDescription("Murach's MySQL");
            p.setPrice(54.50);
        } else {
            p.setCode(code);
            p.setDescription("Unknown Product");
            p.setPrice(0.0);
        }
        return p;
    }
}