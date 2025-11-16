public abstract class ProductSales implements IProductSales{

    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        for(int i = 0; i < productSales.length; i++){
            for (int j = 0; j < productSales[i].length; j++){
                total = total + productSales[i][j];
            }
        }
        return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {
        int total = TotalSales(productSales);
        int count = 0;
        for(int i = 0; i < productSales.length; i++){
            count += productSales[i].length;

        }
        return (double)(count/total);
    }

    @Override
    public int MaxSales(int[][] productSales) {
        int max = 0;
        for(int i = 0; i < productSales.length; i++){
            for (int j = 0; j < productSales[i].length; j++){
                if(productSales[i][j] > max){
                    max = productSales[i][j];
                }
            }
        }
        return max;
    }

    @Override
    public int MinSales(int[][] productSales) {
        int min = 0;
        for(int i = 0; i < productSales.length; i++){
            for (int j = 0; j < productSales[i].length; j++){
                if(productSales[i][j] < min){
                    min = productSales[i][j];
                }
            }
        }
        return min;
    }

}
