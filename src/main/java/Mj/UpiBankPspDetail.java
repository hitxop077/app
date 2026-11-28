package Mj;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: Mj.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010%J$\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000eHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J$\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000eHÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010%J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010 J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010 J\u0012\u00104\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010 J\u0012\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b7\u0010%J\u008c\u0002\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010 J\u0010\u0010<\u001a\u00020;HÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010 \"\u0004\bD\u0010ER$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010B\u001a\u0004\bF\u0010 \"\u0004\bG\u0010ER$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010H\u001a\u0004\b\u0006\u0010%\"\u0004\bI\u0010JR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010H\u001a\u0004\b\u0007\u0010%\"\u0004\bK\u0010JR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010H\u001a\u0004\b\b\u0010%\"\u0004\bL\u0010JR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010B\u001a\u0004\bM\u0010 \"\u0004\bN\u0010ER$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010H\u001a\u0004\b\n\u0010%\"\u0004\bO\u0010JR$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010H\u001a\u0004\b\u000b\u0010%\"\u0004\bP\u0010JR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010H\u001a\u0004\b\f\u0010%\"\u0004\bQ\u0010JR6\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010R\u001a\u0004\bS\u0010-\"\u0004\bT\u0010UR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010V\u001a\u0004\bW\u0010/\"\u0004\bX\u0010YR6\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\bZ\u0010-\"\u0004\b[\u0010UR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010H\u001a\u0004\b\u0014\u0010%\"\u0004\b\\\u0010JR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010B\u001a\u0004\b]\u0010 \"\u0004\b^\u0010ER$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010B\u001a\u0004\b_\u0010 \"\u0004\b`\u0010ER$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010a\u001a\u0004\bb\u00105\"\u0004\bc\u0010dR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010B\u001a\u0004\be\u0010 \"\u0004\bf\u0010ER$\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010H\u001a\u0004\bg\u0010%\"\u0004\bh\u0010JR\u0014\u0010i\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010B¨\u0006j"}, d2 = {"LMj/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "vpa", "pspName", "", SDKConstants.IS_LITE_ELIGIBLE, "isLiteOfflineEligible", "isLiteAutopayEligible", "mpinSet", "isAOTPSupportedOnBank", "isAsbaEnabled", "isSBMDEnabled", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bankAccountFeatureList", "LMj/Lx1jI;", "upiInternationalDetails", "LMj/JQAVH;", "upiCredsAllowed", "isBioAuthEligible", "bioAuthStatus", "bioAuthTxnLimit", "", "bioAuthActivationTime", SDKConstants.PG_BIO_AUTH_REF, "upiCircleEligible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;LMj/Lx1jI;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)V", "isMpinSet", "()Z", "getCredsAsJson", "()Ljava/lang/String;", "isFormat2Bank", "component1", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Ljava/util/ArrayList;", "component11", "()LMj/Lx1jI;", "component12", "component13", "component14", "component15", "component16", "()Ljava/lang/Long;", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;LMj/Lx1jI;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)LMj/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVpa", "setVpa", "(Ljava/lang/String;)V", "getPspName", "setPspName", "Ljava/lang/Boolean;", "setLiteEligible", "(Ljava/lang/Boolean;)V", "setLiteOfflineEligible", "setLiteAutopayEligible", "getMpinSet", "setMpinSet", "setAOTPSupportedOnBank", "setAsbaEnabled", "setSBMDEnabled", "Ljava/util/ArrayList;", "getBankAccountFeatureList", "setBankAccountFeatureList", "(Ljava/util/ArrayList;)V", "LMj/Lx1jI;", "getUpiInternationalDetails", "setUpiInternationalDetails", "(LMj/Lx1jI;)V", "getUpiCredsAllowed", "setUpiCredsAllowed", "setBioAuthEligible", "getBioAuthStatus", "setBioAuthStatus", "getBioAuthTxnLimit", "setBioAuthTxnLimit", "Ljava/lang/Long;", "getBioAuthActivationTime", "setBioAuthActivationTime", "(Ljava/lang/Long;)V", "getBioAuthRef", "setBioAuthRef", "getUpiCircleEligible", "setUpiCircleEligible", "FEATURE_ENABLED_CONSTANT", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiBankPspDetail extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;
    private final String FEATURE_ENABLED_CONSTANT;

    @SerializedName("bankAccountFeatureList")
    private ArrayList<String> bankAccountFeatureList;

    @SerializedName("bioAuthActivationTime")
    private Long bioAuthActivationTime;

    @SerializedName(SDKConstants.PG_BIO_AUTH_REF)
    private String bioAuthRef;

    @SerializedName("bioAuthStatus")
    private String bioAuthStatus;

    @SerializedName("bioAuthTxnLimit")
    private String bioAuthTxnLimit;

    @SerializedName("isAOTPSupportedOnBank")
    private Boolean isAOTPSupportedOnBank;

    @SerializedName("isAsbaEnabled")
    private Boolean isAsbaEnabled;

    @SerializedName("isBioAuthEligible")
    private Boolean isBioAuthEligible;

    @SerializedName("isLiteAutopayEligible")
    private Boolean isLiteAutopayEligible;

    @SerializedName(SDKConstants.IS_LITE_ELIGIBLE)
    private Boolean isLiteEligible;

    @SerializedName("isLiteOfflineEligible")
    private Boolean isLiteOfflineEligible;

    @SerializedName("isSBMDEnabled")
    private Boolean isSBMDEnabled;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("upiCircleEligible")
    private Boolean upiCircleEligible;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<UpiCredsAllowed> upiCredsAllowed;

    @SerializedName("internationalDetails")
    private UpiInternationalDetails upiInternationalDetails;

    @SerializedName("vpa")
    private String vpa;

    public UpiBankPspDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiBankPspDetail copy$default(UpiBankPspDetail upiBankPspDetail, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, Boolean bool4, Boolean bool5, Boolean bool6, ArrayList arrayList, UpiInternationalDetails lx1jI, ArrayList arrayList2, Boolean bool7, String str4, String str5, Long l10, String str6, Boolean bool8, int i10, Object obj) {
        Boolean bool9;
        String str7;
        String str8 = (i10 & 1) != 0 ? upiBankPspDetail.vpa : str;
        String str9 = (i10 & 2) != 0 ? upiBankPspDetail.pspName : str2;
        Boolean bool10 = (i10 & 4) != 0 ? upiBankPspDetail.isLiteEligible : bool;
        Boolean bool11 = (i10 & 8) != 0 ? upiBankPspDetail.isLiteOfflineEligible : bool2;
        Boolean bool12 = (i10 & 16) != 0 ? upiBankPspDetail.isLiteAutopayEligible : bool3;
        String str10 = (i10 & 32) != 0 ? upiBankPspDetail.mpinSet : str3;
        Boolean bool13 = (i10 & 64) != 0 ? upiBankPspDetail.isAOTPSupportedOnBank : bool4;
        Boolean bool14 = (i10 & 128) != 0 ? upiBankPspDetail.isAsbaEnabled : bool5;
        Boolean bool15 = (i10 & 256) != 0 ? upiBankPspDetail.isSBMDEnabled : bool6;
        ArrayList arrayList3 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? upiBankPspDetail.bankAccountFeatureList : arrayList;
        UpiInternationalDetails lx1jI2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? upiBankPspDetail.upiInternationalDetails : lx1jI;
        ArrayList arrayList4 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? upiBankPspDetail.upiCredsAllowed : arrayList2;
        Boolean bool16 = (i10 & 4096) != 0 ? upiBankPspDetail.isBioAuthEligible : bool7;
        String str11 = (i10 & 8192) != 0 ? upiBankPspDetail.bioAuthStatus : str4;
        String str12 = str8;
        String str13 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? upiBankPspDetail.bioAuthTxnLimit : str5;
        Long l11 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? upiBankPspDetail.bioAuthActivationTime : l10;
        String str14 = (i10 & 65536) != 0 ? upiBankPspDetail.bioAuthRef : str6;
        if ((i10 & 131072) != 0) {
            str7 = str14;
            bool9 = upiBankPspDetail.upiCircleEligible;
        } else {
            bool9 = bool8;
            str7 = str14;
        }
        return upiBankPspDetail.copy(str12, str9, bool10, bool11, bool12, str10, bool13, bool14, bool15, arrayList3, lx1jI2, arrayList4, bool16, str11, str13, l11, str7, bool9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    public final ArrayList<String> component10() {
        return this.bankAccountFeatureList;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final UpiInternationalDetails getUpiInternationalDetails() {
        return this.upiInternationalDetails;
    }

    public final ArrayList<UpiCredsAllowed> component12() {
        return this.upiCredsAllowed;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsBioAuthEligible() {
        return this.isBioAuthEligible;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBioAuthStatus() {
        return this.bioAuthStatus;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBioAuthTxnLimit() {
        return this.bioAuthTxnLimit;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getBioAuthActivationTime() {
        return this.bioAuthActivationTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getUpiCircleEligible() {
        return this.upiCircleEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsLiteEligible() {
        return this.isLiteEligible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsLiteOfflineEligible() {
        return this.isLiteOfflineEligible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsLiteAutopayEligible() {
        return this.isLiteAutopayEligible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsAOTPSupportedOnBank() {
        return this.isAOTPSupportedOnBank;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsAsbaEnabled() {
        return this.isAsbaEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsSBMDEnabled() {
        return this.isSBMDEnabled;
    }

    public final UpiBankPspDetail copy(String vpa, String pspName, Boolean isLiteEligible, Boolean isLiteOfflineEligible, Boolean isLiteAutopayEligible, String mpinSet, Boolean isAOTPSupportedOnBank, Boolean isAsbaEnabled, Boolean isSBMDEnabled, ArrayList<String> bankAccountFeatureList, UpiInternationalDetails upiInternationalDetails, ArrayList<UpiCredsAllowed> upiCredsAllowed, Boolean isBioAuthEligible, String bioAuthStatus, String bioAuthTxnLimit, Long bioAuthActivationTime, String bioAuthRef, Boolean upiCircleEligible) {
        return new UpiBankPspDetail(vpa, pspName, isLiteEligible, isLiteOfflineEligible, isLiteAutopayEligible, mpinSet, isAOTPSupportedOnBank, isAsbaEnabled, isSBMDEnabled, bankAccountFeatureList, upiInternationalDetails, upiCredsAllowed, isBioAuthEligible, bioAuthStatus, bioAuthTxnLimit, bioAuthActivationTime, bioAuthRef, upiCircleEligible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiBankPspDetail)) {
            return false;
        }
        UpiBankPspDetail upiBankPspDetail = (UpiBankPspDetail) other;
        return Intrinsics.areEqual(this.vpa, upiBankPspDetail.vpa) && Intrinsics.areEqual(this.pspName, upiBankPspDetail.pspName) && Intrinsics.areEqual(this.isLiteEligible, upiBankPspDetail.isLiteEligible) && Intrinsics.areEqual(this.isLiteOfflineEligible, upiBankPspDetail.isLiteOfflineEligible) && Intrinsics.areEqual(this.isLiteAutopayEligible, upiBankPspDetail.isLiteAutopayEligible) && Intrinsics.areEqual(this.mpinSet, upiBankPspDetail.mpinSet) && Intrinsics.areEqual(this.isAOTPSupportedOnBank, upiBankPspDetail.isAOTPSupportedOnBank) && Intrinsics.areEqual(this.isAsbaEnabled, upiBankPspDetail.isAsbaEnabled) && Intrinsics.areEqual(this.isSBMDEnabled, upiBankPspDetail.isSBMDEnabled) && Intrinsics.areEqual(this.bankAccountFeatureList, upiBankPspDetail.bankAccountFeatureList) && Intrinsics.areEqual(this.upiInternationalDetails, upiBankPspDetail.upiInternationalDetails) && Intrinsics.areEqual(this.upiCredsAllowed, upiBankPspDetail.upiCredsAllowed) && Intrinsics.areEqual(this.isBioAuthEligible, upiBankPspDetail.isBioAuthEligible) && Intrinsics.areEqual(this.bioAuthStatus, upiBankPspDetail.bioAuthStatus) && Intrinsics.areEqual(this.bioAuthTxnLimit, upiBankPspDetail.bioAuthTxnLimit) && Intrinsics.areEqual(this.bioAuthActivationTime, upiBankPspDetail.bioAuthActivationTime) && Intrinsics.areEqual(this.bioAuthRef, upiBankPspDetail.bioAuthRef) && Intrinsics.areEqual(this.upiCircleEligible, upiBankPspDetail.upiCircleEligible);
    }

    public final ArrayList<String> getBankAccountFeatureList() {
        return this.bankAccountFeatureList;
    }

    public final Long getBioAuthActivationTime() {
        return this.bioAuthActivationTime;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final String getBioAuthStatus() {
        return this.bioAuthStatus;
    }

    public final String getBioAuthTxnLimit() {
        return this.bioAuthTxnLimit;
    }

    public final String getCredsAsJson() {
        Gson gson = new Gson();
        ArrayList<UpiCredsAllowed> arrayList = this.upiCredsAllowed;
        if (arrayList != null) {
            String json = gson.toJson(arrayList);
            Intrinsics.checkNotNull(json);
            return json;
        }
        String json2 = gson.toJson(arrayList);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        return json2;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final Boolean getUpiCircleEligible() {
        return this.upiCircleEligible;
    }

    public final ArrayList<UpiCredsAllowed> getUpiCredsAllowed() {
        return this.upiCredsAllowed;
    }

    public final UpiInternationalDetails getUpiInternationalDetails() {
        return this.upiInternationalDetails;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.vpa;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pspName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isLiteEligible;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLiteOfflineEligible;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isLiteAutopayEligible;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.mpinSet;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool4 = this.isAOTPSupportedOnBank;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isAsbaEnabled;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isSBMDEnabled;
        int iHashCode9 = (iHashCode8 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        ArrayList<String> arrayList = this.bankAccountFeatureList;
        int iHashCode10 = (iHashCode9 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        UpiInternationalDetails lx1jI = this.upiInternationalDetails;
        int iHashCode11 = (iHashCode10 + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31;
        ArrayList<UpiCredsAllowed> arrayList2 = this.upiCredsAllowed;
        int iHashCode12 = (iHashCode11 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Boolean bool7 = this.isBioAuthEligible;
        int iHashCode13 = (iHashCode12 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str4 = this.bioAuthStatus;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bioAuthTxnLimit;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l10 = this.bioAuthActivationTime;
        int iHashCode16 = (iHashCode15 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str6 = this.bioAuthRef;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool8 = this.upiCircleEligible;
        return iHashCode17 + (bool8 != null ? bool8.hashCode() : 0);
    }

    public final Boolean isAOTPSupportedOnBank() {
        return this.isAOTPSupportedOnBank;
    }

    public final Boolean isAsbaEnabled() {
        return this.isAsbaEnabled;
    }

    public final Boolean isBioAuthEligible() {
        return this.isBioAuthEligible;
    }

    public final boolean isFormat2Bank() {
        ArrayList<UpiCredsAllowed> arrayList = this.upiCredsAllowed;
        if (arrayList == null) {
            return false;
        }
        Intrinsics.checkNotNull(arrayList);
        Iterator<UpiCredsAllowed> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            UpiCredsAllowed next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (StringsKt.equals("ATMPIN", next.getCredsAllowedSubtype(), true)) {
                return true;
            }
        }
        return false;
    }

    public final Boolean isLiteAutopayEligible() {
        return this.isLiteAutopayEligible;
    }

    public final Boolean isLiteEligible() {
        return this.isLiteEligible;
    }

    public final Boolean isLiteOfflineEligible() {
        return this.isLiteOfflineEligible;
    }

    public final boolean isMpinSet() {
        if (TextUtils.isEmpty(this.mpinSet)) {
            return false;
        }
        return StringsKt.equals(this.FEATURE_ENABLED_CONSTANT, this.mpinSet, true);
    }

    public final Boolean isSBMDEnabled() {
        return this.isSBMDEnabled;
    }

    public final void setAOTPSupportedOnBank(Boolean bool) {
        this.isAOTPSupportedOnBank = bool;
    }

    public final void setAsbaEnabled(Boolean bool) {
        this.isAsbaEnabled = bool;
    }

    public final void setBankAccountFeatureList(ArrayList<String> arrayList) {
        this.bankAccountFeatureList = arrayList;
    }

    public final void setBioAuthActivationTime(Long l10) {
        this.bioAuthActivationTime = l10;
    }

    public final void setBioAuthEligible(Boolean bool) {
        this.isBioAuthEligible = bool;
    }

    public final void setBioAuthRef(String str) {
        this.bioAuthRef = str;
    }

    public final void setBioAuthStatus(String str) {
        this.bioAuthStatus = str;
    }

    public final void setBioAuthTxnLimit(String str) {
        this.bioAuthTxnLimit = str;
    }

    public final void setLiteAutopayEligible(Boolean bool) {
        this.isLiteAutopayEligible = bool;
    }

    public final void setLiteEligible(Boolean bool) {
        this.isLiteEligible = bool;
    }

    public final void setLiteOfflineEligible(Boolean bool) {
        this.isLiteOfflineEligible = bool;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setSBMDEnabled(Boolean bool) {
        this.isSBMDEnabled = bool;
    }

    public final void setUpiCircleEligible(Boolean bool) {
        this.upiCircleEligible = bool;
    }

    public final void setUpiCredsAllowed(ArrayList<UpiCredsAllowed> arrayList) {
        this.upiCredsAllowed = arrayList;
    }

    public final void setUpiInternationalDetails(UpiInternationalDetails lx1jI) {
        this.upiInternationalDetails = lx1jI;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "UpiBankPspDetail(vpa=" + this.vpa + ", pspName=" + this.pspName + ", isLiteEligible=" + this.isLiteEligible + ", isLiteOfflineEligible=" + this.isLiteOfflineEligible + ", isLiteAutopayEligible=" + this.isLiteAutopayEligible + ", mpinSet=" + this.mpinSet + ", isAOTPSupportedOnBank=" + this.isAOTPSupportedOnBank + ", isAsbaEnabled=" + this.isAsbaEnabled + ", isSBMDEnabled=" + this.isSBMDEnabled + ", bankAccountFeatureList=" + this.bankAccountFeatureList + ", upiInternationalDetails=" + this.upiInternationalDetails + ", upiCredsAllowed=" + this.upiCredsAllowed + ", isBioAuthEligible=" + this.isBioAuthEligible + ", bioAuthStatus=" + this.bioAuthStatus + ", bioAuthTxnLimit=" + this.bioAuthTxnLimit + ", bioAuthActivationTime=" + this.bioAuthActivationTime + ", bioAuthRef=" + this.bioAuthRef + ", upiCircleEligible=" + this.upiCircleEligible + ")";
    }

    public /* synthetic */ UpiBankPspDetail(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, Boolean bool4, Boolean bool5, Boolean bool6, ArrayList arrayList, UpiInternationalDetails lx1jI, ArrayList arrayList2, Boolean bool7, String str4, String str5, Long l10, String str6, Boolean bool8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : bool3, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : bool4, (i10 & 128) != 0 ? null : bool5, (i10 & 256) != 0 ? null : bool6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new ArrayList() : arrayList, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new UpiInternationalDetails(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : lx1jI, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? new ArrayList() : arrayList2, (i10 & 4096) != 0 ? null : bool7, (i10 & 8192) != 0 ? null : str4, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : l10, (i10 & 65536) != 0 ? null : str6, (i10 & 131072) != 0 ? null : bool8);
    }

    public UpiBankPspDetail(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, Boolean bool4, Boolean bool5, Boolean bool6, ArrayList<String> arrayList, UpiInternationalDetails lx1jI, ArrayList<UpiCredsAllowed> arrayList2, Boolean bool7, String str4, String str5, Long l10, String str6, Boolean bool8) {
        this.vpa = str;
        this.pspName = str2;
        this.isLiteEligible = bool;
        this.isLiteOfflineEligible = bool2;
        this.isLiteAutopayEligible = bool3;
        this.mpinSet = str3;
        this.isAOTPSupportedOnBank = bool4;
        this.isAsbaEnabled = bool5;
        this.isSBMDEnabled = bool6;
        this.bankAccountFeatureList = arrayList;
        this.upiInternationalDetails = lx1jI;
        this.upiCredsAllowed = arrayList2;
        this.isBioAuthEligible = bool7;
        this.bioAuthStatus = str4;
        this.bioAuthTxnLimit = str5;
        this.bioAuthActivationTime = l10;
        this.bioAuthRef = str6;
        this.upiCircleEligible = bool8;
        this.FEATURE_ENABLED_CONSTANT = "Y";
    }
}
