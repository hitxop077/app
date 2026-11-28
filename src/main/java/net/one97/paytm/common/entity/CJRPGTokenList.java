package net.one97.paytm.common.entity;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.utils.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPGTokenList extends IJRPaytmDataModel implements IJRDataModel {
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

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRPGTokenList cJRPGTokenList = (CJRPGTokenList) gson.fromJson(str, (Class) getClass());
        cJRPGTokenList.setServerTime(getNetworkResponse().headers.get("Date"));
        return cJRPGTokenList;
    }

    public void setPGTokenList(ArrayList<CJRPGToken> arrayList) {
        this.mPGTokenList = arrayList;
    }

    public void setServerTime(String str) {
        this.serverTime = str;
    }
}
