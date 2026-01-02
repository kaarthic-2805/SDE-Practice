class Solution {
    static List<List<Integer>> list;
    public int minimumTime(int n, int[][] rel, int[] time) {
        list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int i=0;i<rel.length;i++){
            int v1=rel[i][0];
            int v2=rel[i][1];
            list.get(v1-1).add(v2-1);   
        }

        int [] indegree=new int[n];
        for(int i=0;i<n;i++){
            for(int v:list.get(i)){
                indegree[v]+=1;
            }
        }

        int [] prevTime=new int[n];    
        BFS(prevTime,indegree,time);

        int ans=0;
        for(int i=0;i<n;i++){
            prevTime[i]+=time[i];
        }

        for(int i=0;i<n;i++){
            ans=Math.max(ans,prevTime[i]);
        }
        return ans;
    }
    public static void BFS(int [] prevTime,int [] indegree,int [] time){
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int e=q.poll();
            for(int i=0;i<list.get(e).size();i++){
                int temp=list.get(e).get(i);
                indegree[temp]-=1;
                if(indegree[temp]==0){
                    q.add(temp);
                }
                
                int t=prevTime[e]+time[e];
                prevTime[temp]=Math.max(prevTime[temp],t);            }
        }
        return;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int [][] rel= new int[sc.nextInt()][2];
        for(int i=0;i<rel.length;i++){
            rel[i][0]=sc.nextInt();
            rel[i][1]=sc.nextInt();
        }
        int [] time= new int[n];
        for(int i=0;i<n;i++){
            time[i]=sc.nextInt();
        }
        Solution sol=new Solution();
        System.out.println(sol.minimumTime(n,rel,time));
    }
}