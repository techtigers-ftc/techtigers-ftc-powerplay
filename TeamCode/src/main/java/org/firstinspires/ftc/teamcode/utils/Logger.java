package org.firstinspires.ftc.teamcode.utils;

import android.os.Environment;

import com.qualcomm.robotcore.util.ElapsedTime;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Used to log data into a csv file on the control hub during the opmode.
 */
public class Logger {
    private ElapsedTime time;
    private String line;
    private FileWriter fileWriter;

    /**
     * Creates csv file on control hub and writer to write to the file.
     * @param filename Name of file to be created.
     */
    public Logger(String filename){
        try {
            String logFilePath = String.format("%s/FIRST/data/%s.csv",
                    Environment.getExternalStorageDirectory().getAbsolutePath(), filename);
            File file = new File(logFilePath);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
                fileWriter = new FileWriter(file);
            } else {
                throw new IOException("File already exists");
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    /**
     * Initializes the timer and line variables.
     */
    public void init(){
        this.time = new ElapsedTime();
        this.line = "";
    }

    /**
     * Writes the data that has been added to the line variable to the file in each cycle.
     */
    public void update(){
        if (!line.equals("")){
            this.line += String.format(", %s", this.time.milliseconds());
            try {
                fileWriter.write(this.line+"\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.line = "";
        }
    }

    /**
     * Closes the writer.
     */
    public void close(){
        try {
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to add data to the line variable, which will be written to the file.
      * @param data The data that will be added to the file
     */
    public void addData(String data){
        line += String.format("%s,", data);
    }


}
