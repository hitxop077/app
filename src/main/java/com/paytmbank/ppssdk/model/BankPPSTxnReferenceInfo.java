package com.paytmbank.ppssdk.model;

import M8.Sk4GIh;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001fHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006*"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSTxnReferenceInfo;", "Landroid/os/Parcelable;", "referenceNo", "", "referenceDescription", "referenceLabel", "umnNo", "umnLabel", "istxnNoCopyEnabled", "", "referenceSecondDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getReferenceNo", "()Ljava/lang/String;", "getReferenceDescription", "getReferenceLabel", "getUmnNo", "getUmnLabel", "getIstxnNoCopyEnabled", "()Z", "getReferenceSecondDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSTxnReferenceInfo implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSTxnReferenceInfo> CREATOR = new Sk4GIh();
    private final boolean istxnNoCopyEnabled;
    private final String referenceDescription;
    private final String referenceLabel;
    private final String referenceNo;
    private final String referenceSecondDescription;
    private final String umnLabel;
    private final String umnNo;

    public BankPPSTxnReferenceInfo(String referenceNo, String referenceDescription, String referenceLabel, String str, String str2, boolean z10, String str3) {
        Intrinsics.checkNotNullParameter(referenceNo, "referenceNo");
        Intrinsics.checkNotNullParameter(referenceDescription, "referenceDescription");
        Intrinsics.checkNotNullParameter(referenceLabel, "referenceLabel");
        this.referenceNo = referenceNo;
        this.referenceDescription = referenceDescription;
        this.referenceLabel = referenceLabel;
        this.umnNo = str;
        this.umnLabel = str2;
        this.istxnNoCopyEnabled = z10;
        this.referenceSecondDescription = str3;
    }

    public static /* synthetic */ BankPPSTxnReferenceInfo copy$default(BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo, String str, String str2, String str3, String str4, String str5, boolean z10, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSTxnReferenceInfo.referenceNo;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSTxnReferenceInfo.referenceDescription;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSTxnReferenceInfo.referenceLabel;
        }
        if ((i10 & 8) != 0) {
            str4 = bankPPSTxnReferenceInfo.umnNo;
        }
        if ((i10 & 16) != 0) {
            str5 = bankPPSTxnReferenceInfo.umnLabel;
        }
        if ((i10 & 32) != 0) {
            z10 = bankPPSTxnReferenceInfo.istxnNoCopyEnabled;
        }
        if ((i10 & 64) != 0) {
            str6 = bankPPSTxnReferenceInfo.referenceSecondDescription;
        }
        boolean z11 = z10;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return bankPPSTxnReferenceInfo.copy(str, str2, str9, str4, str8, z11, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceNo() {
        return this.referenceNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReferenceDescription() {
        return this.referenceDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferenceLabel() {
        return this.referenceLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUmnNo() {
        return this.umnNo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUmnLabel() {
        return this.umnLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIstxnNoCopyEnabled() {
        return this.istxnNoCopyEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReferenceSecondDescription() {
        return this.referenceSecondDescription;
    }

    public final BankPPSTxnReferenceInfo copy(String referenceNo, String referenceDescription, String referenceLabel, String umnNo, String umnLabel, boolean istxnNoCopyEnabled, String referenceSecondDescription) {
        Intrinsics.checkNotNullParameter(referenceNo, "referenceNo");
        Intrinsics.checkNotNullParameter(referenceDescription, "referenceDescription");
        Intrinsics.checkNotNullParameter(referenceLabel, "referenceLabel");
        return new BankPPSTxnReferenceInfo(referenceNo, referenceDescription, referenceLabel, umnNo, umnLabel, istxnNoCopyEnabled, referenceSecondDescription);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSTxnReferenceInfo)) {
            return false;
        }
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = (BankPPSTxnReferenceInfo) other;
        return Intrinsics.areEqual(this.referenceNo, bankPPSTxnReferenceInfo.referenceNo) && Intrinsics.areEqual(this.referenceDescription, bankPPSTxnReferenceInfo.referenceDescription) && Intrinsics.areEqual(this.referenceLabel, bankPPSTxnReferenceInfo.referenceLabel) && Intrinsics.areEqual(this.umnNo, bankPPSTxnReferenceInfo.umnNo) && Intrinsics.areEqual(this.umnLabel, bankPPSTxnReferenceInfo.umnLabel) && this.istxnNoCopyEnabled == bankPPSTxnReferenceInfo.istxnNoCopyEnabled && Intrinsics.areEqual(this.referenceSecondDescription, bankPPSTxnReferenceInfo.referenceSecondDescription);
    }

    public final boolean getIstxnNoCopyEnabled() {
        return this.istxnNoCopyEnabled;
    }

    public final String getReferenceDescription() {
        return this.referenceDescription;
    }

    public final String getReferenceLabel() {
        return this.referenceLabel;
    }

    public final String getReferenceNo() {
        return this.referenceNo;
    }

    public final String getReferenceSecondDescription() {
        return this.referenceSecondDescription;
    }

    public final String getUmnLabel() {
        return this.umnLabel;
    }

    public final String getUmnNo() {
        return this.umnNo;
    }

    public int hashCode() {
        int iHashCode = (this.referenceLabel.hashCode() + ((this.referenceDescription.hashCode() + (this.referenceNo.hashCode() * 31)) * 31)) * 31;
        String str = this.umnNo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.umnLabel;
        int iHashCode3 = (Boolean.hashCode(this.istxnNoCopyEnabled) + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.referenceSecondDescription;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BankPPSTxnReferenceInfo(referenceNo=" + this.referenceNo + ", referenceDescription=" + this.referenceDescription + ", referenceLabel=" + this.referenceLabel + ", umnNo=" + this.umnNo + ", umnLabel=" + this.umnLabel + ", istxnNoCopyEnabled=" + this.istxnNoCopyEnabled + ", referenceSecondDescription=" + this.referenceSecondDescription + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.referenceNo);
        dest.writeString(this.referenceDescription);
        dest.writeString(this.referenceLabel);
        dest.writeString(this.umnNo);
        dest.writeString(this.umnLabel);
        dest.writeInt(this.istxnNoCopyEnabled ? 1 : 0);
        dest.writeString(this.referenceSecondDescription);
    }

    public /* synthetic */ BankPPSTxnReferenceInfo(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, z10, (i10 & 64) != 0 ? null : str6);
    }
}
