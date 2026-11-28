package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Body {

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    @Expose
    private ResultInfo resultInfo;

    @SerializedName("sarvatraUserProfile")
    @Expose
    private SarvatraUserProfile sarvatraUserProfile;

    @SerializedName("sarvatraVpa")
    @Expose
    private List<String> sarvatraVpa = null;

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public SarvatraUserProfile getSarvatraUserProfile() {
        return this.sarvatraUserProfile;
    }

    public List<String> getSarvatraVpa() {
        return this.sarvatraVpa;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public void setSarvatraUserProfile(SarvatraUserProfile sarvatraUserProfile) {
        this.sarvatraUserProfile = sarvatraUserProfile;
    }

    public void setSarvatraVpa(List<String> list) {
        this.sarvatraVpa = list;
    }
}
