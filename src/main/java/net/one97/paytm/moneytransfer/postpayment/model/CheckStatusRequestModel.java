package net.one97.paytm.moneytransfer.postpayment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJÂ\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b$\u0010\u001fJ\u001a\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u0010#R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u00101R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b;\u00101R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b<\u0010/\u001a\u0004\b=\u00101R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u00101R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b@\u0010/\u001a\u0004\bA\u00101R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bC\u00101R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010/\u001a\u0004\bE\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\bG\u0010#R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u001fR\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bK\u0010/\u001a\u0004\bL\u00101R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u0010*\u001a\u0004\bN\u0010#¨\u0006O"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/model/CheckStatusRequestModel;", "Landroid/os/Parcelable;", "", "flow", "txnId", "", "fetchFromBFF", "txnAmount", "apiTag", "screenName", "skipApiTimer", "isLiteAutoPayFlow", "isMandateAFAFlow", "addMultiLingualSupport", "addSuccessRevampSupport", "addShareReceiptSupport", "addPaymentSummaryCardSupport", "pollingConfig", "", "firstPollDelay", "isLiteFlow", "orchestrationSourceHint", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZZLjava/lang/String;IZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZZLjava/lang/String;IZLjava/lang/String;)Lnet/one97/paytm/moneytransfer/postpayment/model/CheckStatusRequestModel;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zPJpxWz", "vo5p9AUA", "uYRSwDm", "gmzPK", "Z", "oZ7qYn", "()Z", "zYD7SXW6", "uTIfLNK0", "xINpNt2d", "dUI84", "fdmP9GD", "getScreenName", "vskcqLTQ", "q1ORKN", "pz7TsV", "yxejkub", "dNE3s", "rJCQt16", "i2VlO", "eLbhX59K", "zigsCJW", "osx7Pl0E", "ca3iT", "ivfTYNl", "bBHqyf", "zDWsfFRp", "xnFvJEz", "qLLw0g", "cOkM2", "I", "rjljd6i", "sRtu3PUY", "mTWLV", "ytgMq", "getOrchestrationSourceHint", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckStatusRequestModel implements Parcelable {
    public static final Parcelable.Creator<CheckStatusRequestModel> CREATOR = new MY3jR();
    public static final int lw3QOa = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final boolean addPaymentSummaryCardSupport;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public final int firstPollDelay;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final boolean addShareReceiptSupport;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final boolean isMandateAFAFlow;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String screenName;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final boolean fetchFromBFF;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final boolean addMultiLingualSupport;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String flow;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final boolean isLiteAutoPayFlow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final boolean isLiteFlow;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String txnId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final boolean skipApiTimer;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String apiTag;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final String pollingConfig;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public final String orchestrationSourceHint;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String txnAmount;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final boolean addSuccessRevampSupport;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CheckStatusRequestModel[] newArray(int i10) {
            return new CheckStatusRequestModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CheckStatusRequestModel createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            String string3 = parcel.readString();
            boolean z12 = z10;
            String string4 = parcel.readString();
            boolean z13 = z12;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            String string6 = parcel.readString();
            boolean z14 = z13;
            int i10 = parcel.readInt();
            if (parcel.readInt() == 0) {
                z14 = false;
            }
            return new CheckStatusRequestModel(string, string2, z11, string3, string4, string5, z13, z13, z13, z13, z13, z13, z13, string6, i10, z14, parcel.readString());
        }
    }

    public CheckStatusRequestModel(String str, String str2, boolean z10, String str3, String apiTag, String screenName, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str4, int i10, boolean z18, String orchestrationSourceHint) {
        Intrinsics.checkNotNullParameter(apiTag, "apiTag");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(orchestrationSourceHint, "orchestrationSourceHint");
        this.flow = str;
        this.txnId = str2;
        this.fetchFromBFF = z10;
        this.txnAmount = str3;
        this.apiTag = apiTag;
        this.screenName = screenName;
        this.skipApiTimer = z11;
        this.isLiteAutoPayFlow = z12;
        this.isMandateAFAFlow = z13;
        this.addMultiLingualSupport = z14;
        this.addSuccessRevampSupport = z15;
        this.addShareReceiptSupport = z16;
        this.addPaymentSummaryCardSupport = z17;
        this.pollingConfig = str4;
        this.firstPollDelay = i10;
        this.isLiteFlow = z18;
        this.orchestrationSourceHint = orchestrationSourceHint;
    }

    public static /* synthetic */ CheckStatusRequestModel aXYSYCVY(CheckStatusRequestModel checkStatusRequestModel, String str, String str2, boolean z10, String str3, String str4, String str5, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, int i10, boolean z18, String str7, int i11, Object obj) {
        String str8;
        boolean z19;
        String str9 = (i11 & 1) != 0 ? checkStatusRequestModel.flow : str;
        String str10 = (i11 & 2) != 0 ? checkStatusRequestModel.txnId : str2;
        boolean z20 = (i11 & 4) != 0 ? checkStatusRequestModel.fetchFromBFF : z10;
        String str11 = (i11 & 8) != 0 ? checkStatusRequestModel.txnAmount : str3;
        String str12 = (i11 & 16) != 0 ? checkStatusRequestModel.apiTag : str4;
        String str13 = (i11 & 32) != 0 ? checkStatusRequestModel.screenName : str5;
        boolean z21 = (i11 & 64) != 0 ? checkStatusRequestModel.skipApiTimer : z11;
        boolean z22 = (i11 & 128) != 0 ? checkStatusRequestModel.isLiteAutoPayFlow : z12;
        boolean z23 = (i11 & 256) != 0 ? checkStatusRequestModel.isMandateAFAFlow : z13;
        boolean z24 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? checkStatusRequestModel.addMultiLingualSupport : z14;
        boolean z25 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? checkStatusRequestModel.addSuccessRevampSupport : z15;
        boolean z26 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? checkStatusRequestModel.addShareReceiptSupport : z16;
        boolean z27 = (i11 & 4096) != 0 ? checkStatusRequestModel.addPaymentSummaryCardSupport : z17;
        String str14 = (i11 & 8192) != 0 ? checkStatusRequestModel.pollingConfig : str6;
        String str15 = str9;
        int i12 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? checkStatusRequestModel.firstPollDelay : i10;
        boolean z28 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? checkStatusRequestModel.isLiteFlow : z18;
        if ((i11 & 65536) != 0) {
            z19 = z28;
            str8 = checkStatusRequestModel.orchestrationSourceHint;
        } else {
            str8 = str7;
            z19 = z28;
        }
        return checkStatusRequestModel.eszJ2B0a(str15, str10, z20, str11, str12, str13, z21, z22, z23, z24, z25, z26, z27, str14, i12, z19, str8);
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getApiTag() {
        return this.apiTag;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final boolean getAddMultiLingualSupport() {
        return this.addMultiLingualSupport;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckStatusRequestModel)) {
            return false;
        }
        CheckStatusRequestModel checkStatusRequestModel = (CheckStatusRequestModel) other;
        return Intrinsics.areEqual(this.flow, checkStatusRequestModel.flow) && Intrinsics.areEqual(this.txnId, checkStatusRequestModel.txnId) && this.fetchFromBFF == checkStatusRequestModel.fetchFromBFF && Intrinsics.areEqual(this.txnAmount, checkStatusRequestModel.txnAmount) && Intrinsics.areEqual(this.apiTag, checkStatusRequestModel.apiTag) && Intrinsics.areEqual(this.screenName, checkStatusRequestModel.screenName) && this.skipApiTimer == checkStatusRequestModel.skipApiTimer && this.isLiteAutoPayFlow == checkStatusRequestModel.isLiteAutoPayFlow && this.isMandateAFAFlow == checkStatusRequestModel.isMandateAFAFlow && this.addMultiLingualSupport == checkStatusRequestModel.addMultiLingualSupport && this.addSuccessRevampSupport == checkStatusRequestModel.addSuccessRevampSupport && this.addShareReceiptSupport == checkStatusRequestModel.addShareReceiptSupport && this.addPaymentSummaryCardSupport == checkStatusRequestModel.addPaymentSummaryCardSupport && Intrinsics.areEqual(this.pollingConfig, checkStatusRequestModel.pollingConfig) && this.firstPollDelay == checkStatusRequestModel.firstPollDelay && this.isLiteFlow == checkStatusRequestModel.isLiteFlow && Intrinsics.areEqual(this.orchestrationSourceHint, checkStatusRequestModel.orchestrationSourceHint);
    }

    public final CheckStatusRequestModel eszJ2B0a(String flow, String txnId, boolean fetchFromBFF, String txnAmount, String apiTag, String screenName, boolean skipApiTimer, boolean isLiteAutoPayFlow, boolean isMandateAFAFlow, boolean addMultiLingualSupport, boolean addSuccessRevampSupport, boolean addShareReceiptSupport, boolean addPaymentSummaryCardSupport, String pollingConfig, int firstPollDelay, boolean isLiteFlow, String orchestrationSourceHint) {
        Intrinsics.checkNotNullParameter(apiTag, "apiTag");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(orchestrationSourceHint, "orchestrationSourceHint");
        return new CheckStatusRequestModel(flow, txnId, fetchFromBFF, txnAmount, apiTag, screenName, skipApiTimer, isLiteAutoPayFlow, isMandateAFAFlow, addMultiLingualSupport, addSuccessRevampSupport, addShareReceiptSupport, addPaymentSummaryCardSupport, pollingConfig, firstPollDelay, isLiteFlow, orchestrationSourceHint);
    }

    public int hashCode() {
        String str = this.flow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.fetchFromBFF)) * 31;
        String str3 = this.txnAmount;
        int iHashCode3 = (((((((((((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.apiTag.hashCode()) * 31) + this.screenName.hashCode()) * 31) + Boolean.hashCode(this.skipApiTimer)) * 31) + Boolean.hashCode(this.isLiteAutoPayFlow)) * 31) + Boolean.hashCode(this.isMandateAFAFlow)) * 31) + Boolean.hashCode(this.addMultiLingualSupport)) * 31) + Boolean.hashCode(this.addSuccessRevampSupport)) * 31) + Boolean.hashCode(this.addShareReceiptSupport)) * 31) + Boolean.hashCode(this.addPaymentSummaryCardSupport)) * 31;
        String str4 = this.pollingConfig;
        return ((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.firstPollDelay)) * 31) + Boolean.hashCode(this.isLiteFlow)) * 31) + this.orchestrationSourceHint.hashCode();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final boolean getAddShareReceiptSupport() {
        return this.addShareReceiptSupport;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final boolean getIsLiteFlow() {
        return this.isLiteFlow;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final boolean getFetchFromBFF() {
        return this.fetchFromBFF;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final boolean getAddSuccessRevampSupport() {
        return this.addSuccessRevampSupport;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final boolean getSkipApiTimer() {
        return this.skipApiTimer;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getPollingConfig() {
        return this.pollingConfig;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final boolean getIsMandateAFAFlow() {
        return this.isMandateAFAFlow;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final int getFirstPollDelay() {
        return this.firstPollDelay;
    }

    public String toString() {
        return "CheckStatusRequestModel(flow=" + this.flow + ", txnId=" + this.txnId + ", fetchFromBFF=" + this.fetchFromBFF + ", txnAmount=" + this.txnAmount + ", apiTag=" + this.apiTag + ", screenName=" + this.screenName + ", skipApiTimer=" + this.skipApiTimer + ", isLiteAutoPayFlow=" + this.isLiteAutoPayFlow + ", isMandateAFAFlow=" + this.isMandateAFAFlow + ", addMultiLingualSupport=" + this.addMultiLingualSupport + ", addSuccessRevampSupport=" + this.addSuccessRevampSupport + ", addShareReceiptSupport=" + this.addShareReceiptSupport + ", addPaymentSummaryCardSupport=" + this.addPaymentSummaryCardSupport + ", pollingConfig=" + this.pollingConfig + ", firstPollDelay=" + this.firstPollDelay + ", isLiteFlow=" + this.isLiteFlow + ", orchestrationSourceHint=" + this.orchestrationSourceHint + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.flow);
        dest.writeString(this.txnId);
        dest.writeInt(this.fetchFromBFF ? 1 : 0);
        dest.writeString(this.txnAmount);
        dest.writeString(this.apiTag);
        dest.writeString(this.screenName);
        dest.writeInt(this.skipApiTimer ? 1 : 0);
        dest.writeInt(this.isLiteAutoPayFlow ? 1 : 0);
        dest.writeInt(this.isMandateAFAFlow ? 1 : 0);
        dest.writeInt(this.addMultiLingualSupport ? 1 : 0);
        dest.writeInt(this.addSuccessRevampSupport ? 1 : 0);
        dest.writeInt(this.addShareReceiptSupport ? 1 : 0);
        dest.writeInt(this.addPaymentSummaryCardSupport ? 1 : 0);
        dest.writeString(this.pollingConfig);
        dest.writeInt(this.firstPollDelay);
        dest.writeInt(this.isLiteFlow ? 1 : 0);
        dest.writeString(this.orchestrationSourceHint);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final boolean getIsLiteAutoPayFlow() {
        return this.isLiteAutoPayFlow;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final boolean getAddPaymentSummaryCardSupport() {
        return this.addPaymentSummaryCardSupport;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    public /* synthetic */ CheckStatusRequestModel(String str, String str2, boolean z10, String str3, String str4, String str5, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, int i10, boolean z18, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? null : str3, str4, str5, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? false : z12, (i11 & 256) != 0 ? false : z13, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z14, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z15, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z16, (i11 & 4096) != 0 ? false : z17, (i11 & 8192) != 0 ? null : str6, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 0 : i10, (32768 & i11) != 0 ? false : z18, (i11 & 65536) != 0 ? "CHECK_STATUS" : str7);
    }
}
