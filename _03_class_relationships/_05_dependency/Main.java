/**
 * Dependency:
 * - "Uses for a moment, and throw it"
 * - Class A uses Class B only for a short time, usually inside one method.
 *   A does not keep B as a field.
 * 
 * Analogy:
 * - You take an auto-rickshaw to the station.
 * - You use it, pay, and get off.
 * - You don't own it, and you don't remember which auto it was.
 * 
 * Example:
 *      Printer - - - -> Document
 * 
 * - Printer uses Document
 * - Dashed arrow represents Dependency.
 * - Arrow points towards the class being used.
*/

class Document {
    private final String title;
    private final String content;

    Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}

class Printer {

    /**
     * 3. Dependency: Document is used temporarily as a method parameter 
     */
    void print(Document document) {
        System.out.println("Printing: " + document.getTitle() + ": " + document.getContent());
    }
}

public class Main {
    public static void main(String[] args) {

        /**
         * 1. Create Document Object
        */
        // Document document = new Document("Hello World");

        /**
         * 2. Create & Pass Document Object to Printer
         *    - Printer temporarily uses Document.
         *    - Printer does not store Document as an instance field.
         *    - This represents Dependency.
         */

        Printer printer = new Printer();
        // printer.print(document);

        printer.print(new Document("Clean Code", "A book about writing clean and maintainable code."));
        printer.print(new Document("Design Patterns", "A book about reusable software design solutions."));
    }
}