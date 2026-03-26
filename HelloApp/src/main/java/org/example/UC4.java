package org.example;

public class UC4{
    public static void main(String[] args) {

        StringBuilder name = new StringBuilder();
        String name2="";
        for(int i=0;i<args.length;i++){
            name.append(args[i]);
            if(i<args.length -1){
                name.append(", ");
            }
            name2 = name.toString();
        }
        System.out.println("my name is " + name);
        System.out.println("my name is " + name2);
    }
}
