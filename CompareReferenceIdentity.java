//hashcode is similar to pointers
// 10. Compare Reference Identity
// Inside a method, print the hashCode() of the object. 
// Compare it with the hashCode printed in main() to verify if both references point to the same object

class HashCode{
	
}
public class CompareReferenceIdentity{
	static void printHash(HashCode hash){
		System.out.println("Hash: " + System.identityHashCode(hash));
	}
	public static void main(String args[]){
		HashCode hash = new HashCode();
		System.out.println("Main Hash: " + System.identityHashCode(hash));
		printHash(hash);
	}
}