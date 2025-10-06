import java.util.ArrayList ;
abstract class employee {
    private String name ;
    private int id ;
    public employee(String name , int id)
    {
        this.name = name ;
        this.id = id ;
    }
    public String getName()
    {
        return name ;
    }
    public int getid()
    {
        return id ;
    }
        public abstract double calculatesalary() ;

    @Override
    public String toString()
    {
        return "Employee[name ="+name + "id =" + id + "salary =" + calculatesalary() + "]" ;
    }
}
class FulltimeEmployee extends employee {
        private double monthlysalary ;
        public FulltimeEmployee(String name , int id , double monthlySalary)
        {
            super(name , id) ;
            this.monthlysalary = monthlySalary ;
        }
        @Override
        public double calculatesalary()
        {
            return monthlysalary ;
        }
}
class parttimeEmployee extends employee {
    private int hoursworked ;
    private int hourrate ;
    public parttimeEmployee(String name , int id , int hoursworked , int hourrate)
    {
        super(name , id) ;
        this.hoursworked = hoursworked ;
        this.hourrate = hourrate ;
    }
    public double calculatesalary()
    {
        return hoursworked * hourrate ;
    }
}
class payroll {
    private ArrayList<employee> employeeList ;

    public payroll()
    {
        employeeList = new ArrayList<>() ;
    }
    public void addEmployye(employee e)
    {
        employeeList.add(e) ;
    }
    public void deleteEmployee(int id1)
    {
        for(int i = 0 ; i < employeeList.size() ; i++)
        {
            if(employeeList.get(i).getid() == id1)
            {
                employeeList.remove(i) ;
            }
        }
    }
    public void display()
    {
        for(employee emp : employeeList)
        {
            System.out.println(emp) ;
        }
    }
}
class main1 {
    public static void main(String[] args) {
        payroll p1 = new payroll() ;
        FulltimeEmployee emp1 = new FulltimeEmployee("ankush" , 1 , 80000) ;
        parttimeEmployee emp2 = new parttimeEmployee("himanshu" , 2 , 60 , 300) ;
        p1.addEmployye(emp1) ;
        p1.addEmployye(emp2) ;
        p1.display();
    }
}