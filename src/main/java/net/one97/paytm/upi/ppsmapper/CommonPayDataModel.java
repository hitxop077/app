package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bq\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u001d\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020,¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020,HÖ\u0001¢\u0006\u0004\b5\u00102J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b9\u0010:R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u00104\"\u0004\b>\u0010?R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010<\u001a\u0004\bA\u00104\"\u0004\bB\u0010?R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010<\u001a\u0004\bD\u00104\"\u0004\bE\u0010?R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bG\u00104\"\u0004\bH\u0010?R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010<\u001a\u0004\bJ\u00104\"\u0004\bK\u0010?R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010<\u001a\u0004\bM\u00104\"\u0004\bN\u0010?R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010<\u001a\u0004\bP\u00104\"\u0004\bQ\u0010?R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u00104\"\u0004\bT\u0010?R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010<\u001a\u0004\bV\u00104\"\u0004\bW\u0010?R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010<\u001a\u0004\bY\u00104\"\u0004\bZ\u0010?R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010<\u001a\u0004\b\\\u00104\"\u0004\b]\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010<\u001a\u0004\b_\u00104\"\u0004\b`\u0010?R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010<\u001a\u0004\bb\u00104\"\u0004\bc\u0010?R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010<\u001a\u0004\be\u00104\"\u0004\bf\u0010?R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010<\u001a\u0004\bh\u00104\"\u0004\bi\u0010?R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010<\u001a\u0004\bk\u00104\"\u0004\bl\u0010?R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010<\u001a\u0004\bn\u00104\"\u0004\bo\u0010?R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010<\u001a\u0004\bq\u00104\"\u0004\br\u0010?RB\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010<\u001a\u0004\bz\u00104\"\u0004\b{\u0010?R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010<\u001a\u0004\b}\u00104\"\u0004\b~\u0010?R&\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010<\u001a\u0005\b\u0080\u0001\u00104\"\u0005\b\u0081\u0001\u0010?R'\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010<\u001a\u0005\b\u0083\u0001\u00104\"\u0005\b\u0084\u0001\u0010?R'\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010<\u001a\u0005\b\u0086\u0001\u00104\"\u0005\b\u0087\u0001\u0010?R'\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010<\u001a\u0005\b\u0089\u0001\u00104\"\u0005\b\u008a\u0001\u0010?R'\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010<\u001a\u0005\b\u008c\u0001\u00104\"\u0005\b\u008d\u0001\u0010?R'\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010<\u001a\u0005\b\u008f\u0001\u00104\"\u0005\b\u0090\u0001\u0010?R'\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010<\u001a\u0005\b\u0092\u0001\u00104\"\u0005\b\u0093\u0001\u0010?R'\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010<\u001a\u0005\b\u0095\u0001\u00104\"\u0005\b\u0096\u0001\u0010?R'\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010<\u001a\u0005\b\u0098\u0001\u00104\"\u0005\b\u0099\u0001\u0010?R'\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010<\u001a\u0005\b\u009b\u0001\u00104\"\u0005\b\u009c\u0001\u0010?R'\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010<\u001a\u0005\b\u009e\u0001\u00104\"\u0005\b\u009f\u0001\u0010?R'\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010<\u001a\u0005\b¡\u0001\u00104\"\u0005\b¢\u0001\u0010?R*\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001¨\u0006©\u0001"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/CommonPayDataModel;", "Landroid/os/Parcelable;", "", "channelCode", "mPin", "txnId", "riskDeviceId", "payerMobileNumber", "payeeVa", "payerVa", "payeeName", "payerName", "payeeMobileNo", "amount", "note", "payeeMcc", CJRQRScanResultModel.KEY_PAYEE_TYPE, "refId", "txnType", "initiationMode", "purpose", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "payerAccRefId", "data", SDKConstants.KEY_MERCHANT_ID, "txnSubType", "onusMerchant", CJRConstants.PASS_ACCT_TYPE, "senderInstrumentMaskedAccNo", "senderInstrumentIfsc", "senderInstrumentUrl", "receiverImgUrl", "bioAuthCred", "umn", "delegationType", "globalAddressType", "Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;", "contextualPaymentReqDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eLbhX59K", "setChannelCode", "(Ljava/lang/String;)V", "vo5p9AUA", "zPJpxWz", "setMPin", "gmzPK", "c1pvtY", "setTxnId", "zYD7SXW6", "getRiskDeviceId", "setRiskDeviceId", "xINpNt2d", "getPayerMobileNumber", "setPayerMobileNumber", "fdmP9GD", "jAM6dcNA", "setPayeeVa", "vskcqLTQ", "n84TFkA9", "setPayerVa", "pz7TsV", "mTWLV", "setPayeeName", "dNE3s", "oyaOvpOs", "setPayerName", "i2VlO", "yxejkub", "setPayeeMobileNo", "zigsCJW", "eszJ2B0a", "setAmount", "ca3iT", "q1ORKN", "setNote", "bBHqyf", "uYRSwDm", "setPayeeMcc", "xnFvJEz", "rJCQt16", "setPayeeType", "cOkM2", "sMxPLer", "setRefId", "sRtu3PUY", "mK94T", "setTxnType", "ytgMq", "rjljd6i", "setInitiationMode", "lw3QOa", "bsO5Vo", "setPurpose", "qLTwSRg", "Ljava/util/HashMap;", "dUI84", "()Ljava/util/HashMap;", "setExtendedInfo", "(Ljava/util/HashMap;)V", "kEFka3", "rtsRj", "setPayerAccRefId", "nhkrxQ", "ivfTYNl", "setData", "gzG2nSGx", "qLLw0g", "setMerchantId", "aunfN", "eImdmIyv", "setTxnSubType", "lxTJQA", "uTIfLNK0", "setOnusMerchant", "c7YX1WU9", "getAccountType", "setAccountType", "unpHX", "getSenderInstrumentMaskedAccNo", "setSenderInstrumentMaskedAccNo", "jac3rpKK", "getSenderInstrumentIfsc", "setSenderInstrumentIfsc", "egwiL", "getSenderInstrumentUrl", "setSenderInstrumentUrl", "hPPIn", "getReceiverImgUrl", "setReceiverImgUrl", "tEbMphw", "aXYSYCVY", "setBioAuthCred", "vzUOf", "eTQUrp", "setUmn", "tsE7SX", "osx7Pl0E", "setDelegationType", "rNBr2J6", "oZ7qYn", "setGlobalAddressType", "gWHlGdCk", "Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;", "zDWsfFRp", "()Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;", "setContextualPaymentReqDetails", "(Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonPayDataModel implements Parcelable {
    public static final Parcelable.Creator<CommonPayDataModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    @SerializedName("txnSubType")
    private String txnSubType;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    @SerializedName("payeeMcc")
    private String payeeMcc;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    @SerializedName("refId")
    private String refId;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    @SerializedName("note")
    private String note;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    @SerializedName("payerName")
    private String payerName;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    @SerializedName("senderInstrumentUrl")
    private String senderInstrumentUrl;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    @SerializedName("payeeVa")
    private String payeeVa;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    @SerializedName("contextualPaymentReqDetails")
    private ContextualPaymentReqDetails contextualPaymentReqDetails;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    @SerializedName("txnId")
    private String txnId;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    @SerializedName("receiverImgUrl")
    private String receiverImgUrl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    @SerializedName("payeeMobileNo")
    private String payeeMobileNo;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    @SerializedName("senderInstrumentIfsc")
    private String senderInstrumentIfsc;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    @SerializedName("payerAccRefId")
    private String payerAccRefId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    @SerializedName("purpose")
    private String purpose;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    @SerializedName("onusMerchant")
    private String onusMerchant;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    @SerializedName("data")
    private String data;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    @SerializedName("channelCode")
    private String channelCode;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    @SerializedName("payeeName")
    private String payeeName;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    @SerializedName("extendedInfo")
    private HashMap<String, String> extendedInfo;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    @SerializedName("globalAddressType")
    private String globalAddressType;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    @SerializedName("txnType")
    private String txnType;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    @SerializedName("bioAuthCred")
    private String bioAuthCred;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    @SerializedName("delegationType")
    private String delegationType;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    @SerializedName("senderInstrumentMaskedAccNo")
    private String senderInstrumentMaskedAccNo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    @SerializedName("mPin")
    private String mPin;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    @SerializedName("payerVa")
    private String payerVa;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    @SerializedName("umn")
    private String umn;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    @SerializedName("payerMobileNumber")
    private String payerMobileNumber;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    @SerializedName(CJRQRScanResultModel.KEY_PAYEE_TYPE)
    private String payeeType;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    @SerializedName("initiationMode")
    private String initiationMode;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    @SerializedName("riskDeviceId")
    private String riskDeviceId;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    @SerializedName("amount")
    private String amount;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CommonPayDataModel[] newArray(int i10) {
            return new CommonPayDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CommonPayDataModel createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i10 = parcel.readInt();
                map = new HashMap(i10);
                int i11 = 0;
                while (i11 != i10) {
                    map.put(parcel.readString(), parcel.readString());
                    i11++;
                    i10 = i10;
                }
            }
            return new CommonPayDataModel(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, map, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ContextualPaymentReqDetails.CREATOR.createFromParcel(parcel));
        }
    }

    public CommonPayDataModel(String channelCode, String str, String txnId, String riskDeviceId, String payerMobileNumber, String payeeVa, String payerVa, String payeeName, String payerName, String str2, String amount, String str3, String str4, String payeeType, String str5, String txnType, String initiationMode, String str6, HashMap map, String payerAccRefId, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, ContextualPaymentReqDetails contextualPaymentReqDetails) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(riskDeviceId, "riskDeviceId");
        Intrinsics.checkNotNullParameter(payerMobileNumber, "payerMobileNumber");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeType, "payeeType");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        Intrinsics.checkNotNullParameter(payerAccRefId, "payerAccRefId");
        this.channelCode = channelCode;
        this.mPin = str;
        this.txnId = txnId;
        this.riskDeviceId = riskDeviceId;
        this.payerMobileNumber = payerMobileNumber;
        this.payeeVa = payeeVa;
        this.payerVa = payerVa;
        this.payeeName = payeeName;
        this.payerName = payerName;
        this.payeeMobileNo = str2;
        this.amount = amount;
        this.note = str3;
        this.payeeMcc = str4;
        this.payeeType = payeeType;
        this.refId = str5;
        this.txnType = txnType;
        this.initiationMode = initiationMode;
        this.purpose = str6;
        this.extendedInfo = map;
        this.payerAccRefId = payerAccRefId;
        this.data = str7;
        this.merchantId = str8;
        this.txnSubType = str9;
        this.onusMerchant = str10;
        this.accountType = str11;
        this.senderInstrumentMaskedAccNo = str12;
        this.senderInstrumentIfsc = str13;
        this.senderInstrumentUrl = str14;
        this.receiverImgUrl = str15;
        this.bioAuthCred = str16;
        this.umn = str17;
        this.delegationType = str18;
        this.globalAddressType = str19;
        this.contextualPaymentReqDetails = contextualPaymentReqDetails;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getBioAuthCred() {
        return this.bioAuthCred;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final HashMap getExtendedInfo() {
        return this.extendedInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final String getTxnSubType() {
        return this.txnSubType;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonPayDataModel)) {
            return false;
        }
        CommonPayDataModel commonPayDataModel = (CommonPayDataModel) other;
        return Intrinsics.areEqual(this.channelCode, commonPayDataModel.channelCode) && Intrinsics.areEqual(this.mPin, commonPayDataModel.mPin) && Intrinsics.areEqual(this.txnId, commonPayDataModel.txnId) && Intrinsics.areEqual(this.riskDeviceId, commonPayDataModel.riskDeviceId) && Intrinsics.areEqual(this.payerMobileNumber, commonPayDataModel.payerMobileNumber) && Intrinsics.areEqual(this.payeeVa, commonPayDataModel.payeeVa) && Intrinsics.areEqual(this.payerVa, commonPayDataModel.payerVa) && Intrinsics.areEqual(this.payeeName, commonPayDataModel.payeeName) && Intrinsics.areEqual(this.payerName, commonPayDataModel.payerName) && Intrinsics.areEqual(this.payeeMobileNo, commonPayDataModel.payeeMobileNo) && Intrinsics.areEqual(this.amount, commonPayDataModel.amount) && Intrinsics.areEqual(this.note, commonPayDataModel.note) && Intrinsics.areEqual(this.payeeMcc, commonPayDataModel.payeeMcc) && Intrinsics.areEqual(this.payeeType, commonPayDataModel.payeeType) && Intrinsics.areEqual(this.refId, commonPayDataModel.refId) && Intrinsics.areEqual(this.txnType, commonPayDataModel.txnType) && Intrinsics.areEqual(this.initiationMode, commonPayDataModel.initiationMode) && Intrinsics.areEqual(this.purpose, commonPayDataModel.purpose) && Intrinsics.areEqual(this.extendedInfo, commonPayDataModel.extendedInfo) && Intrinsics.areEqual(this.payerAccRefId, commonPayDataModel.payerAccRefId) && Intrinsics.areEqual(this.data, commonPayDataModel.data) && Intrinsics.areEqual(this.merchantId, commonPayDataModel.merchantId) && Intrinsics.areEqual(this.txnSubType, commonPayDataModel.txnSubType) && Intrinsics.areEqual(this.onusMerchant, commonPayDataModel.onusMerchant) && Intrinsics.areEqual(this.accountType, commonPayDataModel.accountType) && Intrinsics.areEqual(this.senderInstrumentMaskedAccNo, commonPayDataModel.senderInstrumentMaskedAccNo) && Intrinsics.areEqual(this.senderInstrumentIfsc, commonPayDataModel.senderInstrumentIfsc) && Intrinsics.areEqual(this.senderInstrumentUrl, commonPayDataModel.senderInstrumentUrl) && Intrinsics.areEqual(this.receiverImgUrl, commonPayDataModel.receiverImgUrl) && Intrinsics.areEqual(this.bioAuthCred, commonPayDataModel.bioAuthCred) && Intrinsics.areEqual(this.umn, commonPayDataModel.umn) && Intrinsics.areEqual(this.delegationType, commonPayDataModel.delegationType) && Intrinsics.areEqual(this.globalAddressType, commonPayDataModel.globalAddressType) && Intrinsics.areEqual(this.contextualPaymentReqDetails, commonPayDataModel.contextualPaymentReqDetails);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public int hashCode() {
        int iHashCode = this.channelCode.hashCode() * 31;
        String str = this.mPin;
        int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.txnId.hashCode()) * 31) + this.riskDeviceId.hashCode()) * 31) + this.payerMobileNumber.hashCode()) * 31) + this.payeeVa.hashCode()) * 31) + this.payerVa.hashCode()) * 31) + this.payeeName.hashCode()) * 31) + this.payerName.hashCode()) * 31;
        String str2 = this.payeeMobileNo;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.amount.hashCode()) * 31;
        String str3 = this.note;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payeeMcc;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.payeeType.hashCode()) * 31;
        String str5 = this.refId;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.txnType.hashCode()) * 31) + this.initiationMode.hashCode()) * 31;
        String str6 = this.purpose;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        int iHashCode8 = (((iHashCode7 + (map == null ? 0 : map.hashCode())) * 31) + this.payerAccRefId.hashCode()) * 31;
        String str7 = this.data;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.merchantId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnSubType;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.onusMerchant;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.accountType;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.senderInstrumentMaskedAccNo;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.senderInstrumentIfsc;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.senderInstrumentUrl;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.receiverImgUrl;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.bioAuthCred;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.umn;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.delegationType;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.globalAddressType;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        ContextualPaymentReqDetails contextualPaymentReqDetails = this.contextualPaymentReqDetails;
        return iHashCode21 + (contextualPaymentReqDetails != null ? contextualPaymentReqDetails.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getPayeeVa() {
        return this.payeeVa;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final String getPayerVa() {
        return this.payerVa;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getGlobalAddressType() {
        return this.globalAddressType;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getDelegationType() {
        return this.delegationType;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getPayerAccRefId() {
        return this.payerAccRefId;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getOnusMerchant() {
        return this.onusMerchant;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.channelCode);
        dest.writeString(this.mPin);
        dest.writeString(this.txnId);
        dest.writeString(this.riskDeviceId);
        dest.writeString(this.payerMobileNumber);
        dest.writeString(this.payeeVa);
        dest.writeString(this.payerVa);
        dest.writeString(this.payeeName);
        dest.writeString(this.payerName);
        dest.writeString(this.payeeMobileNo);
        dest.writeString(this.amount);
        dest.writeString(this.note);
        dest.writeString(this.payeeMcc);
        dest.writeString(this.payeeType);
        dest.writeString(this.refId);
        dest.writeString(this.txnType);
        dest.writeString(this.initiationMode);
        dest.writeString(this.purpose);
        HashMap<String, String> map = this.extendedInfo;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.payerAccRefId);
        dest.writeString(this.data);
        dest.writeString(this.merchantId);
        dest.writeString(this.txnSubType);
        dest.writeString(this.onusMerchant);
        dest.writeString(this.accountType);
        dest.writeString(this.senderInstrumentMaskedAccNo);
        dest.writeString(this.senderInstrumentIfsc);
        dest.writeString(this.senderInstrumentUrl);
        dest.writeString(this.receiverImgUrl);
        dest.writeString(this.bioAuthCred);
        dest.writeString(this.umn);
        dest.writeString(this.delegationType);
        dest.writeString(this.globalAddressType);
        ContextualPaymentReqDetails contextualPaymentReqDetails = this.contextualPaymentReqDetails;
        if (contextualPaymentReqDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            contextualPaymentReqDetails.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final ContextualPaymentReqDetails getContextualPaymentReqDetails() {
        return this.contextualPaymentReqDetails;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getMPin() {
        return this.mPin;
    }

    public String toString() {
        return "CommonPayDataModel(channelCode=" + this.channelCode + ", mPin=" + this.mPin + ", txnId=" + this.txnId + ", riskDeviceId=" + this.riskDeviceId + ", payerMobileNumber=" + this.payerMobileNumber + ", payeeVa=" + this.payeeVa + ", payerVa=" + this.payerVa + ", payeeName=" + this.payeeName + ", payerName=" + this.payerName + ", payeeMobileNo=" + this.payeeMobileNo + ", amount=" + this.amount + ", note=" + this.note + ", payeeMcc=" + this.payeeMcc + ", payeeType=" + this.payeeType + ", refId=" + this.refId + ", txnType=" + this.txnType + ", initiationMode=" + this.initiationMode + ", purpose=" + this.purpose + ", extendedInfo=" + this.extendedInfo + ", payerAccRefId=" + this.payerAccRefId + ", data=" + this.data + ", merchantId=" + this.merchantId + ", txnSubType=" + this.txnSubType + ", onusMerchant=" + this.onusMerchant + ", accountType=" + this.accountType + ", senderInstrumentMaskedAccNo=" + this.senderInstrumentMaskedAccNo + ", senderInstrumentIfsc=" + this.senderInstrumentIfsc + ", senderInstrumentUrl=" + this.senderInstrumentUrl + ", receiverImgUrl=" + this.receiverImgUrl + ", bioAuthCred=" + this.bioAuthCred + ", umn=" + this.umn + ", delegationType=" + this.delegationType + LwAUqfUpxBRxY.vjHQ + this.globalAddressType + ", contextualPaymentReqDetails=" + this.contextualPaymentReqDetails + ")";
    }

    public /* synthetic */ CommonPayDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, HashMap map, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, ContextualPaymentReqDetails contextualPaymentReqDetails, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, str16, str17, (131072 & i10) != 0 ? null : str18, (262144 & i10) != 0 ? null : map, str19, (1048576 & i10) != 0 ? null : str20, (2097152 & i10) != 0 ? null : str21, (4194304 & i10) != 0 ? null : str22, (8388608 & i10) != 0 ? null : str23, (16777216 & i10) != 0 ? null : str24, (33554432 & i10) != 0 ? null : str25, (67108864 & i10) != 0 ? null : str26, (134217728 & i10) != 0 ? null : str27, (268435456 & i10) != 0 ? null : str28, (536870912 & i10) != 0 ? null : str29, (1073741824 & i10) != 0 ? null : str30, (i10 & Integer.MIN_VALUE) != 0 ? null : str31, (i11 & 1) != 0 ? null : str32, (i11 & 2) != 0 ? null : contextualPaymentReqDetails);
    }
}
