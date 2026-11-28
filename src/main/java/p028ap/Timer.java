package p028ap;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: ap.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJV\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"Lap/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", SDKConstants.PUSH_FROM_COLLECT, "custId", "vpa", SDKConstants.PUSH_FROM_INTENT, SFMiYa.URL_TYPE_SCAN, "international", "default", "<init>", "(IIIIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIIIIII)Lap/LNd998w;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getCollect", "getCustId", "getVpa", "getIntent", "getScan", "getInternational", "getDefault", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Timer extends IJRPaytmDataModel {

    @SerializedName(SDKConstants.PUSH_FROM_COLLECT)
    private final int collect;

    @SerializedName("custId")
    private final int custId;

    @SerializedName("default")
    private final int default;

    @SerializedName(SDKConstants.PUSH_FROM_INTENT)
    private final int intent;

    @SerializedName("international")
    private final int international;

    @SerializedName(SFMiYa.URL_TYPE_SCAN)
    private final int scan;

    @SerializedName("vpa")
    private final int vpa;

    public Timer(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.collect = i10;
        this.custId = i11;
        this.vpa = i12;
        this.intent = i13;
        this.scan = i14;
        this.international = i15;
        this.default = i16;
    }

    public static /* synthetic */ Timer copy$default(Timer timer, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i10 = timer.collect;
        }
        if ((i17 & 2) != 0) {
            i11 = timer.custId;
        }
        if ((i17 & 4) != 0) {
            i12 = timer.vpa;
        }
        if ((i17 & 8) != 0) {
            i13 = timer.intent;
        }
        if ((i17 & 16) != 0) {
            i14 = timer.scan;
        }
        if ((i17 & 32) != 0) {
            i15 = timer.international;
        }
        if ((i17 & 64) != 0) {
            i16 = timer.default;
        }
        int i18 = i15;
        int i19 = i16;
        int i20 = i14;
        int i21 = i12;
        return timer.copy(i10, i11, i21, i13, i20, i18, i19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCollect() {
        return this.collect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCustId() {
        return this.custId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIntent() {
        return this.intent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getScan() {
        return this.scan;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getInternational() {
        return this.international;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDefault() {
        return this.default;
    }

    public final Timer copy(int collect, int custId, int vpa, int intent, int scan, int international, int i10) {
        return new Timer(collect, custId, vpa, intent, scan, international, i10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timer)) {
            return false;
        }
        Timer timer = (Timer) other;
        return this.collect == timer.collect && this.custId == timer.custId && this.vpa == timer.vpa && this.intent == timer.intent && this.scan == timer.scan && this.international == timer.international && this.default == timer.default;
    }

    public final int getCollect() {
        return this.collect;
    }

    public final int getCustId() {
        return this.custId;
    }

    public final int getDefault() {
        return this.default;
    }

    public final int getIntent() {
        return this.intent;
    }

    public final int getInternational() {
        return this.international;
    }

    public final int getScan() {
        return this.scan;
    }

    public final int getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.collect) * 31) + Integer.hashCode(this.custId)) * 31) + Integer.hashCode(this.vpa)) * 31) + Integer.hashCode(this.intent)) * 31) + Integer.hashCode(this.scan)) * 31) + Integer.hashCode(this.international)) * 31) + Integer.hashCode(this.default);
    }

    public String toString() {
        return "Timer(collect=" + this.collect + ", custId=" + this.custId + ", vpa=" + this.vpa + ", intent=" + this.intent + ", scan=" + this.scan + ", international=" + this.international + ", default=" + this.default + ")";
    }
}
