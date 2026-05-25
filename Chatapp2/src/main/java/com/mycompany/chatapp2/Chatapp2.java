/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp2;
import java.util.Scanner;
import java.util.UUID;


/**
 *
 * @author Student
 */
 class Message {
     String MessageID;
     String message;
     String Recipientcell;
     String MessageHash;
     int messageCount;
    
     
     
    public Message(String recipientCell,String message,int messageCount) {
        this.Recipientcell= recipientCell;
        this.message=message;
        this.messageCount=messageCount;
        this.MessageID= generatemesssageID;
        this.MessageHash= createMessageHash(this.MessageID,this.messageCount,this.message);   
    } 
    private String generateMessageID();
    String uuid=UUID.randomUUID().toString().replaceAll("[^0-9]",");"
     return uuid.subString(0, 10);
  }
private String createMessageHash(String msdID,intCount,String msg){
    String idPart=msgID.substring(0, 10);
    String[]words=msg.trim().split("\\s+");
    String firstWord=words[0];
    String lastWord=words[words.length-1];
    String hash=idPart+"+"+count+"+"+firstWord+lastWord;
    return hash.toLowerCase();
}
public static boolean isVaildMessageID(String msgID){
    return msgID !=null &&msgID.length()<=100;
}  
public static boolean isVaildRecipientCell(String cell) {
    return cell !=null&& cell.matches("^\\+27[0-9]{9}$");
}
public static boolean isVaildMessage(String msg){
    return msg !=null&&msg.length()<=250;
}
public void displayMessage(){
   System.out.println("MessageID:"+ messageID);
   System.out.println("Recipient:"+  recipientCell);
   System.out.println("Message:"+message);
   System.out.println("MessageCount:"+messageCount);
   System.out.println("MessageHash:"+messageHash);
   
}
public class Chatapp {
    public static void main(String[] args){
        scanner scanner=new Scanner(System.in);
   System.out.println("===Chat Message System===");
   System.out.println("Enter recipient's cell number(+27 folloed by 9 digits):");
   String recipientCell=scanner.nextLine();
   if(!Message.isVaildRecipientCell(recipientCell){
    scanner.close();   
   return;
    }
   
   System.out.println("Cell number successfully added.");
   System.out.println("Enter your message(max 250 cgars):");
   String messageContent=scanner.nextLine();
   if(!Message.isVaildMessage(messageContent)){
   System.out.println("Message should not exceed 250 characters.");
   return;
}
   System.out.println("Message sent.");
   int messageCount=1;
   Message msg=new Message(recipienbtCell,messageContent,messageCount);
   msg.displayyMessage();
   scanner.close();
   
}
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}

public class Chatapp2 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
