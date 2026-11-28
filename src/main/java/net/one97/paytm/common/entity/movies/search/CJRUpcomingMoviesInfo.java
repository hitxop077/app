package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUpcomingMoviesInfo implements IJRDataModel {

    @SerializedName("contentId")
    private int contentId;

    @SerializedName("genre")
    private List<String> genre;

    @SerializedName("isContentAvailable")
    private int isContentAvailable;

    @SerializedName("isInterested")
    private boolean isInterested;

    @SerializedName("language")
    private String language;

    @SerializedName("moviePosterUrl")
    private String moviePosterUrl;

    @SerializedName("movieTitle")
    private String movieTitle;

    @SerializedName("paytmMovieCode")
    private String paytmMovieCode;

    @SerializedName("provider_moviename")
    private String providerMoviename;

    @SerializedName("rank")
    private String rank;

    @SerializedName("releaseDate")
    private String releaseDate;

    public int getContentId() {
        return this.contentId;
    }

    public List<String> getGenre() {
        return this.genre;
    }

    public int getIsContentAvailable() {
        return this.isContentAvailable;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getMoviePosterUrl() {
        return this.moviePosterUrl;
    }

    public String getMovieTitle() {
        return this.movieTitle;
    }

    public String getPaytmMovieCode() {
        return this.paytmMovieCode;
    }

    public String getProviderMoviename() {
        return this.providerMoviename;
    }

    public String getRank() {
        return this.rank;
    }

    public String getReleaseDate() {
        return this.releaseDate;
    }

    public boolean isInterested() {
        return this.isInterested;
    }

    public void setContentId(int i10) {
        this.contentId = i10;
    }

    public void setGenre(List<String> list) {
        this.genre = list;
    }

    public void setInterested(boolean z10) {
        this.isInterested = z10;
    }

    public void setIsContentAvailable(int i10) {
        this.isContentAvailable = i10;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setMoviePosterUrl(String str) {
        this.moviePosterUrl = str;
    }

    public void setMovieTitle(String str) {
        this.movieTitle = str;
    }

    public void setPaytmMovieCode(String str) {
        this.paytmMovieCode = str;
    }

    public void setProviderMoviename(String str) {
        this.providerMoviename = str;
    }

    public void setRank(String str) {
        this.rank = str;
    }

    public void setReleaseDate(String str) {
        this.releaseDate = str;
    }
}
