interface FileHandler{
  void readFile();
  void writeFile();
}
class TextFileReader implements FileHandler{ 
  String name;
  TextFileReader(String name){
    this.name=name;
  }
  public void readFile(){
    System.out.println("Reading Text file: " + name);
    System.out.println("Text file content extracted successfully!!");
  }
  public void writeFile(){
    System.out.println("Writing Text file: " + name);
    System.out.println("Text file content is written successfully!!");
  }
}
public class CsvFileReader implements FileHandler{
  String name;
  CsvFileReader(String name){
    this.name=name;
  }
  public void readFile(){
    System.out.println("Reading Csv file: " + name);
    System.out.println("Csv file content extracted successfully!!");
  }
  public void writeFile(){
    System.out.println("Writing Text file: " + name);
    System.out.println("Csv file content is written successfully!!");
  }
}
public class ItFile{
  public static void main(String args[]){
    FileHandler f;
    f = new TextFileReader("notes.txt");
    f.readFile();
    f.writeFile();
    System.out.println();
    f = new CsvFileReader("marks.csv");
    f.readFile();
    f.writeFile();
  }
}

