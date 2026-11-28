package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSavedCards extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("BIN_DETAILS")
    private ArrayList<CJRSavedCard> mSavedCardList = new ArrayList<>();

    @SerializedName("SIZE")
    private int mSize;

    @SerializedName("STATUS")
    private String mStatus;

    public ArrayList<CJRSavedCard> getSavedCardList() {
        return this.mSavedCardList;
    }

    public int getSize() {
        return this.mSize;
    }

    public String getStatus() {
        return this.mStatus;
    }
}
