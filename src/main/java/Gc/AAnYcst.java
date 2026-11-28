package Gc;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AAnYcst implements IJRDataModel {

    @SerializedName("cjrOrderQueryReason")
    @Expose
    private String cjrOrderQueryReason;

    @SerializedName("client")
    @Expose
    private String client;

    @SerializedName("cstorderItem")
    @Expose
    private String cstorderItem;

    @SerializedName("deeplink")
    @Expose
    private String deeplink;

    @SerializedName("deviceId")
    @Expose
    private String deviceId;

    @SerializedName("entryPoint")
    @Expose
    private String entryPoint;

    @SerializedName("h5_version")
    @Expose
    private int h5_version;

    @SerializedName("isFromBank")
    @Expose
    private boolean isFromBank;

    @SerializedName("mobileNumber")
    @Expose
    private String mobileNumber;

    @SerializedName("mode_testing")
    @Expose
    private boolean mode_testing;

    @SerializedName(CJRConstants.URL_ORDER_DETAILS)
    @Expose
    private MY3jR orderDetails;

    @SerializedName("request_parameters")
    @Expose
    private String requestParameters;

    @SerializedName("response")
    @Expose
    private Object response;

    @SerializedName("selectedIndex")
    @Expose
    private String selectedIndex;

    @SerializedName("source")
    @Expose
    private String source;

    @SerializedName("title")
    @Expose
    private String title;

    @SerializedName(SFMiYa.USER_FIRST_NAME)
    @Expose
    private String user_first_name;

    @SerializedName(SFMiYa.USER_LAST_NAME)
    @Expose
    private String user_last_name;

    @SerializedName("verticalParams")
    @Expose
    private String verticalParams;

    public String getCjrOrderQueryReason() {
        return this.cjrOrderQueryReason;
    }

    public String getClient() {
        return this.client;
    }

    public String getCstorderItem() {
        return this.cstorderItem;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEntryPoint() {
        return this.entryPoint;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public MY3jR getOrderDetails() {
        return this.orderDetails;
    }

    public String getRequestParameters() {
        return this.requestParameters;
    }

    public Object getResponse() {
        return this.response;
    }

    public String getSelectedIndex() {
        return this.selectedIndex;
    }

    public String getSource() {
        return this.source;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUser_first_name() {
        return this.user_first_name;
    }

    public String getUser_last_name() {
        return this.user_last_name;
    }

    public String getVerticalParams() {
        return this.verticalParams;
    }

    public boolean isFromBank() {
        return this.isFromBank;
    }

    public int isH5_version() {
        return this.h5_version;
    }

    public boolean isMode_testing() {
        return this.mode_testing;
    }

    public void setCjrOrderQueryReason(String str) {
        this.cjrOrderQueryReason = str;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public void setCstorderItem(String str) {
        this.cstorderItem = str;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEntryPoint(String str) {
        this.entryPoint = str;
    }

    public void setFromBank(boolean z10) {
        this.isFromBank = z10;
    }

    public void setH5_version(int i10) {
        this.h5_version = i10;
    }

    public void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public void setMode_testing(boolean z10) {
        this.mode_testing = z10;
    }

    public void setOrderDetails(MY3jR mY3jR) {
        this.orderDetails = mY3jR;
    }

    public void setRequestParameters(String str) {
        this.requestParameters = str;
    }

    public void setResponse(Object obj) {
        this.response = obj;
    }

    public void setSelectedIndex(String str) {
        this.selectedIndex = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser_first_name(String str) {
        this.user_first_name = str;
    }

    public void setUser_last_name(String str) {
        this.user_last_name = str;
    }

    public void setVerticalParams(String str) {
        this.verticalParams = str;
    }
}
