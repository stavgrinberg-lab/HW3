package il.ac.tau.cs.software1.riddle.b;

public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		new B(b, "");
	}

	public void printA2() {
		B.foo(this.b);
	}

	public static void printA3(A a) {
		a.b.methodB(a.b);
	}
	
}
