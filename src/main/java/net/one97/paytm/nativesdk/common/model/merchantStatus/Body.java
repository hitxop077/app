package net.one97.paytm.nativesdk.common.model.merchantStatus;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0099\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006B"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/merchantStatus/Body;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.TXN_ID, "", "BANKTXNID", "ORDERID", SDKConstants.AI_TXN_AMOUNT, "STATUS", "TXNTYPE", SDKConstants.GA_RESPCODE, SDKConstants.RESPMSG, "MID", "REFUNDAMT", "TXNDATE", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;)V", "getTXNID", "()Ljava/lang/String;", "setTXNID", "(Ljava/lang/String;)V", "getBANKTXNID", "setBANKTXNID", "getORDERID", "setORDERID", "getTXNAMOUNT", "setTXNAMOUNT", "getSTATUS", "setSTATUS", "getTXNTYPE", "setTXNTYPE", "getRESPCODE", "setRESPCODE", "getRESPMSG", "setRESPMSG", "getMID", "setMID", "getREFUNDAMT", "setREFUNDAMT", "getTXNDATE", "setTXNDATE", "getResultInfo", "()Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("BANKTXNID")
    private String BANKTXNID;

    @SerializedName("MID")
    private String MID;

    @SerializedName("ORDERID")
    private String ORDERID;

    @SerializedName("REFUNDAMT")
    private String REFUNDAMT;

    @SerializedName(SDKConstants.GA_RESPCODE)
    private String RESPCODE;

    @SerializedName(SDKConstants.RESPMSG)
    private String RESPMSG;

    @SerializedName("STATUS")
    private String STATUS;

    @SerializedName(SDKConstants.AI_TXN_AMOUNT)
    private String TXNAMOUNT;

    @SerializedName("TXNDATE")
    private String TXNDATE;

    @SerializedName(SDKConstants.TXN_ID)
    private String TXNID;

    @SerializedName("TXNTYPE")
    private String TXNTYPE;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfo resultInfo;

    public Body() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ Body copy$default(Body body, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ResultInfo resultInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = body.TXNID;
        }
        if ((i10 & 2) != 0) {
            str2 = body.BANKTXNID;
        }
        if ((i10 & 4) != 0) {
            str3 = body.ORDERID;
        }
        if ((i10 & 8) != 0) {
            str4 = body.TXNAMOUNT;
        }
        if ((i10 & 16) != 0) {
            str5 = body.STATUS;
        }
        if ((i10 & 32) != 0) {
            str6 = body.TXNTYPE;
        }
        if ((i10 & 64) != 0) {
            str7 = body.RESPCODE;
        }
        if ((i10 & 128) != 0) {
            str8 = body.RESPMSG;
        }
        if ((i10 & 256) != 0) {
            str9 = body.MID;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = body.REFUNDAMT;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = body.TXNDATE;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            resultInfo = body.resultInfo;
        }
        String str12 = str11;
        ResultInfo resultInfo2 = resultInfo;
        String str13 = str9;
        String str14 = str10;
        String str15 = str7;
        String str16 = str8;
        String str17 = str5;
        String str18 = str6;
        return body.copy(str, str2, str3, str4, str17, str18, str15, str16, str13, str14, str12, resultInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTXNID() {
        return this.TXNID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getREFUNDAMT() {
        return this.REFUNDAMT;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTXNDATE() {
        return this.TXNDATE;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBANKTXNID() {
        return this.BANKTXNID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getORDERID() {
        return this.ORDERID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTXNAMOUNT() {
        return this.TXNAMOUNT;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSTATUS() {
        return this.STATUS;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTXNTYPE() {
        return this.TXNTYPE;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRESPCODE() {
        return this.RESPCODE;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRESPMSG() {
        return this.RESPMSG;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMID() {
        return this.MID;
    }

    public final Body copy(String TXNID, String BANKTXNID, String ORDERID, String TXNAMOUNT, String STATUS, String TXNTYPE, String RESPCODE, String RESPMSG, String MID, String REFUNDAMT, String TXNDATE, ResultInfo resultInfo) {
        return new Body(TXNID, BANKTXNID, ORDERID, TXNAMOUNT, STATUS, TXNTYPE, RESPCODE, RESPMSG, MID, REFUNDAMT, TXNDATE, resultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.TXNID, body.TXNID) && Intrinsics.areEqual(this.BANKTXNID, body.BANKTXNID) && Intrinsics.areEqual(this.ORDERID, body.ORDERID) && Intrinsics.areEqual(this.TXNAMOUNT, body.TXNAMOUNT) && Intrinsics.areEqual(this.STATUS, body.STATUS) && Intrinsics.areEqual(this.TXNTYPE, body.TXNTYPE) && Intrinsics.areEqual(this.RESPCODE, body.RESPCODE) && Intrinsics.areEqual(this.RESPMSG, body.RESPMSG) && Intrinsics.areEqual(this.MID, body.MID) && Intrinsics.areEqual(this.REFUNDAMT, body.REFUNDAMT) && Intrinsics.areEqual(this.TXNDATE, body.TXNDATE) && Intrinsics.areEqual(this.resultInfo, body.resultInfo);
    }

    public final String getBANKTXNID() {
        return this.BANKTXNID;
    }

    public final String getMID() {
        return this.MID;
    }

    public final String getORDERID() {
        return this.ORDERID;
    }

    public final String getREFUNDAMT() {
        return this.REFUNDAMT;
    }

    public final String getRESPCODE() {
        return this.RESPCODE;
    }

    public final String getRESPMSG() {
        return this.RESPMSG;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final String getSTATUS() {
        return this.STATUS;
    }

    public final String getTXNAMOUNT() {
        return this.TXNAMOUNT;
    }

    public final String getTXNDATE() {
        return this.TXNDATE;
    }

    public final String getTXNID() {
        return this.TXNID;
    }

    public final String getTXNTYPE() {
        return this.TXNTYPE;
    }

    public int hashCode() {
        String str = this.TXNID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.BANKTXNID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ORDERID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.TXNAMOUNT;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.STATUS;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.TXNTYPE;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.RESPCODE;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.RESPMSG;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.MID;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.REFUNDAMT;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.TXNDATE;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ResultInfo resultInfo = this.resultInfo;
        return iHashCode11 + (resultInfo != null ? resultInfo.hashCode() : 0);
    }

    public final void setBANKTXNID(String str) {
        this.BANKTXNID = str;
    }

    public final void setMID(String str) {
        this.MID = str;
    }

    public final void setORDERID(String str) {
        this.ORDERID = str;
    }

    public final void setREFUNDAMT(String str) {
        this.REFUNDAMT = str;
    }

    public final void setRESPCODE(String str) {
        this.RESPCODE = str;
    }

    public final void setRESPMSG(String str) {
        this.RESPMSG = str;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public final void setSTATUS(String str) {
        this.STATUS = str;
    }

    public final void setTXNAMOUNT(String str) {
        this.TXNAMOUNT = str;
    }

    public final void setTXNDATE(String str) {
        this.TXNDATE = str;
    }

    public final void setTXNID(String str) {
        this.TXNID = str;
    }

    public final void setTXNTYPE(String str) {
        this.TXNTYPE = str;
    }

    public String toString() {
        return "Body(TXNID=" + this.TXNID + ", BANKTXNID=" + this.BANKTXNID + ", ORDERID=" + this.ORDERID + ", TXNAMOUNT=" + this.TXNAMOUNT + ", STATUS=" + this.STATUS + ", TXNTYPE=" + this.TXNTYPE + ", RESPCODE=" + this.RESPCODE + ", RESPMSG=" + this.RESPMSG + ", MID=" + this.MID + ", REFUNDAMT=" + this.REFUNDAMT + ", TXNDATE=" + this.TXNDATE + ", resultInfo=" + this.resultInfo + ")";
    }

    public /* synthetic */ Body(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ResultInfo resultInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 ? str11 : null, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? new ResultInfo(null, null, null, null, null, 31, null) : resultInfo);
    }

    public Body(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ResultInfo resultInfo) {
        this.TXNID = str;
        this.BANKTXNID = str2;
        this.ORDERID = str3;
        this.TXNAMOUNT = str4;
        this.STATUS = str5;
        this.TXNTYPE = str6;
        this.RESPCODE = str7;
        this.RESPMSG = str8;
        this.MID = str9;
        this.REFUNDAMT = str10;
        this.TXNDATE = str11;
        this.resultInfo = resultInfo;
    }
}
