package net.one97.paytm.recharge.model.utility;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRichMessage implements IJRDataModel {

    @SerializedName("image")
    private String image;

    @SerializedName("subheading")
    private String sub_heading;

    @SerializedName("text")
    private String text;

    public String getImage() {
        return this.image;
    }

    public String getSub_heading() {
        return this.sub_heading;
    }

    public String getText() {
        return this.text;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setSub_heading(String str) {
        this.sub_heading = str;
    }

    public void setText(String str) {
        this.text = str;
    }
}
