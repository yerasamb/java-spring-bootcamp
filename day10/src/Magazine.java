public class Magazine extends LibraryItem{
    private final int issue;

    public Magazine(String title, int year, int issue){
        super(title, year);
        if(issue <= 0) throw new IllegalArgumentException("Должен быть больше нуля");
        this.issue = issue;
    }

    @Override
    public int loanDays(){
        return 7;
    }

    @Override
    public String toString() {
        return "#" + getId() + " " + getTitle() + " N" + issue + ", " + getYear() + " - " + getStatus();
    }
}
