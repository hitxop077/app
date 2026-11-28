package net.one97.paytm.common.entity.movies;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMoviesCastCrewItem implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("crew_id")
    private int mCrew_id;

    @SerializedName("image")
    private String mImageUrl;

    @SerializedName("name")
    private String mName;

    @SerializedName("type")
    private String mType;

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.mCrew_id;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public String getName() {
        return this.mName;
    }

    public String getType() {
        return this.mType;
    }

    public void setId(int i10) {
        this.mCrew_id = i10;
    }

    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setType(String str) {
        this.mType = str;
    }
}
