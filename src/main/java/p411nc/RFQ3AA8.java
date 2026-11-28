package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends IJRPaytmDataModel {

    @SerializedName("created_at")
    private String created_at;

    @SerializedName("merchant_name")
    private String merchant_name;

    @SerializedName("order_id")
    private String order_id;

    @SerializedName("order_name")
    private String order_name;

    @SerializedName("payee_name")
    private String payee_name;

    @SerializedName("progress_screen_construct")
    private String progressScreenConstruct;

    @SerializedName(SFConstants.VIEW_TAG_STAGE)
    private String stage;

    @SerializedName("stage_object")
    private Lx1jI stages;

    @SerializedName("status")
    private String status;

    @SerializedName("txn_amount")
    private String txn_amount;

    @SerializedName(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)
    private String txn_id;

    @SerializedName("txn_source")
    private String txn_source;

    @SerializedName("txn_type")
    private String txn_type;

    public String getCreated_at() {
        return this.created_at;
    }

    public String getMerchant_name() {
        return this.merchant_name;
    }

    public String getOrder_id() {
        return this.order_id;
    }

    public String getOrder_name() {
        return this.order_name;
    }

    public String getPayee_name() {
        return this.payee_name;
    }

    public String getProgressScreenConstruct() {
        return this.progressScreenConstruct;
    }

    public String getStage() {
        return this.stage;
    }

    public Lx1jI getStages() {
        return this.stages;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTxn_amount() {
        return this.txn_amount;
    }

    public String getTxn_id() {
        return this.txn_id;
    }

    public String getTxn_source() {
        return this.txn_source;
    }

    public String getTxn_type() {
        return this.txn_type;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public void setMerchant_name(String str) {
        this.merchant_name = str;
    }

    public void setOrder_id(String str) {
        this.order_id = str;
    }

    public void setOrder_name(String str) {
        this.order_name = str;
    }

    public void setPayee_name(String str) {
        this.payee_name = str;
    }

    public void setProgressScreenConstruct(String str) {
        this.progressScreenConstruct = str;
    }

    public void setStage(String str) {
        this.stage = str;
    }

    public void setStages(Lx1jI lx1jI) {
        this.stages = lx1jI;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTxn_amount(String str) {
        this.txn_amount = str;
    }

    public void setTxn_id(String str) {
        this.txn_id = str;
    }

    public void setTxn_source(String str) {
        this.txn_source = str;
    }

    public void setTxn_type(String str) {
        this.txn_type = str;
    }
}
