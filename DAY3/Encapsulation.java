package BASIC_FOUNDATION.DAY3;

public class Encapsulation
{
    private int id;
    private String rollno;
    private  String Branch;
    private boolean result;

    private int getId() {
        return id;
    }

    public void setId(int id) {
        if(0<id&&id<=100)
        this.id = id;
    }

    public String getRollno() {

        return rollno;
    }

    public void setRollno(String rollno) {
        if(rollno.startsWith("0126"))
        this.rollno = rollno;
        else
            System.out.printf("Enter the correct roll no");
    }

    public String getBranch() {

        return Branch;
    }

    public void setBranch(String branch) {
        if(branch.equals("IT"))
        this.Branch = branch;
        else
        System.out.printf("enter the correct branch");
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }
    public int aceess_id(Encapsulation cap){
        // Restiction

        return cap.getId();

    }
}
