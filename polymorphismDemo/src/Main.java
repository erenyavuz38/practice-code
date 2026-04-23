//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        //email logger base den extends olur
//        EmailLogger logger = new EmailLogger();
//        //logger email base den extends oldugundan Log parametresini kullanabiliyor.
//        logger.Log("Log mesaji");
        BaseLogger[] loggers = new BaseLogger[]{new FileLogger(),new DatabaseLogger(),new EmailLogger()};

        for (BaseLogger logger : loggers){
            logger.Log("Log mesajji");
        }

        }
    }
