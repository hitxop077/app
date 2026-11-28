package Zo;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Zo.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001dJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010 J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010 J\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u0010 J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010 J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010 J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010\u001dJ\u009e\u0002\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b8\u0010 J\u0010\u0010:\u001a\u000209HÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010>\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\b\u0003\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010A\u001a\u0004\bC\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bD\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bE\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bF\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bG\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bH\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bI\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bJ\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bK\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bL\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bM\u0010 R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bN\u0010 R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bO\u0010 R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\bP\u0010\u001dR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010A\u001a\u0004\bQ\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010A\u001a\u0004\bR\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010A\u001a\u0004\bS\u0010 R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010A\u001a\u0004\b\u0017\u0010 R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010A\u001a\u0004\bT\u0010 R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010A\u001a\u0004\b\u0019\u0010 R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010@\u001a\u0004\b\u001a\u0010\u001d\"\u0004\bU\u0010V¨\u0006W"}, d2 = {"LZo/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "isPolling", "", "status", "respCode", "respMessage", "amount", "payeeAccountVpa", "payeeAccountName", "payerBankName", "payerBankAccNum", SDKConstants.SEQUENCE_NUMBER, "rrn", "impMsg", "note", "startDate", "endDate", "showRetry", "category", "npicTrust", SDKConstants.PAYER_VPA, "isIpoTxn", "impInfo", "isAmountLimit", "isQRScanRequest", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "()Z", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LZo/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getStatus", "getRespCode", "getRespMessage", "getAmount", "getPayeeAccountVpa", "getPayeeAccountName", "getPayerBankName", "getPayerBankAccNum", "getSeqNo", "getRrn", "getImpMsg", "getNote", "getStartDate", "getEndDate", "getShowRetry", "getCategory", "getNpicTrust", "getPayerVpa", "getImpInfo", "setQRScanRequest", "(Z)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostTransactionUiModelPlugin extends SFMiYa {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("category")
    private final String category;

    @SerializedName("endDate")
    private final String endDate;

    @SerializedName("impInfo")
    private final String impInfo;

    @SerializedName("impMsg")
    private final String impMsg;

    @SerializedName("isAmountLimit")
    private final String isAmountLimit;

    @SerializedName("isIpoTxn")
    private final String isIpoTxn;

    @SerializedName("isPolling")
    private final boolean isPolling;

    @SerializedName("isQRScanRequest")
    private boolean isQRScanRequest;

    @SerializedName("note")
    private final String note;

    @SerializedName("npic_trust")
    private final String npicTrust;

    @SerializedName("payeeAccountName")
    private final String payeeAccountName;

    @SerializedName("payeeAccountVpa")
    private final String payeeAccountVpa;

    @SerializedName("payerBankAccNum")
    private final String payerBankAccNum;

    @SerializedName("payerBankName")
    private final String payerBankName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("rrn")
    private final String rrn;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("showRetry")
    private final boolean showRetry;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("status")
    private final String status;

    public /* synthetic */ PostTransactionUiModelPlugin(boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z11, String str15, String str16, String str17, String str18, String str19, String str20, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? "" : str6, (i10 & 128) != 0 ? "" : str7, (i10 & 256) != 0 ? "" : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str11, (i10 & 4096) != 0 ? "" : str12, (i10 & 8192) != 0 ? "" : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str14, (32768 & i10) != 0 ? false : z11, (65536 & i10) != 0 ? "" : str15, (131072 & i10) != 0 ? null : str16, (i10 & 262144) != 0 ? "" : str17, str18, str19, (2097152 & i10) != 0 ? null : str20, (i10 & 4194304) != 0 ? false : z12);
    }

    public static /* synthetic */ PostTransactionUiModelPlugin copy$default(PostTransactionUiModelPlugin postTransactionUiModelPlugin, boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z11, String str15, String str16, String str17, String str18, String str19, String str20, boolean z12, int i10, Object obj) {
        boolean z13;
        String str21;
        boolean z14 = (i10 & 1) != 0 ? postTransactionUiModelPlugin.isPolling : z10;
        String str22 = (i10 & 2) != 0 ? postTransactionUiModelPlugin.status : str;
        String str23 = (i10 & 4) != 0 ? postTransactionUiModelPlugin.respCode : str2;
        String str24 = (i10 & 8) != 0 ? postTransactionUiModelPlugin.respMessage : str3;
        String str25 = (i10 & 16) != 0 ? postTransactionUiModelPlugin.amount : str4;
        String str26 = (i10 & 32) != 0 ? postTransactionUiModelPlugin.payeeAccountVpa : str5;
        String str27 = (i10 & 64) != 0 ? postTransactionUiModelPlugin.payeeAccountName : str6;
        String str28 = (i10 & 128) != 0 ? postTransactionUiModelPlugin.payerBankName : str7;
        String str29 = (i10 & 256) != 0 ? postTransactionUiModelPlugin.payerBankAccNum : str8;
        String str30 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? postTransactionUiModelPlugin.seqNo : str9;
        String str31 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? postTransactionUiModelPlugin.rrn : str10;
        String str32 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? postTransactionUiModelPlugin.impMsg : str11;
        String str33 = (i10 & 4096) != 0 ? postTransactionUiModelPlugin.note : str12;
        String str34 = (i10 & 8192) != 0 ? postTransactionUiModelPlugin.startDate : str13;
        boolean z15 = z14;
        String str35 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? postTransactionUiModelPlugin.endDate : str14;
        boolean z16 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? postTransactionUiModelPlugin.showRetry : z11;
        String str36 = (i10 & 65536) != 0 ? postTransactionUiModelPlugin.category : str15;
        String str37 = (i10 & 131072) != 0 ? postTransactionUiModelPlugin.npicTrust : str16;
        String str38 = (i10 & 262144) != 0 ? postTransactionUiModelPlugin.payerVpa : str17;
        String str39 = (i10 & 524288) != 0 ? postTransactionUiModelPlugin.isIpoTxn : str18;
        String str40 = (i10 & 1048576) != 0 ? postTransactionUiModelPlugin.impInfo : str19;
        String str41 = (i10 & 2097152) != 0 ? postTransactionUiModelPlugin.isAmountLimit : str20;
        if ((i10 & 4194304) != 0) {
            str21 = str41;
            z13 = postTransactionUiModelPlugin.isQRScanRequest;
        } else {
            z13 = z12;
            str21 = str41;
        }
        return postTransactionUiModelPlugin.copy(z15, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, z16, str36, str37, str38, str39, str40, str21, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPolling() {
        return this.isPolling;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getImpMsg() {
        return this.impMsg;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getShowRetry() {
        return this.showRetry;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getNpicTrust() {
        return this.npicTrust;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getIsIpoTxn() {
        return this.isIpoTxn;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getImpInfo() {
        return this.impInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getIsAmountLimit() {
        return this.isAmountLimit;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsQRScanRequest() {
        return this.isQRScanRequest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeAccountVpa() {
        return this.payeeAccountVpa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayeeAccountName() {
        return this.payeeAccountName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayerBankName() {
        return this.payerBankName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayerBankAccNum() {
        return this.payerBankAccNum;
    }

    public final PostTransactionUiModelPlugin copy(boolean isPolling, String status, String respCode, String respMessage, String amount, String payeeAccountVpa, String payeeAccountName, String payerBankName, String payerBankAccNum, String seqNo, String rrn, String impMsg, String note, String startDate, String endDate, boolean showRetry, String category, String npicTrust, String payerVpa, String isIpoTxn, String impInfo, String isAmountLimit, boolean isQRScanRequest) {
        return new PostTransactionUiModelPlugin(isPolling, status, respCode, respMessage, amount, payeeAccountVpa, payeeAccountName, payerBankName, payerBankAccNum, seqNo, rrn, impMsg, note, startDate, endDate, showRetry, category, npicTrust, payerVpa, isIpoTxn, impInfo, isAmountLimit, isQRScanRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostTransactionUiModelPlugin)) {
            return false;
        }
        PostTransactionUiModelPlugin postTransactionUiModelPlugin = (PostTransactionUiModelPlugin) other;
        return this.isPolling == postTransactionUiModelPlugin.isPolling && Intrinsics.areEqual(this.status, postTransactionUiModelPlugin.status) && Intrinsics.areEqual(this.respCode, postTransactionUiModelPlugin.respCode) && Intrinsics.areEqual(this.respMessage, postTransactionUiModelPlugin.respMessage) && Intrinsics.areEqual(this.amount, postTransactionUiModelPlugin.amount) && Intrinsics.areEqual(this.payeeAccountVpa, postTransactionUiModelPlugin.payeeAccountVpa) && Intrinsics.areEqual(this.payeeAccountName, postTransactionUiModelPlugin.payeeAccountName) && Intrinsics.areEqual(this.payerBankName, postTransactionUiModelPlugin.payerBankName) && Intrinsics.areEqual(this.payerBankAccNum, postTransactionUiModelPlugin.payerBankAccNum) && Intrinsics.areEqual(this.seqNo, postTransactionUiModelPlugin.seqNo) && Intrinsics.areEqual(this.rrn, postTransactionUiModelPlugin.rrn) && Intrinsics.areEqual(this.impMsg, postTransactionUiModelPlugin.impMsg) && Intrinsics.areEqual(this.note, postTransactionUiModelPlugin.note) && Intrinsics.areEqual(this.startDate, postTransactionUiModelPlugin.startDate) && Intrinsics.areEqual(this.endDate, postTransactionUiModelPlugin.endDate) && this.showRetry == postTransactionUiModelPlugin.showRetry && Intrinsics.areEqual(this.category, postTransactionUiModelPlugin.category) && Intrinsics.areEqual(this.npicTrust, postTransactionUiModelPlugin.npicTrust) && Intrinsics.areEqual(this.payerVpa, postTransactionUiModelPlugin.payerVpa) && Intrinsics.areEqual(this.isIpoTxn, postTransactionUiModelPlugin.isIpoTxn) && Intrinsics.areEqual(this.impInfo, postTransactionUiModelPlugin.impInfo) && Intrinsics.areEqual(this.isAmountLimit, postTransactionUiModelPlugin.isAmountLimit) && this.isQRScanRequest == postTransactionUiModelPlugin.isQRScanRequest;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getImpInfo() {
        return this.impInfo;
    }

    public final String getImpMsg() {
        return this.impMsg;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getNpicTrust() {
        return this.npicTrust;
    }

    public final String getPayeeAccountName() {
        return this.payeeAccountName;
    }

    public final String getPayeeAccountVpa() {
        return this.payeeAccountVpa;
    }

    public final String getPayerBankAccNum() {
        return this.payerBankAccNum;
    }

    public final String getPayerBankName() {
        return this.payerBankName;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final boolean getShowRetry() {
        return this.showRetry;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isPolling) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.respCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeAccountVpa;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeAccountName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payerBankName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payerBankAccNum;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.seqNo;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.rrn;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.impMsg;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.note;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.startDate;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.endDate;
        int iHashCode15 = (((iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + Boolean.hashCode(this.showRetry)) * 31;
        String str15 = this.category;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.npicTrust;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.payerVpa;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.isIpoTxn;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.impInfo;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.isAmountLimit;
        return ((iHashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31) + Boolean.hashCode(this.isQRScanRequest);
    }

    public final String isAmountLimit() {
        return this.isAmountLimit;
    }

    public final String isIpoTxn() {
        return this.isIpoTxn;
    }

    public final boolean isPolling() {
        return this.isPolling;
    }

    public final boolean isQRScanRequest() {
        return this.isQRScanRequest;
    }

    public final void setQRScanRequest(boolean z10) {
        this.isQRScanRequest = z10;
    }

    public String toString() {
        return "PostTransactionUiModelPlugin(isPolling=" + this.isPolling + ", status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", amount=" + this.amount + ", payeeAccountVpa=" + this.payeeAccountVpa + ", payeeAccountName=" + this.payeeAccountName + ", payerBankName=" + this.payerBankName + ", payerBankAccNum=" + this.payerBankAccNum + ", seqNo=" + this.seqNo + ", rrn=" + this.rrn + ", impMsg=" + this.impMsg + ", note=" + this.note + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", showRetry=" + this.showRetry + ", category=" + this.category + ", npicTrust=" + this.npicTrust + ", payerVpa=" + this.payerVpa + ", isIpoTxn=" + this.isIpoTxn + ", impInfo=" + this.impInfo + ", isAmountLimit=" + this.isAmountLimit + ", isQRScanRequest=" + this.isQRScanRequest + ")";
    }

    public PostTransactionUiModelPlugin(boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z11, String str15, String str16, String str17, String str18, String str19, String str20, boolean z12) {
        this.isPolling = z10;
        this.status = str;
        this.respCode = str2;
        this.respMessage = str3;
        this.amount = str4;
        this.payeeAccountVpa = str5;
        this.payeeAccountName = str6;
        this.payerBankName = str7;
        this.payerBankAccNum = str8;
        this.seqNo = str9;
        this.rrn = str10;
        this.impMsg = str11;
        this.note = str12;
        this.startDate = str13;
        this.endDate = str14;
        this.showRetry = z11;
        this.category = str15;
        this.npicTrust = str16;
        this.payerVpa = str17;
        this.isIpoTxn = str18;
        this.impInfo = str19;
        this.isAmountLimit = str20;
        this.isQRScanRequest = z12;
    }

    /* JADX INFO: renamed from: isIpoTxn, reason: collision with other method in class */
    public final boolean m1isIpoTxn() {
        String str = this.isIpoTxn;
        return (str == null || StringsKt.isBlank(str) || !StringsKt.equals(this.isIpoTxn, "Y", true)) ? false : true;
    }
}
