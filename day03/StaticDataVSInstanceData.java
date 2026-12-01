package com.basics.day03;
// wap to print indian cricket team info
//1.country id
//2.country name
//3.plyer id
//player name
public class StaticDataVSInstanceData {
//    country id and country name is same for all players so make it as static
    static int countryId=101;
    static String countryName="INDIA";

    int playerId;
    String playerName;
    public static void main(String[] args){

//        static data can call directly in static method
        System.out.println(countryId);
        System.out.println(countryName);

        System.out.println("************************************");

//        instance data we dont call directly we need to create object
//        System.out.println(playerId);     ---> error we dont call instance data directly,we need to create object

        StaticDataVSInstanceData obj = new StaticDataVSInstanceData();
        obj.playerId=7;
        obj.playerName="MSD";
        System.out.println(obj.playerId);
        System.out.println(obj.playerName);



        StaticDataVSInstanceData obj1 = new StaticDataVSInstanceData();
        obj1.playerId=18;
        obj1.playerName="VK";
        System.out.println(obj1.playerId);
        System.out.println(obj1.playerName);

        System.out.println("************************************");


//        it is possible to change static data because of static is not final
        countryId=102;
        countryName="BHARATH";
        StaticDataVSInstanceData obj3 = new StaticDataVSInstanceData();
        obj3.playerId=11;
        obj3.playerName="me";
        System.out.println(obj3.playerId);
        System.out.println(obj3.playerName);
        System.out.println(countryId);
        System.out.println(countryName);


        System.out.println("************************************");

//        static data can also called with help of class name
        System.out.println(StaticDataVSInstanceData.countryName);
        System.out.println(StaticDataVSInstanceData.countryId);


//        static data can call directly in static method and also static data can call with classname
//        but the recommended approach is with class name












    }

}
