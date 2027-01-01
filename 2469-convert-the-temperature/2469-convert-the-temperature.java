class Solution {
    public double[] convertTemperature(double celsius) {
        double[] arr = new double[2];
        double a = celsius;
        for(int i=0;i<2;i++){
            arr[0] = a + 273.15;
            arr[1] = a * 1.80 + 32;
        }
        return arr;
    }
}