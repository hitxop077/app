package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Jg4Z0Io9 extends IJRPaytmDataModel {

    @SerializedName("bonus_amount")
    private int bonusAmount;

    @SerializedName("Claim_CTA")
    private String claimCTA;

    @SerializedName("claim_text")
    private String claimText;

    @SerializedName("claim_title")
    private String claimTitle;

    @SerializedName("current_stage")
    private String currentStage;

    @SerializedName("display_message")
    private String displayMessage;

    @SerializedName("game_expiry")
    private String gameExpiry;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName(SFMiYa.KEY_SEATS_INFO)
    private NUIvmoc info;

    @SerializedName("initialized_transaction_construct")
    private String initializedTransactionConstruct;

    @SerializedName("offer_expiry")
    private String offerExpiry;

    @SerializedName("id")
    private String offerId;

    @SerializedName("offer_progress_construct")
    private String offerProgressConstruct;

    @SerializedName("post_transaction_initialized_title")
    private String offerStatusInitialisedTitle;

    @SerializedName("offer_status_text")
    private String offerStatusText;

    @SerializedName("offer_summary")
    private String offerSummary;

    @SerializedName("offer_badge")
    private String offer_badge;

    @SerializedName("offer_status_info")
    private String offer_status_info;

    @SerializedName("opt_out_time")
    private String optOutTime;

    @SerializedName("post_transaction_completed")
    private String postTransactionCompletedStatus;

    @SerializedName("post_transaction_initialized")
    private String postTransactionInitialized;

    @SerializedName("post_transaction_progress_status")
    private String postTransactionProgressStatus;

    @SerializedName("post_transaction_progress_title")
    private String postTxnProgressTitle;
    private String scratchCardImage;

    @SerializedName("server_timestamp")
    private String serverTimestamp;

    @SerializedName("status")
    private String status;

    @SerializedName("success_txn_count")
    private int successTxnCount;

    @SerializedName("total_txn_count")
    private int totalTxnCount;

    @SerializedName("txn_linked")
    private JmXmcSi txnLinked;

    @SerializedName("unlock_text")
    private String unlock_text;

    @SerializedName("winning_text")
    private String winningText;

    public int getBonusAmount() {
        return this.bonusAmount;
    }

    public String getClaimCTA() {
        return this.claimCTA;
    }

    public String getClaimText() {
        return this.claimText;
    }

    public String getClaimTitle() {
        return this.claimTitle;
    }

    public String getCurrentStage() {
        return this.currentStage;
    }

    public String getDisplayMessage() {
        return this.displayMessage;
    }

    public String getGameExpiry() {
        return this.gameExpiry;
    }

    public String getId() {
        return this.offerId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public NUIvmoc getInfo() {
        return this.info;
    }

    public String getInitializedTransactionConstruct() {
        return this.initializedTransactionConstruct;
    }

    public String getOfferBadge() {
        return this.offer_badge;
    }

    public String getOfferExpiry() {
        return this.offerExpiry;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public String getOfferProgressConstruct() {
        return this.offerProgressConstruct;
    }

    public String getOfferStatusInfo() {
        return this.offer_status_info;
    }

    public String getOfferStatusInitialisedTitle() {
        return this.offerStatusInitialisedTitle;
    }

    public String getOfferStatusText() {
        return this.offerStatusText;
    }

    public String getOfferSummary() {
        return this.offerSummary;
    }

    public String getOptOutTime() {
        return this.optOutTime;
    }

    public String getPostTransactionCompletedStatus() {
        return this.postTransactionCompletedStatus;
    }

    public String getPostTransactionInitialized() {
        return this.postTransactionInitialized;
    }

    public String getPostTransactionProgressStatus() {
        return this.postTransactionProgressStatus;
    }

    public String getPostTxnProgressTitle() {
        return this.postTxnProgressTitle;
    }

    public String getScratchCardImage() {
        return this.scratchCardImage;
    }

    public String getServerTimestamp() {
        return this.serverTimestamp;
    }

    public String getStatus() {
        return this.status;
    }

    public int getSuccessTxnCount() {
        return this.successTxnCount;
    }

    public int getTotalTxnCount() {
        return this.totalTxnCount;
    }

    public JmXmcSi getTxnLinked() {
        return this.txnLinked;
    }

    public String getUnlock_text() {
        return this.unlock_text;
    }

    public String getWinningText() {
        return this.winningText;
    }

    public void setClaimText(String str) {
        this.claimText = str;
    }

    public void setClaimTitle(String str) {
        this.claimTitle = str;
    }

    public void setCurrentStage(String str) {
        this.currentStage = str;
    }

    public void setDisplayMessage(String str) {
        this.displayMessage = str;
    }

    public void setInfo(NUIvmoc nUIvmoc) {
        this.info = nUIvmoc;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }

    public void setOfferStatusInitialisedTitle(String str) {
        this.offerStatusInitialisedTitle = str;
    }

    public void setOfferStatusText(String str) {
        this.offerStatusText = str;
    }

    public void setOptOutTime(String str) {
        this.optOutTime = str;
    }

    public void setPostTransactionInitialized(String str) {
        this.postTransactionInitialized = str;
    }

    public void setPostTransactionProgressStatus(String str) {
        this.postTransactionProgressStatus = str;
    }

    public void setPostTxnProgressTitle(String str) {
        this.postTxnProgressTitle = str;
    }

    public void setScratchCardImage(String str) {
        this.scratchCardImage = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTxnLinked(JmXmcSi jmXmcSi) {
        this.txnLinked = jmXmcSi;
    }

    public void setWinningText(String str) {
        this.winningText = str;
    }
}
