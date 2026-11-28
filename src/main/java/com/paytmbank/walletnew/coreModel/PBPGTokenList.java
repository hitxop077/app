package com.paytmbank.walletnew.coreModel;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.utils.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PBPGTokenList extends PBNetworkDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("tokens")
    private ArrayList<CJRPGToken> mPGTokenList;

    @SerializedName(LNd998w.SERVER_TIME)
    private transient String serverTime;

    public ArrayList<CJRPGToken> getPGTokenList() {
        return this.mPGTokenList;
    }

    public String getServerTime() {
        return this.serverTime;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        PBPGTokenList pBPGTokenList = (PBPGTokenList) gson.fromJson(str, (Class) getClass());
        pBPGTokenList.setServerTime(getNetworkResponse().headers.get("Date"));
        return pBPGTokenList;
    }

    public void setPGTokenList(ArrayList<CJRPGToken> arrayList) {
        this.mPGTokenList = arrayList;
    }

    public void setServerTime(String str) {
        this.serverTime = str;
    }
}
