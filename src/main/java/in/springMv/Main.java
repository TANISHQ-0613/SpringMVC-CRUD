package in.springMv;

import in.springMv.config.webConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.cglib.proxy.Dispatcher;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.handler.DispatcherServletWebRequest;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() throws LifecycleException {
      //boiler plate
        //Tomcat object
        Tomcat tomcat=new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();//to listen the port

        //tomcat ko context dena padega
        String contextpath="";
        //physical folder required
        String baseDoc = new File("src/main/webApp").getAbsolutePath();

        Context context=tomcat.addContext(contextpath,baseDoc);

        //Ioc container up

        AnnotationConfigWebApplicationContext SpringContext=new AnnotationConfigWebApplicationContext();

          SpringContext.register(webConfig.class);
          //cretae dispatcher servlet

        DispatcherServlet dispatcherServlet=new DispatcherServlet(SpringContext);

        //tell tomcat dispatcher is ready
        tomcat.addServlet(
                context,"dispatcherServlet",dispatcherServlet);

            context.addServletMappingDecoded("/","dispatcherServlet");

            //start the tomcat
            tomcat.start();;

            System.out.println("Tomcat is started on port 8080");

             //keep server running
            tomcat.getServer().await();
        }
}
