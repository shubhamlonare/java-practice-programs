package Practice;

class printer{

    void printer(String doc_name){
        System.out.println("Print" + doc_name);
    }

}

class work{

    void doPrint(){

        printer print = new printer();
        print.printer("lava");

    }

}

public class MainApp2 {

    public static void main(String[] args) {
        work w = new work();
        w.doPrint();
    }

}
