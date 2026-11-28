package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUser implements IJRDataModel {

    @SerializedName("experiment_id")
    private String experimentID;

    @SerializedName("ga_id")
    private int gaID;

    @SerializedName("user_id")
    private int userID;

    public String getExperimentID() {
        return this.experimentID;
    }

    public int getGaID() {
        return this.gaID;
    }

    public int getUserID() {
        return this.userID;
    }

    public void setExperimentID(String str) {
        this.experimentID = str;
    }

    public void setGaID(int i10) {
        this.gaID = i10;
    }

    public void setUserID(int i10) {
        this.userID = i10;
    }
}
