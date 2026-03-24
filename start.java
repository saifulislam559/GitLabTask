import java.lang.*;
public class Start
{ public static void main(String[]args)
	{
	byte b1,b2;
		b1= -127;
	    b2=  127;
		System.out.println("For byte datatype");
		System.out.println("minimum value= "+b1);
		System.out.println("maximum value= "+b2);
		
	short s1,s2;
	    s1= (short) Math.pow(-2,15);
		System.out.println("For short datatype");
		System.out.println("minimum value= "+s1);
	int i1;
	    i1= (int) (Math.pow(2,31)-1);
		System.out.println("maximum value= "+i1);
	long lo1;
	    lo1= (long)(Math.pow(-2,63)); 
		System.out.println("minimum value= "+lo1);
	char c1;
        c1='\uFFFF';	
		System.out.println("maximum value= "+(int)c1);
	float f1,f2;
	    f1= -3.4e38f;
		f2=5.2f;
		System.out.println("minimum value= "+f1);
		System.out.println("minimum value= "+f2);
	double d1,d2; 
	    d1=-1.78e308;
		System.out.println("minimum value= "+d1);
	    
		
	    
			
	}
}