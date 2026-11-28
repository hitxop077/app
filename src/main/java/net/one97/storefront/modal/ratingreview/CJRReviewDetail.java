package net.one97.storefront.modal.ratingreview;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRReviewDetail implements Serializable {

    @SerializedName("reviewDetail")
    String description;

    @SerializedName("reviewHeadLine")
    String headLine;

    public String getDescription() {
        return this.description;
    }

    public String getHeadLine() {
        return this.headLine;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setHeadLine(String str) {
        this.headLine = str;
    }
}
