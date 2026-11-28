package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventGetPolicyResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("cp_enabled")
    private int cpEnable;

    @SerializedName(SFMiYa.KEY_DETAILS)
    private CJREventCancellationProtectDetail detail;

    public int getCpEnable() {
        return this.cpEnable;
    }

    public CJREventCancellationProtectDetail getDetail() {
        return this.detail;
    }
}
