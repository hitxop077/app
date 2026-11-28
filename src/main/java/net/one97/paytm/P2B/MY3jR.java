package net.one97.paytm.P2B;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends IJRPaytmDataModel {

    @SerializedName("beneficiaryResponseList")
    ArrayList<Object> beneficiaryResponseList;

    public ArrayList<Object> getBeneficiaryResponseList() {
        return this.beneficiaryResponseList;
    }

    public void setBeneficiaryResponseList(ArrayList<Object> arrayList) {
        this.beneficiaryResponseList = arrayList;
    }
}
