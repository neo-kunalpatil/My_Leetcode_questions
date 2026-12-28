import java.util.*;
class Solution {
    public int mySqrt(int x) {
        
       
    long l=1;
    long h=x;

    while(l<=h) {
        long mid= (l+h)/2;
        long sq= mid*mid;
        if(sq==x) {
            return(int) mid;
        }
        else if(sq>x) {
            h=mid-1;
        }
        else {
            l=mid+1;
        }
        
            }

return (int)h;

    }
}