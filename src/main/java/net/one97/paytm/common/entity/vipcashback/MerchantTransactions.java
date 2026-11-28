package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import p411nc.AAnYcst;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MerchantTransactions extends AAnYcst {
    private static final String TAG = "MerchantTransactions";

    @SerializedName("data")
    private Data data;

    @SerializedName("gson")
    private Gson gson;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SerializedName("s")
    private String f3925s;

    /* JADX INFO: compiled from: Obfuscated */
    public class Data extends IJRPaytmDataModel {
        private static final long serialVersionUID = 1;

        @SerializedName("is_next")
        private boolean isNext;

        @SerializedName("oldest_txn_time")
        private String oldestTxnTime;

        @SerializedName(SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION)
        private ArrayList<TransactionsItem> transactions;

        public Data() {
        }

        public String getOldestTxnTime() {
            return this.oldestTxnTime;
        }

        public ArrayList<TransactionsItem> getTransactions() {
            return this.transactions;
        }

        public boolean isNext() {
            return this.isNext;
        }
    }

    public Data getData() {
        return this.data;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        this.f3925s = str;
        this.gson = gson;
        return super.parseResponse(str, gson);
    }
}
