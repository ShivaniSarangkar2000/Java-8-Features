package java8features;

public class Example {

	private static Object b;

	public static void main(String[] args) {
		// Addition
		MyFunction obj = new MyFunction() {

			@Override
			public double compute(double a, double b) {
				return a + b;

			}
		};
		double res = obj.compute(10, 5);
		System.out.println("Addition is : " + res);

		// Subtraction
		MyFunction obj2 = new MyFunction() {

			@Override
			public double compute(double a, double b) {
				return a - b;

			}
		};
		double res2 = obj2.compute(10, 5);
		System.out.println("Subtraction is : " + res2);
		
		// Multiplication
		MyFunction obj3 = new MyFunction() {

			@Override
			public double compute(double a, double b) {
				return a * b;

			}
		};
		double res3 = obj3.compute(10, 5);
		System.out.println("Multiplication is : " + res3);
		
		// Division
		MyFunction obj4 = new MyFunction() {

			@Override
			public double compute(double a, double b) {
				return a / b;
			}
		};
		double res4 = obj4.compute(10, 5);
		System.out.println("Division is : " + res4);
		
		//max number
				MyFunction obj5 =(a,b)->{
				if(a > b){
					return a;
					}else{
					return b;
					}
				};
				double maxnum = obj5.compute(10, 20);
				System.out.println("Maximum number is : " +maxnum);
////////////////////////////////////////////////
		// Using Lambda Expression
		MyFunction LambdaObj = (x, y) -> x + y;
		double labdares = LambdaObj.compute(4, 7);
		// System.out.println(LambdaObj.compute(4,7));
		System.out.println("Lambda Addition is : " + labdares);

		MyFunction LambdaObj2 = (x, y) -> x * y;
		double labdares2 = LambdaObj2.compute(4, 7);
		// System.out.println(LambdaObj2.compute(4,7));
		System.out.println("Lambda Multiplication is : " + labdares2);
	}
}
