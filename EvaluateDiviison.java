class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        HashMap <String,List<Pair<String,Double>>> hm = new HashMap <>();
        for(int i=0; i<equations.size(); i++){
            List <String> ar = equations.get(i);
            String a = ar.get(0);
            String b = ar.get(1);
            hm.putIfAbsent(a,new ArrayList<>());
            hm.putIfAbsent(b,new ArrayList<>());
            hm.get(a).add(new Pair<>(b,values[i]));
            hm.get(b).add(new Pair<>(a,1/values[i]));
        }
        double [] res = new double[queries.size()];
        for(int j=0; j<queries.size(); j++){
            String src = queries.get(j).get(0);
            String tar = queries.get(j).get(1);
            res[j] = bfs(src,tar,hm);
        }
        return res;
    }
    public double bfs(String src, String tar, HashMap <String,List<Pair<String,Double>>> hm){
        if(!hm.containsKey(src) || !hm.containsKey(tar)){
            return -1.0;
        }
        Queue <Pair<String,Double>> q = new LinkedList<>();
        Set <String> vis = new HashSet <>();
        q.add(new Pair<>(src,1.0));
        vis.add(src);
        while(!q.isEmpty()){
            Pair <String,Double> curr = q.poll();
            String node = curr.getKey();
            double wei = curr.getValue();
            if(node.equals(tar)){
                return wei;
            } 
            for(Pair<String,Double> nei : hm.get(node)){
                if(!vis.contains(nei.getKey())){
                    vis.add(nei.getKey());
                    q.add(new Pair <>(nei.getKey(), wei * nei.getValue()));
                }
            }
        }
        return -1.0;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);    
        int n = sc.nextInt();
        List<List<String>> equations = new ArrayList<>();
        for(int i=0; i<n; i++){
            String a = sc.next();
            String b = sc.next();
            equations.add(Arrays.asList(a,b));
        }
        double [] values = new double[n];
        for(int i=0; i<n; i++){
            values[i] = sc.nextDouble();
        }
        int q = sc.nextInt();
        List<List<String>> queries = new ArrayList<>();
        for(int i=0; i<q; i++){
            String a = sc.next();
            String b = sc.next();
            queries.add(Arrays.asList(a,b));
        }
        Solution sol = new Solution();
        double [] ans = sol.calcEquation(equations, values, queries);
    }  
    
}