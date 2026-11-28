package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pg.ItX6BnZf, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lpg/ItX6BnZf;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "code", "", "version", "accept", "<init>", "(Ljava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;II)Lpg/ItX6BnZf;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "I", "getVersion", "getAccept", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TNCData extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("accept")
    private final int accept;

    @SerializedName("code")
    private final String code;

    @SerializedName("version")
    private final int version;

    public /* synthetic */ TNCData(String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i12 & 4) != 0 ? 1 : i11);
    }

    public static /* synthetic */ TNCData copy$default(TNCData tNCData, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = tNCData.code;
        }
        if ((i12 & 2) != 0) {
            i10 = tNCData.version;
        }
        if ((i12 & 4) != 0) {
            i11 = tNCData.accept;
        }
        return tNCData.copy(str, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAccept() {
        return this.accept;
    }

    public final TNCData copy(String code, int version, int accept) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new TNCData(code, version, accept);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNCData)) {
            return false;
        }
        TNCData tNCData = (TNCData) other;
        return Intrinsics.areEqual(this.code, tNCData.code) && this.version == tNCData.version && this.accept == tNCData.accept;
    }

    public final int getAccept() {
        return this.accept;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.accept);
    }

    public String toString() {
        return "TNCData(code=" + this.code + ", version=" + this.version + ", accept=" + this.accept + ")";
    }

    public TNCData(String code, int i10, int i11) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.version = i10;
        this.accept = i11;
    }
}
