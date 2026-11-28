package net.one97.paytm.common.entity.wallet.chatintegration;

import Eg.MY3jR;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bç\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0010\u00101\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b3\u0010 J\u0012\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b4\u0010 J\u0012\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b5\u0010 J\u0010\u00106\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b6\u00102J\u0012\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b7\u0010 J\u0012\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b8\u00109Jü\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b<\u0010 J\u0010\u0010=\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00152\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010 \"\u0004\bE\u0010FR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010C\u001a\u0004\bG\u0010 \"\u0004\bH\u0010FR\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010C\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010FR\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010C\u001a\u0004\bK\u0010 \"\u0004\bL\u0010FR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010M\u001a\u0004\bN\u0010%\"\u0004\bO\u0010PR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010C\u001a\u0004\bQ\u0010 \"\u0004\bR\u0010FR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010(\"\u0004\bU\u0010VR$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010C\u001a\u0004\bW\u0010 \"\u0004\bX\u0010FR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010C\u001a\u0004\bY\u0010 \"\u0004\bZ\u0010FR\"\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010C\u001a\u0004\b[\u0010 \"\u0004\b\\\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010C\u001a\u0004\b]\u0010 \"\u0004\b^\u0010FR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010C\u001a\u0004\b_\u0010 \"\u0004\b`\u0010FR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010a\u001a\u0004\bb\u0010/\"\u0004\bc\u0010dR$\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010a\u001a\u0004\be\u0010/\"\u0004\bf\u0010dR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010g\u001a\u0004\b\u0016\u00102\"\u0004\bh\u0010iR$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010C\u001a\u0004\bj\u0010 \"\u0004\bk\u0010FR$\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010C\u001a\u0004\bl\u0010 \"\u0004\bm\u0010FR$\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010C\u001a\u0004\bn\u0010 \"\u0004\bo\u0010FR\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010g\u001a\u0004\b\u001a\u00102\"\u0004\bp\u0010iR$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010C\u001a\u0004\bq\u0010 \"\u0004\br\u0010FR$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010s\u001a\u0004\b\u001c\u00109\"\u0004\bt\u0010u¨\u0006v"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "paymentMode", "flowType", "amount", "transactionStatus", "", "transactionTime", "referenceNumber", "LEg/MY3jR;", "themeData", "errorMessage", "comment", "uniqueKey", SDKConstants.SEQUENCE_NUMBER, "pgTxnId", "", "repeatCTA", "p2mFlowType", "", "isPaytmMerchant", "payeeMcc", "payeeIfsc", "subPaymentMode", "isDebitApiFailed", SDKConstants.PAYEE_VPA, "isChatNavigationEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()J", "component6", "component7", "()LEg/MY3jR;", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Integer;", "component14", "component15", "()Z", "component16", "component17", "component18", "component19", "component20", "component21", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPaymentMode", "setPaymentMode", "(Ljava/lang/String;)V", "getFlowType", "setFlowType", "getAmount", "setAmount", "getTransactionStatus", "setTransactionStatus", "J", "getTransactionTime", "setTransactionTime", "(J)V", "getReferenceNumber", "setReferenceNumber", "LEg/MY3jR;", "getThemeData", "setThemeData", "(LEg/MY3jR;)V", "getErrorMessage", "setErrorMessage", "getComment", "setComment", "getUniqueKey", "setUniqueKey", "getSeqNo", "setSeqNo", "getPgTxnId", "setPgTxnId", "Ljava/lang/Integer;", "getRepeatCTA", "setRepeatCTA", "(Ljava/lang/Integer;)V", "getP2mFlowType", "setP2mFlowType", "Z", "setPaytmMerchant", "(Z)V", "getPayeeMcc", "setPayeeMcc", "getPayeeIfsc", "setPayeeIfsc", "getSubPaymentMode", "setSubPaymentMode", "setDebitApiFailed", "getPayeeVpa", "setPayeeVpa", "Ljava/lang/Boolean;", "setChatNavigationEnabled", "(Ljava/lang/Boolean;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTSDKPostPaymentResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("comment")
    private String comment;

    @SerializedName("errorMessage")
    private String errorMessage;

    @SerializedName("flowType")
    private String flowType;

    @SerializedName("isChatNavigationEnabled")
    private Boolean isChatNavigationEnabled;

    @SerializedName("isDebitApiFailed")
    private boolean isDebitApiFailed;

    @SerializedName("isPaytmMerchant")
    private boolean isPaytmMerchant;

    @SerializedName("p2mFlowType")
    private Integer p2mFlowType;

    @SerializedName("payeeIfsc")
    private String payeeIfsc;

    @SerializedName("payeeMcc")
    private String payeeMcc;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVpa;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("pgTxnId")
    private String pgTxnId;

    @SerializedName("referenceNumber")
    private String referenceNumber;

    @SerializedName("repeatCTA")
    private Integer repeatCTA;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private String seqNo;

    @SerializedName("subPaymentMode")
    private String subPaymentMode;

    @SerializedName("themeData")
    private MY3jR themeData;

    @SerializedName("transactionStatus")
    private String transactionStatus;

    @SerializedName("transactionTime")
    private long transactionTime;

    @SerializedName("uniqueKey")
    private String uniqueKey;

    public /* synthetic */ MTSDKPostPaymentResponse(String str, String str2, String str3, String str4, long j10, String str5, MY3jR mY3jR, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, boolean z10, String str11, String str12, String str13, boolean z11, String str14, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j10, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : mY3jR, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : num2, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z10, (32768 & i10) != 0 ? null : str11, (65536 & i10) != 0 ? null : str12, (131072 & i10) != 0 ? null : str13, (262144 & i10) != 0 ? false : z11, (524288 & i10) != 0 ? null : str14, (i10 & 1048576) != 0 ? null : bool);
    }

    public static /* synthetic */ MTSDKPostPaymentResponse copy$default(MTSDKPostPaymentResponse mTSDKPostPaymentResponse, String str, String str2, String str3, String str4, long j10, String str5, MY3jR mY3jR, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, boolean z10, String str11, String str12, String str13, boolean z11, String str14, Boolean bool, int i10, Object obj) {
        Boolean bool2;
        String str15;
        String str16 = (i10 & 1) != 0 ? mTSDKPostPaymentResponse.paymentMode : str;
        String str17 = (i10 & 2) != 0 ? mTSDKPostPaymentResponse.flowType : str2;
        String str18 = (i10 & 4) != 0 ? mTSDKPostPaymentResponse.amount : str3;
        String str19 = (i10 & 8) != 0 ? mTSDKPostPaymentResponse.transactionStatus : str4;
        long j11 = (i10 & 16) != 0 ? mTSDKPostPaymentResponse.transactionTime : j10;
        String str20 = (i10 & 32) != 0 ? mTSDKPostPaymentResponse.referenceNumber : str5;
        MY3jR mY3jR2 = (i10 & 64) != 0 ? mTSDKPostPaymentResponse.themeData : mY3jR;
        String str21 = (i10 & 128) != 0 ? mTSDKPostPaymentResponse.errorMessage : str6;
        String str22 = (i10 & 256) != 0 ? mTSDKPostPaymentResponse.comment : str7;
        String str23 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mTSDKPostPaymentResponse.uniqueKey : str8;
        String str24 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mTSDKPostPaymentResponse.seqNo : str9;
        String str25 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mTSDKPostPaymentResponse.pgTxnId : str10;
        Integer num3 = (i10 & 4096) != 0 ? mTSDKPostPaymentResponse.repeatCTA : num;
        String str26 = str16;
        Integer num4 = (i10 & 8192) != 0 ? mTSDKPostPaymentResponse.p2mFlowType : num2;
        boolean z12 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mTSDKPostPaymentResponse.isPaytmMerchant : z10;
        String str27 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mTSDKPostPaymentResponse.payeeMcc : str11;
        String str28 = (i10 & 65536) != 0 ? mTSDKPostPaymentResponse.payeeIfsc : str12;
        String str29 = (i10 & 131072) != 0 ? mTSDKPostPaymentResponse.subPaymentMode : str13;
        boolean z13 = (i10 & 262144) != 0 ? mTSDKPostPaymentResponse.isDebitApiFailed : z11;
        String str30 = (i10 & 524288) != 0 ? mTSDKPostPaymentResponse.payeeVpa : str14;
        if ((i10 & 1048576) != 0) {
            str15 = str30;
            bool2 = mTSDKPostPaymentResponse.isChatNavigationEnabled;
        } else {
            bool2 = bool;
            str15 = str30;
        }
        return mTSDKPostPaymentResponse.copy(str26, str17, str18, str19, j11, str20, mY3jR2, str21, str22, str23, str24, str25, num3, num4, z12, str27, str28, str29, z13, str15, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPgTxnId() {
        return this.pgTxnId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getRepeatCTA() {
        return this.repeatCTA;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getP2mFlowType() {
        return this.p2mFlowType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayeeIfsc() {
        return this.payeeIfsc;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSubPaymentMode() {
        return this.subPaymentMode;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsDebitApiFailed() {
        return this.isDebitApiFailed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getIsChatNavigationEnabled() {
        return this.isChatNavigationEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransactionStatus() {
        return this.transactionStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTransactionTime() {
        return this.transactionTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReferenceNumber() {
        return this.referenceNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MY3jR getThemeData() {
        return this.themeData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final MTSDKPostPaymentResponse copy(String paymentMode, String flowType, String amount, String transactionStatus, long transactionTime, String referenceNumber, MY3jR themeData, String errorMessage, String comment, String uniqueKey, String seqNo, String pgTxnId, Integer repeatCTA, Integer p2mFlowType, boolean isPaytmMerchant, String payeeMcc, String payeeIfsc, String subPaymentMode, boolean isDebitApiFailed, String payeeVpa, Boolean isChatNavigationEnabled) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return new MTSDKPostPaymentResponse(paymentMode, flowType, amount, transactionStatus, transactionTime, referenceNumber, themeData, errorMessage, comment, uniqueKey, seqNo, pgTxnId, repeatCTA, p2mFlowType, isPaytmMerchant, payeeMcc, payeeIfsc, subPaymentMode, isDebitApiFailed, payeeVpa, isChatNavigationEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTSDKPostPaymentResponse)) {
            return false;
        }
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse = (MTSDKPostPaymentResponse) other;
        return Intrinsics.areEqual(this.paymentMode, mTSDKPostPaymentResponse.paymentMode) && Intrinsics.areEqual(this.flowType, mTSDKPostPaymentResponse.flowType) && Intrinsics.areEqual(this.amount, mTSDKPostPaymentResponse.amount) && Intrinsics.areEqual(this.transactionStatus, mTSDKPostPaymentResponse.transactionStatus) && this.transactionTime == mTSDKPostPaymentResponse.transactionTime && Intrinsics.areEqual(this.referenceNumber, mTSDKPostPaymentResponse.referenceNumber) && Intrinsics.areEqual(this.themeData, mTSDKPostPaymentResponse.themeData) && Intrinsics.areEqual(this.errorMessage, mTSDKPostPaymentResponse.errorMessage) && Intrinsics.areEqual(this.comment, mTSDKPostPaymentResponse.comment) && Intrinsics.areEqual(this.uniqueKey, mTSDKPostPaymentResponse.uniqueKey) && Intrinsics.areEqual(this.seqNo, mTSDKPostPaymentResponse.seqNo) && Intrinsics.areEqual(this.pgTxnId, mTSDKPostPaymentResponse.pgTxnId) && Intrinsics.areEqual(this.repeatCTA, mTSDKPostPaymentResponse.repeatCTA) && Intrinsics.areEqual(this.p2mFlowType, mTSDKPostPaymentResponse.p2mFlowType) && this.isPaytmMerchant == mTSDKPostPaymentResponse.isPaytmMerchant && Intrinsics.areEqual(this.payeeMcc, mTSDKPostPaymentResponse.payeeMcc) && Intrinsics.areEqual(this.payeeIfsc, mTSDKPostPaymentResponse.payeeIfsc) && Intrinsics.areEqual(this.subPaymentMode, mTSDKPostPaymentResponse.subPaymentMode) && this.isDebitApiFailed == mTSDKPostPaymentResponse.isDebitApiFailed && Intrinsics.areEqual(this.payeeVpa, mTSDKPostPaymentResponse.payeeVpa) && Intrinsics.areEqual(this.isChatNavigationEnabled, mTSDKPostPaymentResponse.isChatNavigationEnabled);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getFlowType() {
        return this.flowType;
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

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPgTxnId() {
        return this.pgTxnId;
    }

    public final String getReferenceNumber() {
        return this.referenceNumber;
    }

    public final Integer getRepeatCTA() {
        return this.repeatCTA;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getSubPaymentMode() {
        return this.subPaymentMode;
    }

    public final MY3jR getThemeData() {
        return this.themeData;
    }

    public final String getTransactionStatus() {
        return this.transactionStatus;
    }

    public final long getTransactionTime() {
        return this.transactionTime;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.paymentMode.hashCode() * 31) + this.flowType.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.transactionStatus.hashCode()) * 31) + Long.hashCode(this.transactionTime)) * 31;
        String str = this.referenceNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MY3jR mY3jR = this.themeData;
        int iHashCode3 = (iHashCode2 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str2 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comment;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uniqueKey.hashCode()) * 31;
        String str4 = this.seqNo;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pgTxnId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.repeatCTA;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.p2mFlowType;
        int iHashCode9 = (((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.isPaytmMerchant)) * 31;
        String str6 = this.payeeMcc;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payeeIfsc;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subPaymentMode;
        int iHashCode12 = (((iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.isDebitApiFailed)) * 31;
        String str9 = this.payeeVpa;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isChatNavigationEnabled;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isChatNavigationEnabled() {
        return this.isChatNavigationEnabled;
    }

    public final boolean isDebitApiFailed() {
        return this.isDebitApiFailed;
    }

    public final boolean isPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setChatNavigationEnabled(Boolean bool) {
        this.isChatNavigationEnabled = bool;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setDebitApiFailed(boolean z10) {
        this.isDebitApiFailed = z10;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setFlowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flowType = str;
    }

    public final void setP2mFlowType(Integer num) {
        this.p2mFlowType = num;
    }

    public final void setPayeeIfsc(String str) {
        this.payeeIfsc = str;
    }

    public final void setPayeeMcc(String str) {
        this.payeeMcc = str;
    }

    public final void setPayeeVpa(String str) {
        this.payeeVpa = str;
    }

    public final void setPaymentMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentMode = str;
    }

    public final void setPaytmMerchant(boolean z10) {
        this.isPaytmMerchant = z10;
    }

    public final void setPgTxnId(String str) {
        this.pgTxnId = str;
    }

    public final void setReferenceNumber(String str) {
        this.referenceNumber = str;
    }

    public final void setRepeatCTA(Integer num) {
        this.repeatCTA = num;
    }

    public final void setSeqNo(String str) {
        this.seqNo = str;
    }

    public final void setSubPaymentMode(String str) {
        this.subPaymentMode = str;
    }

    public final void setThemeData(MY3jR mY3jR) {
        this.themeData = mY3jR;
    }

    public final void setTransactionStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transactionStatus = str;
    }

    public final void setTransactionTime(long j10) {
        this.transactionTime = j10;
    }

    public final void setUniqueKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueKey = str;
    }

    public String toString() {
        return "MTSDKPostPaymentResponse(paymentMode=" + this.paymentMode + ", flowType=" + this.flowType + ", amount=" + this.amount + ", transactionStatus=" + this.transactionStatus + ", transactionTime=" + this.transactionTime + ", referenceNumber=" + this.referenceNumber + ", themeData=" + this.themeData + ", errorMessage=" + this.errorMessage + ", comment=" + this.comment + ", uniqueKey=" + this.uniqueKey + ", seqNo=" + this.seqNo + ", pgTxnId=" + this.pgTxnId + ", repeatCTA=" + this.repeatCTA + ", p2mFlowType=" + this.p2mFlowType + ", isPaytmMerchant=" + this.isPaytmMerchant + ", payeeMcc=" + this.payeeMcc + ", payeeIfsc=" + this.payeeIfsc + ", subPaymentMode=" + this.subPaymentMode + ", isDebitApiFailed=" + this.isDebitApiFailed + ", payeeVpa=" + this.payeeVpa + ", isChatNavigationEnabled=" + this.isChatNavigationEnabled + ")";
    }

    public MTSDKPostPaymentResponse(String paymentMode, String flowType, String amount, String transactionStatus, long j10, String str, MY3jR mY3jR, String str2, String str3, String uniqueKey, String str4, String str5, Integer num, Integer num2, boolean z10, String str6, String str7, String str8, boolean z11, String str9, Boolean bool) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.paymentMode = paymentMode;
        this.flowType = flowType;
        this.amount = amount;
        this.transactionStatus = transactionStatus;
        this.transactionTime = j10;
        this.referenceNumber = str;
        this.themeData = mY3jR;
        this.errorMessage = str2;
        this.comment = str3;
        this.uniqueKey = uniqueKey;
        this.seqNo = str4;
        this.pgTxnId = str5;
        this.repeatCTA = num;
        this.p2mFlowType = num2;
        this.isPaytmMerchant = z10;
        this.payeeMcc = str6;
        this.payeeIfsc = str7;
        this.subPaymentMode = str8;
        this.isDebitApiFailed = z11;
        this.payeeVpa = str9;
        this.isChatNavigationEnabled = bool;
    }
}
