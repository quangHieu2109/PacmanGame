package model;

import java.io.*;

public class LoadMap {
    private static int mapSize=0;
    private static int[][] map;
    public static int getMapSize(){
        return mapSize;
    }
    public static int[][] getMap(){
        return map;
    }
    public static boolean loadMap(String filePath){
        try {
            File file = new File(filePath);
            if (!file.exists()) return false;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            mapSize = Integer.parseInt(reader.readLine());
            map = new int[mapSize][mapSize];
            String line;
            for(int row =0; row <  mapSize; row++){
                if((line = reader.readLine()) == null){
                    System.out.println("File require "+mapSize+" lines except first line");
                    return false;
                }
                String[] splitLine = line.split("\t");
                if(splitLine.length != mapSize){
                    System.out.println("Row data require "+mapSize+" elements");
                    return false;
                }
                for(int i =0; i < splitLine.length; i++){
                    map[row][i] = Integer.parseInt(splitLine[i]);
                }

            }
            int row =0;
//            while((line = reader.readLine()) != null){
//                String[] splitLine = line.split("\t");
//                for(int i =0; i < splitLine.length; i++){
//                    map[row][i] = Integer.parseInt(splitLine[i]);
//                }
//                row ++;
//
//            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return false;
        }catch (IOException e) {
            System.out.println("Error reading file!");
            return false;
        } catch (NumberFormatException e) {
            System.out.println("Data must be Integer!");
            return false;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        String filepath = "src\\map\\map.txt";
        loadMap(filepath);
        for(int i=0; i < mapSize; i++){
            for(int j=0; j < mapSize; j++){
                System.out.print(map[i][j]+" ");
            }
            System.out.println();
        }
    }
}
