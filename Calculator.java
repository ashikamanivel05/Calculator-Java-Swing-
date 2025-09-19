public class Calculator 
{
	//System.out.println("This is Calculator Method");
	public double add(double a , double b){
		return (a+b);
	}
	public double sub(double a , double b){
		return (a-b);
	}
	public double mul(double a , double b){
		return (a*b);
	}
	public double div(double a , double b){
		if(b!=0)
			return (a/b);
		else
			throw new ArithmeticException("Not Divisible by zero");
	}
}
