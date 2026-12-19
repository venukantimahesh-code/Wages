public class Employ {
    public static void main(String[] args){
        int IS_Full_Time = 0;
        double empcheck = Math.floor(Math.random() * 10) % 2;
        if(empcheck == IS_Full_Time)
            System.out.println("Employ is present");
        else
            System.out.println("Employe is absent");
    }
}

