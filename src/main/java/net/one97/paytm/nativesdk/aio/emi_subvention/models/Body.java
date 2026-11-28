package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Body implements Serializable {

    @SerializedName("emiTypes")
    @Expose
    private List<EmiTypes> emiTypes;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    @Expose
    private ResultInfo resultInfo;

    public List<EmiTypes> getEmiTypes() {
        return this.emiTypes;
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public void setEmiTypes(List<EmiTypes> list) {
        this.emiTypes = list;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }
}
