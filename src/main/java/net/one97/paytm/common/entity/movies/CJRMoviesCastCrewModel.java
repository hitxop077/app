package net.one97.paytm.common.entity.movies;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMoviesCastCrewModel extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("blogs_heading")
    private String blogHeading;

    @SerializedName(SFMiYa.MOVIE_CONTENT_ID)
    private int contentId;

    @SerializedName("blogs_list")
    private ArrayList<CJRMovieEntertainmentModel> entertainmentModels;

    @SerializedName("lead_cast")
    private CJRMoviesCastCrewList mCjrMoviesCastList;

    @SerializedName("crew")
    private CJRMoviesCastCrewList mCjrMoviesCrewList;

    @SerializedName("movie_images")
    private ArrayList<String> mImageList;

    @SerializedName(SFMiYa.KEY_IS_ENABLED)
    private boolean mIsEnabled;

    @SerializedName("movie_id")
    private String mMovie_id;

    @SerializedName(SFMiYa.MOVIE_NAME)
    private String mMovie_name;

    @SerializedName("summary")
    private String mSummary;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("voteCount")
    private int mVoteCount;

    @SerializedName("postersHeading")
    private String postersHeading;

    @SerializedName("videos_heading")
    private String videoHeading;

    @SerializedName("videos_list")
    private ArrayList<CJRMovieVideoModel> videoList;

    public String getBlogHeading() {
        return this.blogHeading;
    }

    public int getContentId() {
        return this.contentId;
    }

    public ArrayList<CJRMovieEntertainmentModel> getEntertainmentModels() {
        return this.entertainmentModels;
    }

    public ArrayList<String> getGalleryList() {
        return this.mImageList;
    }

    public String getPostersHeading() {
        return this.postersHeading;
    }

    public String getVideoHeading() {
        return this.videoHeading;
    }

    public ArrayList<CJRMovieVideoModel> getVideoList() {
        return this.videoList;
    }

    public CJRMoviesCastCrewList getmCjrMoviesCastList() {
        return this.mCjrMoviesCastList;
    }

    public CJRMoviesCastCrewList getmCjrMoviesCrewList() {
        return this.mCjrMoviesCrewList;
    }

    public String getmMovie_id() {
        return this.mMovie_id;
    }

    public String getmMovie_name() {
        return this.mMovie_name;
    }

    public String getmSummary() {
        return this.mSummary;
    }

    public String getmTitle() {
        return this.mTitle;
    }

    public int getmVoteCount() {
        return this.mVoteCount;
    }

    public boolean ismIsEnabled() {
        return this.mIsEnabled;
    }

    public void setmCjrMoviesCastList(CJRMoviesCastCrewList cJRMoviesCastCrewList) {
        this.mCjrMoviesCastList = cJRMoviesCastCrewList;
    }

    public void setmCjrMoviesCrewList(CJRMoviesCastCrewList cJRMoviesCastCrewList) {
        this.mCjrMoviesCrewList = cJRMoviesCastCrewList;
    }

    public void setmIsEnabled(boolean z10) {
        this.mIsEnabled = z10;
    }

    public void setmMovie_id(String str) {
        this.mMovie_id = str;
    }

    public void setmMovie_name(String str) {
        this.mMovie_name = str;
    }

    public void setmSummary(String str) {
        this.mSummary = str;
    }

    public void setmTitle(String str) {
        this.mTitle = str;
    }

    public void setmVoteCount(int i10) {
        this.mVoteCount = i10;
    }
}
