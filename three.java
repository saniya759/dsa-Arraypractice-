class three
{
    public static void main(String args[])
    {
        int arr[]={12,13,1,4,15};
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}