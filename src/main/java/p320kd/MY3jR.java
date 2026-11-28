package p320kd;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkd/MY3jR;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "isSuccess", "", "errorMessage", "<init>", "(ZLjava/lang/String;)V", "eszJ2B0a", "Z", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MY3jR extends GU39Hcg {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("errorMessage")
    private final String errorMessage;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("isSuccess")
    private final boolean isSuccess;

    public /* synthetic */ MY3jR(boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str);
    }

    public MY3jR(boolean z10, String str) {
        this.isSuccess = z10;
        this.errorMessage = str;
    }
}
