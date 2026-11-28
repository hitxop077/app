package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import p411nc.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class Info extends IJRPaytmDataModel {

    @SerializedName("campaign")
    private MY3jR campaign;

    @SerializedName("cancelled_txn_count")
    private Integer cancelledTxnCount;

    @SerializedName("cb_earned_at")
    private String cbEarnedAt;

    @SerializedName("game_expiry_reason")
    private String gameExpiryReason;

    @SerializedName("offer_expiry_reason")
    private String offerExpiryReason;

    @SerializedName(SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION)
    private ArrayList<VIPCashBackTransaction> transactions;

    public MY3jR getCampaign() {
        return this.campaign;
    }

    public Integer getCancelledTxnCount() {
        return this.cancelledTxnCount;
    }

    public String getCbEarnedAt() {
        return this.cbEarnedAt;
    }

    public String getGameExpiryReason() {
        return this.gameExpiryReason;
    }

    public String getOfferExpiryReason() {
        return this.offerExpiryReason;
    }

    public ArrayList<VIPCashBackTransaction> getTransactions() {
        return this.transactions;
    }
}
