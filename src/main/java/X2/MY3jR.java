package X2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("splitData")
    @Expose
    private RFQ3AA8 splitData;

    @SerializedName("splitId")
    @Expose
    private String splitId;

    public RFQ3AA8 getSplitData() {
        return this.splitData;
    }

    public String getSplitId() {
        return this.splitId;
    }

    public void setSplitData(RFQ3AA8 rfq3aa8) {
        this.splitData = rfq3aa8;
    }

    public void setSplitId(String str) {
        this.splitId = str;
    }
}
