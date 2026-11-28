package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class VI3TfJlk extends IJRPaytmDataModel {

    @SerializedName("beforeId")
    private String beforeId;

    @SerializedName("excludeIds")
    private String excludeIds;

    @SerializedName("hasNext")
    private boolean hasNext;

    @SerializedName("referrals")
    private ArrayList<SFMiYa> referrals;

    public String getBeforeId() {
        return this.beforeId;
    }

    public String getExcludeIds() {
        return this.excludeIds;
    }

    public ArrayList<SFMiYa> getReferrals() {
        return this.referrals;
    }

    public boolean isHasNext() {
        return this.hasNext;
    }

    public void setBeforeId(String str) {
        this.beforeId = str;
    }

    public void setExcludeIds(String str) {
        this.excludeIds = str;
    }

    public void setHasNext(boolean z10) {
        this.hasNext = z10;
    }

    public void setReferrals(ArrayList<SFMiYa> arrayList) {
        this.referrals = arrayList;
    }
}
