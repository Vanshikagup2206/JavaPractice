class ConstructConcept{
	{
		System.out.println("Non static block called " + this);
	}
	ConstructConcept(){
		System.out.println("Constructor block called " + this);
	}
	static{
		System.out.println("Static block called");//we can not call this here because in static object is not created
	}
}
public class ConstructorConcept{
	public static void main(String args[]){
		ConstructConcept obj = null;
		obj = new ConstructConcept();
		System.out.println();
		ConstructConcept obj2 = new ConstructConcept(); // here static is not called because static is called only once
	}
}