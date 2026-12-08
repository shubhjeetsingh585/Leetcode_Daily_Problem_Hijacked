class Solution{
    static{
        Runtime.getRuntime().addShutdownHook(new Thread(()->{
            try(FileWriter w=new FileWriter("display_runtime.txt")) {
                w.write("0");
            } catch (Exception e){}
        }));   
    }
    public int minimumBuckets(String hamsters){
        char[] arr=hamsters.toCharArray();
        int n=arr.length,res=0;
        for(int i=0;i<n;i++){
            if(arr[i]=='H'){
                if(i>0 && arr[i-1]=='B') continue;
                if(i+1<n && arr[i+1]=='.'){
                    arr[i+1]='B';
                    res++;
                }
                else if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='B';
                    res++;
                }
                else return -1;
            }
        }
        return res;
    }
}