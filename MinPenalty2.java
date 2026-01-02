import java.util.*;
class Part2 {
    static int getClosingWithMinPenalty(String customers) {
        int penalty = 0;
        for(char ch : customers.toCharArray()){
            if(ch == 'Y') penalty++;
        }
        int minVal = penalty;
        int res = 0;
        for(int i = 0; i < customers.length(); i++){
            if(customers.charAt(i) == 'Y'){
                penalty--;
            } else {
                penalty++;
            }
            if(minVal > penalty){
                minVal = penalty;
                res = i + 1;
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String log = sc.next();
        System.out.println(getClosingWithMinPenalty(log));
        sc.close();
    }
}