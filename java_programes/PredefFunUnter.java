package java_programes;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class PredefFunUnter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Predicate<Integer> p=i->i%2==0;
		System.out.println(p.test(45));
		System.out.println(p.test(89));
		System.out.println(p.test(90));
		String [] name= {"bahubali","devesena","balla","katta","shovagami"};
		for(String str:names)
		{
			Predicate <String> p1=s->s.length()>5;
			if(p1.test(str))
			{
				System.out.println(str);
			}
		}
		Function<Integer,Integer> f=k->k*k;
		System.out.println(f.apply(2));
		System.out.println(f.apply(4));
		System.out.println(f.apply(8));
		Function<String,Integer> f1=st->st.length();
		System.out.println(f.apply("bahubali"));
		System.out.println(f.apply("wrongtun"));
		System.out.println(f.apply("deathrace"));
		Function<String,String> f2=wrd->wrd.toUpperCase();
		System.out.println(f.apply("sleeping"));
		System.out.println(f.apply("chating"));
		System.out.println(f.apply("eating"));
		System.out.println(f.apply("last"));
		System.out.println(f.apply("benches"));
		Consumer<String> c=l->System.out.println(l);
		c.accept("chatting");
		c.accept("waching movies");
		c.accept("last 4 benches");
		Supplier<Date> d=()->new Date();
		System.out.println(d.get());
		Supplier<String> st=()->{
			String otp="";
			for(int i=0;i<6;i++)
			{
				otp=otp+
			}
			return otp;
			
		}
		
		
		

	}

}
