class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<List<Pair<Integer,Integer>>> ar = new ArrayList <>();
        for(int i=0; i<n; i++){
            ar.add(new ArrayList <>());
        }
        for(int [] arr : flights){
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];
            ar.get(a).add(new Pair <>(b,c));
        }
        Queue <int[]> q = new LinkedList <>();
        q.add(new int[]{src,0,0}); //node,cost,stops
        int [] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;
        while(!q.isEmpty()){
            int [] arr2 = q.poll();
            int node = arr2[0];
            int cost = arr2[1];
            int stops = arr2[2];
            if(stops > k){
                continue;
            }
            for(Pair<Integer,Integer> pa : ar.get(node)){
                int next = pa.getKey();
                int price = pa.getValue();
                if(cost + price < dist[next]){
                    dist[next] = cost+price;
                    q.add(new int[]{next,cost+price,stops+1});
                }
            }
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int [][] flights = new int[m][3];
        for(int i=0; i<m; i++){
            flights[i][0] = sc.nextInt();
            flights[i][1] = sc.nextInt();
            flights[i][2] = sc.nextInt();
        }
        int src = sc.nextInt();
        int dst = sc.nextInt();
        int k = sc.nextInt();
        Solution sol = new Solution();
        int res = sol.findCheapestPrice(n,flights,src,dst,k);
        System.out.println(res);
    }
}