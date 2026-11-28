package net.one97.paytm.nativesdk.unified_onus;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/ExtraParamCarrier;", "Landroid/os/Parcelable;", DataTraceBuffer.STATUS_EMPTY, "", "<init>", "(Ljava/lang/String;)V", "getEmpty", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExtraParamCarrier implements Parcelable {
    private final String empty;
    public static final Parcelable.Creator<ExtraParamCarrier> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtraParamCarrier> {
        @Override // android.os.Parcelable.Creator
        public final ExtraParamCarrier createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtraParamCarrier(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ExtraParamCarrier[] newArray(int i10) {
            return new ExtraParamCarrier[i10];
        }
    }

    public ExtraParamCarrier(String str) {
        this.empty = str;
    }

    public static /* synthetic */ ExtraParamCarrier copy$default(ExtraParamCarrier extraParamCarrier, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = extraParamCarrier.empty;
        }
        return extraParamCarrier.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmpty() {
        return this.empty;
    }

    public final ExtraParamCarrier copy(String empty) {
        return new ExtraParamCarrier(empty);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExtraParamCarrier) && Intrinsics.areEqual(this.empty, ((ExtraParamCarrier) other).empty);
    }

    public final String getEmpty() {
        return this.empty;
    }

    public int hashCode() {
        String str = this.empty;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ExtraParamCarrier(empty=" + this.empty + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.empty);
    }
}
