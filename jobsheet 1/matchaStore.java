public class matchaStore {

    public static void main(String[] args) {

        String nameBrand, nameBrand2, nameBrand3, nameBrand4, nameBrand5, 
        nameBrand6, nameBrand7, nameBrand8, nameBrand9, nameBrand10;

        int stock, stock2, stock3, stock4, stock5, stock6, stock7, stock8, stock9, stock10;

        double priceMatcha, priceMatcha2, priceMatcha3, priceMatcha4, priceMatcha5, priceMatcha6, 
        priceMatcha7, priceMatcha8, priceMatcha9, priceMatcha10; 

        nameBrand = "Matchamu";
        stock = 1;
        priceMatcha = 30000.0;
        
        nameBrand2 = "Matcha oey";
        stock2 = 30;
        priceMatcha2 = 28300.0;

        nameBrand3 = "Matcha lattlatt";
        stock3 = 15;
        priceMatcha3 = 40000.0;
        
        nameBrand4 = "The tCha" ;
        stock4 = 2 ;
        priceMatcha4 = 40000.0;

        nameBrand5 = "oji Cha";
        stock5 = 5;
        priceMatcha5 = 88000.0;

        nameBrand6 = "Matcha Cha";
        stock6 = 19;
        priceMatcha6 = 29000.0;

        nameBrand7 = "KhaTcha";
        stock7 = 8;
        priceMatcha7 = 89000.0;

        nameBrand8 = "Omaeh MatCha";
        stock8 = 3;
        priceMatcha8 = 47000.0;

        nameBrand9 = "Matcha Nuss";
        stock9 = 13;
        priceMatcha9 = 55000.0;

        nameBrand10 = "Staw Matcha";
        stock10 = 33 ;
        priceMatcha10 = 68000.0;

        System.out.println("Name Brand : " + nameBrand);
        System.out.println("Stock : " + stock);
        System.out.println("Price : " + priceMatcha);

        System.out.println("Name Brand : " + nameBrand2);
        System.out.println("Stock : " + stock2);
        System.out.println("Price : " + priceMatcha2);

        System.out.println("Name Brand : " + nameBrand3);
        System.out.println("Stock : " + stock3);
        System.out.println("Price : " + priceMatcha3);

        System.out.println("Name Brand : " + nameBrand4);
        System.out.println("Stock : " + stock4);
        System.out.println("Price : " + priceMatcha4);

        System.out.println("Name Brand : " + nameBrand5);
        System.out.println("Stock : " + stock5);
        System.out.println("Price : " + priceMatcha5);

        System.out.println("Name Brand : " + nameBrand6);
        System.out.println("Stock : " + stock6);
        System.out.println("Price : " + priceMatcha6);

        System.out.println("Name Brand : " + nameBrand7);
        System.out.println("Stock : " + stock7);
        System.out.println("Price : " + priceMatcha7);

        System.out.println("Name Brand : " + nameBrand8);
        System.out.println("Stock : " + stock8);
        System.out.println("Price : " + priceMatcha8);

        System.out.println("Name Brand : " + nameBrand9);
        System.out.println("Stock : " + stock9);
        System.out.println("Price : " + priceMatcha9);

        System.out.println("Name Brand : " + nameBrand10);
        System.out.println("Stock : " + stock10);
        System.out.println("Price : " + priceMatcha10);

        if (stock < 5) showStoreInfo(nameBrand, tambahStock(stock), priceMatcha);
        if (stock2 < 5) showStoreInfo(nameBrand2, tambahStock(stock2), priceMatcha2);
        if (stock3 < 5) showStoreInfo(nameBrand3, tambahStock(stock3), priceMatcha3);
        if (stock4 < 5) showStoreInfo(nameBrand4, tambahStock(stock4), priceMatcha4);
        if (stock5 < 5) showStoreInfo(nameBrand5, tambahStock(stock5), priceMatcha5);
        if (stock6 < 5) showStoreInfo(nameBrand6, tambahStock(stock6), priceMatcha6);
        if (stock7 < 5) showStoreInfo(nameBrand7, tambahStock(stock7), priceMatcha7);
        if (stock8 < 5) showStoreInfo(nameBrand8, tambahStock(stock8), priceMatcha8);
        if (stock9 < 5) showStoreInfo(nameBrand9, tambahStock(stock9), priceMatcha9);
        if (stock10 < 5) showStoreInfo(nameBrand10, tambahStock(stock10), priceMatcha10);
    }

    public static int tambahStock(int st) {
        if (st < 5) {
            System.out.println();
            System.out.println("Menambahkan stok produk sebanyak 12");
            System.out.println("============================================");
            st += 12;
        }
        return st;
    }

    public static void showStoreInfo(String nb, int st, double pm) {
        System.out.println("WELCOME TO MATCHA STORE");
        System.out.println("Nama Brand Matcha : " + nb);
        System.out.println("Stock Matcha      : " + st);
        System.out.println("Price 1 Matcha    : Rp " + pm);
        System.out.println("----------------------------");
    }
}