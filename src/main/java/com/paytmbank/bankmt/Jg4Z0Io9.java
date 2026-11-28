package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bA\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\t\"\u0004\b\n\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000eR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000eR$\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u0012\u0010\u000eR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000eR$\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\n\u0010\t\"\u0004\b!\u0010\u000eR$\u0010%\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000b\u001a\u0004\b\u001d\u0010\t\"\u0004\b$\u0010\u000eR$\u0010)\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u000eR$\u0010+\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u000b\u001a\u0004\b#\u0010\t\"\u0004\b\u0016\u0010\u000eR$\u0010/\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u000b\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000eR$\u00102\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u000b\u001a\u0004\b\r\u0010\t\"\u0004\b1\u0010\u000eR$\u00106\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u000b\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000eR$\u0010:\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u000b\u001a\u0004\b8\u0010\t\"\u0004\b9\u0010\u000eR$\u0010<\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u000b\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0010\u0010\u000eR$\u0010?\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u000b\u001a\u0004\b>\u0010\t\"\u0004\b\u001a\u0010\u000eR$\u0010A\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u000b\u001a\u0004\b&\u0010\t\"\u0004\b\u001d\u0010\u000eR$\u0010D\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u000b\u001a\u0004\b\u0016\u0010\t\"\u0004\bC\u0010\u000eR$\u0010G\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\u000b\u001a\u0004\b\u001a\u0010\t\"\u0004\bF\u0010\u000e¨\u0006H"}, d2 = {"Lcom/paytmbank/bankmt/Jg4Z0Io9;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "Ljava/io/Serializable;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getCURRENCY", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Ljava/lang/String;)V", "cURRENCY", "c", "oRDERID", "d", "getBANKTXNID", "setBANKTXNID", "bANKTXNID", "e", "getBANKNAME", "setBANKNAME", "bANKNAME", "f", "h", "sTATUS", "g", "getRESPMSG", "setRESPMSG", "rESPMSG", "setMID", "mID", "i", "setRESPCODE", "rESPCODE", "j", "getCHECKSUMHASH", "setCHECKSUMHASH", "cHECKSUMHASH", "k", "tXNAMOUNT", "l", "getADDITIONAL_INFO", "setADDITIONAL_INFO", "aDDITIONAL_INFO", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "setADDITIONAL_PARAM", "aDDITIONAL_PARAM", "n", "getGATEWAYNAME", "setGATEWAYNAME", "gATEWAYNAME", "o", "getMERC_UNQ_REF", "setMERC_UNQ_REF", "mERC_UNQ_REF", "p", "pAYMENTMODE", "q", "getTXNDATE", "tXNDATE", "r", "tXNID", "s", "setPRN", "pRN", "t", "setPcfAmount", "pcfAmount", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends Mxizm49z implements IJRDataModel, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("CURRENCY")
    private String cURRENCY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ORDERID")
    private String oRDERID;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("BANKTXNID")
    private String bANKTXNID;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("BANKNAME")
    private String bANKNAME;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("STATUS")
    private String sTATUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.RESPMSG)
    private String rESPMSG;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("MID")
    private String mID;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_RESPCODE)
    private String rESPCODE;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("CHECKSUMHASH")
    private String cHECKSUMHASH;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.AI_TXN_AMOUNT)
    private String tXNAMOUNT;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CJRPGTransactionRequestUtils.ADDITIONAL_INFO)
    private String aDDITIONAL_INFO;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ADDITIONAL_PARAM")
    private String aDDITIONAL_PARAM;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @SerializedName("GATEWAYNAME")
    private String gATEWAYNAME;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CJRPGTransactionRequestUtils.MERC_UNQ_REF)
    private String mERC_UNQ_REF;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @SerializedName("PAYMENTMODE")
    private String pAYMENTMODE;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SerializedName("TXNDATE")
    private String tXNDATE;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.TXN_ID)
    private String tXNID;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @SerializedName("PRN")
    private String pRN;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @SerializedName("CHARGEAMOUNT")
    private String pcfAmount;

    public final void a(String str) {
        this.cURRENCY = str;
    }

    public final void b(String str) {
        this.oRDERID = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getORDERID() {
        return this.oRDERID;
    }

    public final void d(String str) {
        this.sTATUS = str;
    }

    public final void e(String str) {
        this.tXNAMOUNT = str;
    }

    public final void f(String str) {
        this.tXNDATE = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRESPCODE() {
        return this.rESPCODE;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSTATUS() {
        return this.sTATUS;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTXNAMOUNT() {
        return this.tXNAMOUNT;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTXNID() {
        return this.tXNID;
    }

    public String toString() {
        return "ClassPojo [CURRENCY = " + this.cURRENCY + ", ORDERID = " + this.oRDERID + ", BANKNAME = " + this.bANKNAME + ", BANKTXNID = " + this.bANKTXNID + ", STATUS = " + this.sTATUS + ", RESPMSG = " + this.rESPMSG + ", MID = " + this.mID + ", RESPCODE = " + this.rESPCODE + ", CHECKSUMHASH = " + this.cHECKSUMHASH + ", TXNAMOUNT = " + this.tXNAMOUNT + ", PCF_AMOUNT = " + this.pcfAmount + "]";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getADDITIONAL_PARAM() {
        return this.aDDITIONAL_PARAM;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMID() {
        return this.mID;
    }

    public final void c(String str) {
        this.pAYMENTMODE = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPAYMENTMODE() {
        return this.pAYMENTMODE;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPRN() {
        return this.pRN;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPcfAmount() {
        return this.pcfAmount;
    }

    public final void g(String str) {
        this.tXNID = str;
    }
}
