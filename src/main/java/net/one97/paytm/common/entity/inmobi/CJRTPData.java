package net.one97.paytm.common.entity.inmobi;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRTPData implements IJRDataModel {

    @SerializedName("isClickedImpressionTracked")
    boolean isClickedImpressionTracked;

    @SerializedName("isImpressionTracked")
    boolean isImpressionTracked;

    @SerializedName("abClick")
    public String mAbClick;

    @SerializedName("abImpression")
    public String mAbImpression;

    @SerializedName("im_contextCode")
    public String mContextCode;

    @SerializedName("im_namespace")
    public String mNamespace;

    @SerializedName("im_pubContent")
    public String mPubContent;

    public String getAbClick() {
        return this.mAbClick;
    }

    public String getAbImpression() {
        return this.mAbImpression;
    }

    public String getContextCode() {
        return this.mContextCode;
    }

    public String getNamespace() {
        return this.mNamespace;
    }

    public String getPubContent() {
        return this.mPubContent;
    }

    public boolean isClickedImpressionTracked() {
        return this.isClickedImpressionTracked;
    }

    public boolean isImpressionTracked() {
        return this.isImpressionTracked;
    }

    public void setIsClickedImpressionTracked(boolean z10) {
        this.isClickedImpressionTracked = z10;
    }

    public void setIsImpressionTracked(boolean z10) {
        this.isImpressionTracked = z10;
    }
}
