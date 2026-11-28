package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRValidatePackage extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("allowFurther")
    @Expose
    private Boolean allowFurther;

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("showMessage")
    @Expose
    private Boolean showMessage;

    @SerializedName("type")
    @Expose
    private String type;

    public Boolean getAllowFurther() {
        return this.allowFurther;
    }

    public String getMessage() {
        return this.message;
    }

    public Boolean getShowMessage() {
        return this.showMessage;
    }

    public String getType() {
        return this.type;
    }

    public void setAllowFurther(Boolean bool) {
        this.allowFurther = bool;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setShowMessage(Boolean bool) {
        this.showMessage = bool;
    }

    public void setType(String str) {
        this.type = str;
    }
}
