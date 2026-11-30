class Cashier {

    int n;
    int dis;
    // int prodid[];
    HashMap<Integer,Integer>hm;
    int idx=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n=n;
        this.dis=discount;
        this.hm=new HashMap<>();
        // this.prodid=products;

        for(int i=0;i<products.length;i++){
            hm.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        idx++;
        
        if(idx %n ==0){
            
            double val=0;
            for(int i=0;i<product.length;i++){
                 int pri=hm.get(product[i]);
                 double ans=pri*amount[i];
                 val+=ans;
            }
            

            double ans= val*((100.0-dis)/100);
            return ans;

        }else{

            double val=0;
            for(int i=0;i<product.length;i++){
                 int pri=hm.get(product[i]);
                 double ans=pri*amount[i];
                 val+=ans;
            }
           
            return val;

        }
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */