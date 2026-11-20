package com.example.universityappointmentsystem;
import  java.io.BufferedReader;
import java.io.BufferedWriter;

import java.io.File;

import java.io.FileReader;
import  java.io.FileWriter;

import  java.io.IOException;

public class UserManager {
    private  static final String FILE_NAME="user.txt";




    private static void ensureFileExists()
    {
        File file=new File(FILE_NAME);
        if(!file.exists()){
            try{
                file.createNewFile();

            }catch (IOException e)
            {
                e.printStackTrace();
            }
        }
    }


    public static String getUserName(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 2 && parts[2].trim().equals(email)) {
                    return parts[1].trim();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static boolean saveUser(String role,String name,String email,String password)
    {
        ensureFileExists();


        if(isEmailRegistered(email)){
            return false;
        }


        try(BufferedWriter writer=new BufferedWriter(new FileWriter(FILE_NAME,true)))
        {
            writer.write(role+","+name+","+email+","+password);
            writer.newLine();
            return  true;
        }
        catch (IOException e)
        {
            e.printStackTrace();
            return false;
        }
    }
    public static boolean isEmailRegistered(String email)
    {
        ensureFileExists();
        try(BufferedReader reader=new BufferedReader(new FileReader(FILE_NAME)))
        {
            String line;
            while((line=reader.readLine())!=null)
            {
                String[] parts=line.split(",");
                if(parts.length>=4)
                {
                    String savedEmail=parts[2].trim();
                    if(savedEmail.equalsIgnoreCase(email)){
                        return true;
                    }
                }
            }
        }catch (IOException e)
        {
            e.printStackTrace();
        }
        return false;
    }
    public static  boolean validateLogin(String role,String email,String password)
    {
        ensureFileExists();
        try(BufferedReader reader=new BufferedReader(new FileReader(FILE_NAME)))
        {
            String line;
            while((line=reader.readLine())!=null)
            {
                String[] parts=line.split(",");
                if(parts.length>=4)
                {
                    String saveRole=parts[0].trim();
                    String savedEmail=parts[2].trim();
                    String savedPassword=parts[3].trim();
                    if(saveRole.equalsIgnoreCase(role)&&savedEmail.equalsIgnoreCase(email)&&savedPassword.equals(password))
                    {
                        return true;
                    }
                }
            }

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        return false;
    }
}
