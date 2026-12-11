package innerdemo;

public class InnerMain {
	public static void execute(WorkerInterface worker) {
		worker.doSomeWork();
	}
	public static void main(String[] args) {
		//old 
		execute(new WorkerInterface() {
			
			@Override
			public void doSomeWork() {
				System.out.println("Calling the interface method");
				
			}
		});
		//new
		execute(()->System.out.println("Calling via lambda"));
		
		//task!
		NumberOperation opr = (num)->num*num;
		System.out.println(opr.square(5));
		Calculator c = (a,b)-> a+b;
		System.out.println(c.add(5, 10));
		NumberChecker numcheck = (n)->(n%2==0);
		if(numcheck.eveOddCheck(5)) {
			System.out.println("Even");
		}
		else System.out.println("Odd");
	}
}
