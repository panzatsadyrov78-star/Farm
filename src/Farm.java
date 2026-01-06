

public class Farm {
    String address;
    int cows;
    int horses;
    int sheeps;
    String owner;

    public Farm(String address, int cows, int horses, int sheeps, String owner) {
        this.address = address;
        this.cows = cows;
        this.horses = horses;
        this.sheeps = sheeps;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return
                "address: " + address +" shaary"+ '\'' +"\n"+
                ", cows=" + cows +"\n"+
                ", horses=" + horses +"\n"+
                ", sheeps=" + sheeps +"\n"+
                ", owner='" + owner + '\''
                ;
    }
}
