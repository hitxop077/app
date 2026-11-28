package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ScratchCardModel extends AAnYcst {

    @SerializedName("data")
    private ScratchCard data;

    public ScratchCard getData() {
        return this.data;
    }

    public void setData(ScratchCard scratchCard) {
        this.data = scratchCard;
    }
}
