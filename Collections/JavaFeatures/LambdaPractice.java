


interface Greeting{
    void sayHello();
}

class LambdaPractice {

    public static void main(String[] args){
          Greeting g = () -> {
            System.out.println("Hello! sowmya ");
        };

        g.sayHello();
    }

}