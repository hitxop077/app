package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class I1KGSb0S extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION)
    private ArrayList<YcaGN> mTransactions;

    public ArrayList<YcaGN> getTransactions() {
        return this.mTransactions;
    }

    public void setmTransactions(ArrayList<YcaGN> arrayList) {
        this.mTransactions = arrayList;
    }
}
