public class Division implements Operation{
    @Override

    public String execute ( String a , String b){
        int num1=Integer.parseInt(a, 2);
        int num2= Integer.parseInt(b, 2);

        if (num2==0){
            throw new ArithmeticException("Cannot divide by zero. INVALID!");

        }
        int quotient = num1 / num2;
        return Integer.toBinaryString(quotient);
    }
}
