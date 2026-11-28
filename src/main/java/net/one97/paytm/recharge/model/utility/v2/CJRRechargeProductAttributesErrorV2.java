package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductAttributesErrorV2 implements IJRDataModel {

    @SerializedName("cancelButton")
    private String cancelButton;

    @SerializedName("message")
    private String message;

    @SerializedName("okButton")
    private String okButton;

    @SerializedName(SFMiYa.PUSH_GOLD_PROCEED)
    private int proceed;

    @SerializedName("title")
    private String title;

    public String getCancelButton() {
        return this.cancelButton;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOkButton() {
        return this.okButton;
    }

    public int getProceed() {
        return this.proceed;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCancelButton(String str) {
        this.cancelButton = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setOkButton(String str) {
        this.okButton = str;
    }

    public void setProceed(int i10) {
        this.proceed = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
