public class power_x_n {
    class Solution {
    double fp(double x,int n){
        if(n==0){
            return 1;
        }
        if(n==1){
            return x;
        }
        double a = fp(x,n/2);
        
        if(n%2==0){
            return a * a;
        }else{
            return a*a*x;
        }
    }
    public double myPow(double x, int n) {
        if(n>=0){
            return fp(x,n);
        }else{ return 1/fp(x,n);}
    }
}
}
