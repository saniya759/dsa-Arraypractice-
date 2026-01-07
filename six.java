class six{
    public static void main(String args[])
    {
        int arr[]={0,1,2,0,9};
        int j=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println("moves array to end");
        for(int i:arr)
        {
            System.out.print(i+" ");
        }
    }
}