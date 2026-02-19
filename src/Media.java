public abstract class Media {
    private String mediaName;
    private String graduationYear;
    private String mediaHeadline;
    private int salesVolume;

    public void getInformation(String mediaName, String graduationYear, String mediaHeadline, int salesVolume) {
        this.mediaName = mediaName;
        this.graduationYear = graduationYear;
        this.mediaHeadline = mediaHeadline;
        this.salesVolume = salesVolume;
    }

    public String showMedia() {
        return "Media name: " + this.mediaName + ", Gradution Year: " + graduationYear
                + ", Media Headline: " + mediaHeadline + ", Sales volume: " + salesVolume;
    }

    abstract public String mediaType();
}
