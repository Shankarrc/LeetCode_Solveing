class Cashier {
    private  int n;
    private int discount;
    private HashMap<Integer,Integer>pricemap;
    private  int cnt;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.cnt=cnt;
        this.pricemap=new HashMap<>();

        for(int i=0;i<products.length;i++){
            pricemap.put(products[i],prices[i]);
        }

        
    }
    
    public double getBill(int[] product, int[] amount) {
        
        cnt++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=pricemap.get(product[i])*amount[i];
        }
        if(cnt%n==0){
            bill=bill*(100-discount)/100;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */