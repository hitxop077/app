package net.one97.paytm.upi;

import Mj.UpiLrnDetails;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: net.one97.paytm.upi.UjGBKKw, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012&\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001a\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010#J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010#J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010#J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010#J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010#J0\u00109\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001aHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010#J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010#J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010#J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010#Jæ\u0002\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022(\b\u0002\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bA\u0010#J\u0010\u0010C\u001a\u00020BHÖ\u0001¢\u0006\u0004\bC\u0010DJ\u001a\u0010H\u001a\u00020G2\b\u0010F\u001a\u0004\u0018\u00010EHÖ\u0003¢\u0006\u0004\bH\u0010IR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010#\"\u0004\bL\u0010MR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010J\u001a\u0004\bN\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bO\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010J\u001a\u0004\bP\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010J\u001a\u0004\bQ\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010J\u001a\u0004\bR\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010S\u001a\u0004\bT\u0010*R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bU\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bV\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bW\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bX\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bY\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010J\u001a\u0004\bZ\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\b[\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\b\\\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\b]\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010J\u001a\u0004\b^\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\b_\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010J\u001a\u0004\b`\u0010#R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010J\u001a\u0004\ba\u0010#R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010J\u001a\u0004\bb\u0010#R:\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010c\u001a\u0004\bd\u0010:R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010J\u001a\u0004\be\u0010#R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bf\u0010#R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010J\u001a\u0004\bg\u0010#R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010J\u001a\u0004\bh\u0010#¨\u0006i"}, d2 = {"Lnet/one97/paytm/upi/UjGBKKw;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "txnId", "amount", "txnType", "payMode", SDKConstants.PAYER_VPA, "payerMobileNo", "LMj/Bv3FS;", SDKConstants.LRN_BLOCK, "payeeName", SDKConstants.PAYEE_VPA, "payeeMobileNo", CJRQRScanResultModel.KEY_PAYEE_TYPE, "payeeMcc", "note", "initiationMode", "data", "merchantTxnId", "merchantOrderId", SDKConstants.KEY_MERCHANT_ID, "refId", "liteBalance", "purpose", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "onusMerchant", "channelCode", "pspName", "checkStatusPolling", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/Bv3FS;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()LMj/Bv3FS;", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "()Ljava/util/HashMap;", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/Bv3FS;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/upi/UjGBKKw;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTxnId", "setTxnId", "(Ljava/lang/String;)V", "getAmount", "getTxnType", "getPayMode", "getPayerVpa", "getPayerMobileNo", "LMj/Bv3FS;", "getLrnBlock", "getPayeeName", "getPayeeVpa", "getPayeeMobileNo", "getPayeeType", "getPayeeMcc", "getNote", "getInitiationMode", "getData", "getMerchantTxnId", "getMerchantOrderId", "getMerchantId", "getRefId", "getLiteBalance", "getPurpose", "Ljava/util/HashMap;", "getExtendedInfo", "getOnusMerchant", "getChannelCode", "getPspName", "getCheckStatusPolling", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiLiteTxnBridgeData implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("channelCode")
    private final String channelCode;

    @SerializedName("checkStatusPolling")
    private final String checkStatusPolling;

    @SerializedName("data")
    private final String data;

    @SerializedName("extendedInfo")
    private final HashMap<String, String> extendedInfo;

    @SerializedName("initiationMode")
    private final String initiationMode;

    @SerializedName("liteBalance")
    private final String liteBalance;

    @SerializedName(SDKConstants.LRN_BLOCK)
    private final UpiLrnDetails lrnBlock;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private final String merchantId;

    @SerializedName("merchantOrderId")
    private final String merchantOrderId;

    @SerializedName("merchantTxnId")
    private final String merchantTxnId;

    @SerializedName("note")
    private final String note;

    @SerializedName("onusMerchant")
    private final String onusMerchant;

    @SerializedName("payMode")
    private final String payMode;

    @SerializedName("payeeMcc")
    private final String payeeMcc;

    @SerializedName("payeeMobileNo")
    private final String payeeMobileNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName(CJRQRScanResultModel.KEY_PAYEE_TYPE)
    private final String payeeType;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName("payerMobileNo")
    private final String payerMobileNo;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("pspName")
    private final String pspName;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("refId")
    private final String refId;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnType")
    private final String txnType;

    public UpiLiteTxnBridgeData(String str, String str2, String str3, String str4, String str5, String str6, UpiLrnDetails upiLrnDetails, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, HashMap<String, String> map, String str21, String str22, String str23, String str24) {
        this.txnId = str;
        this.amount = str2;
        this.txnType = str3;
        this.payMode = str4;
        this.payerVpa = str5;
        this.payerMobileNo = str6;
        this.lrnBlock = upiLrnDetails;
        this.payeeName = str7;
        this.payeeVpa = str8;
        this.payeeMobileNo = str9;
        this.payeeType = str10;
        this.payeeMcc = str11;
        this.note = str12;
        this.initiationMode = str13;
        this.data = str14;
        this.merchantTxnId = str15;
        this.merchantOrderId = str16;
        this.merchantId = str17;
        this.refId = str18;
        this.liteBalance = str19;
        this.purpose = str20;
        this.extendedInfo = map;
        this.onusMerchant = str21;
        this.channelCode = str22;
        this.pspName = str23;
        this.checkStatusPolling = str24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiLiteTxnBridgeData copy$default(UpiLiteTxnBridgeData upiLiteTxnBridgeData, String str, String str2, String str3, String str4, String str5, String str6, UpiLrnDetails upiLrnDetails, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, HashMap map, String str21, String str22, String str23, String str24, int i10, Object obj) {
        String str25;
        String str26;
        String str27 = (i10 & 1) != 0 ? upiLiteTxnBridgeData.txnId : str;
        String str28 = (i10 & 2) != 0 ? upiLiteTxnBridgeData.amount : str2;
        String str29 = (i10 & 4) != 0 ? upiLiteTxnBridgeData.txnType : str3;
        String str30 = (i10 & 8) != 0 ? upiLiteTxnBridgeData.payMode : str4;
        String str31 = (i10 & 16) != 0 ? upiLiteTxnBridgeData.payerVpa : str5;
        String str32 = (i10 & 32) != 0 ? upiLiteTxnBridgeData.payerMobileNo : str6;
        UpiLrnDetails upiLrnDetails2 = (i10 & 64) != 0 ? upiLiteTxnBridgeData.lrnBlock : upiLrnDetails;
        String str33 = (i10 & 128) != 0 ? upiLiteTxnBridgeData.payeeName : str7;
        String str34 = (i10 & 256) != 0 ? upiLiteTxnBridgeData.payeeVpa : str8;
        String str35 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? upiLiteTxnBridgeData.payeeMobileNo : str9;
        String str36 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? upiLiteTxnBridgeData.payeeType : str10;
        String str37 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? upiLiteTxnBridgeData.payeeMcc : str11;
        String str38 = (i10 & 4096) != 0 ? upiLiteTxnBridgeData.note : str12;
        String str39 = (i10 & 8192) != 0 ? upiLiteTxnBridgeData.initiationMode : str13;
        String str40 = str27;
        String str41 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? upiLiteTxnBridgeData.data : str14;
        String str42 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? upiLiteTxnBridgeData.merchantTxnId : str15;
        String str43 = (i10 & 65536) != 0 ? upiLiteTxnBridgeData.merchantOrderId : str16;
        String str44 = (i10 & 131072) != 0 ? upiLiteTxnBridgeData.merchantId : str17;
        String str45 = (i10 & 262144) != 0 ? upiLiteTxnBridgeData.refId : str18;
        String str46 = (i10 & 524288) != 0 ? upiLiteTxnBridgeData.liteBalance : str19;
        String str47 = (i10 & 1048576) != 0 ? upiLiteTxnBridgeData.purpose : str20;
        HashMap map2 = (i10 & 2097152) != 0 ? upiLiteTxnBridgeData.extendedInfo : map;
        String str48 = (i10 & 4194304) != 0 ? upiLiteTxnBridgeData.onusMerchant : str21;
        String str49 = (i10 & 8388608) != 0 ? upiLiteTxnBridgeData.channelCode : str22;
        String str50 = (i10 & 16777216) != 0 ? upiLiteTxnBridgeData.pspName : str23;
        if ((i10 & 33554432) != 0) {
            str26 = str50;
            str25 = upiLiteTxnBridgeData.checkStatusPolling;
        } else {
            str25 = str24;
            str26 = str50;
        }
        return upiLiteTxnBridgeData.copy(str40, str28, str29, str30, str31, str32, upiLrnDetails2, str33, str34, str35, str36, str37, str38, str39, str41, str42, str43, str44, str45, str46, str47, map2, str48, str49, str26, str25);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMerchantTxnId() {
        return this.merchantTxnId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getLiteBalance() {
        return this.liteBalance;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    public final HashMap<String, String> component22() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getOnusMerchant() {
        return this.onusMerchant;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getCheckStatusPolling() {
        return this.checkStatusPolling;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UpiLrnDetails getLrnBlock() {
        return this.lrnBlock;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final UpiLiteTxnBridgeData copy(String txnId, String amount, String txnType, String payMode, String payerVpa, String payerMobileNo, UpiLrnDetails lrnBlock, String payeeName, String payeeVpa, String payeeMobileNo, String payeeType, String payeeMcc, String note, String initiationMode, String data, String merchantTxnId, String merchantOrderId, String merchantId, String refId, String liteBalance, String purpose, HashMap<String, String> extendedInfo, String onusMerchant, String channelCode, String pspName, String checkStatusPolling) {
        return new UpiLiteTxnBridgeData(txnId, amount, txnType, payMode, payerVpa, payerMobileNo, lrnBlock, payeeName, payeeVpa, payeeMobileNo, payeeType, payeeMcc, note, initiationMode, data, merchantTxnId, merchantOrderId, merchantId, refId, liteBalance, purpose, extendedInfo, onusMerchant, channelCode, pspName, checkStatusPolling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiLiteTxnBridgeData)) {
            return false;
        }
        UpiLiteTxnBridgeData upiLiteTxnBridgeData = (UpiLiteTxnBridgeData) other;
        return Intrinsics.areEqual(this.txnId, upiLiteTxnBridgeData.txnId) && Intrinsics.areEqual(this.amount, upiLiteTxnBridgeData.amount) && Intrinsics.areEqual(this.txnType, upiLiteTxnBridgeData.txnType) && Intrinsics.areEqual(this.payMode, upiLiteTxnBridgeData.payMode) && Intrinsics.areEqual(this.payerVpa, upiLiteTxnBridgeData.payerVpa) && Intrinsics.areEqual(this.payerMobileNo, upiLiteTxnBridgeData.payerMobileNo) && Intrinsics.areEqual(this.lrnBlock, upiLiteTxnBridgeData.lrnBlock) && Intrinsics.areEqual(this.payeeName, upiLiteTxnBridgeData.payeeName) && Intrinsics.areEqual(this.payeeVpa, upiLiteTxnBridgeData.payeeVpa) && Intrinsics.areEqual(this.payeeMobileNo, upiLiteTxnBridgeData.payeeMobileNo) && Intrinsics.areEqual(this.payeeType, upiLiteTxnBridgeData.payeeType) && Intrinsics.areEqual(this.payeeMcc, upiLiteTxnBridgeData.payeeMcc) && Intrinsics.areEqual(this.note, upiLiteTxnBridgeData.note) && Intrinsics.areEqual(this.initiationMode, upiLiteTxnBridgeData.initiationMode) && Intrinsics.areEqual(this.data, upiLiteTxnBridgeData.data) && Intrinsics.areEqual(this.merchantTxnId, upiLiteTxnBridgeData.merchantTxnId) && Intrinsics.areEqual(this.merchantOrderId, upiLiteTxnBridgeData.merchantOrderId) && Intrinsics.areEqual(this.merchantId, upiLiteTxnBridgeData.merchantId) && Intrinsics.areEqual(this.refId, upiLiteTxnBridgeData.refId) && Intrinsics.areEqual(this.liteBalance, upiLiteTxnBridgeData.liteBalance) && Intrinsics.areEqual(this.purpose, upiLiteTxnBridgeData.purpose) && Intrinsics.areEqual(this.extendedInfo, upiLiteTxnBridgeData.extendedInfo) && Intrinsics.areEqual(this.onusMerchant, upiLiteTxnBridgeData.onusMerchant) && Intrinsics.areEqual(this.channelCode, upiLiteTxnBridgeData.channelCode) && Intrinsics.areEqual(this.pspName, upiLiteTxnBridgeData.pspName) && Intrinsics.areEqual(this.checkStatusPolling, upiLiteTxnBridgeData.checkStatusPolling);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getCheckStatusPolling() {
        return this.checkStatusPolling;
    }

    public final String getData() {
        return this.data;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final String getLiteBalance() {
        return this.liteBalance;
    }

    public final UpiLrnDetails getLrnBlock() {
        return this.lrnBlock;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    public final String getMerchantTxnId() {
        return this.merchantTxnId;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getOnusMerchant() {
        return this.onusMerchant;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeType() {
        return this.payeeType;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public int hashCode() {
        String str = this.txnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.amount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.txnType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payMode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payerVpa;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payerMobileNo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UpiLrnDetails upiLrnDetails = this.lrnBlock;
        int iHashCode7 = (iHashCode6 + (upiLrnDetails == null ? 0 : upiLrnDetails.hashCode())) * 31;
        String str7 = this.payeeName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payeeVpa;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payeeMobileNo;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.payeeType;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.payeeMcc;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.note;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.initiationMode;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.data;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.merchantTxnId;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.merchantOrderId;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.merchantId;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.refId;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.liteBalance;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.purpose;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        int iHashCode22 = (iHashCode21 + (map == null ? 0 : map.hashCode())) * 31;
        String str21 = this.onusMerchant;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.channelCode;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.pspName;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.checkStatusPolling;
        return iHashCode25 + (str24 != null ? str24.hashCode() : 0);
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public String toString() {
        return "UpiLiteTxnBridgeData(txnId=" + this.txnId + ", amount=" + this.amount + ", txnType=" + this.txnType + ", payMode=" + this.payMode + ", payerVpa=" + this.payerVpa + ", payerMobileNo=" + this.payerMobileNo + ", lrnBlock=" + this.lrnBlock + ", payeeName=" + this.payeeName + ", payeeVpa=" + this.payeeVpa + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeType=" + this.payeeType + ", payeeMcc=" + this.payeeMcc + ", note=" + this.note + ", initiationMode=" + this.initiationMode + ", data=" + this.data + ", merchantTxnId=" + this.merchantTxnId + ", merchantOrderId=" + this.merchantOrderId + ", merchantId=" + this.merchantId + ", refId=" + this.refId + ", liteBalance=" + this.liteBalance + ", purpose=" + this.purpose + ", extendedInfo=" + this.extendedInfo + ", onusMerchant=" + this.onusMerchant + ", channelCode=" + this.channelCode + ", pspName=" + this.pspName + ", checkStatusPolling=" + this.checkStatusPolling + ")";
    }
}
