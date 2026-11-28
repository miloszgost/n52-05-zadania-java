//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));
    System.out.println("Nowy napis");

    double zmienna = 2.5;
    int liczba = 1;
    float fLiczba = 7.1f;
    double dLiczba = 5.2;

    boolean bZmienna = true;

    String tekst = "Jakiś tekst";
    String tekst0 = new String("Inny tekst");

    if (zmienna == 2.5) {
        System.out.println("Weszliśmy do warunku");
    }
    //int[] args = {1,2,3,4,5};
    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }

    System.out.println(liczba);
    System.out.println(fLiczba);
    System.out.println(dLiczba);
    System.out.println(bZmienna);
    System.out.println(tekst);
    System.out.println(tekst0);
    if(args.length == 2) {
        System.out.println(args[0]);
        System.out.println(args[1]);
    }

    String imie = "Jan";
    String nazwisko = "Kowalski";

    if((args.length == 2) && (args[0].equals(imie)) && (args[1].equals(nazwisko))) {
        System.out.println("Przy tym komputerze siedzi wlasciciel.");
    }
}
