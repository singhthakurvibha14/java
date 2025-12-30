package lecture10;

    class cow{
      static void eat(){
            System.out.println("burger");
        }
        void data(){
            System.out.println("dog is strong");
        }
    }

    class Puppy extends cow {
       static void eat() {
            System.out.println("chamcham");
        }
        void data(){
            System.out.println("dog is strong");
        }

    }

    public class staticNonstatic {
        public static void main(String[] args) {


           cow s1 = new Puppy();
            s1.eat(); //upper casting

//          Puppy s2=(Puppy)s1;    //lower casting
//            s2.data();

//        Dog d1 = new Dog();
//        d1.eat();
//        d1.data();
        }
    }


