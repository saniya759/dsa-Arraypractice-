class nine
{
    public static void main(String args[])
{
    int arr[]={-1,2,-3,4,-5};
    int i=0;
    int j=arr.length-1;
    while(i<j)
    {
        if(arr[i]<0)i++;
        else if(arr[j]>0)j--;
        else 
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
    for(int x:arr)
    System.out.print(x+" ");
}
}