package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010\u0017¨\u0006."}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/TxnReferenceInfo;", "Landroid/os/Parcelable;", "", "referenceNo", "referenceDescription", "referenceLabel", "umnNo", "umnLabel", "", "istxnNoCopyEnabled", "referenceSecondDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zDWsfFRp", "vo5p9AUA", "aXYSYCVY", "gmzPK", "eLbhX59K", "zYD7SXW6", "dUI84", "xINpNt2d", "osx7Pl0E", "fdmP9GD", "Z", "eszJ2B0a", "()Z", "vskcqLTQ", "ivfTYNl", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnReferenceInfo implements Parcelable {
    public static final Parcelable.Creator<TxnReferenceInfo> CREATOR = new MY3jR();
    public static final int pz7TsV = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final boolean istxnNoCopyEnabled;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String referenceLabel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String referenceNo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String referenceDescription;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String referenceSecondDescription;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String umnLabel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String umnNo;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final TxnReferenceInfo[] newArray(int i10) {
            return new TxnReferenceInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final TxnReferenceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TxnReferenceInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }
    }

    public TxnReferenceInfo(String referenceNo, String referenceDescription, String referenceLabel, String str, String str2, boolean z10, String str3) {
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

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getReferenceDescription() {
        return this.referenceDescription;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getUmnNo() {
        return this.umnNo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getReferenceLabel() {
        return this.referenceLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnReferenceInfo)) {
            return false;
        }
        TxnReferenceInfo txnReferenceInfo = (TxnReferenceInfo) other;
        return Intrinsics.areEqual(this.referenceNo, txnReferenceInfo.referenceNo) && Intrinsics.areEqual(this.referenceDescription, txnReferenceInfo.referenceDescription) && Intrinsics.areEqual(this.referenceLabel, txnReferenceInfo.referenceLabel) && Intrinsics.areEqual(this.umnNo, txnReferenceInfo.umnNo) && Intrinsics.areEqual(this.umnLabel, txnReferenceInfo.umnLabel) && this.istxnNoCopyEnabled == txnReferenceInfo.istxnNoCopyEnabled && Intrinsics.areEqual(this.referenceSecondDescription, txnReferenceInfo.referenceSecondDescription);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final boolean getIstxnNoCopyEnabled() {
        return this.istxnNoCopyEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((this.referenceNo.hashCode() * 31) + this.referenceDescription.hashCode()) * 31) + this.referenceLabel.hashCode()) * 31;
        String str = this.umnNo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.umnLabel;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.istxnNoCopyEnabled)) * 31;
        String str3 = this.referenceSecondDescription;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getReferenceSecondDescription() {
        return this.referenceSecondDescription;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getUmnLabel() {
        return this.umnLabel;
    }

    public String toString() {
        return "TxnReferenceInfo(referenceNo=" + this.referenceNo + ", referenceDescription=" + this.referenceDescription + ", referenceLabel=" + this.referenceLabel + ", umnNo=" + this.umnNo + ", umnLabel=" + this.umnLabel + ", istxnNoCopyEnabled=" + this.istxnNoCopyEnabled + ", referenceSecondDescription=" + this.referenceSecondDescription + ")";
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

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getReferenceNo() {
        return this.referenceNo;
    }
}
