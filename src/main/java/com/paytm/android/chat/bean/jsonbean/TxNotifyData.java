package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.data.models.messages.IMpOqqn;
import com.paytm.android.chat.utils.NUIvmoc;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.MTChatResponse;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.VVpVRy, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u0000 m2\u00020\u0001:\u0001nBÉ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010%J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010%J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010%J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010%J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010%J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010%J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010%J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010%J\u0012\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010%J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010%J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010%J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010%J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010%J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010%J\u0012\u0010:\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b<\u0010;J\u0012\u0010=\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010%J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010%J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010%J\u0012\u0010B\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bB\u0010>J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010%JÚ\u0002\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bF\u0010%J\u0010\u0010G\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010K\u001a\u00020\u001b2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bK\u0010LR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010M\u001a\u0004\bN\u0010%\"\u0004\bO\u0010PR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010M\u001a\u0004\bQ\u0010%R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010M\u001a\u0004\bR\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010M\u001a\u0004\bS\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010M\u001a\u0004\bT\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010M\u001a\u0004\bU\u0010%R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010M\u001a\u0004\bV\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010M\u001a\u0004\bW\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010M\u001a\u0004\bX\u0010%R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010M\u001a\u0004\bY\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bZ\u0010%R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010M\u001a\u0004\b[\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010M\u001a\u0004\b\\\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010]\u001a\u0004\b^\u00103R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010M\u001a\u0004\b_\u0010%R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010M\u001a\u0004\b`\u0010%R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010M\u001a\u0004\ba\u0010%R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010M\u001a\u0004\bb\u0010%R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010M\u001a\u0004\bc\u0010%R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010M\u001a\u0004\bd\u0010%R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010e\u001a\u0004\bf\u0010;R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010e\u001a\u0004\bg\u0010;R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010h\u001a\u0004\b\u001c\u0010>R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010M\u001a\u0004\bi\u0010%R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010M\u001a\u0004\bj\u0010%R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010M\u001a\u0004\bk\u0010%R\u001c\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010h\u001a\u0004\b \u0010>R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010M\u001a\u0004\bl\u0010%¨\u0006o"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/VVpVRy;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "status", "txnId", "rrn", "amount", "txnDate", "type", "note", "channel", "deeplinkUrl", "paymentMode", "orderId", "message", "flowType", "LEg/MY3jR;", "themeData", "payerName", SDKConstants.PAYER_VPA, SDKConstants.PAYEE_VPA, "errorMsg", p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, "pgTxnId", "", "repeatCTA", "p2mFlowType", "", "isPaytmMerchant", "payeeIfsc", "payeeMcc", "subPaymentMode", "isDebitApiFailed", "feReportedReceiverVpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()LEg/MY3jR;", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "()Ljava/lang/Integer;", "component22", "component23", "()Ljava/lang/Boolean;", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/paytm/android/chat/bean/jsonbean/VVpVRy;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getTxnId", "getRrn", "getAmount", "getTxnDate", "getType", "getNote", "getChannel", "getDeeplinkUrl", "getPaymentMode", "getOrderId", "getMessage", "getFlowType", "LEg/MY3jR;", "getThemeData", "getPayerName", "getPayerVpa", "getPayeeVpa", "getErrorMsg", "getExpiryDate", "getPgTxnId", "Ljava/lang/Integer;", "getRepeatCTA", "getP2mFlowType", "Ljava/lang/Boolean;", "getPayeeIfsc", "getPayeeMcc", "getSubPaymentMode", "getFeReportedReceiverVpa", "Companion", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxNotifyData implements IJRDataModel {
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String PAYMENT_STATUS_FAILURE = "FAILURE";
    public static final String PAYMENT_STATUS_PENDING = "PENDING";
    public static final String PAYMENT_STATUS_SUCCESS = "SUCCESS";
    public static final String PAYMENT_STATUS_TXN_FAILURE = "TXN_FAILURE";
    public static final String PAYMENT_STATUS_TXN_PENDING = "TXN_PENDING";
    public static final String PAYMENT_STATUS_TXN_SUCCESS = "TXN_SUCCESS";
    public static final String PAYMENT_STATUS_UNKNOWN = "PENDING";
    public static final String UPI_STATUS_CANCELLED = "CANCELLED";
    public static final String UPI_STATUS_DECLINED = "DECLINED";
    public static final String UPI_STATUS_EXPIRED = "EXPIRED";
    public static final String UPI_STATUS_MARK_AS_SPAM = "MARK_AS_SPAM";
    public static final String UPI_STATUS_UPI_REQUESTED = "UPI_REQUESTED";

    @SerializedName("amount")
    private final String amount;

    @SerializedName("channel")
    private final String channel;

    @SerializedName("deeplinkUrl")
    private final String deeplinkUrl;

    @SerializedName("errorMsg")
    private final String errorMsg;

    @SerializedName(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private final String expiryDate;

    @SerializedName("feReportedReceiverVpa")
    private final String feReportedReceiverVpa;

    @SerializedName("flowType")
    private final String flowType;

    @SerializedName("isDebitApiFailed")
    private final Boolean isDebitApiFailed;

    @SerializedName("isPaytmMerchant")
    private final Boolean isPaytmMerchant;

    @SerializedName("message")
    private final String message;

    @SerializedName("note")
    private final String note;

    @SerializedName("orderId")
    private final String orderId;

    @SerializedName("p2mFlowType")
    private final Integer p2mFlowType;

    @SerializedName("payeeIfsc")
    private final String payeeIfsc;

    @SerializedName("payeeMcc")
    private final String payeeMcc;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName("payerName")
    private final String payerName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("paymentMode")
    private final String paymentMode;

    @SerializedName("pgTxnId")
    private final String pgTxnId;

    @SerializedName("repeatCTA")
    private final Integer repeatCTA;

    @SerializedName("rrn")
    private final String rrn;

    @SerializedName("status")
    private String status;

    @SerializedName("subPaymentMode")
    private final String subPaymentMode;

    @SerializedName("themeData")
    private final Eg.MY3jR themeData;

    @SerializedName("txnDate")
    private final String txnDate;

    @SerializedName("txnId")
    private final String txnId;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.VVpVRy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0923MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[CtaType.values().length];
                try {
                    iArr[CtaType.UPI_CANCEL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CtaType.UPI_MARK_AS_SPAM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CtaType.UPI_DECLINE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TxNotifyData aXYSYCVY(String channelUrl, IMpOqqn data) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(data, "data");
            String strOsx7Pl0E = NUIvmoc.osx7Pl0E("yyyy-MM-dd HH:mm:ss");
            String strEszJ2B0a = data.eszJ2B0a();
            String strRjljd6i = data.rjljd6i();
            String strELbhX59K = data.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            return new TxNotifyData("EXPIRED", strRjljd6i, null, strEszJ2B0a, strOsx7Pl0E, null, strELbhX59K, channelUrl, null, "PAY", null, "", null, null, null, null, null, null, data.aXYSYCVY(), null, null, null, null, null, null, null, null, null, 268170532, null);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:15:0x0036  */
        /* JADX WARN: Code duplicated, block: B:19:0x003f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0046  */
        public final TxNotifyData eLbhX59K(String str, MTSDKPostPaymentResponse response) {
            String str2;
            Intrinsics.checkNotNullParameter(response, "response");
            String strRjljd6i = com.paytm.android.chat.Bv3FS.rjljd6i(response);
            switch (strRjljd6i.hashCode()) {
                case -1882253182:
                    strRjljd6i.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING);
                    str2 = "PENDING";
                    break;
                case -1149187101:
                    if (!strRjljd6i.equals("SUCCESS")) {
                        str2 = "PENDING";
                    } else {
                        str2 = "SUCCESS";
                    }
                    break;
                case -368591510:
                    if (!strRjljd6i.equals("FAILURE")) {
                        str2 = "PENDING";
                    } else {
                        str2 = "FAILURE";
                    }
                    break;
                case 35394935:
                    strRjljd6i.equals("PENDING");
                    str2 = "PENDING";
                    break;
                case 1228132078:
                    if (!strRjljd6i.equals("TXN_SUCCESS")) {
                        str2 = "PENDING";
                    } else {
                        str2 = "SUCCESS";
                    }
                    break;
                case 2008727669:
                    if (!strRjljd6i.equals("TXN_FAILURE")) {
                        str2 = "PENDING";
                    } else {
                        str2 = "FAILURE";
                    }
                    break;
                default:
                    str2 = "PENDING";
                    break;
            }
            String strOZ7qYn = NUIvmoc.oZ7qYn(response.getTransactionTime(), "yyyy-MM-dd HH:mm:ss");
            String amount = response.getAmount();
            String referenceNumber = response.getReferenceNumber();
            String uniqueKey = response.getUniqueKey();
            String pgTxnId = response.getPgTxnId();
            Integer repeatCTA = response.getRepeatCTA();
            String paymentMode = response.getPaymentMode();
            String comment = response.getComment();
            if (comment == null) {
                comment = "";
            }
            String str3 = comment;
            String flowType = response.getFlowType();
            Integer p2mFlowType = response.getP2mFlowType();
            boolean zIsPaytmMerchant = response.isPaytmMerchant();
            Eg.MY3jR themeData = response.getThemeData();
            String errorMessage = response.getErrorMessage();
            String payeeIfsc = response.getPayeeIfsc();
            String payeeMcc = response.getPayeeMcc();
            String payeeVpa = response.getPayeeVpa();
            return new TxNotifyData(str2, uniqueKey, referenceNumber, amount, strOZ7qYn, "PAY", str3, str, null, paymentMode, null, "", flowType, themeData, null, null, null, errorMessage, null, pgTxnId, repeatCTA, p2mFlowType, Boolean.valueOf(zIsPaytmMerchant), payeeIfsc, payeeMcc, response.getSubPaymentMode(), Boolean.valueOf(response.isDebitApiFailed()), payeeVpa, 378112, null);
        }

        public final TxNotifyData eszJ2B0a(String channelUrl, com.paytm.android.chat.data.models.messages.Lx1jI data) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(data, "data");
            String strOsx7Pl0E = NUIvmoc.osx7Pl0E("yyyy-MM-dd HH:mm:ss");
            String amount = data.getAmount();
            String txnId = data.getTxnId();
            String note = data.getNote();
            if (note == null) {
                note = "";
            }
            return new TxNotifyData("EXPIRED", txnId, null, amount, strOsx7Pl0E, null, note, channelUrl, null, "PAY", null, "", null, null, null, null, null, null, data.getExpireOn(), null, null, null, null, null, null, null, null, null, 268170532, null);
        }

        public final TxNotifyData ivfTYNl(String channelUrl, MTChatResponse response) {
            String strOsx7Pl0E;
            Long longOrNull;
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(response, "response");
            String date = response.getDate();
            if (date == null || (longOrNull = StringsKt.toLongOrNull(date)) == null || (strOsx7Pl0E = NUIvmoc.oZ7qYn(longOrNull.longValue(), "yyyy-MM-dd HH:mm:ss")) == null) {
                strOsx7Pl0E = NUIvmoc.osx7Pl0E("yyyy-MM-dd HH:mm:ss");
            }
            String str = strOsx7Pl0E;
            String amount = response.getAmount();
            String note = response.getNote();
            if (note == null) {
                note = "";
            }
            String payerName = response.getPayerName();
            String payerVpa = response.getPayerVpa();
            String receiverVPA = response.getReceiverVPA();
            return new TxNotifyData(TxNotifyData.UPI_STATUS_UPI_REQUESTED, response.getRequestID(), null, amount, str, null, note, channelUrl, null, "PAY", null, "", null, null, payerName, payerVpa, receiverVPA, response.getErrorMessage(), response.getExpiryDate(), null, null, null, null, null, null, null, null, null, 267924772, null);
        }

        public final TxNotifyData zDWsfFRp(String channelUrl, MTSDKPostPaymentResponse response, CtaType ctaType) {
            String status;
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            TxNotifyData txNotifyDataELbhX59K = eLbhX59K(channelUrl, response);
            int i10 = C0923MY3jR.eszJ2B0a[ctaType.ordinal()];
            if (i10 == 1) {
                status = "CANCELLED";
            } else if (i10 != 2) {
                status = i10 != 3 ? txNotifyDataELbhX59K.getStatus() : TxNotifyData.UPI_STATUS_DECLINED;
            } else {
                status = TxNotifyData.UPI_STATUS_MARK_AS_SPAM;
            }
            txNotifyDataELbhX59K.setStatus(status);
            return txNotifyDataELbhX59K;
        }

        public Companion() {
        }
    }

    public TxNotifyData(String str, String str2, String str3, String str4, String str5, String str6, String note, String str7, String str8, String paymentMode, String str9, String message, String str10, Eg.MY3jR mY3jR, String str11, String str12, String str13, String str14, String str15, String str16, Integer num, Integer num2, Boolean bool, String str17, String str18, String str19, Boolean bool2, String str20) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = str;
        this.txnId = str2;
        this.rrn = str3;
        this.amount = str4;
        this.txnDate = str5;
        this.type = str6;
        this.note = note;
        this.channel = str7;
        this.deeplinkUrl = str8;
        this.paymentMode = paymentMode;
        this.orderId = str9;
        this.message = message;
        this.flowType = str10;
        this.themeData = mY3jR;
        this.payerName = str11;
        this.payerVpa = str12;
        this.payeeVpa = str13;
        this.errorMsg = str14;
        this.expiryDate = str15;
        this.pgTxnId = str16;
        this.repeatCTA = num;
        this.p2mFlowType = num2;
        this.isPaytmMerchant = bool;
        this.payeeIfsc = str17;
        this.payeeMcc = str18;
        this.subPaymentMode = str19;
        this.isDebitApiFailed = bool2;
        this.feReportedReceiverVpa = str20;
    }

    public static /* synthetic */ TxNotifyData copy$default(TxNotifyData txNotifyData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Eg.MY3jR mY3jR, String str14, String str15, String str16, String str17, String str18, String str19, Integer num, Integer num2, Boolean bool, String str20, String str21, String str22, Boolean bool2, String str23, int i10, Object obj) {
        String str24;
        Boolean bool3;
        String str25 = (i10 & 1) != 0 ? txNotifyData.status : str;
        String str26 = (i10 & 2) != 0 ? txNotifyData.txnId : str2;
        String str27 = (i10 & 4) != 0 ? txNotifyData.rrn : str3;
        String str28 = (i10 & 8) != 0 ? txNotifyData.amount : str4;
        String str29 = (i10 & 16) != 0 ? txNotifyData.txnDate : str5;
        String str30 = (i10 & 32) != 0 ? txNotifyData.type : str6;
        String str31 = (i10 & 64) != 0 ? txNotifyData.note : str7;
        String str32 = (i10 & 128) != 0 ? txNotifyData.channel : str8;
        String str33 = (i10 & 256) != 0 ? txNotifyData.deeplinkUrl : str9;
        String str34 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? txNotifyData.paymentMode : str10;
        String str35 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? txNotifyData.orderId : str11;
        String str36 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? txNotifyData.message : str12;
        String str37 = (i10 & 4096) != 0 ? txNotifyData.flowType : str13;
        Eg.MY3jR mY3jR2 = (i10 & 8192) != 0 ? txNotifyData.themeData : mY3jR;
        String str38 = str25;
        String str39 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? txNotifyData.payerName : str14;
        String str40 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? txNotifyData.payerVpa : str15;
        String str41 = (i10 & 65536) != 0 ? txNotifyData.payeeVpa : str16;
        String str42 = (i10 & 131072) != 0 ? txNotifyData.errorMsg : str17;
        String str43 = (i10 & 262144) != 0 ? txNotifyData.expiryDate : str18;
        String str44 = (i10 & 524288) != 0 ? txNotifyData.pgTxnId : str19;
        Integer num3 = (i10 & 1048576) != 0 ? txNotifyData.repeatCTA : num;
        Integer num4 = (i10 & 2097152) != 0 ? txNotifyData.p2mFlowType : num2;
        Boolean bool4 = (i10 & 4194304) != 0 ? txNotifyData.isPaytmMerchant : bool;
        String str45 = (i10 & 8388608) != 0 ? txNotifyData.payeeIfsc : str20;
        String str46 = (i10 & 16777216) != 0 ? txNotifyData.payeeMcc : str21;
        String str47 = (i10 & 33554432) != 0 ? txNotifyData.subPaymentMode : str22;
        Boolean bool5 = (i10 & 67108864) != 0 ? txNotifyData.isDebitApiFailed : bool2;
        if ((i10 & 134217728) != 0) {
            bool3 = bool5;
            str24 = txNotifyData.feReportedReceiverVpa;
        } else {
            str24 = str23;
            bool3 = bool5;
        }
        return txNotifyData.copy(str38, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, mY3jR2, str39, str40, str41, str42, str43, str44, num3, num4, bool4, str45, str46, str47, bool3, str24);
    }

    @JvmStatic
    public static final TxNotifyData createFromChatMessageUPIData(String str, com.paytm.android.chat.data.models.messages.Lx1jI lx1jI) {
        return INSTANCE.eszJ2B0a(str, lx1jI);
    }

    @JvmStatic
    public static final TxNotifyData createFromPaymentResponse(String str, MTSDKPostPaymentResponse mTSDKPostPaymentResponse) {
        return INSTANCE.eLbhX59K(str, mTSDKPostPaymentResponse);
    }

    @JvmStatic
    public static final TxNotifyData createFromRequestMoneyActionResponse(String str, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, CtaType ctaType) {
        return INSTANCE.zDWsfFRp(str, mTSDKPostPaymentResponse, ctaType);
    }

    @JvmStatic
    public static final TxNotifyData createFromRequestMoneyResponse(String str, MTChatResponse mTChatResponse) {
        return INSTANCE.ivfTYNl(str, mTChatResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Eg.MY3jR getThemeData() {
        return this.themeData;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPgTxnId() {
        return this.pgTxnId;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getRepeatCTA() {
        return this.repeatCTA;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getP2mFlowType() {
        return this.p2mFlowType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getIsPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPayeeIfsc() {
        return this.payeeIfsc;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSubPaymentMode() {
        return this.subPaymentMode;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getIsDebitApiFailed() {
        return this.isDebitApiFailed;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getFeReportedReceiverVpa() {
        return this.feReportedReceiverVpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final TxNotifyData copy(String status, String txnId, String rrn, String amount, String txnDate, String type, String note, String channel, String deeplinkUrl, String paymentMode, String orderId, String message, String flowType, Eg.MY3jR themeData, String payerName, String payerVpa, String payeeVpa, String errorMsg, String expiryDate, String pgTxnId, Integer repeatCTA, Integer p2mFlowType, Boolean isPaytmMerchant, String payeeIfsc, String payeeMcc, String subPaymentMode, Boolean isDebitApiFailed, String feReportedReceiverVpa) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(message, "message");
        return new TxNotifyData(status, txnId, rrn, amount, txnDate, type, note, channel, deeplinkUrl, paymentMode, orderId, message, flowType, themeData, payerName, payerVpa, payeeVpa, errorMsg, expiryDate, pgTxnId, repeatCTA, p2mFlowType, isPaytmMerchant, payeeIfsc, payeeMcc, subPaymentMode, isDebitApiFailed, feReportedReceiverVpa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxNotifyData)) {
            return false;
        }
        TxNotifyData txNotifyData = (TxNotifyData) other;
        return Intrinsics.areEqual(this.status, txNotifyData.status) && Intrinsics.areEqual(this.txnId, txNotifyData.txnId) && Intrinsics.areEqual(this.rrn, txNotifyData.rrn) && Intrinsics.areEqual(this.amount, txNotifyData.amount) && Intrinsics.areEqual(this.txnDate, txNotifyData.txnDate) && Intrinsics.areEqual(this.type, txNotifyData.type) && Intrinsics.areEqual(this.note, txNotifyData.note) && Intrinsics.areEqual(this.channel, txNotifyData.channel) && Intrinsics.areEqual(this.deeplinkUrl, txNotifyData.deeplinkUrl) && Intrinsics.areEqual(this.paymentMode, txNotifyData.paymentMode) && Intrinsics.areEqual(this.orderId, txNotifyData.orderId) && Intrinsics.areEqual(this.message, txNotifyData.message) && Intrinsics.areEqual(this.flowType, txNotifyData.flowType) && Intrinsics.areEqual(this.themeData, txNotifyData.themeData) && Intrinsics.areEqual(this.payerName, txNotifyData.payerName) && Intrinsics.areEqual(this.payerVpa, txNotifyData.payerVpa) && Intrinsics.areEqual(this.payeeVpa, txNotifyData.payeeVpa) && Intrinsics.areEqual(this.errorMsg, txNotifyData.errorMsg) && Intrinsics.areEqual(this.expiryDate, txNotifyData.expiryDate) && Intrinsics.areEqual(this.pgTxnId, txNotifyData.pgTxnId) && Intrinsics.areEqual(this.repeatCTA, txNotifyData.repeatCTA) && Intrinsics.areEqual(this.p2mFlowType, txNotifyData.p2mFlowType) && Intrinsics.areEqual(this.isPaytmMerchant, txNotifyData.isPaytmMerchant) && Intrinsics.areEqual(this.payeeIfsc, txNotifyData.payeeIfsc) && Intrinsics.areEqual(this.payeeMcc, txNotifyData.payeeMcc) && Intrinsics.areEqual(this.subPaymentMode, txNotifyData.subPaymentMode) && Intrinsics.areEqual(this.isDebitApiFailed, txNotifyData.isDebitApiFailed) && Intrinsics.areEqual(this.feReportedReceiverVpa, txNotifyData.feReportedReceiverVpa);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final String getFeReportedReceiverVpa() {
        return this.feReportedReceiverVpa;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Integer getP2mFlowType() {
        return this.p2mFlowType;
    }

    public final String getPayeeIfsc() {
        return this.payeeIfsc;
    }

    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerName() {
        return this.payerName;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPgTxnId() {
        return this.pgTxnId;
    }

    public final Integer getRepeatCTA() {
        return this.repeatCTA;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubPaymentMode() {
        return this.subPaymentMode;
    }

    public final Eg.MY3jR getThemeData() {
        return this.themeData;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rrn;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.txnDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.note.hashCode()) * 31;
        String str7 = this.channel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deeplinkUrl;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.paymentMode.hashCode()) * 31;
        String str9 = this.orderId;
        int iHashCode9 = (((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.message.hashCode()) * 31;
        String str10 = this.flowType;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Eg.MY3jR mY3jR = this.themeData;
        int iHashCode11 = (iHashCode10 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str11 = this.payerName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.payerVpa;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.payeeVpa;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.errorMsg;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.expiryDate;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.pgTxnId;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Integer num = this.repeatCTA;
        int iHashCode18 = (iHashCode17 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.p2mFlowType;
        int iHashCode19 = (iHashCode18 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isPaytmMerchant;
        int iHashCode20 = (iHashCode19 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str17 = this.payeeIfsc;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.payeeMcc;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.subPaymentMode;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool2 = this.isDebitApiFailed;
        int iHashCode24 = (iHashCode23 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str20 = this.feReportedReceiverVpa;
        return iHashCode24 + (str20 != null ? str20.hashCode() : 0);
    }

    public final Boolean isDebitApiFailed() {
        return this.isDebitApiFailed;
    }

    public final Boolean isPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "TxNotifyData(status=" + this.status + ", txnId=" + this.txnId + ", rrn=" + this.rrn + ", amount=" + this.amount + ", txnDate=" + this.txnDate + ", type=" + this.type + ", note=" + this.note + ", channel=" + this.channel + ", deeplinkUrl=" + this.deeplinkUrl + ", paymentMode=" + this.paymentMode + ", orderId=" + this.orderId + ", message=" + this.message + ", flowType=" + this.flowType + ", themeData=" + this.themeData + ", payerName=" + this.payerName + ", payerVpa=" + this.payerVpa + ", payeeVpa=" + this.payeeVpa + ", errorMsg=" + this.errorMsg + ", expiryDate=" + this.expiryDate + ", pgTxnId=" + this.pgTxnId + ", repeatCTA=" + this.repeatCTA + ", p2mFlowType=" + this.p2mFlowType + ", isPaytmMerchant=" + this.isPaytmMerchant + ", payeeIfsc=" + this.payeeIfsc + ", payeeMcc=" + this.payeeMcc + ", subPaymentMode=" + this.subPaymentMode + ", isDebitApiFailed=" + this.isDebitApiFailed + ", feReportedReceiverVpa=" + this.feReportedReceiverVpa + ")";
    }

    @JvmStatic
    public static final TxNotifyData createFromChatMessageUPIData(String str, IMpOqqn iMpOqqn) {
        return INSTANCE.aXYSYCVY(str, iMpOqqn);
    }

    public /* synthetic */ TxNotifyData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Eg.MY3jR mY3jR, String str14, String str15, String str16, String str17, String str18, String str19, Integer num, Integer num2, Boolean bool, String str20, String str21, String str22, Boolean bool2, String str23, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, str7, str8, (i10 & 256) != 0 ? null : str9, str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : mY3jR, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (32768 & i10) != 0 ? null : str15, (65536 & i10) != 0 ? null : str16, (131072 & i10) != 0 ? null : str17, (262144 & i10) != 0 ? null : str18, (524288 & i10) != 0 ? null : str19, (1048576 & i10) != 0 ? null : num, (2097152 & i10) != 0 ? null : num2, (4194304 & i10) != 0 ? null : bool, (8388608 & i10) != 0 ? null : str20, (16777216 & i10) != 0 ? null : str21, (33554432 & i10) != 0 ? null : str22, (67108864 & i10) != 0 ? null : bool2, (i10 & 134217728) != 0 ? null : str23);
    }
}
