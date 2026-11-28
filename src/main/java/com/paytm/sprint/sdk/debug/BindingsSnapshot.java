package com.paytm.sprint.sdk.debug;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0013HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingsSnapshot;", "", "unresolved", "", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$UnresolvedEntry;", "conditions", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$ConditionEntry;", "jqlErrors", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$JqlErrorEntry;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getUnresolved", "()Ljava/util/List;", "getConditions", "getJqlErrors", "isEmpty", "", "()Z", "totalUnresolvedOccurrences", "", "getTotalUnresolvedOccurrences", "()I", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BindingsSnapshot {
    public static final int $stable = 8;
    private final List<BindingTraceBuffer.ConditionEntry> conditions;
    private final List<BindingTraceBuffer.JqlErrorEntry> jqlErrors;
    private final List<BindingTraceBuffer.UnresolvedEntry> unresolved;

    public BindingsSnapshot(List<BindingTraceBuffer.UnresolvedEntry> unresolved, List<BindingTraceBuffer.ConditionEntry> conditions, List<BindingTraceBuffer.JqlErrorEntry> jqlErrors) {
        Intrinsics.checkNotNullParameter(unresolved, "unresolved");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(jqlErrors, "jqlErrors");
        this.unresolved = unresolved;
        this.conditions = conditions;
        this.jqlErrors = jqlErrors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BindingsSnapshot copy$default(BindingsSnapshot bindingsSnapshot, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bindingsSnapshot.unresolved;
        }
        if ((i10 & 2) != 0) {
            list2 = bindingsSnapshot.conditions;
        }
        if ((i10 & 4) != 0) {
            list3 = bindingsSnapshot.jqlErrors;
        }
        return bindingsSnapshot.copy(list, list2, list3);
    }

    public final List<BindingTraceBuffer.UnresolvedEntry> component1() {
        return this.unresolved;
    }

    public final List<BindingTraceBuffer.ConditionEntry> component2() {
        return this.conditions;
    }

    public final List<BindingTraceBuffer.JqlErrorEntry> component3() {
        return this.jqlErrors;
    }

    public final BindingsSnapshot copy(List<BindingTraceBuffer.UnresolvedEntry> unresolved, List<BindingTraceBuffer.ConditionEntry> conditions, List<BindingTraceBuffer.JqlErrorEntry> jqlErrors) {
        Intrinsics.checkNotNullParameter(unresolved, "unresolved");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(jqlErrors, "jqlErrors");
        return new BindingsSnapshot(unresolved, conditions, jqlErrors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindingsSnapshot)) {
            return false;
        }
        BindingsSnapshot bindingsSnapshot = (BindingsSnapshot) other;
        return Intrinsics.areEqual(this.unresolved, bindingsSnapshot.unresolved) && Intrinsics.areEqual(this.conditions, bindingsSnapshot.conditions) && Intrinsics.areEqual(this.jqlErrors, bindingsSnapshot.jqlErrors);
    }

    public final List<BindingTraceBuffer.ConditionEntry> getConditions() {
        return this.conditions;
    }

    public final List<BindingTraceBuffer.JqlErrorEntry> getJqlErrors() {
        return this.jqlErrors;
    }

    public final int getTotalUnresolvedOccurrences() {
        Iterator<T> it2 = this.unresolved.iterator();
        int count = 0;
        while (it2.hasNext()) {
            count += ((BindingTraceBuffer.UnresolvedEntry) it2.next()).getCount();
        }
        return count;
    }

    public final List<BindingTraceBuffer.UnresolvedEntry> getUnresolved() {
        return this.unresolved;
    }

    public int hashCode() {
        return (((this.unresolved.hashCode() * 31) + this.conditions.hashCode()) * 31) + this.jqlErrors.hashCode();
    }

    public final boolean isEmpty() {
        return this.unresolved.isEmpty() && this.conditions.isEmpty() && this.jqlErrors.isEmpty();
    }

    public String toString() {
        return "BindingsSnapshot(unresolved=" + this.unresolved + ", conditions=" + this.conditions + ", jqlErrors=" + this.jqlErrors + ")";
    }

    public /* synthetic */ BindingsSnapshot(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list3);
    }
}
