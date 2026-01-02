class Solution {
    public int bestClosingTime(String customers) {
        HashMap <Character,Integer> hm = new HashMap <>();
        for(int i=0; i<customers.length(); i++){
            char ch = customers.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int c = 0;
        int m = Integer.MAX_VALUE;
        int x = -1;
        int a = 0;
        for(int j=0; j<customers.length(); j++){
            char ch2 = customers.charAt(j);
            int tot = 0;
            a = c;
            if(hm.containsKey('Y')){
                a += hm.get('Y');
            }
            if(m > a){
                m = a;
                x = j;
            }
            if(hm.containsKey(ch2)){
                hm.put(ch2,hm.get(ch2)-1);
                if(hm.get(ch2) == 0){
                    hm.remove(ch2);
                }
            }
            if(ch2 == 'N'){
                c++;
            }
        }
        a = c;
        if(hm.containsKey('Y')){
            a += hm.get('Y');
        }
        if(m > a){
            m = a;
            x = customers.length();
        }
        return x;
    }
}