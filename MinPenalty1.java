import java.util.*;
class Part1 {
    static int compute_penalty(String log, int closing_time) {
        int penalty = 0;
        for(int i = 0; i < log.length(); i++){
            if((i < closing_time && log.charAt(i) == 'N') || (i >= closing_time && log.charAt(i) == 'Y')){
                penalty++;
            }
        }
        return penalty;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String log = sc.next();
        int closing_time = sc.nextInt();
        System.out.println(compute_penalty(log, closing_time));
        sc.close();
    }
}