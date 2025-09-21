public class RealEbook implements Ebook {
    private String name;
    public  RealEbook(String name)
    {
        this.name=name;
    }
    public void display(String name)
    {
        System.out.println("Name: "+name);
    }
}
