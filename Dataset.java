public class Dataset {
    String name;
    int popularity;

    //initializing with constructor
    public Dataset() {
        name = "";
        popularity = 0;
    }

    //using this. to further implement constructors
    public Dataset(String name, int popularity) {
        this.name = name;
        this.popularity = popularity;
    }

    //get method to obtain object popularity
    public int getPopularity(){
        return this.popularity;
    }

    //converts to string for printing
    public String toString() {
        return "Song name: " + name + " Popularity: " + popularity;
    }

    //compares two popularities
    public int compareTo(Dataset song){
        return Double.compare(song.getPopularity(),getPopularity());
    }
}

