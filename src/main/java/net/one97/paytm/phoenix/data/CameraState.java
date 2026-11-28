package net.one97.paytm.phoenix.data;

import K4.MY3jR;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\u0005¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraState;", "", "LK4/MY3jR;", "lensFacing", "<init>", "(LK4/MY3jR;)V", "component1", "()LK4/MY3jR;", "copy", "(LK4/MY3jR;)Lnet/one97/paytm/phoenix/data/CameraState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LK4/MY3jR;", "getLensFacing", "setLensFacing", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CameraState {
    public static final int $stable = 8;
    private MY3jR lensFacing;

    public CameraState(MY3jR lensFacing) {
        Intrinsics.checkNotNullParameter(lensFacing, "lensFacing");
        this.lensFacing = lensFacing;
    }

    public static /* synthetic */ CameraState copy$default(CameraState cameraState, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = cameraState.lensFacing;
        }
        return cameraState.copy(mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MY3jR getLensFacing() {
        return this.lensFacing;
    }

    public final CameraState copy(MY3jR lensFacing) {
        Intrinsics.checkNotNullParameter(lensFacing, "lensFacing");
        return new CameraState(lensFacing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CameraState) && this.lensFacing == ((CameraState) other).lensFacing;
    }

    public final MY3jR getLensFacing() {
        return this.lensFacing;
    }

    public int hashCode() {
        return this.lensFacing.hashCode();
    }

    public final void setLensFacing(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.lensFacing = mY3jR;
    }

    public String toString() {
        return "CameraState(lensFacing=" + this.lensFacing + ")";
    }
}
