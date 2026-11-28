package net.one97.paytm.common.entity.toll.passagehistorytagwise;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PassageHistoryTagWiseResponsemodel implements IJRDataModel {

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("laneName")
    private String laneName;

    @SerializedName("narration")
    private String narration;

    @SerializedName("plazaId")
    private String plazaId;

    @SerializedName("plazaName")
    private String plazaName;

    @SerializedName("readerTS")
    private String readerTS;

    @SerializedName("tagId")
    private String tagId;

    @SerializedName("txnAmount")
    private String txnAmount;

    @SerializedName("txnDateTime")
    private String txnDateTime;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnStatus")
    private String txnStatus;

    @SerializedName("txnTypeApp")
    private String txnTypeApp;

    @SerializedName("txnTypeDesc")
    private String txnTypeDesc;

    @SerializedName("vehicleRegNo")
    private String vehicleRegNo;

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLaneName() {
        return this.laneName;
    }

    public String getNarration() {
        return this.narration;
    }

    public String getPlazaId() {
        return this.plazaId;
    }

    public String getPlazaName() {
        return this.plazaName;
    }

    public String getReaderTS() {
        return this.readerTS;
    }

    public String getTagId() {
        return this.tagId;
    }

    public String getTxnAmount() {
        return this.txnAmount;
    }

    public String getTxnDateTime() {
        return this.txnDateTime;
    }

    public String getTxnId() {
        return this.txnId;
    }

    public String getTxnStatus() {
        return this.txnStatus;
    }

    public String getTxnTypeApp() {
        return this.txnTypeApp;
    }

    public String getTxnTypeDesc() {
        return this.txnTypeDesc;
    }

    public String getVehicleRegNo() {
        return this.vehicleRegNo;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLaneName(String str) {
        this.laneName = str;
    }

    public void setNarration(String str) {
        this.narration = str;
    }

    public void setPlazaId(String str) {
        this.plazaId = str;
    }

    public void setPlazaName(String str) {
        this.plazaName = str;
    }

    public void setReaderTS(String str) {
        this.readerTS = str;
    }

    public void setTagId(String str) {
        this.tagId = str;
    }

    public void setTxnAmount(String str) {
        this.txnAmount = str;
    }

    public void setTxnDateTime(String str) {
        this.txnDateTime = str;
    }

    public void setTxnId(String str) {
        this.txnId = str;
    }

    public void setTxnStatus(String str) {
        this.txnStatus = str;
    }

    public void setTxnTypeApp(String str) {
        this.txnTypeApp = str;
    }

    public void setTxnTypeDesc(String str) {
        this.txnTypeDesc = str;
    }

    public void setVehicleRegNo(String str) {
        this.vehicleRegNo = str;
    }
}
