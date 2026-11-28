package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREMIModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("bank_name")
    private String bankName;

    @SerializedName(SFMiYa.EMI_BANK_ID)
    private int bank_id;

    @SerializedName(SFMiYa.EMI_CASHBACK_AMOUNT)
    private int cashbackAmount;

    @SerializedName("offerIcon")
    private String imgUrl;

    @SerializedName(SFMiYa.EMI_OFFER_DESC)
    private String offerDetails;

    @SerializedName(SFMiYa.EMI_PLAN_ID)
    private int plan_id;

    public String getBankName() {
        return this.bankName;
    }

    public int getBank_id() {
        return this.bank_id;
    }

    public int getCashbackAmount() {
        return this.cashbackAmount;
    }

    public String getCashbackDetails() {
        return "";
    }

    public String getCashbackText(String str, String str2) {
        return " " + str2 + " " + getCashbackAmount() + " " + str + " ";
    }

    public String getImageUrl() {
        return this.imgUrl;
    }

    public String getOfferDetails() {
        return this.offerDetails;
    }

    public int getPlan_id() {
        return this.plan_id;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setBank_id(int i10) {
        this.bank_id = i10;
    }

    public void setCashbackAmount(int i10) {
        this.cashbackAmount = i10;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setOfferDetails(String str) {
        this.offerDetails = str;
    }

    public void setPlan_id(int i10) {
        this.plan_id = i10;
    }
}
