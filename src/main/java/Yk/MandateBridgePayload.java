package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: renamed from: Yk.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017Jè\u0001\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b$\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b-\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b2\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b4\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b6\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010#\u001a\u0004\b'\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010#\u001a\u0004\b+\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b8\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b5\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b3\u0010\u001bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b.\u0010\u001bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b0\u0010\u001b¨\u00069"}, d2 = {"LYk/LNd998w;", "", "", "flowType", "type", "LYk/RFQ3AA8;", "data", "txnId", "screenName", "flowName", "mandateSubType", "subTitle", "receiverProfileImage", "profileBgColor", "profileTextColor", "accRef", p524r4.HicDZW.KEY_ACC_REF_ID, "pspName", SDKConstants.PAYEE_VPA, "payeeVPA", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabelPaymentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;LYk/RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;LYk/RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LYk/LNd998w;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlowType", "aXYSYCVY", "jAM6dcNA", "eLbhX59K", "LYk/RFQ3AA8;", "ivfTYNl", "()LYk/RFQ3AA8;", "zDWsfFRp", "rJCQt16", "yxejkub", "osx7Pl0E", "getFlowName", "dUI84", "oZ7qYn", "mTWLV", "rjljd6i", "uYRSwDm", "zPJpxWz", "qLLw0g", "q1ORKN", "uTIfLNK0", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateBridgePayload {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("mandateSubType")
    private final String mandateSubType;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("data")
    private final MandateBridgeData data;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("flowType")
    private final String flowType;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("screenName")
    private final String screenName;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata and from toString */
    @SerializedName("eventLabelPaymentType")
    private final String eventLabelPaymentType;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata and from toString */
    @SerializedName("payeeVPA")
    private final String payeeVPA;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("subTitle")
    private final String subTitle;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("flowName")
    private final String flowName;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    @SerializedName("accRef")
    private final String accRef;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    @SerializedName("profileTextColor")
    private final String profileTextColor;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata and from toString */
    @SerializedName(TxnTagBottomSheetV3.EVENT_CATEGORY)
    private final String eventCategory;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName("receiverProfileImage")
    private final String receiverProfileImage;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    @SerializedName("pspName")
    private final String pspName;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("txnId")
    private final String txnId;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName("profileBgColor")
    private final String profileBgColor;

    public MandateBridgePayload() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ MandateBridgePayload aXYSYCVY(MandateBridgePayload mandateBridgePayload, String str, String str2, MandateBridgeData mandateBridgeData, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i10, Object obj) {
        String str18;
        String str19;
        String str20 = (i10 & 1) != 0 ? mandateBridgePayload.flowType : str;
        String str21 = (i10 & 2) != 0 ? mandateBridgePayload.type : str2;
        MandateBridgeData mandateBridgeData2 = (i10 & 4) != 0 ? mandateBridgePayload.data : mandateBridgeData;
        String str22 = (i10 & 8) != 0 ? mandateBridgePayload.txnId : str3;
        String str23 = (i10 & 16) != 0 ? mandateBridgePayload.screenName : str4;
        String str24 = (i10 & 32) != 0 ? mandateBridgePayload.flowName : str5;
        String str25 = (i10 & 64) != 0 ? mandateBridgePayload.mandateSubType : str6;
        String str26 = (i10 & 128) != 0 ? mandateBridgePayload.subTitle : str7;
        String str27 = (i10 & 256) != 0 ? mandateBridgePayload.receiverProfileImage : str8;
        String str28 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mandateBridgePayload.profileBgColor : str9;
        String str29 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mandateBridgePayload.profileTextColor : str10;
        String str30 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mandateBridgePayload.accRef : str11;
        String str31 = (i10 & 4096) != 0 ? mandateBridgePayload.accRefId : str12;
        String str32 = (i10 & 8192) != 0 ? mandateBridgePayload.pspName : str13;
        String str33 = str20;
        String str34 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mandateBridgePayload.payeeVpa : str14;
        String str35 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mandateBridgePayload.payeeVPA : str15;
        String str36 = (i10 & 65536) != 0 ? mandateBridgePayload.eventCategory : str16;
        if ((i10 & 131072) != 0) {
            str19 = str36;
            str18 = mandateBridgePayload.eventLabelPaymentType;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return mandateBridgePayload.eszJ2B0a(str33, str21, mandateBridgeData2, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str34, str35, str19, str18);
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getEventLabelPaymentType() {
        return this.eventLabelPaymentType;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAccRef() {
        return this.accRef;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateBridgePayload)) {
            return false;
        }
        MandateBridgePayload mandateBridgePayload = (MandateBridgePayload) other;
        return Intrinsics.areEqual(this.flowType, mandateBridgePayload.flowType) && Intrinsics.areEqual(this.type, mandateBridgePayload.type) && Intrinsics.areEqual(this.data, mandateBridgePayload.data) && Intrinsics.areEqual(this.txnId, mandateBridgePayload.txnId) && Intrinsics.areEqual(this.screenName, mandateBridgePayload.screenName) && Intrinsics.areEqual(this.flowName, mandateBridgePayload.flowName) && Intrinsics.areEqual(this.mandateSubType, mandateBridgePayload.mandateSubType) && Intrinsics.areEqual(this.subTitle, mandateBridgePayload.subTitle) && Intrinsics.areEqual(this.receiverProfileImage, mandateBridgePayload.receiverProfileImage) && Intrinsics.areEqual(this.profileBgColor, mandateBridgePayload.profileBgColor) && Intrinsics.areEqual(this.profileTextColor, mandateBridgePayload.profileTextColor) && Intrinsics.areEqual(this.accRef, mandateBridgePayload.accRef) && Intrinsics.areEqual(this.accRefId, mandateBridgePayload.accRefId) && Intrinsics.areEqual(this.pspName, mandateBridgePayload.pspName) && Intrinsics.areEqual(this.payeeVpa, mandateBridgePayload.payeeVpa) && Intrinsics.areEqual(this.payeeVPA, mandateBridgePayload.payeeVPA) && Intrinsics.areEqual(this.eventCategory, mandateBridgePayload.eventCategory) && Intrinsics.areEqual(this.eventLabelPaymentType, mandateBridgePayload.eventLabelPaymentType);
    }

    public final MandateBridgePayload eszJ2B0a(String flowType, String type, MandateBridgeData data, String txnId, String screenName, String flowName, String mandateSubType, String subTitle, String receiverProfileImage, String profileBgColor, String profileTextColor, String accRef, String accRefId, String pspName, String payeeVpa, String payeeVPA, String eventCategory, String eventLabelPaymentType) {
        return new MandateBridgePayload(flowType, type, data, txnId, screenName, flowName, mandateSubType, subTitle, receiverProfileImage, profileBgColor, profileTextColor, accRef, accRefId, pspName, payeeVpa, payeeVPA, eventCategory, eventLabelPaymentType);
    }

    public int hashCode() {
        String str = this.flowType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MandateBridgeData mandateBridgeData = this.data;
        int iHashCode3 = (iHashCode2 + (mandateBridgeData == null ? 0 : mandateBridgeData.hashCode())) * 31;
        String str3 = this.txnId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.screenName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.flowName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mandateSubType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.receiverProfileImage;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.profileBgColor;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.profileTextColor;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.accRef;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.accRefId;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pspName;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.payeeVpa;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.payeeVPA;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.eventCategory;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.eventLabelPaymentType;
        return iHashCode17 + (str17 != null ? str17.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final MandateBridgeData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getProfileTextColor() {
        return this.profileTextColor;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getProfileBgColor() {
        return this.profileBgColor;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getPayeeVPA() {
        return this.payeeVPA;
    }

    public String toString() {
        return "MandateBridgePayload(flowType=" + this.flowType + ", type=" + this.type + ", data=" + this.data + ", txnId=" + this.txnId + ", screenName=" + this.screenName + ", flowName=" + this.flowName + ", mandateSubType=" + this.mandateSubType + ", subTitle=" + this.subTitle + ", receiverProfileImage=" + this.receiverProfileImage + ", profileBgColor=" + this.profileBgColor + ", profileTextColor=" + this.profileTextColor + ", accRef=" + this.accRef + ", accRefId=" + this.accRefId + ", pspName=" + this.pspName + ", payeeVpa=" + this.payeeVpa + ", payeeVPA=" + this.payeeVPA + ", eventCategory=" + this.eventCategory + ", eventLabelPaymentType=" + this.eventLabelPaymentType + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getReceiverProfileImage() {
        return this.receiverProfileImage;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public MandateBridgePayload(String str, String str2, MandateBridgeData mandateBridgeData, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        this.flowType = str;
        this.type = str2;
        this.data = mandateBridgeData;
        this.txnId = str3;
        this.screenName = str4;
        this.flowName = str5;
        this.mandateSubType = str6;
        this.subTitle = str7;
        this.receiverProfileImage = str8;
        this.profileBgColor = str9;
        this.profileTextColor = str10;
        this.accRef = str11;
        this.accRefId = str12;
        this.pspName = str13;
        this.payeeVpa = str14;
        this.payeeVPA = str15;
        this.eventCategory = str16;
        this.eventLabelPaymentType = str17;
    }

    public /* synthetic */ MandateBridgePayload(String str, String str2, MandateBridgeData mandateBridgeData, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : mandateBridgeData, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str15, (i10 & 65536) != 0 ? null : str16, (i10 & 131072) != 0 ? null : str17);
    }
}
