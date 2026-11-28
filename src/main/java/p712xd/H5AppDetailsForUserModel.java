package p712xd;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: xd.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lxd/AAnYcst;", "Lxd/XbU7b;", "Lxd/MY3jR;", "response", "<init>", "(Lxd/MY3jR;)V", "component1", "()Lxd/MY3jR;", "copy", "(Lxd/MY3jR;)Lxd/AAnYcst;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lxd/MY3jR;", "getResponse", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5AppDetailsForUserModel extends XbU7b {
    public static final int $stable = 8;

    @SerializedName("response")
    private final MY3jR response;

    public H5AppDetailsForUserModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ H5AppDetailsForUserModel copy$default(H5AppDetailsForUserModel h5AppDetailsForUserModel, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = h5AppDetailsForUserModel.response;
        }
        return h5AppDetailsForUserModel.copy(mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MY3jR getResponse() {
        return this.response;
    }

    public final H5AppDetailsForUserModel copy(MY3jR response) {
        return new H5AppDetailsForUserModel(response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof H5AppDetailsForUserModel) && Intrinsics.areEqual(this.response, ((H5AppDetailsForUserModel) other).response);
    }

    public final MY3jR getResponse() {
        return this.response;
    }

    public int hashCode() {
        MY3jR mY3jR = this.response;
        if (mY3jR == null) {
            return 0;
        }
        return mY3jR.hashCode();
    }

    public String toString() {
        return "H5AppDetailsForUserModel(response=" + this.response + ")";
    }

    public H5AppDetailsForUserModel(MY3jR mY3jR) {
        super(null, null, null, 7, null);
        this.response = mY3jR;
    }

    public /* synthetic */ H5AppDetailsForUserModel(MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : mY3jR);
    }
}
