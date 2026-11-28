package M7;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: M7.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÇ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH×\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH×\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H×\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"LM7/Gyx10a;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LM7/MY3jR;", "landingScreen", "<init>", "(LM7/MY3jR;)V", "component1", "()LM7/MY3jR;", "copy", "(LM7/MY3jR;)LM7/Gyx10a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LM7/MY3jR;", "getLandingScreen", "setLandingScreen", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PriorityConfig extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("landingScreen")
    private LandingScreen landingScreen;

    public PriorityConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PriorityConfig copy$default(PriorityConfig priorityConfig, LandingScreen landingScreen, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            landingScreen = priorityConfig.landingScreen;
        }
        return priorityConfig.copy(landingScreen);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LandingScreen getLandingScreen() {
        return this.landingScreen;
    }

    public final PriorityConfig copy(LandingScreen landingScreen) {
        return new PriorityConfig(landingScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PriorityConfig) && Intrinsics.areEqual(this.landingScreen, ((PriorityConfig) other).landingScreen);
    }

    public final LandingScreen getLandingScreen() {
        return this.landingScreen;
    }

    public int hashCode() {
        LandingScreen landingScreen = this.landingScreen;
        if (landingScreen == null) {
            return 0;
        }
        return landingScreen.hashCode();
    }

    public final void setLandingScreen(LandingScreen landingScreen) {
        this.landingScreen = landingScreen;
    }

    public String toString() {
        return "PriorityConfig(landingScreen=" + this.landingScreen + ")";
    }

    public /* synthetic */ PriorityConfig(LandingScreen landingScreen, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : landingScreen);
    }

    public PriorityConfig(LandingScreen landingScreen) {
        this.landingScreen = landingScreen;
    }
}
