public class Addition implements Operation{
@Override
    public String execute(String a,String b){
    int num1 = Integer.parseInt(a, 2);
    int num2= Integer.parseInt(b, 2);
    int sum= num1+num2;
    return Integer.toBinaryString(sum);

}
}

