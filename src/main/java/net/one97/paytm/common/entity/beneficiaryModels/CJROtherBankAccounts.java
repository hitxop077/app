package net.one97.paytm.common.entity.beneficiaryModels;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROtherBankAccounts implements IJRDataModel {

    @SerializedName("accountDetail")
    private CJROtherBankAccountDetails accountDetail;

    @SerializedName("creationTime")
    private String creationTime;

    @SerializedName("limits")
    private ArrayList<CJRBeneficiaryLimits> limits;

    @SerializedName("uuid")
    private String uuid;

    public CJROtherBankAccountDetails getAccountDetail() {
        return this.accountDetail;
    }

    public String getCreationTime() {
        return this.creationTime;
    }

    public ArrayList<CJRBeneficiaryLimits> getLimits() {
        return this.limits;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAccountDetail(CJROtherBankAccountDetails cJROtherBankAccountDetails) {
        this.accountDetail = cJROtherBankAccountDetails;
    }

    public void setCreationTime(String str) {
        this.creationTime = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }
}
