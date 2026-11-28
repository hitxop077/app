package p712xd;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: xd.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R:\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lxd/W7Cnq5;", "Lxd/XbU7b;", "Ljava/util/HashMap;", "", "Lxd/MY3jR;", "Lkotlin/collections/HashMap;", "response", "<init>", "(Ljava/util/HashMap;)V", "component1", "()Ljava/util/HashMap;", "copy", "(Ljava/util/HashMap;)Lxd/W7Cnq5;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/HashMap;", "getResponse", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5BatchDataResponseModel extends XbU7b {
    public static final int $stable = 8;

    @SerializedName("response")
    private final HashMap<String, MY3jR> response;

    public H5BatchDataResponseModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ H5BatchDataResponseModel copy$default(H5BatchDataResponseModel h5BatchDataResponseModel, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = h5BatchDataResponseModel.response;
        }
        return h5BatchDataResponseModel.copy(map);
    }

    public final HashMap<String, MY3jR> component1() {
        return this.response;
    }

    public final H5BatchDataResponseModel copy(HashMap<String, MY3jR> response) {
        return new H5BatchDataResponseModel(response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof H5BatchDataResponseModel) && Intrinsics.areEqual(this.response, ((H5BatchDataResponseModel) other).response);
    }

    public final HashMap<String, MY3jR> getResponse() {
        return this.response;
    }

    public int hashCode() {
        HashMap<String, MY3jR> map = this.response;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return "H5BatchDataResponseModel(response=" + this.response + ")";
    }

    public H5BatchDataResponseModel(HashMap<String, MY3jR> map) {
        super(null, null, null, 7, null);
        this.response = map;
    }

    public /* synthetic */ H5BatchDataResponseModel(HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map);
    }
}
