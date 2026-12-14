interface fullName{
    String add(String firstName, String lastName);
}

class LambdaTwo{
    public static void main(String[] args){
        fullName is = (firstName, lastName) -> firstName+ " "+ lastName;
        System.out.println(is.add("sowmya", "sri"));
    }
}