/*7. Document Export System

Setup:

Create an interface Exportable containing method:

void export();

Create classes:

* PDFExporter → prints:
    "Report exported as PDF."
* ExcelExporter → prints:
    "Report exported as Excel."

Task:
Use an Exportable reference to export a report as PDF.*/
abstract class Exportable {
    abstract void export();
}

class PDFExporter extends Exportable {
    public void export() {
        System.out.println("Report exported as PDF.");
    }
}

class ExcelExporter extends Exportable {
    public void export() {
        System.out.println("Report exported as Excel.");
    }
}

public class Export {
    public static void main(String[] args) {
        Exportable exporter = new PDFExporter();
        
        exporter.export();
    }
}