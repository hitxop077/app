package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/MandateTimerPhase;", "Landroid/os/Parcelable;", "", "minRemaining", "maxRemaining", "", "subtitle", "<init>", "(IILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "I", "aXYSYCVY", "vo5p9AUA", "eszJ2B0a", "gmzPK", "Ljava/lang/String;", "eLbhX59K", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateTimerPhase implements Parcelable {
    public static final Parcelable.Creator<MandateTimerPhase> CREATOR = new MY3jR();
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final int minRemaining;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final int maxRemaining;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final MandateTimerPhase[] newArray(int i10) {
            return new MandateTimerPhase[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final MandateTimerPhase createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MandateTimerPhase(parcel.readInt(), parcel.readInt(), parcel.readString());
        }
    }

    public MandateTimerPhase(int i10, int i11, String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.minRemaining = i10;
        this.maxRemaining = i11;
        this.subtitle = subtitle;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getMinRemaining() {
        return this.minRemaining;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateTimerPhase)) {
            return false;
        }
        MandateTimerPhase mandateTimerPhase = (MandateTimerPhase) other;
        return this.minRemaining == mandateTimerPhase.minRemaining && this.maxRemaining == mandateTimerPhase.maxRemaining && Intrinsics.areEqual(this.subtitle, mandateTimerPhase.subtitle);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final int getMaxRemaining() {
        return this.maxRemaining;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.minRemaining) * 31) + Integer.hashCode(this.maxRemaining)) * 31) + this.subtitle.hashCode();
    }

    public String toString() {
        return "MandateTimerPhase(minRemaining=" + this.minRemaining + ", maxRemaining=" + this.maxRemaining + ", subtitle=" + this.subtitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.minRemaining);
        dest.writeInt(this.maxRemaining);
        dest.writeString(this.subtitle);
    }
}
