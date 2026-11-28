package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMovieSummaryGallery implements IJRDataModel {

    @SerializedName("data")
    private List<CJRMovieGalleryData> data = null;

    @SerializedName("sub_title")
    private String sub_title;

    @SerializedName("title")
    private String title;

    public List<CJRMovieGalleryData> getData() {
        return this.data;
    }

    public String getSubTitle() {
        return this.sub_title;
    }

    public String getTitle() {
        return this.title;
    }
}
