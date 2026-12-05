package abhi.homework2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] arags) {
		
//		// DI using constructor
//		Transport t1 = new Transport(new Air());
//		t1.journey();
//		
//		// DI using field level injection
//		Transport t2 = new Transport();
//		t2.transportBy = new Water();
//		t2.journey();
//		
//		// DI using setter method injection
//		Transport t3 = new Transport();
//		t3.setTransport(new Road());
//		t3.journey();
		
		// create IOC container
		ApplicationContext context = new ClassPathXmlApplicationContext("Config.xml");
		context.getBean("transport", Transport.class);
		/*
			Exception in thread "main" java.lang.UnsupportedClassVersionError: org/springframework/context/ApplicationContext has been compiled by a more recent version of the Java Runtime (class file version 61.0), this version of the Java Runtime only recognizes class file versions up to 52.0
				at java.lang.ClassLoader.defineClass1(Native Method)
				at java.lang.ClassLoader.defineClass(ClassLoader.java:756)
				at java.security.SecureClassLoader.defineClass(SecureClassLoader.java:142)
				at java.net.URLClassLoader.defineClass(URLClassLoader.java:473)
				at java.net.URLClassLoader.access$100(URLClassLoader.java:74)
				at java.net.URLClassLoader$1.run(URLClassLoader.java:369)
				at java.net.URLClassLoader$1.run(URLClassLoader.java:363)
				at java.security.AccessController.doPrivileged(Native Method)
				at java.net.URLClassLoader.findClass(URLClassLoader.java:362)
				at java.lang.ClassLoader.loadClass(ClassLoader.java:418)
				at sun.misc.Launcher$AppClassLoader.loadClass(Launcher.java:371)
				at java.lang.ClassLoader.loadClass(ClassLoader.java:351)
				at java.lang.Class.getDeclaredMethods0(Native Method)
				at java.lang.Class.privateGetDeclaredMethods(Class.java:2708)
				at java.lang.Class.privateGetMethodRecursive(Class.java:3055)
				at java.lang.Class.getMethod0(Class.java:3025)
				at java.lang.Class.getMethod(Class.java:1787)
				at sun.launcher.LauncherHelper.validateMainClass(LauncherHelper.java:694)
				at sun.launcher.LauncherHelper.checkAndLoadMain(LauncherHelper.java:676)

		 */
		
	}

}
