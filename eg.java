class addNo{
    int no1=2;
    int no2=4;
    int sum;
    public void findsum(){
    sum=no1+no2;
    System.out.println("sum is:"+sum);
    }
    class eg{
        public static void main(String []arg){
            addNo obj=new addNo();
            obj.findsum();
        }
    }
}