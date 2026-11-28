package net.one97.paytm.common.entity.movies;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMovieEntertainmentModel implements IJRDataModel {

    @SerializedName("blogUrl")
    private String blogUrl;

    @SerializedName("dateOfUpload")
    private String dateOfUpload;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    public String getBlogUrl() {
        return this.blogUrl;
    }

    public String getDateOfUpload() {
        return this.dateOfUpload;
    }

    public String getDescription() {
        return this.description;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }
}
