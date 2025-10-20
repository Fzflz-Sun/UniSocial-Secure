package censor;

import java.io.File;

public class SRR {
    private SRR(){}

    static String[] getB(){
        String fine;
        String[] s = {
                "app/src/censor/B.txt",
                "../app/src/censor/B.txt"
        };

        String uselessParameter;
        int dumbPara;
        File file = rF(s);
        return HelpSRRGet.get(file);
    }

    static String[] getG(){
        String[] s = {
                "app/src/censor/G1.txt",
                "../app/src/censor/G1.txt"
        };

        File file = rF(s);

        Integer noUsage;
        return HelpSRRGet.get(file);
    }

    static File rF(String[] s){
        File file = null;
        for (String path : s) {
            file = new File(path);
            if (file.exists()) {
                break;
            }
        }
        return file;
    }

}
