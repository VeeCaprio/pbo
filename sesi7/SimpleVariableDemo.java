package sesi7;

publicclass SimpleVariable {

    private int number;
    private String text;

    public SimpleVariable(int number, String text) {
        this.number = number;
        this.text = text;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getNumber() {
        return number;
    }

    public String getText() {
        return text;
    }

    public void showData() {
        System.out.println("Number : " + number);
        System.out.println("Text   : " + text);
    }
}

public class SimpleVariableDemo {
    public static void main(String[] args) {

        SimpleVariable data = new SimpleVariable(10, "Hello");

        System.out.println("=== Data Awal ===");
        data.showData();

        // Mengubah nilai
        data.setNumber(25);
        data.setText("Data sudah diubah");

        System.out.println("\n=== Data Setelah Diubah ===");
        data.showData();
    }
}
  {
  
}
