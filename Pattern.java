
import java.util.Scanner;



public class Pattern {

    static void pattern01(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<k;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    static void pattern02(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    static void pattern03(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<i+1;j++){
                System.out.print(j+1);
            }
            System.out.println("");
        }
    }

    static void pattern04(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<i+1;j++){
                System.out.print(i+1);
            }
            System.out.println("");
        }
    }

    static void pattern05(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<k-i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    static void pattern06(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<k-i;j++){
                System.out.print(j+1);
            }
            System.out.println("");
        }
    }

    static void pattern07(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<k-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i)+1;j++)
                System.out.print("*");

            System.out.println("");
        }
    }

    static void pattern08(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(k-i)-1;j++)
                System.out.print("*");

            System.out.println("");
        }
    }

    static void pattern09(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<k-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i)+1;j++)
                System.out.print("*");

            System.out.println("");
        }
        for(int i=0;i<k;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(k-i)-1;j++)
                System.out.print("*");

            System.out.println("");
        }
    }

    static void pattern10(int k){
        for(int i=0;i<k;i++){
            for(int j=0;j<=i;j++)
                System.out.print("*");
            System.out.println("");  
        }
        for(int i=0;i<k-1;i++){
            for(int j=0;j<k-i-1;j++)
                System.out.print("*");
            System.out.println("");  
        }
    }

    static void pattern11(int k){
        for(int i=0;i<k;i++){
            int start;
            if(i%2==0)
                start=1;
            else
                start=0;
            
            for(int j=0;j<i+1;j++){
                System.out.print(start);
                start=1-start;
            }
            System.out.println("");
        }
    }

    static void pattern12(int k){
        int i,j,t=0;
        for(i=0;i<k;i++){
            for(j=0;j<=i;j++){
                t=j+1;
                System.out.print(t);
            }
            for(j=0;j<2*(k-i-1);j++){
                System.out.print(" ");
            }
            for(j=0;j<=i;j++){
                System.out.print(t);
                t--;
            }
            System.out.println("");
        }

    }

    static void pattern13(int k){
        int i,j,t=0;
        for(i=0;i<k;i++){
            for(j=0;j<=i;j++){
                t=t+1;
                System.out.print(t);
            }
            System.out.println("");
        }
        
    }

    static void pattern14(int k){
        int i,j;
        char t;
        for(i=0;i<k;i++){
            t=65;
            for(j=0;j<=i;j++){
                System.out.print(t);
                t++;
            }
            System.out.println("");
        }
        
    }

    static void pattern15(int k){
        int i,j;
        char t;
        for(i=0;i<k;i++){
            t=65;
            for(j=0;j<k-i;j++){
                System.out.print(t);
                t++;
            }
            System.out.println("");
        }
        
    }

    static void pattern16(int k){
        int i,j;
        char t=65;
        for(i=0;i<k;i++){
            
            for(j=0;j<=i;j++){
                System.out.print(t);
            }
            System.out.println("");
            t+=1;
        }
        
    }

    static void pattern17(int k){
        int i,j;
        char c;
        for (i=0;i<k;i++){
            c=64;
            for(j=0;j<k-i-1;j++){
                System.out.print(" ");
            }
            for(j=0;j<i+1;j++){
                System.out.print(++c);
                
            }
            for(j=0;j<i;j++){
                System.out.print(--c);

            }
            System.out.println("");
        }
    }

    static void pattern18(int k){
        int i,j;

        for(i=0;i<k;i++){
            char ch=(char)('A'+k-i-1);
            for(j=0;j<=i;j++){
                
                System.out.print(ch++);
            }
            System.out.println("");
        }
    }

    static void pattern19(int k){
        int i,j;
        for(i=0;i<k;i++){
            for(j=0;j<k-i;j++){
                System.out.print("*");
            }
            for(j=0;j<2*i;j++){
                System.out.print(" ");
            }
            for(j=0;j<k-i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        for(i=0;i<k;i++){
            for(j=0;j<=i;j++){
                System.out.print("*");
            }
            for(j=0;j<2*(k-i-1);j++){
                System.out.print(" ");
            }
            for(j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    static void pattern20(int k)

    
    public static void main(String[] args) {
        
        System.out.print("Enter the number : ");
        Scanner sc= new Scanner(System.in);

        int num=sc.nextInt();
        // pattern01(num);
        // pattern02(num);
        // pattern03(num);
        // pattern04(num);
        // pattern05(num);
        // pattern06(num);
        // pattern07(num);
        // pattern08(num);
        // pattern09(num);
        // pattern10(num);
        // pattern11(num);
        // pattern12(num);
        // pattern13(num);
        // pattern14(num);
        // pattern15(num);
        // pattern16(num);
        // pattern17(num);
        // pattern18(num);
        pattern19(num);



    }
}
