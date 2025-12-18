import java.util.Scanner;
class checkuserinput{
    int a;
    int b;

    checkuserinput(int a,int b){
        this.a = a;
        this.b = b;
    }

    public void findSum(){
        int result = a+b;
        System.out.println("result:"+result);
    }

    public void findSub(boolean isContinue){
        if(a<b && !isContinue){
            System.out.println(a+" value is smaller than "+b);
            return;
        }

        int result = a-b;
        System.out.println(" subtraction result:"+result);
    }

    public static void main(String []arg){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter value a:");
        int a = obj.nextInt();

        System.out.println("Enter value b:");
        int b = obj.nextInt();

        System.out.println("Option (1=add,2,sub,3=mul,4=div):");
        int option = obj.nextInt();

        checkuserinput myObj=new checkuserinput(a,b);
        switch(option){
            case 1:
                myObj.findSum();
                break;
            case 2:
                myObj.findSub(false);
                System.out.println("Do u want to continue with this");
                boolean isContinue=obj.nextBoolean();
                if(isContinue){
                    myObj.findSub(isContinue);
                } 
                break;
            default:
                System.out.println("Invalid enter accept these four no.");
                break;
        }
    }  
}
