class SuperExceptie extends Exception {
    public SuperExceptie() {
        super("SuperExceptie generata");
        System.out.println("Constructor SuperExceptie");
    }
}

class ExceptieMaiMica extends SuperExceptie {
    public ExceptieMaiMica() {
        super();
        System.out.println("Constructor ExceptieMaiMica");
    }
}

class GeneratorExceptii {

    public void a() throws ExceptieMaiMica {
        throw new ExceptieMaiMica();
    }

    public void b() throws SuperExceptie {
        throw new SuperExceptie();
    }
}

public class Main {
    public static void main(String[] args) {
        GeneratorExceptii gen = new GeneratorExceptii();

        try {
            gen.a();
        } catch (ExceptieMaiMica e) {
            System.out.println("Prinsa ExceptieMaiMica: " + e.getMessage());
        } catch (SuperExceptie e) {
            System.out.println("SuperExceptie prinsa in loc de ExceptieMaiMica");
        }

        try {
            gen.b();
        } catch (ExceptieMaiMica e) {
            System.out.println("Prinsa ExceptieMaiMica in blocul b()?");
        } catch (SuperExceptie e) {
            System.out.println("Prinsa SuperExceptie: " + e.getMessage());
        }
    }
}