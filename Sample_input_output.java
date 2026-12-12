import java.io.*;

public class Sample_input_output {
    public static void main(String[] args) {
        
        File file = new File("test.txt");

        System.out.println("file is created: " + file.exists());

        try{
            System.out.println("created file is:"+ file.createNewFile());
        } 
        catch (IOException e) {
            System.out.println("An error occurred."+ e.getMessage());
        }

        // writing to the file using FileWriter

        try(FileWriter w = new FileWriter("test.txt")){
            w.write("Hello, this is a test file.");
            w.write("\nThis is the second line.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file."+ e.getMessage());

        }

        // writing additional lines to the file using BufferedWriter , this is prefered way to write than FileWriter.
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file,true))){
            bw.write("\nThis is an additional line.");
            bw.write("\nThis is another additional line.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file."+ e.getMessage());
        }

        // reading the file content
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file."+ e.getMessage());
        }

        System.out.println(" file name : " + file.getName());
        System.out.println(" file path : " + file.getAbsolutePath());

        long fileSize = file.length();
        System.out.println(" file size : " + fileSize + " bytes");

        

        //input stream and output stream
        File copyFile = new File("copy_test.txt");

        try{
            FileInputStream fis = new FileInputStream(file);
            FileOutputStream fos = new FileOutputStream(copyFile);

            int data;
            while((data = fis.read()) != -1){
                fos.write(data);
            }

            fis.close();
            fos.close();
        } catch (IOException e) {
            System.out.println("An error occurred while copying the file."+ e.getMessage());
        }


        // deleting the both files 

        if(file.delete()){
            System.out.println("file deleted successfully");
        } else {
            System.out.println("failed to delete the file");
        }
        if (copyFile.delete()) {
            System.out.println("Deleted: " + copyFile.getName());
        } else {
            System.out.println("Failed to delete the file.");
    }
    }
}
