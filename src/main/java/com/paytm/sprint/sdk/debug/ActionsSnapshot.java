package com.paytm.sprint.sdk.debug;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ActionsSnapshot;", "", "dispatched", "", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "dropped", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getDispatched", "()Ljava/util/List;", "getDropped", "isEmpty", "", "()Z", "totalDropped", "", "getTotalDropped", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionsSnapshot {
    public static final int $stable = 8;
    private final List<ActionLogEntry> dispatched;
    private final List<ActionLogEntry> dropped;

    public ActionsSnapshot(List<ActionLogEntry> dispatched, List<ActionLogEntry> dropped) {
        Intrinsics.checkNotNullParameter(dispatched, "dispatched");
        Intrinsics.checkNotNullParameter(dropped, "dropped");
        this.dispatched = dispatched;
        this.dropped = dropped;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionsSnapshot copy$default(ActionsSnapshot actionsSnapshot, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = actionsSnapshot.dispatched;
        }
        if ((i10 & 2) != 0) {
            list2 = actionsSnapshot.dropped;
        }
        return actionsSnapshot.copy(list, list2);
    }

    public final List<ActionLogEntry> component1() {
        return this.dispatched;
    }

    public final List<ActionLogEntry> component2() {
        return this.dropped;
    }

    public final ActionsSnapshot copy(List<ActionLogEntry> dispatched, List<ActionLogEntry> dropped) {
        Intrinsics.checkNotNullParameter(dispatched, "dispatched");
        Intrinsics.checkNotNullParameter(dropped, "dropped");
        return new ActionsSnapshot(dispatched, dropped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionsSnapshot)) {
            return false;
        }
        ActionsSnapshot actionsSnapshot = (ActionsSnapshot) other;
        return Intrinsics.areEqual(this.dispatched, actionsSnapshot.dispatched) && Intrinsics.areEqual(this.dropped, actionsSnapshot.dropped);
    }

    public final List<ActionLogEntry> getDispatched() {
        return this.dispatched;
    }

    public final List<ActionLogEntry> getDropped() {
        return this.dropped;
    }

    public final int getTotalDropped() {
        Iterator<T> it2 = this.dropped.iterator();
        int count = 0;
        while (it2.hasNext()) {
            count += ((ActionLogEntry) it2.next()).getCount();
        }
        return count;
    }

    public int hashCode() {
        return (this.dispatched.hashCode() * 31) + this.dropped.hashCode();
    }

    public final boolean isEmpty() {
        return this.dispatched.isEmpty() && this.dropped.isEmpty();
    }

    public String toString() {
        return "ActionsSnapshot(dispatched=" + this.dispatched + ", dropped=" + this.dropped + ")";
    }
}
