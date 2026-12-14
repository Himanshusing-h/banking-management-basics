class costumer{
private String name;
private int age;
costumer(String name,int age)
{
    this.name=name;
    if(age>=0){
        this.age=age;
    }
    else {
        throw new IllegalArgumentException("Invalid age");
    }

}
//getter
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
    //setter
    public void setName(String name)
    {
        this.name=name;
    }
    public void setAge(int age)
    {
        if(age>=0){
            this.age=age;
        }
        else {
            throw new IllegalArgumentException("Invalid age");
        }
    }
    public void display()
    {
        System.out.println("Name:-"+getName());
        System.out.println("age:-"+getAge());
    }

    public static void main(String[] args) {
        costumer first=new costumer("himanshu",-2);
        first.display();
        first.setAge(-99);
        first.display();
        first.setAge(20);
        first.display();
    }
}