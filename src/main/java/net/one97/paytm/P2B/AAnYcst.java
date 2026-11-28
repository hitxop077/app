package net.one97.paytm.P2B;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends IJRPaytmDataModel {

    @SerializedName("txnList")
    ArrayList<RFQ3AA8> txnList;

    public ArrayList<RFQ3AA8> getTxnList() {
        return this.txnList;
    }

    public void setTxnList(ArrayList<RFQ3AA8> arrayList) {
        this.txnList = arrayList;
    }
}
