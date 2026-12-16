

public class Main {
    public static void main(String[] args) {

        String test = "Danas je srijeda!";
        String test1 = "\tDanas je srijeda!\n";
        String test2 = "\u0044anas je srijeda!";

        System.out.print(test + test1 + test2);
        System.out.println("****Metode klase String****");
        System.out.println("Duljina stringa:  " + test.length());
        System.out.println("Znak na indexu:  " + test.charAt(0));
        System.out.println("Gdje se nalazi znak?  " + test.indexOf('s'));
        System.out.println("Ends with:  " + test.endsWith("as"));
        System.out.println("Ends with-1:  " + test.endsWith("a!"));
        System.out.println("Pretvori u velika slova:  " + test);
        System.out.println("Pretvori u mala slova:  " + test);
        System.out.println("Pretvori u mala slova:  " + test );
    }
}



