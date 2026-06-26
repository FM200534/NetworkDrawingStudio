package p1.project.util;

/*
 ============================================
          MESSAGE PARSER
 ============================================

 Rozdziela wiadomość.

 "100;200;RED"

↓

split(";")

↓

String[]

 Jeżeli egzamin będzie
 miał inny separator,
 zmieniasz tylko tutaj.

 ============================================
 */

public class MessageParser {

    public static String[] split(

            String message

    ){

        return message.split(";");

    }

}