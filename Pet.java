interface Pet {
    public void test();

    }
    class Dog implements Pet{
        public void test(){
            System.out.println("inter methods implement ");

        }
        public static void main(String args[]){
            Pet p = new dog();
            p.test();
        }
    }
    

