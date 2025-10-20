package censor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class HelpSRRGet {
    private HelpSRRGet(){}


    static String[] get(File file){
        ArrayList<String> list = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line = br.readLine();
            StringBuilder sb = new StringBuilder();
            for(int i = 0; i<line.length(); i++){
                if(line.charAt(i) != ','){
                    sb.append(line.charAt(i));
                }else{
                    list.add(sb.toString());
                    sb.setLength(0);
                }
            }
            list.add(sb.toString());
            String[] r = new String[list.size()];
            r = list.toArray(r);
            return r;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
