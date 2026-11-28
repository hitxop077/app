package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorDesc extends IJRPaytmDataModel {

    @SerializedName("button_action")
    private String buttonAction;

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName("cta")
    private ArrayList<ErrorCTAObject> ctaList;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("isDismissible")
    private Boolean isDismissible = Boolean.TRUE;

    @SerializedName("message")
    private String message;

    public String getButtonAction() {
        return this.buttonAction;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public ArrayList<ErrorCTAObject> getCtaList() {
        return this.ctaList;
    }

    public String getHeading() {
        return this.heading;
    }

    public Boolean getIsDismissible() {
        return this.isDismissible;
    }

    public String getMessage() {
        return this.message;
    }

    public void setButtonAction(String str) {
        this.buttonAction = str;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setCtaList(ArrayList<ErrorCTAObject> arrayList) {
        this.ctaList = arrayList;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setIsDismissible(Boolean bool) {
        this.isDismissible = bool;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
