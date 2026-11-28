package net.one97.paytm.phoenix.data;

import K4.MY3jR;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0014¨\u0006#"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "Landroid/os/Parcelable;", "", "toggleAllowed", "LK4/MY3jR;", "lensFacing", "<init>", "(ZLK4/MY3jR;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Z", "component2", "()LK4/MY3jR;", "copy", "(ZLK4/MY3jR;)Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getToggleAllowed", "LK4/MY3jR;", "getLensFacing", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CameraRequestModel implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<CameraRequestModel> CREATOR = new Creator();
    private final MY3jR lensFacing;
    private final boolean toggleAllowed;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CameraRequestModel> {
        @Override // android.os.Parcelable.Creator
        public final CameraRequestModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CameraRequestModel(parcel.readInt() != 0, MY3jR.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final CameraRequestModel[] newArray(int i10) {
            return new CameraRequestModel[i10];
        }
    }

    public CameraRequestModel() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CameraRequestModel copy$default(CameraRequestModel cameraRequestModel, boolean z10, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cameraRequestModel.toggleAllowed;
        }
        if ((i10 & 2) != 0) {
            mY3jR = cameraRequestModel.lensFacing;
        }
        return cameraRequestModel.copy(z10, mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToggleAllowed() {
        return this.toggleAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MY3jR getLensFacing() {
        return this.lensFacing;
    }

    public final CameraRequestModel copy(boolean toggleAllowed, MY3jR lensFacing) {
        Intrinsics.checkNotNullParameter(lensFacing, "lensFacing");
        return new CameraRequestModel(toggleAllowed, lensFacing);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraRequestModel)) {
            return false;
        }
        CameraRequestModel cameraRequestModel = (CameraRequestModel) other;
        return this.toggleAllowed == cameraRequestModel.toggleAllowed && this.lensFacing == cameraRequestModel.lensFacing;
    }

    public final MY3jR getLensFacing() {
        return this.lensFacing;
    }

    public final boolean getToggleAllowed() {
        return this.toggleAllowed;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.toggleAllowed) * 31) + this.lensFacing.hashCode();
    }

    public String toString() {
        return "CameraRequestModel(toggleAllowed=" + this.toggleAllowed + ", lensFacing=" + this.lensFacing + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.toggleAllowed ? 1 : 0);
        dest.writeString(this.lensFacing.name());
    }

    public CameraRequestModel(boolean z10, MY3jR lensFacing) {
        Intrinsics.checkNotNullParameter(lensFacing, "lensFacing");
        this.toggleAllowed = z10;
        this.lensFacing = lensFacing;
    }

    public /* synthetic */ CameraRequestModel(boolean z10, MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? MY3jR.BACK : mY3jR);
    }
}
