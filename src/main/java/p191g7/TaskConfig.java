package p191g7;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p161f7.MY3jR;

/* JADX INFO: renamed from: g7.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lg7/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "timeoutInSeconds", "frequencyInMinutes", "", "isExpedited", "isTaskChainingOrParallelismAllowed", "<init>", "(JJZZ)V", "component1", "()J", "component2", "component3", "()Z", "component4", "copy", "(JJZZ)Lg7/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getTimeoutInSeconds", "setTimeoutInSeconds", "(J)V", "getFrequencyInMinutes", "setFrequencyInMinutes", "Z", "setExpedited", "(Z)V", "setTaskChainingOrParallelismAllowed", "android-module-taskpilot_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TaskConfig implements IJRDataModel {

    @SerializedName("frequency")
    private long frequencyInMinutes;

    @SerializedName("expedite")
    private boolean isExpedited;

    @SerializedName("chainOrParallelAllowed")
    private boolean isTaskChainingOrParallelismAllowed;

    @SerializedName("timeout")
    private long timeoutInSeconds;

    public TaskConfig() {
        this(0L, 0L, false, false, 15, null);
    }

    public static /* synthetic */ TaskConfig copy$default(TaskConfig taskConfig, long j10, long j11, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = taskConfig.timeoutInSeconds;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = taskConfig.frequencyInMinutes;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            z10 = taskConfig.isExpedited;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = taskConfig.isTaskChainingOrParallelismAllowed;
        }
        return taskConfig.copy(j12, j13, z12, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeoutInSeconds() {
        return this.timeoutInSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFrequencyInMinutes() {
        return this.frequencyInMinutes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsExpedited() {
        return this.isExpedited;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsTaskChainingOrParallelismAllowed() {
        return this.isTaskChainingOrParallelismAllowed;
    }

    public final TaskConfig copy(long timeoutInSeconds, long frequencyInMinutes, boolean isExpedited, boolean isTaskChainingOrParallelismAllowed) {
        return new TaskConfig(timeoutInSeconds, frequencyInMinutes, isExpedited, isTaskChainingOrParallelismAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskConfig)) {
            return false;
        }
        TaskConfig taskConfig = (TaskConfig) other;
        return this.timeoutInSeconds == taskConfig.timeoutInSeconds && this.frequencyInMinutes == taskConfig.frequencyInMinutes && this.isExpedited == taskConfig.isExpedited && this.isTaskChainingOrParallelismAllowed == taskConfig.isTaskChainingOrParallelismAllowed;
    }

    public final long getFrequencyInMinutes() {
        return this.frequencyInMinutes;
    }

    public final long getTimeoutInSeconds() {
        return this.timeoutInSeconds;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.timeoutInSeconds) * 31) + Long.hashCode(this.frequencyInMinutes)) * 31) + Boolean.hashCode(this.isExpedited)) * 31) + Boolean.hashCode(this.isTaskChainingOrParallelismAllowed);
    }

    public final boolean isExpedited() {
        return this.isExpedited;
    }

    public final boolean isTaskChainingOrParallelismAllowed() {
        return this.isTaskChainingOrParallelismAllowed;
    }

    public final void setExpedited(boolean z10) {
        this.isExpedited = z10;
    }

    public final void setFrequencyInMinutes(long j10) {
        this.frequencyInMinutes = j10;
    }

    public final void setTaskChainingOrParallelismAllowed(boolean z10) {
        this.isTaskChainingOrParallelismAllowed = z10;
    }

    public final void setTimeoutInSeconds(long j10) {
        this.timeoutInSeconds = j10;
    }

    public String toString() {
        return "TaskConfig(timeoutInSeconds=" + this.timeoutInSeconds + ", frequencyInMinutes=" + this.frequencyInMinutes + ", isExpedited=" + this.isExpedited + ", isTaskChainingOrParallelismAllowed=" + this.isTaskChainingOrParallelismAllowed + ")";
    }

    public TaskConfig(long j10, long j11, boolean z10, boolean z11) {
        this.timeoutInSeconds = j10;
        this.frequencyInMinutes = j11;
        this.isExpedited = z10;
        this.isTaskChainingOrParallelismAllowed = z11;
    }

    public /* synthetic */ TaskConfig(long j10, long j11, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MY3jR.eszJ2B0a.eszJ2B0a() : j10, (i10 & 2) != 0 ? 360L : j11, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }
}
