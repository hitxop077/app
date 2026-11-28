package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetails extends BaseDataModel {

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("channelName")
    private String channelName;

    @SerializedName("emiChannelInfos")
    private ArrayList<EmiChannelInfos> emiChannelInfos;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName("hasLowSuccess")
    private HasLowSuccess hasLowSuccess;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("isDisabled")
    private IsDisabled isDisabled;

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public ArrayList<EmiChannelInfos> getEmiChannelInfos() {
        return this.emiChannelInfos;
    }

    public String getEmiType() {
        return this.emiType;
    }

    public HasLowSuccess getHasLowSuccess() {
        return this.hasLowSuccess;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public IsDisabled getIsDisabled() {
        return this.isDisabled;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setEmiChannelInfos(ArrayList<EmiChannelInfos> arrayList) {
        this.emiChannelInfos = arrayList;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setHasLowSuccess(HasLowSuccess hasLowSuccess) {
        this.hasLowSuccess = hasLowSuccess;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIsDisabled(IsDisabled isDisabled) {
        this.isDisabled = isDisabled;
    }

    public String toString() {
        return "ClassPojo [isDisabled = " + this.isDisabled + ", channelName = " + this.channelName + ", emiChannelInfos = " + this.emiChannelInfos + ", channelCode = " + this.channelCode + ", iconUrl = " + this.iconUrl + ", hasLowSuccess = " + this.hasLowSuccess + "]";
    }
}
