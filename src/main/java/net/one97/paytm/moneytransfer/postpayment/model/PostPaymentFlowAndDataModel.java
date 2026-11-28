package net.one97.paytm.moneytransfer.postpayment.model;

import Ae.AAnYcst;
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
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u001a\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010!\"\u0004\b<\u0010=R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010!\"\u0004\b@\u0010=R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010:\u001a\u0004\bB\u0010!\"\u0004\bC\u0010=R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010:\u001a\u0004\bE\u0010!\"\u0004\bF\u0010=R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010:\u001a\u0004\b]\u0010!\"\u0004\b^\u0010=R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010(\u001a\u0004\b\u0014\u0010*\"\u0004\b`\u0010,¨\u0006a"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/model/PostPaymentFlowAndDataModel;", "Landroid/os/Parcelable;", "", "isSelfPushFlow", "isFromUnivP2P", "isFromScanFromPreviousFlow", "isFromCollectFromPreviousFlow", "isUserSilentDebCBChecked", "", "mPin", "mBioCred", "mArqc", "txnSubType", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "intlTxnReqDetails", "upiLiteFlow", "upiLiteDebitFlow", "LAe/AAnYcst$MY3jR;", "accountNumberOrVpaPayment", "mWalletToken", "isWalletFlow", "<init>", "(ZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;Ljava/lang/Boolean;Ljava/lang/Boolean;LAe/AAnYcst$MY3jR;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Z", "qLLw0g", "()Z", "setSelfPushFlow", "(Z)V", "vo5p9AUA", "zPJpxWz", "setFromUnivP2P", "gmzPK", "rjljd6i", "uYRSwDm", "zYD7SXW6", "oZ7qYn", "setFromCollectFromPreviousFlow", "xINpNt2d", "q1ORKN", "sMxPLer", "fdmP9GD", "Ljava/lang/String;", "zDWsfFRp", "jAM6dcNA", "(Ljava/lang/String;)V", "vskcqLTQ", "eLbhX59K", "rJCQt16", "pz7TsV", "getMArqc", "mTWLV", "dNE3s", "osx7Pl0E", "oyaOvpOs", "i2VlO", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "aXYSYCVY", "()Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "yxejkub", "(Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;)V", "zigsCJW", "Ljava/lang/Boolean;", "dUI84", "()Ljava/lang/Boolean;", "bsO5Vo", "(Ljava/lang/Boolean;)V", "ca3iT", "getUpiLiteDebitFlow", "n84TFkA9", "bBHqyf", "LAe/AAnYcst$MY3jR;", "eszJ2B0a", "()LAe/AAnYcst$MY3jR;", "uTIfLNK0", "(LAe/AAnYcst$MY3jR;)V", "xnFvJEz", "ivfTYNl", "rtsRj", "cOkM2", "setWalletFlow", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostPaymentFlowAndDataModel implements Parcelable {
    public static final Parcelable.Creator<PostPaymentFlowAndDataModel> CREATOR = new MY3jR();
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public AAnYcst.MY3jR accountNumberOrVpaPayment;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public boolean isWalletFlow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public Boolean upiLiteDebitFlow;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String txnSubType;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String mPin;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public boolean isFromScanFromPreviousFlow;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public UpiPluginInternationalTxnReqDetails intlTxnReqDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public boolean isSelfPushFlow;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String mArqc;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public boolean isFromUnivP2P;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String mBioCred;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public boolean isUserSilentDebCBChecked;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public String mWalletToken;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public boolean isFromCollectFromPreviousFlow;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public Boolean upiLiteFlow;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PostPaymentFlowAndDataModel[] newArray(int i10) {
            return new PostPaymentFlowAndDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PostPaymentFlowAndDataModel createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z10 = false;
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = (UpiPluginInternationalTxnReqDetails) parcel.readParcelable(PostPaymentFlowAndDataModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? true : z10);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0 ? true : z10);
            }
            AAnYcst.MY3jR mY3jRValueOf = parcel.readInt() != 0 ? AAnYcst.MY3jR.valueOf(parcel.readString()) : null;
            boolean z12 = true;
            Boolean bool = boolValueOf;
            Boolean bool2 = boolValueOf2;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                z12 = false;
            }
            return new PostPaymentFlowAndDataModel(z10, z11, z11, z11, z11, string, string2, string3, string4, upiPluginInternationalTxnReqDetails, bool, bool2, mY3jRValueOf, string5, z12);
        }
    }

    public PostPaymentFlowAndDataModel(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, String str2, String str3, String str4, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, Boolean bool, Boolean bool2, AAnYcst.MY3jR mY3jR, String str5, boolean z15) {
        this.isSelfPushFlow = z10;
        this.isFromUnivP2P = z11;
        this.isFromScanFromPreviousFlow = z12;
        this.isFromCollectFromPreviousFlow = z13;
        this.isUserSilentDebCBChecked = z14;
        this.mPin = str;
        this.mBioCred = str2;
        this.mArqc = str3;
        this.txnSubType = str4;
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
        this.upiLiteFlow = bool;
        this.upiLiteDebitFlow = bool2;
        this.accountNumberOrVpaPayment = mY3jR;
        this.mWalletToken = str5;
        this.isWalletFlow = z15;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final UpiPluginInternationalTxnReqDetails getIntlTxnReqDetails() {
        return this.intlTxnReqDetails;
    }

    public final void bsO5Vo(Boolean bool) {
        this.upiLiteFlow = bool;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Boolean getUpiLiteFlow() {
        return this.upiLiteFlow;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getMBioCred() {
        return this.mBioCred;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaymentFlowAndDataModel)) {
            return false;
        }
        PostPaymentFlowAndDataModel postPaymentFlowAndDataModel = (PostPaymentFlowAndDataModel) other;
        return this.isSelfPushFlow == postPaymentFlowAndDataModel.isSelfPushFlow && this.isFromUnivP2P == postPaymentFlowAndDataModel.isFromUnivP2P && this.isFromScanFromPreviousFlow == postPaymentFlowAndDataModel.isFromScanFromPreviousFlow && this.isFromCollectFromPreviousFlow == postPaymentFlowAndDataModel.isFromCollectFromPreviousFlow && this.isUserSilentDebCBChecked == postPaymentFlowAndDataModel.isUserSilentDebCBChecked && Intrinsics.areEqual(this.mPin, postPaymentFlowAndDataModel.mPin) && Intrinsics.areEqual(this.mBioCred, postPaymentFlowAndDataModel.mBioCred) && Intrinsics.areEqual(this.mArqc, postPaymentFlowAndDataModel.mArqc) && Intrinsics.areEqual(this.txnSubType, postPaymentFlowAndDataModel.txnSubType) && Intrinsics.areEqual(this.intlTxnReqDetails, postPaymentFlowAndDataModel.intlTxnReqDetails) && Intrinsics.areEqual(this.upiLiteFlow, postPaymentFlowAndDataModel.upiLiteFlow) && Intrinsics.areEqual(this.upiLiteDebitFlow, postPaymentFlowAndDataModel.upiLiteDebitFlow) && this.accountNumberOrVpaPayment == postPaymentFlowAndDataModel.accountNumberOrVpaPayment && Intrinsics.areEqual(this.mWalletToken, postPaymentFlowAndDataModel.mWalletToken) && this.isWalletFlow == postPaymentFlowAndDataModel.isWalletFlow;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final AAnYcst.MY3jR getAccountNumberOrVpaPayment() {
        return this.accountNumberOrVpaPayment;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isSelfPushFlow) * 31) + Boolean.hashCode(this.isFromUnivP2P)) * 31) + Boolean.hashCode(this.isFromScanFromPreviousFlow)) * 31) + Boolean.hashCode(this.isFromCollectFromPreviousFlow)) * 31) + Boolean.hashCode(this.isUserSilentDebCBChecked)) * 31;
        String str = this.mPin;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mBioCred;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mArqc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.txnSubType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = this.intlTxnReqDetails;
        int iHashCode6 = (iHashCode5 + (upiPluginInternationalTxnReqDetails == null ? 0 : upiPluginInternationalTxnReqDetails.hashCode())) * 31;
        Boolean bool = this.upiLiteFlow;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.upiLiteDebitFlow;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        AAnYcst.MY3jR mY3jR = this.accountNumberOrVpaPayment;
        int iHashCode9 = (iHashCode8 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str5 = this.mWalletToken;
        return ((iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isWalletFlow);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getMWalletToken() {
        return this.mWalletToken;
    }

    public final void jAM6dcNA(String str) {
        this.mPin = str;
    }

    public final void mTWLV(String str) {
        this.mArqc = str;
    }

    public final void n84TFkA9(Boolean bool) {
        this.upiLiteDebitFlow = bool;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final boolean getIsFromCollectFromPreviousFlow() {
        return this.isFromCollectFromPreviousFlow;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getTxnSubType() {
        return this.txnSubType;
    }

    public final void oyaOvpOs(String str) {
        this.txnSubType = str;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final boolean getIsUserSilentDebCBChecked() {
        return this.isUserSilentDebCBChecked;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final boolean getIsSelfPushFlow() {
        return this.isSelfPushFlow;
    }

    public final void rJCQt16(String str) {
        this.mBioCred = str;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final boolean getIsFromScanFromPreviousFlow() {
        return this.isFromScanFromPreviousFlow;
    }

    public final void rtsRj(String str) {
        this.mWalletToken = str;
    }

    public final void sMxPLer(boolean z10) {
        this.isUserSilentDebCBChecked = z10;
    }

    public String toString() {
        return "PostPaymentFlowAndDataModel(isSelfPushFlow=" + this.isSelfPushFlow + ", isFromUnivP2P=" + this.isFromUnivP2P + ", isFromScanFromPreviousFlow=" + this.isFromScanFromPreviousFlow + ", isFromCollectFromPreviousFlow=" + this.isFromCollectFromPreviousFlow + ", isUserSilentDebCBChecked=" + this.isUserSilentDebCBChecked + ", mPin=" + this.mPin + ", mBioCred=" + this.mBioCred + ", mArqc=" + this.mArqc + ", txnSubType=" + this.txnSubType + ", intlTxnReqDetails=" + this.intlTxnReqDetails + ", upiLiteFlow=" + this.upiLiteFlow + ", upiLiteDebitFlow=" + this.upiLiteDebitFlow + ", accountNumberOrVpaPayment=" + this.accountNumberOrVpaPayment + ", mWalletToken=" + this.mWalletToken + ", isWalletFlow=" + this.isWalletFlow + ")";
    }

    public final void uTIfLNK0(AAnYcst.MY3jR mY3jR) {
        this.accountNumberOrVpaPayment = mY3jR;
    }

    public final void uYRSwDm(boolean z10) {
        this.isFromScanFromPreviousFlow = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isSelfPushFlow ? 1 : 0);
        dest.writeInt(this.isFromUnivP2P ? 1 : 0);
        dest.writeInt(this.isFromScanFromPreviousFlow ? 1 : 0);
        dest.writeInt(this.isFromCollectFromPreviousFlow ? 1 : 0);
        dest.writeInt(this.isUserSilentDebCBChecked ? 1 : 0);
        dest.writeString(this.mPin);
        dest.writeString(this.mBioCred);
        dest.writeString(this.mArqc);
        dest.writeString(this.txnSubType);
        dest.writeParcelable(this.intlTxnReqDetails, flags);
        Boolean bool = this.upiLiteFlow;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.upiLiteDebitFlow;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        AAnYcst.MY3jR mY3jR = this.accountNumberOrVpaPayment;
        if (mY3jR == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(mY3jR.name());
        }
        dest.writeString(this.mWalletToken);
        dest.writeInt(this.isWalletFlow ? 1 : 0);
    }

    public final void yxejkub(UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails) {
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getMPin() {
        return this.mPin;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final boolean getIsFromUnivP2P() {
        return this.isFromUnivP2P;
    }

    public /* synthetic */ PostPaymentFlowAndDataModel(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, String str2, String str3, String str4, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, Boolean bool, Boolean bool2, AAnYcst.MY3jR mY3jR, String str5, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : upiPluginInternationalTxnReqDetails, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Boolean.FALSE : bool2, (i10 & 4096) != 0 ? null : mY3jR, (i10 & 8192) == 0 ? str5 : null, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z15);
    }
}
