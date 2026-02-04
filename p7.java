import java.io.FileInputStream;
import java.io.FileOutputStream;
public class p7{
public static void main(String[]args){
try{
FileInputStream fis=new FileInputStream("myData.txt);
FileOutputStream fos=new FileOutputStream("output.txt);
int ch;
while((ch=fis.read())!=-1){
byte towrite=(byte)ch;
if(Character.is lowercase(c)){
towrite=(byte)character.toUppercase(c);
}
elseif(character.is Uppercase(c)){
towrite=(byte)character.to Lowercase(c);
}
fos.write(towrite);
}
System.out.println("File converted");
fis.close();
fos.close();
}
catch(Exception e){
System.out.println(e.toString());
}
}
}