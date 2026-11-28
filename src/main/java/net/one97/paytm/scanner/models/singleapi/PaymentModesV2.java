package net.one97.paytm.scanner.models.singleapi;

import Mj.UpiLrnDetails;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u00ad\u0002\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014\u0012\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u0005\u0012\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u0005¢\u0006\u0004\b!\u0010\"J$\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010&J\u0012\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0012\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010&J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b;\u00103J$\u0010<\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u0005HÆ\u0003¢\u0006\u0004\b<\u0010$J$\u0010=\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u0005HÆ\u0003¢\u0006\u0004\b=\u0010$J¶\u0002\u0010>\u001a\u00020\u00002\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u00052\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u0005HÆ\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b@\u0010&J\u0010\u0010A\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\bA\u0010BJ\u001a\u0010F\u001a\u00020E2\b\u0010D\u001a\u0004\u0018\u00010CHÖ\u0003¢\u0006\u0004\bF\u0010GR6\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010H\u001a\u0004\bI\u0010$\"\u0004\bJ\u0010KR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010L\u001a\u0004\bM\u0010&\"\u0004\bN\u0010OR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010L\u001a\u0004\bP\u0010&\"\u0004\bQ\u0010OR$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010L\u001a\u0004\bR\u0010&\"\u0004\bS\u0010OR$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010L\u001a\u0004\bT\u0010&\"\u0004\bU\u0010OR$\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010L\u001a\u0004\bV\u0010&\"\u0004\bW\u0010OR$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010L\u001a\u0004\bX\u0010&\"\u0004\bY\u0010OR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\b\u000e\u0010&\"\u0004\bZ\u0010OR$\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010L\u001a\u0004\b[\u0010&\"\u0004\b\\\u0010OR$\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010L\u001a\u0004\b]\u0010&\"\u0004\b^\u0010OR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010_\u001a\u0004\b\u0012\u00100\"\u0004\b`\u0010aR$\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010L\u001a\u0004\bb\u0010&\"\u0004\bc\u0010OR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010d\u001a\u0004\be\u00103\"\u0004\bf\u0010gR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010h\u001a\u0004\bi\u00105\"\u0004\bj\u0010kR$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010l\u001a\u0004\bm\u00107\"\u0004\bn\u0010oR$\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010L\u001a\u0004\bp\u0010&\"\u0004\bq\u0010OR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010r\u001a\u0004\bs\u0010:\"\u0004\bt\u0010uR$\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010d\u001a\u0004\bv\u00103\"\u0004\bw\u0010gR6\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010H\u001a\u0004\bx\u0010$\"\u0004\by\u0010KR6\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010H\u001a\u0004\bz\u0010$\"\u0004\b{\u0010K¨\u0006|"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/PaymentModesV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/PayChannelOptionsV2;", "Lkotlin/collections/ArrayList;", "payChannelOptions", "", "feeAmount", "totalTransactionAmount", "paymentMode", "ppLenderName", "ppLendingText", "paymentText", "isHybridDisabled", "displayName", "onboarding", "Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", "isDisabled", "taxAmount", "", "priority", "Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;", "walletStatusInfo", "", "clientPriotity", "storeFrontUrl", "LMj/Bv3FS;", "lrnDetails", "remainingLimit", "Lnet/one97/paytm/scanner/models/singleapi/RemainingLimits;", "payOptionRemainingLimits", "subPayModeRemainingLimits", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;Ljava/lang/Integer;Ljava/lang/String;LMj/Bv3FS;Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "component1", "()Ljava/util/ArrayList;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", "component12", "component13", "()Ljava/lang/Double;", "component14", "()Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;", "component15", "()Ljava/lang/Integer;", "component16", "component17", "()LMj/Bv3FS;", "component18", "component19", "component20", "copy", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;Ljava/lang/Integer;Ljava/lang/String;LMj/Bv3FS;Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;)Lnet/one97/paytm/scanner/models/singleapi/PaymentModesV2;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getPayChannelOptions", "setPayChannelOptions", "(Ljava/util/ArrayList;)V", "Ljava/lang/String;", "getFeeAmount", "setFeeAmount", "(Ljava/lang/String;)V", "getTotalTransactionAmount", "setTotalTransactionAmount", "getPaymentMode", "setPaymentMode", "getPpLenderName", "setPpLenderName", "getPpLendingText", "setPpLendingText", "getPaymentText", "setPaymentText", "setHybridDisabled", "getDisplayName", "setDisplayName", "getOnboarding", "setOnboarding", "Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", "setDisabled", "(Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;)V", "getTaxAmount", "setTaxAmount", "Ljava/lang/Double;", "getPriority", "setPriority", "(Ljava/lang/Double;)V", "Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;", "getWalletStatusInfo", "setWalletStatusInfo", "(Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;)V", "Ljava/lang/Integer;", "getClientPriotity", "setClientPriotity", "(Ljava/lang/Integer;)V", "getStoreFrontUrl", "setStoreFrontUrl", "LMj/Bv3FS;", "getLrnDetails", "setLrnDetails", "(LMj/Bv3FS;)V", "getRemainingLimit", "setRemainingLimit", "getPayOptionRemainingLimits", "setPayOptionRemainingLimits", "getSubPayModeRemainingLimits", "setSubPayModeRemainingLimits", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentModesV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("clientPriotity")
    private Integer clientPriotity;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("feeAmount")
    private String feeAmount;

    @SerializedName("isDisabled")
    private IsDisabledV2 isDisabled;

    @SerializedName("isHybridDisabled")
    private String isHybridDisabled;

    @SerializedName("lrnDetails")
    private UpiLrnDetails lrnDetails;

    @SerializedName("onboarding")
    private String onboarding;

    @SerializedName("payChannelOptions")
    private ArrayList<PayChannelOptionsV2> payChannelOptions;

    @SerializedName("payOptionRemainingLimits")
    private ArrayList<RemainingLimits> payOptionRemainingLimits;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("paymentText")
    private String paymentText;

    @SerializedName("ppLenderName")
    private String ppLenderName;

    @SerializedName("ppLendingText")
    private String ppLendingText;

    @SerializedName("priority")
    private Double priority;

    @SerializedName("remainingLimit")
    private Double remainingLimit;

    @SerializedName("storeFrontUrl")
    private String storeFrontUrl;

    @SerializedName("subPayModeRemainingLimits")
    private ArrayList<RemainingLimits> subPayModeRemainingLimits;

    @SerializedName("taxAmount")
    private String taxAmount;

    @SerializedName("totalTransactionAmount")
    private String totalTransactionAmount;

    @SerializedName("isActive")
    private ScanPayStatusInfo walletStatusInfo;

    public PaymentModesV2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentModesV2 copy$default(PaymentModesV2 paymentModesV2, ArrayList arrayList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, IsDisabledV2 isDisabledV2, String str10, Double d10, ScanPayStatusInfo scanPayStatusInfo, Integer num, String str11, UpiLrnDetails upiLrnDetails, Double d11, ArrayList arrayList2, ArrayList arrayList3, int i10, Object obj) {
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6 = (i10 & 1) != 0 ? paymentModesV2.payChannelOptions : arrayList;
        String str12 = (i10 & 2) != 0 ? paymentModesV2.feeAmount : str;
        String str13 = (i10 & 4) != 0 ? paymentModesV2.totalTransactionAmount : str2;
        String str14 = (i10 & 8) != 0 ? paymentModesV2.paymentMode : str3;
        String str15 = (i10 & 16) != 0 ? paymentModesV2.ppLenderName : str4;
        String str16 = (i10 & 32) != 0 ? paymentModesV2.ppLendingText : str5;
        String str17 = (i10 & 64) != 0 ? paymentModesV2.paymentText : str6;
        String str18 = (i10 & 128) != 0 ? paymentModesV2.isHybridDisabled : str7;
        String str19 = (i10 & 256) != 0 ? paymentModesV2.displayName : str8;
        String str20 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? paymentModesV2.onboarding : str9;
        IsDisabledV2 isDisabledV3 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? paymentModesV2.isDisabled : isDisabledV2;
        String str21 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? paymentModesV2.taxAmount : str10;
        Double d12 = (i10 & 4096) != 0 ? paymentModesV2.priority : d10;
        ScanPayStatusInfo scanPayStatusInfo2 = (i10 & 8192) != 0 ? paymentModesV2.walletStatusInfo : scanPayStatusInfo;
        ArrayList arrayList7 = arrayList6;
        Integer num2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? paymentModesV2.clientPriotity : num;
        String str22 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? paymentModesV2.storeFrontUrl : str11;
        UpiLrnDetails upiLrnDetails2 = (i10 & 65536) != 0 ? paymentModesV2.lrnDetails : upiLrnDetails;
        Double d13 = (i10 & 131072) != 0 ? paymentModesV2.remainingLimit : d11;
        ArrayList arrayList8 = (i10 & 262144) != 0 ? paymentModesV2.payOptionRemainingLimits : arrayList2;
        if ((i10 & 524288) != 0) {
            arrayList5 = arrayList8;
            arrayList4 = paymentModesV2.subPayModeRemainingLimits;
        } else {
            arrayList4 = arrayList3;
            arrayList5 = arrayList8;
        }
        return paymentModesV2.copy(arrayList7, str12, str13, str14, str15, str16, str17, str18, str19, str20, isDisabledV3, str21, d12, scanPayStatusInfo2, num2, str22, upiLrnDetails2, d13, arrayList5, arrayList4);
    }

    public final ArrayList<PayChannelOptionsV2> component1() {
        return this.payChannelOptions;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOnboarding() {
        return this.onboarding;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final IsDisabledV2 getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTaxAmount() {
        return this.taxAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ScanPayStatusInfo getWalletStatusInfo() {
        return this.walletStatusInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getClientPriotity() {
        return this.clientPriotity;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStoreFrontUrl() {
        return this.storeFrontUrl;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final UpiLrnDetails getLrnDetails() {
        return this.lrnDetails;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    public final ArrayList<RemainingLimits> component19() {
        return this.payOptionRemainingLimits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFeeAmount() {
        return this.feeAmount;
    }

    public final ArrayList<RemainingLimits> component20() {
        return this.subPayModeRemainingLimits;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalTransactionAmount() {
        return this.totalTransactionAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPpLenderName() {
        return this.ppLenderName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPpLendingText() {
        return this.ppLendingText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentText() {
        return this.paymentText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIsHybridDisabled() {
        return this.isHybridDisabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final PaymentModesV2 copy(ArrayList<PayChannelOptionsV2> payChannelOptions, String feeAmount, String totalTransactionAmount, String paymentMode, String ppLenderName, String ppLendingText, String paymentText, String isHybridDisabled, String displayName, String onboarding, IsDisabledV2 isDisabled, String taxAmount, Double priority, ScanPayStatusInfo walletStatusInfo, Integer clientPriotity, String storeFrontUrl, UpiLrnDetails lrnDetails, Double remainingLimit, ArrayList<RemainingLimits> payOptionRemainingLimits, ArrayList<RemainingLimits> subPayModeRemainingLimits) {
        return new PaymentModesV2(payChannelOptions, feeAmount, totalTransactionAmount, paymentMode, ppLenderName, ppLendingText, paymentText, isHybridDisabled, displayName, onboarding, isDisabled, taxAmount, priority, walletStatusInfo, clientPriotity, storeFrontUrl, lrnDetails, remainingLimit, payOptionRemainingLimits, subPayModeRemainingLimits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentModesV2)) {
            return false;
        }
        PaymentModesV2 paymentModesV2 = (PaymentModesV2) other;
        return Intrinsics.areEqual(this.payChannelOptions, paymentModesV2.payChannelOptions) && Intrinsics.areEqual(this.feeAmount, paymentModesV2.feeAmount) && Intrinsics.areEqual(this.totalTransactionAmount, paymentModesV2.totalTransactionAmount) && Intrinsics.areEqual(this.paymentMode, paymentModesV2.paymentMode) && Intrinsics.areEqual(this.ppLenderName, paymentModesV2.ppLenderName) && Intrinsics.areEqual(this.ppLendingText, paymentModesV2.ppLendingText) && Intrinsics.areEqual(this.paymentText, paymentModesV2.paymentText) && Intrinsics.areEqual(this.isHybridDisabled, paymentModesV2.isHybridDisabled) && Intrinsics.areEqual(this.displayName, paymentModesV2.displayName) && Intrinsics.areEqual(this.onboarding, paymentModesV2.onboarding) && Intrinsics.areEqual(this.isDisabled, paymentModesV2.isDisabled) && Intrinsics.areEqual(this.taxAmount, paymentModesV2.taxAmount) && Intrinsics.areEqual((Object) this.priority, (Object) paymentModesV2.priority) && Intrinsics.areEqual(this.walletStatusInfo, paymentModesV2.walletStatusInfo) && Intrinsics.areEqual(this.clientPriotity, paymentModesV2.clientPriotity) && Intrinsics.areEqual(this.storeFrontUrl, paymentModesV2.storeFrontUrl) && Intrinsics.areEqual(this.lrnDetails, paymentModesV2.lrnDetails) && Intrinsics.areEqual((Object) this.remainingLimit, (Object) paymentModesV2.remainingLimit) && Intrinsics.areEqual(this.payOptionRemainingLimits, paymentModesV2.payOptionRemainingLimits) && Intrinsics.areEqual(this.subPayModeRemainingLimits, paymentModesV2.subPayModeRemainingLimits);
    }

    public final Integer getClientPriotity() {
        return this.clientPriotity;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFeeAmount() {
        return this.feeAmount;
    }

    public final UpiLrnDetails getLrnDetails() {
        return this.lrnDetails;
    }

    public final String getOnboarding() {
        return this.onboarding;
    }

    public final ArrayList<PayChannelOptionsV2> getPayChannelOptions() {
        return this.payChannelOptions;
    }

    public final ArrayList<RemainingLimits> getPayOptionRemainingLimits() {
        return this.payOptionRemainingLimits;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPaymentText() {
        return this.paymentText;
    }

    public final String getPpLenderName() {
        return this.ppLenderName;
    }

    public final String getPpLendingText() {
        return this.ppLendingText;
    }

    public final Double getPriority() {
        return this.priority;
    }

    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    public final String getStoreFrontUrl() {
        return this.storeFrontUrl;
    }

    public final ArrayList<RemainingLimits> getSubPayModeRemainingLimits() {
        return this.subPayModeRemainingLimits;
    }

    public final String getTaxAmount() {
        return this.taxAmount;
    }

    public final String getTotalTransactionAmount() {
        return this.totalTransactionAmount;
    }

    public final ScanPayStatusInfo getWalletStatusInfo() {
        return this.walletStatusInfo;
    }

    public int hashCode() {
        ArrayList<PayChannelOptionsV2> arrayList = this.payChannelOptions;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.feeAmount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.totalTransactionAmount;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ppLenderName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ppLendingText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.isHybridDisabled;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.displayName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.onboarding;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        IsDisabledV2 isDisabledV2 = this.isDisabled;
        int iHashCode11 = (iHashCode10 + (isDisabledV2 == null ? 0 : isDisabledV2.hashCode())) * 31;
        String str10 = this.taxAmount;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Double d10 = this.priority;
        int iHashCode13 = (iHashCode12 + (d10 == null ? 0 : d10.hashCode())) * 31;
        ScanPayStatusInfo scanPayStatusInfo = this.walletStatusInfo;
        int iHashCode14 = (iHashCode13 + (scanPayStatusInfo == null ? 0 : scanPayStatusInfo.hashCode())) * 31;
        Integer num = this.clientPriotity;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        String str11 = this.storeFrontUrl;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        UpiLrnDetails upiLrnDetails = this.lrnDetails;
        int iHashCode17 = (iHashCode16 + (upiLrnDetails == null ? 0 : upiLrnDetails.hashCode())) * 31;
        Double d11 = this.remainingLimit;
        int iHashCode18 = (iHashCode17 + (d11 == null ? 0 : d11.hashCode())) * 31;
        ArrayList<RemainingLimits> arrayList2 = this.payOptionRemainingLimits;
        int iHashCode19 = (iHashCode18 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<RemainingLimits> arrayList3 = this.subPayModeRemainingLimits;
        return iHashCode19 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public final IsDisabledV2 isDisabled() {
        return this.isDisabled;
    }

    public final String isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public final void setClientPriotity(Integer num) {
        this.clientPriotity = num;
    }

    public final void setDisabled(IsDisabledV2 isDisabledV2) {
        this.isDisabled = isDisabledV2;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setFeeAmount(String str) {
        this.feeAmount = str;
    }

    public final void setHybridDisabled(String str) {
        this.isHybridDisabled = str;
    }

    public final void setLrnDetails(UpiLrnDetails upiLrnDetails) {
        this.lrnDetails = upiLrnDetails;
    }

    public final void setOnboarding(String str) {
        this.onboarding = str;
    }

    public final void setPayChannelOptions(ArrayList<PayChannelOptionsV2> arrayList) {
        this.payChannelOptions = arrayList;
    }

    public final void setPayOptionRemainingLimits(ArrayList<RemainingLimits> arrayList) {
        this.payOptionRemainingLimits = arrayList;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPaymentText(String str) {
        this.paymentText = str;
    }

    public final void setPpLenderName(String str) {
        this.ppLenderName = str;
    }

    public final void setPpLendingText(String str) {
        this.ppLendingText = str;
    }

    public final void setPriority(Double d10) {
        this.priority = d10;
    }

    public final void setRemainingLimit(Double d10) {
        this.remainingLimit = d10;
    }

    public final void setStoreFrontUrl(String str) {
        this.storeFrontUrl = str;
    }

    public final void setSubPayModeRemainingLimits(ArrayList<RemainingLimits> arrayList) {
        this.subPayModeRemainingLimits = arrayList;
    }

    public final void setTaxAmount(String str) {
        this.taxAmount = str;
    }

    public final void setTotalTransactionAmount(String str) {
        this.totalTransactionAmount = str;
    }

    public final void setWalletStatusInfo(ScanPayStatusInfo scanPayStatusInfo) {
        this.walletStatusInfo = scanPayStatusInfo;
    }

    public String toString() {
        return "PaymentModesV2(payChannelOptions=" + this.payChannelOptions + ", feeAmount=" + this.feeAmount + ", totalTransactionAmount=" + this.totalTransactionAmount + ", paymentMode=" + this.paymentMode + ", ppLenderName=" + this.ppLenderName + ", ppLendingText=" + this.ppLendingText + ", paymentText=" + this.paymentText + ", isHybridDisabled=" + this.isHybridDisabled + ", displayName=" + this.displayName + ", onboarding=" + this.onboarding + ", isDisabled=" + this.isDisabled + ", taxAmount=" + this.taxAmount + ", priority=" + this.priority + ", walletStatusInfo=" + this.walletStatusInfo + ", clientPriotity=" + this.clientPriotity + ", storeFrontUrl=" + this.storeFrontUrl + ", lrnDetails=" + this.lrnDetails + ", remainingLimit=" + this.remainingLimit + ", payOptionRemainingLimits=" + this.payOptionRemainingLimits + ", subPayModeRemainingLimits=" + this.subPayModeRemainingLimits + ")";
    }

    public /* synthetic */ PaymentModesV2(ArrayList arrayList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, IsDisabledV2 isDisabledV2, String str10, Double d10, ScanPayStatusInfo scanPayStatusInfo, Integer num, String str11, UpiLrnDetails upiLrnDetails, Double d11, ArrayList arrayList2, ArrayList arrayList3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : isDisabledV2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : d10, (i10 & 8192) != 0 ? null : scanPayStatusInfo, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 0 : num, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str11, (i10 & 65536) != 0 ? null : upiLrnDetails, (i10 & 131072) != 0 ? null : d11, (i10 & 262144) != 0 ? null : arrayList2, (i10 & 524288) != 0 ? null : arrayList3);
    }

    public PaymentModesV2(ArrayList<PayChannelOptionsV2> arrayList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, IsDisabledV2 isDisabledV2, String str10, Double d10, ScanPayStatusInfo scanPayStatusInfo, Integer num, String str11, UpiLrnDetails upiLrnDetails, Double d11, ArrayList<RemainingLimits> arrayList2, ArrayList<RemainingLimits> arrayList3) {
        this.payChannelOptions = arrayList;
        this.feeAmount = str;
        this.totalTransactionAmount = str2;
        this.paymentMode = str3;
        this.ppLenderName = str4;
        this.ppLendingText = str5;
        this.paymentText = str6;
        this.isHybridDisabled = str7;
        this.displayName = str8;
        this.onboarding = str9;
        this.isDisabled = isDisabledV2;
        this.taxAmount = str10;
        this.priority = d10;
        this.walletStatusInfo = scanPayStatusInfo;
        this.clientPriotity = num;
        this.storeFrontUrl = str11;
        this.lrnDetails = upiLrnDetails;
        this.remainingLimit = d11;
        this.payOptionRemainingLimits = arrayList2;
        this.subPayModeRemainingLimits = arrayList3;
    }
}
