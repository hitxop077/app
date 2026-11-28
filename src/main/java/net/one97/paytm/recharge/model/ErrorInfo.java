package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorInfo extends IJRPaytmDataModel {

    @SerializedName("errorMessageCategoryCode")
    private String errorMessageCategoryCode;

    @SerializedName("errorMessageCode")
    private int errorMessageCode;

    @SerializedName("errorPopup")
    private ErrorDesc errorPopup;

    public int getErrorCode() {
        return this.errorMessageCode;
    }

    public ErrorDesc getErrorDesc() {
        return this.errorPopup;
    }

    public String getErrorMessageCategoryCode() {
        return this.errorMessageCategoryCode;
    }

    public void setErrorCode(int i10) {
        this.errorMessageCode = i10;
    }
}
