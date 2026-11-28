package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryActionAlert extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("cancelButton")
    private String cancelButton;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("message")
    private String message;

    @SerializedName("okbutton")
    private String okbutton;

    @SerializedName("title")
    private String title;

    public String getCancelButton() {
        return this.cancelButton;
    }

    public String getHeading() {
        return this.heading;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOkbutton() {
        return this.okbutton;
    }

    public String getTitle() {
        return this.title;
    }
}
