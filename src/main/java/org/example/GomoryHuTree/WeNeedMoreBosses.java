package org.example.GomoryHuTree;

import java.io.*;
import java.util.*;

class Main {

    static final int N = 210;
    static final int INF = 0x7f7f7f7f;

    static int n,m;
    static int[] a = new int[N];

    static int tot = 1;
    static int[] h = new int[N];
    static int[] tmp = new int[1000010];

    static class Edge{
        int v,w,nxt;
        Edge(){}
        Edge(int v,int w,int nxt){
            this.v=v;
            this.w=w;
            this.nxt=nxt;
        }
    }

    static Edge[] e = new Edge[1000010];

    static void add(int u,int v,int w){
        e[++tot].v=v;
        e[tot].w=w;
        e[tot].nxt=h[u];
        h[u]=tot;
        tmp[tot]=w;
    }

    static int[] d = new int[N];

    static boolean bfs(int s,int t){
        Arrays.fill(d,INF);
        ArrayDeque<Integer> q=new ArrayDeque<>();
        q.add(s);
        d[s]=1;
        while(!q.isEmpty()){
            int u=q.poll();
            for(int i=h[u];i!=0;i=e[i].nxt){
                int v=e[i].v;
                if(e[i].w!=0 && d[v]==INF){
                    d[v]=d[u]+1;
                    q.add(v);
                }
            }
        }
        return d[t]!=INF;
    }

    static int dinic(int u,int t,int flow){
        if(u==t || flow==0) return flow;
        int rest=flow;
        for(int i=h[u];i!=0 && rest>0;i=e[i].nxt){
            int v=e[i].v;
            if(e[i].w!=0 && d[v]==d[u]+1){
                int k=dinic(v,t,Math.min(e[i].w,rest));
                if(k==0) d[v]=INF;
                rest-=k;
                e[i].w-=k;
                e[i^1].w+=k;
            }
        }
        return flow-rest;
    }

    static class Node{
        int v,w;
        Node(int v,int w){
            this.v=v;
            this.w=w;
        }
    }

    static List<Node>[] G = new ArrayList[N];

    static void adde(int u,int v,int w){
        G[u].add(new Node(v,w));
    }

    static void build(int l,int r){
        if(l>=r) return;
        int res=0;
        while(bfs(a[l],a[r]))
            res+=dinic(a[l],a[r],INF);
        adde(a[l],a[r],res);
        adde(a[r],a[l],res);
        Integer[] arr=new Integer[r-l+1];
        for(int i=0;i<arr.length;i++) arr[i]=a[l+i];
        Arrays.sort(arr,(x,y)->d[x]-d[y]);
        for(int i=0;i<arr.length;i++) a[l+i]=arr[i];
        int cut=0;
        for(int i=l;i<=r;i++){
            if(d[a[i]]==INF){
                cut=i;
                break;
            }
        }
        for(int i=1;i<=tot;i++) e[i].w=tmp[i];
        build(l,cut-1);
        build(cut,r);
    }

    static int rt1,rt2,val,cnt,ans;
    static int[] res=new int[N];

    static HashSet<Long> s=new HashSet<>();

    static long pair(int a,int b){
        return (((long)a)<<32)|b;
    }

    static boolean dfs(int u,int fa){
        boolean leaf=true;
        for(Node to:G[u]){
            if(to.v==fa || s.contains(pair(u,to.v))) continue;
            if(to.w<val){
                val=to.w;
                rt1=u;
                rt2=to.v;
            }
            dfs(to.v,u);
            leaf=false;
        }
        return leaf;
    }

    static void solve(int u){
        val=INF;
        if(dfs(u,0)){
            res[++cnt]=u;
            return;
        }
        s.add(pair(rt1,rt2));
        s.add(pair(rt2,rt1));
        ans+=val;
        int tx=rt1;
        int ty=rt2;
        solve(tx);
        solve(ty);
    }

    public static void main(String[] args)throws Exception{

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out=new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        for(int i=0;i<e.length;i++) e[i]=new Edge();
        for(int i=0;i<N;i++) G[i]=new ArrayList<>();

        StringTokenizer st=new StringTokenizer(br.readLine());

        n=Integer.parseInt(st.nextToken());
        m=Integer.parseInt(st.nextToken());

        for(int i=1;i<=m;i++){
            st=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(st.nextToken());
            int v=Integer.parseInt(st.nextToken());
            int w=Integer.parseInt(st.nextToken());
            add(u,v,w);
            add(v,u,w);
        }

        for(int i=1;i<=n;i++) a[i]=i;

        build(1,n);
        solve(1);

        out.println(ans);

        for(int i=1;i<=cnt;i++)
            out.print(res[i]+" ");

        out.flush();
    }
}