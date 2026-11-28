package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"LIo/U080F;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "LIo/XbU7b;", p497q7.SFMiYa.KEY_DETAILS, "<init>", "(LIo/XbU7b;)V", "component1", "()LIo/XbU7b;", "copy", "(LIo/XbU7b;)LIo/U080F;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LIo/XbU7b;", "getDetails", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class U080F extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p497q7.SFMiYa.KEY_DETAILS)
    private final Details details;

    public U080F(Details details) {
        this.details = details;
    }

    public static /* synthetic */ U080F copy$default(U080F u080f, Details details, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            details = u080f.details;
        }
        return u080f.copy(details);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    public final U080F copy(Details details) {
        return new U080F(details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof U080F) && Intrinsics.areEqual(this.details, ((U080F) other).details);
    }

    public final Details getDetails() {
        return this.details;
    }

    public int hashCode() {
        Details details = this.details;
        if (details == null) {
            return 0;
        }
        return details.hashCode();
    }

    public String toString() {
        return RMYshdd.lddwtmNOLlpj + this.details + ")";
    }
}
