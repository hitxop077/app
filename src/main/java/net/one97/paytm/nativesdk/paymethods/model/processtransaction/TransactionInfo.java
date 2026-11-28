package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\bQ\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jí\u0001\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001b¨\u0006["}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/TransactionInfo;", "Ljava/io/Serializable;", "CURRENCY", "", "ORDERID", "STATUS", "BANKTXNID", "GATEWAYNAME", "BANKNAME", SDKConstants.RESPMSG, "PAYMENTMODE", "TXNDATE", "MID", SDKConstants.GA_RESPCODE, SDKConstants.TXN_ID, SDKConstants.AI_TXN_AMOUNT, "CUST_ID", "MANDATE_TYPE", "SUBS_ID", "ADDITIONAL_PARAM", "INTERNALERRORCODE", "INTERNALERRORCODEID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCURRENCY", "()Ljava/lang/String;", "setCURRENCY", "(Ljava/lang/String;)V", "getORDERID", "setORDERID", "getSTATUS", "setSTATUS", "getBANKTXNID", "setBANKTXNID", "getGATEWAYNAME", "setGATEWAYNAME", "getBANKNAME", "setBANKNAME", "getRESPMSG", "setRESPMSG", "getPAYMENTMODE", "setPAYMENTMODE", "getTXNDATE", "setTXNDATE", "getMID", "setMID", "getRESPCODE", "setRESPCODE", "getTXNID", "setTXNID", "getTXNAMOUNT", "setTXNAMOUNT", "getCUST_ID", "setCUST_ID", "getMANDATE_TYPE", "setMANDATE_TYPE", "getSUBS_ID", "setSUBS_ID", "getADDITIONAL_PARAM", "setADDITIONAL_PARAM", "getINTERNALERRORCODE", "setINTERNALERRORCODE", "getINTERNALERRORCODEID", "setINTERNALERRORCODEID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionInfo implements Serializable {
    public static final int $stable = 8;
    private String ADDITIONAL_PARAM;
    private String BANKNAME;
    private String BANKTXNID;
    private String CURRENCY;
    private String CUST_ID;
    private String GATEWAYNAME;
    private String INTERNALERRORCODE;
    private String INTERNALERRORCODEID;
    private String MANDATE_TYPE;
    private String MID;
    private String ORDERID;
    private String PAYMENTMODE;
    private String RESPCODE;
    private String RESPMSG;
    private String STATUS;
    private String SUBS_ID;
    private String TXNAMOUNT;
    private String TXNDATE;
    private String TXNID;

    public TransactionInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        this.CURRENCY = str;
        this.ORDERID = str2;
        this.STATUS = str3;
        this.BANKTXNID = str4;
        this.GATEWAYNAME = str5;
        this.BANKNAME = str6;
        this.RESPMSG = str7;
        this.PAYMENTMODE = str8;
        this.TXNDATE = str9;
        this.MID = str10;
        this.RESPCODE = str11;
        this.TXNID = str12;
        this.TXNAMOUNT = str13;
        this.CUST_ID = str14;
        this.MANDATE_TYPE = str15;
        this.SUBS_ID = str16;
        this.ADDITIONAL_PARAM = str17;
        this.INTERNALERRORCODE = str18;
        this.INTERNALERRORCODEID = str19;
    }

    public static /* synthetic */ TransactionInfo copy$default(TransactionInfo transactionInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i10, Object obj) {
        String str20;
        String str21;
        String str22 = (i10 & 1) != 0 ? transactionInfo.CURRENCY : str;
        String str23 = (i10 & 2) != 0 ? transactionInfo.ORDERID : str2;
        String str24 = (i10 & 4) != 0 ? transactionInfo.STATUS : str3;
        String str25 = (i10 & 8) != 0 ? transactionInfo.BANKTXNID : str4;
        String str26 = (i10 & 16) != 0 ? transactionInfo.GATEWAYNAME : str5;
        String str27 = (i10 & 32) != 0 ? transactionInfo.BANKNAME : str6;
        String str28 = (i10 & 64) != 0 ? transactionInfo.RESPMSG : str7;
        String str29 = (i10 & 128) != 0 ? transactionInfo.PAYMENTMODE : str8;
        String str30 = (i10 & 256) != 0 ? transactionInfo.TXNDATE : str9;
        String str31 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? transactionInfo.MID : str10;
        String str32 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? transactionInfo.RESPCODE : str11;
        String str33 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? transactionInfo.TXNID : str12;
        String str34 = (i10 & 4096) != 0 ? transactionInfo.TXNAMOUNT : str13;
        String str35 = (i10 & 8192) != 0 ? transactionInfo.CUST_ID : str14;
        String str36 = str22;
        String str37 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? transactionInfo.MANDATE_TYPE : str15;
        String str38 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? transactionInfo.SUBS_ID : str16;
        String str39 = (i10 & 65536) != 0 ? transactionInfo.ADDITIONAL_PARAM : str17;
        String str40 = (i10 & 131072) != 0 ? transactionInfo.INTERNALERRORCODE : str18;
        if ((i10 & 262144) != 0) {
            str21 = str40;
            str20 = transactionInfo.INTERNALERRORCODEID;
        } else {
            str20 = str19;
            str21 = str40;
        }
        return transactionInfo.copy(str36, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str37, str38, str39, str21, str20);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCURRENCY() {
        return this.CURRENCY;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMID() {
        return this.MID;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRESPCODE() {
        return this.RESPCODE;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTXNID() {
        return this.TXNID;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTXNAMOUNT() {
        return this.TXNAMOUNT;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCUST_ID() {
        return this.CUST_ID;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMANDATE_TYPE() {
        return this.MANDATE_TYPE;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSUBS_ID() {
        return this.SUBS_ID;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getADDITIONAL_PARAM() {
        return this.ADDITIONAL_PARAM;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getINTERNALERRORCODE() {
        return this.INTERNALERRORCODE;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getINTERNALERRORCODEID() {
        return this.INTERNALERRORCODEID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getORDERID() {
        return this.ORDERID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSTATUS() {
        return this.STATUS;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBANKTXNID() {
        return this.BANKTXNID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGATEWAYNAME() {
        return this.GATEWAYNAME;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBANKNAME() {
        return this.BANKNAME;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRESPMSG() {
        return this.RESPMSG;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPAYMENTMODE() {
        return this.PAYMENTMODE;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTXNDATE() {
        return this.TXNDATE;
    }

    public final TransactionInfo copy(String CURRENCY, String ORDERID, String STATUS, String BANKTXNID, String GATEWAYNAME, String BANKNAME, String RESPMSG, String PAYMENTMODE, String TXNDATE, String MID, String RESPCODE, String TXNID, String TXNAMOUNT, String CUST_ID, String MANDATE_TYPE, String SUBS_ID, String ADDITIONAL_PARAM, String INTERNALERRORCODE, String INTERNALERRORCODEID) {
        return new TransactionInfo(CURRENCY, ORDERID, STATUS, BANKTXNID, GATEWAYNAME, BANKNAME, RESPMSG, PAYMENTMODE, TXNDATE, MID, RESPCODE, TXNID, TXNAMOUNT, CUST_ID, MANDATE_TYPE, SUBS_ID, ADDITIONAL_PARAM, INTERNALERRORCODE, INTERNALERRORCODEID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionInfo)) {
            return false;
        }
        TransactionInfo transactionInfo = (TransactionInfo) other;
        return Intrinsics.areEqual(this.CURRENCY, transactionInfo.CURRENCY) && Intrinsics.areEqual(this.ORDERID, transactionInfo.ORDERID) && Intrinsics.areEqual(this.STATUS, transactionInfo.STATUS) && Intrinsics.areEqual(this.BANKTXNID, transactionInfo.BANKTXNID) && Intrinsics.areEqual(this.GATEWAYNAME, transactionInfo.GATEWAYNAME) && Intrinsics.areEqual(this.BANKNAME, transactionInfo.BANKNAME) && Intrinsics.areEqual(this.RESPMSG, transactionInfo.RESPMSG) && Intrinsics.areEqual(this.PAYMENTMODE, transactionInfo.PAYMENTMODE) && Intrinsics.areEqual(this.TXNDATE, transactionInfo.TXNDATE) && Intrinsics.areEqual(this.MID, transactionInfo.MID) && Intrinsics.areEqual(this.RESPCODE, transactionInfo.RESPCODE) && Intrinsics.areEqual(this.TXNID, transactionInfo.TXNID) && Intrinsics.areEqual(this.TXNAMOUNT, transactionInfo.TXNAMOUNT) && Intrinsics.areEqual(this.CUST_ID, transactionInfo.CUST_ID) && Intrinsics.areEqual(this.MANDATE_TYPE, transactionInfo.MANDATE_TYPE) && Intrinsics.areEqual(this.SUBS_ID, transactionInfo.SUBS_ID) && Intrinsics.areEqual(this.ADDITIONAL_PARAM, transactionInfo.ADDITIONAL_PARAM) && Intrinsics.areEqual(this.INTERNALERRORCODE, transactionInfo.INTERNALERRORCODE) && Intrinsics.areEqual(this.INTERNALERRORCODEID, transactionInfo.INTERNALERRORCODEID);
    }

    public final String getADDITIONAL_PARAM() {
        return this.ADDITIONAL_PARAM;
    }

    public final String getBANKNAME() {
        return this.BANKNAME;
    }

    public final String getBANKTXNID() {
        return this.BANKTXNID;
    }

    public final String getCURRENCY() {
        return this.CURRENCY;
    }

    public final String getCUST_ID() {
        return this.CUST_ID;
    }

    public final String getGATEWAYNAME() {
        return this.GATEWAYNAME;
    }

    public final String getINTERNALERRORCODE() {
        return this.INTERNALERRORCODE;
    }

    public final String getINTERNALERRORCODEID() {
        return this.INTERNALERRORCODEID;
    }

    public final String getMANDATE_TYPE() {
        return this.MANDATE_TYPE;
    }

    public final String getMID() {
        return this.MID;
    }

    public final String getORDERID() {
        return this.ORDERID;
    }

    public final String getPAYMENTMODE() {
        return this.PAYMENTMODE;
    }

    public final String getRESPCODE() {
        return this.RESPCODE;
    }

    public final String getRESPMSG() {
        return this.RESPMSG;
    }

    public final String getSTATUS() {
        return this.STATUS;
    }

    public final String getSUBS_ID() {
        return this.SUBS_ID;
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

    public int hashCode() {
        String str = this.CURRENCY;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ORDERID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.STATUS;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.BANKTXNID;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.GATEWAYNAME;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.BANKNAME;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.RESPMSG;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.PAYMENTMODE;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.TXNDATE;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.MID;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.RESPCODE;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.TXNID;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.TXNAMOUNT;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.CUST_ID;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.MANDATE_TYPE;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.SUBS_ID;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.ADDITIONAL_PARAM;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.INTERNALERRORCODE;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.INTERNALERRORCODEID;
        return iHashCode18 + (str19 != null ? str19.hashCode() : 0);
    }

    public final void setADDITIONAL_PARAM(String str) {
        this.ADDITIONAL_PARAM = str;
    }

    public final void setBANKNAME(String str) {
        this.BANKNAME = str;
    }

    public final void setBANKTXNID(String str) {
        this.BANKTXNID = str;
    }

    public final void setCURRENCY(String str) {
        this.CURRENCY = str;
    }

    public final void setCUST_ID(String str) {
        this.CUST_ID = str;
    }

    public final void setGATEWAYNAME(String str) {
        this.GATEWAYNAME = str;
    }

    public final void setINTERNALERRORCODE(String str) {
        this.INTERNALERRORCODE = str;
    }

    public final void setINTERNALERRORCODEID(String str) {
        this.INTERNALERRORCODEID = str;
    }

    public final void setMANDATE_TYPE(String str) {
        this.MANDATE_TYPE = str;
    }

    public final void setMID(String str) {
        this.MID = str;
    }

    public final void setORDERID(String str) {
        this.ORDERID = str;
    }

    public final void setPAYMENTMODE(String str) {
        this.PAYMENTMODE = str;
    }

    public final void setRESPCODE(String str) {
        this.RESPCODE = str;
    }

    public final void setRESPMSG(String str) {
        this.RESPMSG = str;
    }

    public final void setSTATUS(String str) {
        this.STATUS = str;
    }

    public final void setSUBS_ID(String str) {
        this.SUBS_ID = str;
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

    public String toString() {
        return "TransactionInfo(CURRENCY=" + this.CURRENCY + ", ORDERID=" + this.ORDERID + ", STATUS=" + this.STATUS + ", BANKTXNID=" + this.BANKTXNID + ", GATEWAYNAME=" + this.GATEWAYNAME + ", BANKNAME=" + this.BANKNAME + ", RESPMSG=" + this.RESPMSG + ", PAYMENTMODE=" + this.PAYMENTMODE + ", TXNDATE=" + this.TXNDATE + ", MID=" + this.MID + ", RESPCODE=" + this.RESPCODE + ", TXNID=" + this.TXNID + ", TXNAMOUNT=" + this.TXNAMOUNT + ", CUST_ID=" + this.CUST_ID + ", MANDATE_TYPE=" + this.MANDATE_TYPE + ", SUBS_ID=" + this.SUBS_ID + ", ADDITIONAL_PARAM=" + this.ADDITIONAL_PARAM + ", INTERNALERRORCODE=" + this.INTERNALERRORCODE + ", INTERNALERRORCODEID=" + this.INTERNALERRORCODEID + ")";
    }
}
