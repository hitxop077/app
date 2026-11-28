package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NUIvmoc extends IJRPaytmDataModel {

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
    private ArrayList<RFQ3AA8> transactions;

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

    public ArrayList<RFQ3AA8> getTransactions() {
        return this.transactions;
    }

    public void setCampaign(MY3jR mY3jR) {
        this.campaign = mY3jR;
    }

    public void setCancelledTxnCount(Integer num) {
        this.cancelledTxnCount = num;
    }

    public void setCbEarnedAt(String str) {
        this.cbEarnedAt = str;
    }

    public void setGameExpiryReason(String str) {
        this.gameExpiryReason = str;
    }

    public void setOfferExpiryReason(String str) {
        this.offerExpiryReason = str;
    }

    public void setTransactions(ArrayList<RFQ3AA8> arrayList) {
        this.transactions = arrayList;
    }
}
