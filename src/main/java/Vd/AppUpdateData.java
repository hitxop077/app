package Vd;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Vd.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"LVd/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LVd/AAnYcst;", "frequency", "", "isFlexible", "showUpdate", "LVd/Gyx10a;", "version", "<init>", "(LVd/AAnYcst;ZZLVd/Gyx10a;)V", "component1", "()LVd/AAnYcst;", "component2", "()Z", "component3", "component4", "()LVd/Gyx10a;", "copy", "(LVd/AAnYcst;ZZLVd/Gyx10a;)LVd/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LVd/AAnYcst;", "getFrequency", "Z", "getShowUpdate", "LVd/Gyx10a;", "getVersion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppUpdateData extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("frequency")
    private final Frequency frequency;

    @SerializedName("is_flexible")
    private final boolean isFlexible;

    @SerializedName("show_update")
    private final boolean showUpdate;

    @SerializedName("version")
    private final Version version;

    public AppUpdateData(Frequency frequency, boolean z10, boolean z11, Version version) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(version, "version");
        this.frequency = frequency;
        this.isFlexible = z10;
        this.showUpdate = z11;
        this.version = version;
    }

    public static /* synthetic */ AppUpdateData copy$default(AppUpdateData appUpdateData, Frequency frequency, boolean z10, boolean z11, Version version, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            frequency = appUpdateData.frequency;
        }
        if ((i10 & 2) != 0) {
            z10 = appUpdateData.isFlexible;
        }
        if ((i10 & 4) != 0) {
            z11 = appUpdateData.showUpdate;
        }
        if ((i10 & 8) != 0) {
            version = appUpdateData.version;
        }
        return appUpdateData.copy(frequency, z10, z11, version);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Frequency getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsFlexible() {
        return this.isFlexible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowUpdate() {
        return this.showUpdate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Version getVersion() {
        return this.version;
    }

    public final AppUpdateData copy(Frequency frequency, boolean isFlexible, boolean showUpdate, Version version) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(version, "version");
        return new AppUpdateData(frequency, isFlexible, showUpdate, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUpdateData)) {
            return false;
        }
        AppUpdateData appUpdateData = (AppUpdateData) other;
        return Intrinsics.areEqual(this.frequency, appUpdateData.frequency) && this.isFlexible == appUpdateData.isFlexible && this.showUpdate == appUpdateData.showUpdate && Intrinsics.areEqual(this.version, appUpdateData.version);
    }

    public final Frequency getFrequency() {
        return this.frequency;
    }

    public final boolean getShowUpdate() {
        return this.showUpdate;
    }

    public final Version getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((this.frequency.hashCode() * 31) + Boolean.hashCode(this.isFlexible)) * 31) + Boolean.hashCode(this.showUpdate)) * 31) + this.version.hashCode();
    }

    public final boolean isFlexible() {
        return this.isFlexible;
    }

    public String toString() {
        return "AppUpdateData(frequency=" + this.frequency + ", isFlexible=" + this.isFlexible + ", showUpdate=" + this.showUpdate + ", version=" + this.version + ")";
    }
}
