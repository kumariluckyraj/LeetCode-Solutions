import java.math.BigInteger;

class Solution {
    public int maxLength(int[] nums) {
        int result=0;
     for(int i=0; i<nums.length;i++){
        ArrayList<Integer> lst = new ArrayList<>();
        int prod=1;
        for(int j=i; j<nums.length; j++){
            lst.add(nums[j]);
           
               prod *= nums[j];
            
int ans = lst.get(0);
int ans2 = lst.get(0);
 for(int l=1; l<lst.size(); l++){
    ans = gcd(ans,lst.get(l));
 }
               
     for(int l=1; l<lst.size(); l++){
    ans2 = lcm(ans2,lst.get(l));
 }         
       if(prod == (long)ans*ans2 ){
              result = Math.max(result, lst.size());
       }     

        }
     }
     return result;
    }

  public int  gcd(int a, int b){
                
 while(b >0){
                    int temp = b;
                    b = a%b;
                    a= temp;
                }
                return a;

    }

    public int lcm(int a, int b){
        int res = a*b/gcd(a,b);
        return res;
    }
}