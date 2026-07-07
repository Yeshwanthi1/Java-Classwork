import java.io.File;
class FileDemo
{
public static void main(String args[])
{
try{
File f1=new File("C:\\Users\\91950\\Desktop\\java_progrmaes_codegnan");
System.out.println(f1.exists());
//Boolean b1=f1.createNewFile();
//boolean b1=f1.mkdir();
//System.out.println("file created or not"+b1);
System.out.println(f1.getName());
System.out.println(f1.getParent());
System.out.println(f1.getPath());
System.out.println(f1.canRead());
System.out.println(f1.canWrite());
System.out.println(f1.length());
File []list=f1.listFiles();
for(File f:list)
{
System.out.println(f.getName());


}}
catch(Exception e)
{
System.out.println(e);
}}}