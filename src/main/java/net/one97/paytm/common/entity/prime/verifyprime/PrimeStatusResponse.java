package net.one97.paytm.common.entity.prime.verifyprime;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PrimeStatusResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("isprime")
    private boolean isprime;

    @SerializedName("message")
    private String message;

    @SerializedName(SFMiYa.EMI_PLAN_ID)
    private String plan_id;

    @SerializedName(SFMiYa.KEY_PLAN_NAME)
    private String plan_name;

    @SerializedName("status")
    private String status;

    public boolean getIsprime() {
        return this.isprime;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPlan_id() {
        return this.plan_id;
    }

    public String getPlan_name() {
        return this.plan_name;
    }

    public String getStatus() {
        return this.status;
    }
}
