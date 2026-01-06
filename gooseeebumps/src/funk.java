import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class funk {

    private boolean f = true;

    public void setF(boolean f){
        this.f = f;

    }
    public boolean getF(){
        return this.f;
    }

    funk(){
        IO.println("HEL_LO");
    }

    protected void say_Goose(){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Hi.txt"));//This is a good implementation of combined Java and Kotlin
            //I used BufferedWriter on purpose and I used Kotlin because is exception friendly just to depict that even in combination it can get destructive
            //Don't forget Java + Kotlin = Strong Java

            while (f){
                writer.write("Hello there I am your friend");
                writer.close();
                if(getF()){
                    setF(false);//The if statement was place on purpose...without it and a FileWriter instead well different results
                }
            }

        } catch (IOException e) {
            System.out.println("System Failure");
            throw new RuntimeException(e);
        }
    }

}
