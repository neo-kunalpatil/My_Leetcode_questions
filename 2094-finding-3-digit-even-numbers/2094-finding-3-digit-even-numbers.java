import java.util.*; 
class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int n=digits.length;

        HashMap<Integer , Integer> map = new HashMap<>();
        ArrayList<Integer> ans= new ArrayList<>();

        for(int i=0;i<n;i++) {
            if(map.containsKey(digits[i])) {
                int val= map.get(digits[i]);
                map.put(digits[i], val+1);

            }
            else {
                map.put(digits[i],1);
            }
        }
        
        for(int i=100;i<999;i+=2) {
         int x=i;
         int c= x%10; x/=10;
         int b=x%10; x/=10;
         int a=x;


         if(map.containsKey(a)) {
            int occura= map.get(a);
            map.put(a, occura-1);
            if(occura==1) {
                map.remove(a);
            }

                 if(map.containsKey(b)) {
            int occurb= map.get(b);
            map.put(b, occurb-1);
            if(occurb==1) {
                map.remove(b);
            }

                
                  if(map.containsKey(c)) {
                    ans.add(i);

                
            }
            map.put(b, occurb);
            }
map.put(a, occura);
            }

         }
    

    int[] ans2= new int[ans.size()];

    for(int i=0;i<ans2.length;i++) {
        ans2[i]= ans.get(i);
    }

    return ans2;
}
}