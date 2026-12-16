package com.hexaware;

public class Heuristicdemo {
    public static void main(String[] args){
        String batches[] = {"WD-M1","WD-E1","WD-E2","CL-E1"};
        String courses[] = {"webdev","webdev","webdev","cloud"};
        String session[] = {"Morning","Evening","Evening","Evening"};
        int seats[] = {2,0,6,8};
        String pcourse = "webdev";
        String psession = "Evening";
        int max_size = 4;
        int max_score = -1;
        String bestbatch = "";
        for(int i = 0;i < batches.length;i++){
            if(seats[i] == 0) continue;
            int score = 0;
            if(seats[i] <= max_size){
                score += 1;
            }
            if(courses[i].equals(pcourse)){
                score += 3;
            }
            if(session[i].equals(psession)){
                score += 2;
            }
            if(score > max_score){
                max_score = score;
                bestbatch = batches[i];
            }
        }
        System.out.println("Maximum Score: "+max_score+" Best Batch: "+bestbatch);
    }
}
