package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class EY5bX extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("claimableCount")
    int claimableCount;

    @SerializedName("code")
    String code;

    @SerializedName("message")
    String message;

    @SerializedName("scratchCards")
    ArrayList<Object> scratchCards;

    @SerializedName("status")
    String status;

    @SerializedName("txnId")
    String txnId;

    public int getClaimableCount() {
        return this.claimableCount;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public ArrayList<Object> getScratchCards() {
        return this.scratchCards;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTxnId() {
        return this.txnId;
    }
}
