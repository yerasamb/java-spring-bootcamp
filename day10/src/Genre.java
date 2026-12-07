public enum Genre {
    FICTION("Художественная"),
    SCIENCE("Научная"),
    PROGRAMMING("Программирование");

    private final String title;
    Genre(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }
}
