//package reader;
//
//import java.io.DataInput;
//import java.io.DataInputStream;
//
//public class ConsoleDataReader {
//    public static String readData(){
//        try {
//            DataInputStream dataInputStream = new DataInputStream(System.in);
//            return dataInputStream.readLine();
//        }catch (IOException e){
//            e.printStackTrace();
//            throw  new RuntimeException(":(");
//        }
//
//    }
//}
//
//static void main(String[] args) {
//    System.out.println("Enter data to be processed");
//    System.out.println(ConsoleDataReader.readData());
//}