
public class Music {
    
    private String instrument;
    private String level;

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Music(String instrument, String level) {
        this.instrument = instrument;
        this.level = level;
    }
    
}
