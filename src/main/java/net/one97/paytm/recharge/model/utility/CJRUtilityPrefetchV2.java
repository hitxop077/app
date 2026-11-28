package net.one97.paytm.recharge.model.utility;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityPrefetchV2 implements IJRDataModel {

    @SerializedName("post")
    private String post;

    @SerializedName("pre")
    private String pre;

    @SerializedName("processing")
    private String processing;

    public String getPost() {
        return this.post;
    }

    public String getPre() {
        return this.pre;
    }

    public String getProcessing() {
        return this.processing;
    }

    public void setPost(String str) {
        this.post = str;
    }

    public void setPre(String str) {
        this.pre = str;
    }

    public void setProcessing(String str) {
        this.processing = str;
    }
}
