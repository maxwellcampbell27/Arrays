public class Arrays {

    public int[] nums;


    public static void main(String[] args) {
        new Arrays();

    }
    //constructor
    public Arrays(){



        nums = new int[10];

        nums[0] = 35;

        for (int y = 0; y < nums.length; y++){
            nums[y] = (int)(Math.random()*100)+1;
        }
        System.out.println(nums[0]);
        displayArray();
        maxNum();
        minNum();
        averageNum();
        greaterThan50();
    }
    public void displayArray(){
        for(int x = 0; x <nums.length; x++){
            System.out.println(nums[x]);
        }


            nums = new int[10];

            nums[0] = 35;

            for (int y = 0; y < nums.length; y++) {
                nums[y] = (int) (Math.random() * 100) + 1;
            }

            System.out.println(nums[0]);

            
        }

        public void maxNum() {
            for (int x = 0; x < nums.length; x++) {
                System.out.println("The average number is: ");
            }
        }

        public void averageNum () {
            for (int x = 0; x < nums.length; x++) {
                System.out.println("The largest Number is:");

            }
        }

        public void minNum () {
            for (int x = 0; x < nums.length; x++) {
                System.out.println("The smallest Number is:");

            }
        }
    public void greaterThan50(){
        nums[0] = 59;
        System.out.println();
    }
    }


