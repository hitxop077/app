package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ScratchCardCount extends IJRPaytmDataModel {

    @SerializedName("unscratchedCount")
    private long unscratchedCount;

    public long getUnscratchedCount() {
        return this.unscratchedCount;
    }

    public void setUnscratchedCount(long j10) {
        this.unscratchedCount = j10;
    }
}
