interface Addition {
    int add (int a, int b);
}

class LambdaOne {
    public static void main( String[] args){
        Addition obj = (a , b) -> a+b;
        System.out.println(obj.add(50, 60));
    }
}