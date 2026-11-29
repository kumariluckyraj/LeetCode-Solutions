class Solution {
    public boolean canAliceWin(int n) {
        int num =10;
        int a = 1;
        int b =1;
       while(a>=0 && b>=0){
         a = n-num;
        if(a<0){
            break;
        }
        num = num-1;
        
         b = a-num;
        if(b<0){
            break;
        }
        num = num-1;
        n =b;
       
       }
       if(a<0){
        return false;
       }else{
        return true;
       }
    }
}