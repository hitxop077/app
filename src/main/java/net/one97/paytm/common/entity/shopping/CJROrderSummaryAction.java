package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryAction extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("alert")
    private CJROrderSummaryActionAlert alert;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("confirmation")
    private String mConfirmation;

    @SerializedName("deeplink")
    private boolean mDeepLink;

    @SerializedName("icon_url")
    private String mIconUrl;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("message")
    private String mMessage;

    @SerializedName("name")
    private String mName;

    @SerializedName("text")
    private String mText;

    @SerializedName(SFMiYa.TNC_TEXT)
    private String mTnc_text;

    @SerializedName("tnc_url")
    private String mTnc_url;

    @SerializedName("action_name")
    private String mTrainActionName;

    @SerializedName("type")
    private String mType;

    @SerializedName("ui_control")
    private String mUiControl;

    @SerializedName("urlParams")
    private CJROrderSummaryActionURLParams mUrlParams;

    @SerializedName("order_level")
    private boolean orderLevel;

    @SerializedName("url")
    private String url;

    public String getActionName() {
        return this.mName;
    }

    public CJROrderSummaryActionAlert getAlert() {
        return this.alert;
    }

    public String getConfirmation() {
        return this.mConfirmation;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public Boolean getOrderLevel() {
        return Boolean.valueOf(this.orderLevel);
    }

    public String getUiControl() {
        return this.mUiControl;
    }

    public String getUrl() {
        return this.url;
    }

    public CJROrderSummaryActionURLParams getUrlParams() {
        return this.mUrlParams;
    }

    public String getmIconUrl() {
        return this.mIconUrl;
    }

    public String getmText() {
        return this.mText;
    }

    public String getmTnc_text() {
        return this.mTnc_text;
    }

    public String getmTnc_url() {
        return this.mTnc_url;
    }

    public String getmTrainActionName() {
        return this.mTrainActionName;
    }

    public String getmType() {
        return this.mType;
    }

    public boolean ismDeepLink() {
        return this.mDeepLink;
    }

    public void setActionName(String str) {
        this.mName = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public void setOrderLevel(Boolean bool) {
        this.orderLevel = bool.booleanValue();
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setmDeepLink(boolean z10) {
        this.mDeepLink = z10;
    }

    public void setmIconUrl(String str) {
        this.mIconUrl = str;
    }

    public void setmText(String str) {
        this.mText = str;
    }

    public void setmTnc_text(String str) {
        this.mTnc_text = str;
    }

    public void setmTnc_url(String str) {
        this.mTnc_url = str;
    }

    public void setmTrainActionName(String str) {
        this.mTrainActionName = str;
    }

    public void setmType(String str) {
        this.mType = str;
    }

    public void setmUiControl(String str) {
        this.mUiControl = str;
    }

    public void setmUrlParams(CJROrderSummaryActionURLParams cJROrderSummaryActionURLParams) {
        this.mUrlParams = cJROrderSummaryActionURLParams;
    }
}
