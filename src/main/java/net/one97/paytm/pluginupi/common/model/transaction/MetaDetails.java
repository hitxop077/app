package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.U080F, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0083\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010\u001fJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u001fJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010\u001fJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b2\u00101J\u0012\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0012\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b4\u0010\u001fJ\u0012\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b5\u0010\u001fJ\u0012\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b6\u0010\u001fJ\u008c\u0002\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b9\u0010\u001fJ\u0010\u0010:\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010>\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b>\u0010?R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010@\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010CR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010@\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010CR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010@\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010CR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010H\u001a\u0004\b\b\u0010#\"\u0004\bI\u0010JR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010H\u001a\u0004\bK\u0010#\"\u0004\bL\u0010JR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bM\u0010\u001f\"\u0004\bN\u0010CR$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010H\u001a\u0004\b\u000b\u0010#\"\u0004\bO\u0010JR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010@\u001a\u0004\bP\u0010\u001f\"\u0004\bQ\u0010CR$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010H\u001a\u0004\b\r\u0010#\"\u0004\bR\u0010JR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bS\u0010\u001f\"\u0004\bT\u0010CR$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010@\u001a\u0004\bU\u0010\u001f\"\u0004\bV\u0010CR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010@\u001a\u0004\bW\u0010\u001f\"\u0004\bX\u0010CR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010@\u001a\u0004\bY\u0010\u001f\"\u0004\bZ\u0010CR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010@\u001a\u0004\b[\u0010\u001f\"\u0004\b\\\u0010CR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010]\u001a\u0004\b^\u0010/\"\u0004\b_\u0010`R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010a\u001a\u0004\bb\u00101\"\u0004\bc\u0010dR$\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010a\u001a\u0004\be\u00101\"\u0004\bf\u0010dR$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010]\u001a\u0004\bg\u0010/\"\u0004\bh\u0010`R$\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010@\u001a\u0004\bi\u0010\u001f\"\u0004\bj\u0010CR$\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010@\u001a\u0004\bk\u0010\u001f\"\u0004\bl\u0010CR$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010@\u001a\u0004\bm\u0010\u001f\"\u0004\bn\u0010C¨\u0006o"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", PayUtility.LRN, "receiverType", "mcc", "", PayUtility.IS_UPI_CREDIT_LINE, "walletTwoFAEnabled", "walletTwoFAMinAmount", SDKConstants.AUTH_PASS_CODE_EXIST, "conFee", "isPostpaidUser", SDKConstants.PG_BIO_AUTH_REF, "bioAuthInviteVpa", "bioAuthInviteAccRefID", "bankRefUrl", "primaryVpaId", "", "circleId", "", "coolOffExpiryTime", "limitResetOn", "circleLimit", "purposeCode", "umn", "bin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/lang/Integer;", "component16", "()Ljava/lang/Long;", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLrn", "setLrn", "(Ljava/lang/String;)V", "getReceiverType", "setReceiverType", "getMcc", "setMcc", "Ljava/lang/Boolean;", "setUpiCreditLine", "(Ljava/lang/Boolean;)V", "getWalletTwoFAEnabled", "setWalletTwoFAEnabled", "getWalletTwoFAMinAmount", "setWalletTwoFAMinAmount", "setPasscodeExist", "getConFee", "setConFee", "setPostpaidUser", "getBioAuthRef", "setBioAuthRef", "getBioAuthInviteVpa", "setBioAuthInviteVpa", "getBioAuthInviteAccRefID", "setBioAuthInviteAccRefID", "getBankRefUrl", "setBankRefUrl", "getPrimaryVpaId", "setPrimaryVpaId", "Ljava/lang/Integer;", "getCircleId", "setCircleId", "(Ljava/lang/Integer;)V", "Ljava/lang/Long;", "getCoolOffExpiryTime", "setCoolOffExpiryTime", "(Ljava/lang/Long;)V", "getLimitResetOn", "setLimitResetOn", "getCircleLimit", "setCircleLimit", "getPurposeCode", "setPurposeCode", "getUmn", "setUmn", "getBin", "setBin", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetaDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("bankRefUrl")
    private String bankRefUrl;

    @SerializedName("bin")
    private String bin;

    @SerializedName("bioAuthInviteAccRefID")
    private String bioAuthInviteAccRefID;

    @SerializedName("bioAuthInviteVpa")
    private String bioAuthInviteVpa;

    @SerializedName(SDKConstants.PG_BIO_AUTH_REF)
    private String bioAuthRef;

    @SerializedName("circleId")
    private Integer circleId;

    @SerializedName("circleLimit")
    private Integer circleLimit;

    @SerializedName("conFee")
    private String conFee;

    @SerializedName("coolOffExpiryTime")
    private Long coolOffExpiryTime;

    @SerializedName(SDKConstants.AUTH_PASS_CODE_EXIST)
    private Boolean isPasscodeExist;

    @SerializedName("isPostpaidUser")
    private Boolean isPostpaidUser;

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private Boolean isUpiCreditLine;

    @SerializedName("limitResetOn")
    private Long limitResetOn;

    @SerializedName(PayUtility.LRN)
    private String lrn;

    @SerializedName("mcc")
    private String mcc;

    @SerializedName("primaryVpaId")
    private String primaryVpaId;

    @SerializedName("purposeCode")
    private String purposeCode;

    @SerializedName("receiverType")
    private String receiverType;

    @SerializedName("umn")
    private String umn;

    @SerializedName("walletTwoFAEnabled")
    private Boolean walletTwoFAEnabled;

    @SerializedName("walletTwoFAMinAmount")
    private String walletTwoFAMinAmount;

    public MetaDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public static /* synthetic */ MetaDetails copy$default(MetaDetails metaDetails, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Boolean bool3, String str5, Boolean bool4, String str6, String str7, String str8, String str9, String str10, Integer num, Long l10, Long l11, Integer num2, String str11, String str12, String str13, int i10, Object obj) {
        String str14;
        String str15;
        String str16 = (i10 & 1) != 0 ? metaDetails.lrn : str;
        String str17 = (i10 & 2) != 0 ? metaDetails.receiverType : str2;
        String str18 = (i10 & 4) != 0 ? metaDetails.mcc : str3;
        Boolean bool5 = (i10 & 8) != 0 ? metaDetails.isUpiCreditLine : bool;
        Boolean bool6 = (i10 & 16) != 0 ? metaDetails.walletTwoFAEnabled : bool2;
        String str19 = (i10 & 32) != 0 ? metaDetails.walletTwoFAMinAmount : str4;
        Boolean bool7 = (i10 & 64) != 0 ? metaDetails.isPasscodeExist : bool3;
        String str20 = (i10 & 128) != 0 ? metaDetails.conFee : str5;
        Boolean bool8 = (i10 & 256) != 0 ? metaDetails.isPostpaidUser : bool4;
        String str21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? metaDetails.bioAuthRef : str6;
        String str22 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? metaDetails.bioAuthInviteVpa : str7;
        String str23 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? metaDetails.bioAuthInviteAccRefID : str8;
        String str24 = (i10 & 4096) != 0 ? metaDetails.bankRefUrl : str9;
        String str25 = (i10 & 8192) != 0 ? metaDetails.primaryVpaId : str10;
        String str26 = str16;
        Integer num3 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? metaDetails.circleId : num;
        Long l12 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? metaDetails.coolOffExpiryTime : l10;
        Long l13 = (i10 & 65536) != 0 ? metaDetails.limitResetOn : l11;
        Integer num4 = (i10 & 131072) != 0 ? metaDetails.circleLimit : num2;
        String str27 = (i10 & 262144) != 0 ? metaDetails.purposeCode : str11;
        String str28 = (i10 & 524288) != 0 ? metaDetails.umn : str12;
        if ((i10 & 1048576) != 0) {
            str15 = str28;
            str14 = metaDetails.bin;
        } else {
            str14 = str13;
            str15 = str28;
        }
        return metaDetails.copy(str26, str17, str18, bool5, bool6, str19, bool7, str20, bool8, str21, str22, str23, str24, str25, num3, l12, l13, num4, str27, str15, str14);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBioAuthInviteVpa() {
        return this.bioAuthInviteVpa;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBioAuthInviteAccRefID() {
        return this.bioAuthInviteAccRefID;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBankRefUrl() {
        return this.bankRefUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPrimaryVpaId() {
        return this.primaryVpaId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getCircleId() {
        return this.circleId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getCoolOffExpiryTime() {
        return this.coolOffExpiryTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getLimitResetOn() {
        return this.limitResetOn;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getCircleLimit() {
        return this.circleLimit;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPurposeCode() {
        return this.purposeCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReceiverType() {
        return this.receiverType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getWalletTwoFAEnabled() {
        return this.walletTwoFAEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWalletTwoFAMinAmount() {
        return this.walletTwoFAMinAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsPasscodeExist() {
        return this.isPasscodeExist;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConFee() {
        return this.conFee;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final MetaDetails copy(String lrn, String receiverType, String mcc, Boolean isUpiCreditLine, Boolean walletTwoFAEnabled, String walletTwoFAMinAmount, Boolean isPasscodeExist, String conFee, Boolean isPostpaidUser, String bioAuthRef, String bioAuthInviteVpa, String bioAuthInviteAccRefID, String bankRefUrl, String primaryVpaId, Integer circleId, Long coolOffExpiryTime, Long limitResetOn, Integer circleLimit, String purposeCode, String umn, String bin) {
        return new MetaDetails(lrn, receiverType, mcc, isUpiCreditLine, walletTwoFAEnabled, walletTwoFAMinAmount, isPasscodeExist, conFee, isPostpaidUser, bioAuthRef, bioAuthInviteVpa, bioAuthInviteAccRefID, bankRefUrl, primaryVpaId, circleId, coolOffExpiryTime, limitResetOn, circleLimit, purposeCode, umn, bin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaDetails)) {
            return false;
        }
        MetaDetails metaDetails = (MetaDetails) other;
        return Intrinsics.areEqual(this.lrn, metaDetails.lrn) && Intrinsics.areEqual(this.receiverType, metaDetails.receiverType) && Intrinsics.areEqual(this.mcc, metaDetails.mcc) && Intrinsics.areEqual(this.isUpiCreditLine, metaDetails.isUpiCreditLine) && Intrinsics.areEqual(this.walletTwoFAEnabled, metaDetails.walletTwoFAEnabled) && Intrinsics.areEqual(this.walletTwoFAMinAmount, metaDetails.walletTwoFAMinAmount) && Intrinsics.areEqual(this.isPasscodeExist, metaDetails.isPasscodeExist) && Intrinsics.areEqual(this.conFee, metaDetails.conFee) && Intrinsics.areEqual(this.isPostpaidUser, metaDetails.isPostpaidUser) && Intrinsics.areEqual(this.bioAuthRef, metaDetails.bioAuthRef) && Intrinsics.areEqual(this.bioAuthInviteVpa, metaDetails.bioAuthInviteVpa) && Intrinsics.areEqual(this.bioAuthInviteAccRefID, metaDetails.bioAuthInviteAccRefID) && Intrinsics.areEqual(this.bankRefUrl, metaDetails.bankRefUrl) && Intrinsics.areEqual(this.primaryVpaId, metaDetails.primaryVpaId) && Intrinsics.areEqual(this.circleId, metaDetails.circleId) && Intrinsics.areEqual(this.coolOffExpiryTime, metaDetails.coolOffExpiryTime) && Intrinsics.areEqual(this.limitResetOn, metaDetails.limitResetOn) && Intrinsics.areEqual(this.circleLimit, metaDetails.circleLimit) && Intrinsics.areEqual(this.purposeCode, metaDetails.purposeCode) && Intrinsics.areEqual(this.umn, metaDetails.umn) && Intrinsics.areEqual(this.bin, metaDetails.bin);
    }

    public final String getBankRefUrl() {
        return this.bankRefUrl;
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getBioAuthInviteAccRefID() {
        return this.bioAuthInviteAccRefID;
    }

    public final String getBioAuthInviteVpa() {
        return this.bioAuthInviteVpa;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final Integer getCircleId() {
        return this.circleId;
    }

    public final Integer getCircleLimit() {
        return this.circleLimit;
    }

    public final String getConFee() {
        return this.conFee;
    }

    public final Long getCoolOffExpiryTime() {
        return this.coolOffExpiryTime;
    }

    public final Long getLimitResetOn() {
        return this.limitResetOn;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getPrimaryVpaId() {
        return this.primaryVpaId;
    }

    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final Boolean getWalletTwoFAEnabled() {
        return this.walletTwoFAEnabled;
    }

    public final String getWalletTwoFAMinAmount() {
        return this.walletTwoFAMinAmount;
    }

    public int hashCode() {
        String str = this.lrn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.receiverType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mcc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isUpiCreditLine;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.walletTwoFAEnabled;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.walletTwoFAMinAmount;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.isPasscodeExist;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str5 = this.conFee;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool4 = this.isPostpaidUser;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str6 = this.bioAuthRef;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bioAuthInviteVpa;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bioAuthInviteAccRefID;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bankRefUrl;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.primaryVpaId;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.circleId;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.coolOffExpiryTime;
        int iHashCode16 = (iHashCode15 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.limitResetOn;
        int iHashCode17 = (iHashCode16 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num2 = this.circleLimit;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.purposeCode;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.umn;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bin;
        return iHashCode20 + (str13 != null ? str13.hashCode() : 0);
    }

    public final Boolean isPasscodeExist() {
        return this.isPasscodeExist;
    }

    public final Boolean isPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final Boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setBankRefUrl(String str) {
        this.bankRefUrl = str;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setBioAuthInviteAccRefID(String str) {
        this.bioAuthInviteAccRefID = str;
    }

    public final void setBioAuthInviteVpa(String str) {
        this.bioAuthInviteVpa = str;
    }

    public final void setBioAuthRef(String str) {
        this.bioAuthRef = str;
    }

    public final void setCircleId(Integer num) {
        this.circleId = num;
    }

    public final void setCircleLimit(Integer num) {
        this.circleLimit = num;
    }

    public final void setConFee(String str) {
        this.conFee = str;
    }

    public final void setCoolOffExpiryTime(Long l10) {
        this.coolOffExpiryTime = l10;
    }

    public final void setLimitResetOn(Long l10) {
        this.limitResetOn = l10;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setMcc(String str) {
        this.mcc = str;
    }

    public final void setPasscodeExist(Boolean bool) {
        this.isPasscodeExist = bool;
    }

    public final void setPostpaidUser(Boolean bool) {
        this.isPostpaidUser = bool;
    }

    public final void setPrimaryVpaId(String str) {
        this.primaryVpaId = str;
    }

    public final void setPurposeCode(String str) {
        this.purposeCode = str;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setUmn(String str) {
        this.umn = str;
    }

    public final void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }

    public final void setWalletTwoFAEnabled(Boolean bool) {
        this.walletTwoFAEnabled = bool;
    }

    public final void setWalletTwoFAMinAmount(String str) {
        this.walletTwoFAMinAmount = str;
    }

    public String toString() {
        return "MetaDetails(lrn=" + this.lrn + ", receiverType=" + this.receiverType + ", mcc=" + this.mcc + ", isUpiCreditLine=" + this.isUpiCreditLine + ", walletTwoFAEnabled=" + this.walletTwoFAEnabled + ", walletTwoFAMinAmount=" + this.walletTwoFAMinAmount + ", isPasscodeExist=" + this.isPasscodeExist + ", conFee=" + this.conFee + ", isPostpaidUser=" + this.isPostpaidUser + ", bioAuthRef=" + this.bioAuthRef + ", bioAuthInviteVpa=" + this.bioAuthInviteVpa + ", bioAuthInviteAccRefID=" + this.bioAuthInviteAccRefID + ", bankRefUrl=" + this.bankRefUrl + ", primaryVpaId=" + this.primaryVpaId + ", circleId=" + this.circleId + ", coolOffExpiryTime=" + this.coolOffExpiryTime + ", limitResetOn=" + this.limitResetOn + ", circleLimit=" + this.circleLimit + ", purposeCode=" + this.purposeCode + ", umn=" + this.umn + ", bin=" + this.bin + ")";
    }

    public /* synthetic */ MetaDetails(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Boolean bool3, String str5, Boolean bool4, String str6, String str7, String str8, String str9, String str10, Integer num, Long l10, Long l11, Integer num2, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : bool2, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : bool3, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : bool4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str8, (i10 & 4096) != 0 ? null : str9, (i10 & 8192) != 0 ? null : str10, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : num, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : l10, (i10 & 65536) != 0 ? null : l11, (i10 & 131072) != 0 ? null : num2, (i10 & 262144) != 0 ? null : str11, (i10 & 524288) != 0 ? null : str12, (i10 & 1048576) != 0 ? null : str13);
    }

    public MetaDetails(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Boolean bool3, String str5, Boolean bool4, String str6, String str7, String str8, String str9, String str10, Integer num, Long l10, Long l11, Integer num2, String str11, String str12, String str13) {
        this.lrn = str;
        this.receiverType = str2;
        this.mcc = str3;
        this.isUpiCreditLine = bool;
        this.walletTwoFAEnabled = bool2;
        this.walletTwoFAMinAmount = str4;
        this.isPasscodeExist = bool3;
        this.conFee = str5;
        this.isPostpaidUser = bool4;
        this.bioAuthRef = str6;
        this.bioAuthInviteVpa = str7;
        this.bioAuthInviteAccRefID = str8;
        this.bankRefUrl = str9;
        this.primaryVpaId = str10;
        this.circleId = num;
        this.coolOffExpiryTime = l10;
        this.limitResetOn = l11;
        this.circleLimit = num2;
        this.purposeCode = str11;
        this.umn = str12;
        this.bin = str13;
    }
}
