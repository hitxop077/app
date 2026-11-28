package Gc;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("UPI_RRN")
    @Expose
    private String UPI_RRN;

    @SerializedName("UPI_taxation_id")
    @Expose
    private String UPI_taxation_id;

    @SerializedName("UPI_taxation_type")
    @Expose
    private String UPI_taxation_type;

    @SerializedName("amount")
    @Expose
    private String amount;

    @SerializedName("bankId")
    @Expose
    private String bankId;

    @SerializedName("colorCode")
    @Expose
    private String colorCode;

    @SerializedName("desc")
    @Expose
    private String desc;

    @SerializedName("display_id")
    @Expose
    private String display_text;

    @SerializedName(CJRConstants.KEY_DOMAIN)
    @Expose
    private String domain;

    @SerializedName("entity")
    @Expose
    private String entity;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private String f216id;

    @SerializedName(SFConstants.ISV_IMG_URL)
    @Expose
    private String imgUrl;

    @SerializedName("is_local")
    @Expose
    private String is_local;

    @SerializedName("itemId")
    @Expose
    private String itemId;

    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("taxationId")
    @Expose
    private String taxationId;

    @SerializedName(PaytmDbTables$EventLogColumns.COLUMN_TIME)
    @Expose
    private String time;

    @SerializedName("upi_transaction")
    @Expose
    private String upi_transaction;

    @SerializedName(SFMiYa.USER_FIRST_NAME)
    @Expose
    private String user_first_name;

    @SerializedName(SFMiYa.USER_LAST_NAME)
    @Expose
    private String user_last_name;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    @Expose
    private String verticalId;

    @SerializedName("verticalName")
    @Expose
    private String verticalName;

    @SerializedName(AddMoneyDeepLinkConstant.QUERY_PARAMETER_WALLET_ID)
    @Expose
    private String walletId;

    public String getAmount() {
        return this.amount;
    }

    public String getBankId() {
        return this.bankId;
    }

    public String getColorCode() {
        return this.colorCode;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getDisplay_text() {
        return this.display_text;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getEntity() {
        return this.entity;
    }

    public String getId() {
        return this.f216id;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getIs_local() {
        return this.is_local;
    }

    public String getItemId() {
        return this.itemId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTaxationId() {
        return this.taxationId;
    }

    public String getTime() {
        return this.time;
    }

    public String getUPI_RRN() {
        return this.UPI_RRN;
    }

    public String getUPI_taxation_id() {
        return this.UPI_taxation_id;
    }

    public String getUPI_taxation_type() {
        return this.UPI_taxation_type;
    }

    public String getUpi_transaction() {
        return this.upi_transaction;
    }

    public String getUser_first_name() {
        return this.user_first_name;
    }

    public String getUser_last_name() {
        return this.user_last_name;
    }

    public String getVerticalId() {
        return this.verticalId;
    }

    public String getVerticalName() {
        return this.verticalName;
    }

    public String getWalletId() {
        return this.walletId;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setBankId(String str) {
        this.bankId = str;
    }

    public void setColorCode(String str) {
        this.colorCode = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDisplay_text(String str) {
        this.display_text = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setEntity(String str) {
        this.entity = str;
    }

    public void setId(String str) {
        this.f216id = str;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setIs_local(String str) {
        this.is_local = str;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTaxationId(String str) {
        this.taxationId = str;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public void setUPI_RRN(String str) {
        this.UPI_RRN = str;
    }

    public void setUPI_taxation_id(String str) {
        this.UPI_taxation_id = str;
    }

    public void setUPI_taxation_type(String str) {
        this.UPI_taxation_type = str;
    }

    public void setUpi_transaction(String str) {
        this.upi_transaction = str;
    }

    public void setUser_first_name(String str) {
        this.user_first_name = str;
    }

    public void setUser_last_name(String str) {
        this.user_last_name = str;
    }

    public void setVerticalId(String str) {
        this.verticalId = str;
    }

    public void setVerticalName(String str) {
        this.verticalName = str;
    }

    public void setWalletId(String str) {
        this.walletId = str;
    }
}
