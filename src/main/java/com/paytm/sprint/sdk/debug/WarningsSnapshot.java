package com.paytm.sprint.sdk.debug;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/debug/WarningsSnapshot;", "", "capabilityLevel", "", "schema", "", "Lcom/paytm/sprint/sdk/debug/WarningGroup;", "interceptors", "log", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCapabilityLevel", "()I", "getSchema", "()Ljava/util/List;", "getInterceptors", "getLog", "isEmpty", "", "()Z", "totalCount", "getTotalCount", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WarningsSnapshot {
    public static final int $stable = 8;
    private final int capabilityLevel;
    private final List<WarningGroup> interceptors;
    private final List<WarningGroup> log;
    private final List<WarningGroup> schema;

    public WarningsSnapshot(int i10, List<WarningGroup> schema, List<WarningGroup> interceptors, List<WarningGroup> log) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(log, "log");
        this.capabilityLevel = i10;
        this.schema = schema;
        this.interceptors = interceptors;
        this.log = log;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WarningsSnapshot copy$default(WarningsSnapshot warningsSnapshot, int i10, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = warningsSnapshot.capabilityLevel;
        }
        if ((i11 & 2) != 0) {
            list = warningsSnapshot.schema;
        }
        if ((i11 & 4) != 0) {
            list2 = warningsSnapshot.interceptors;
        }
        if ((i11 & 8) != 0) {
            list3 = warningsSnapshot.log;
        }
        return warningsSnapshot.copy(i10, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCapabilityLevel() {
        return this.capabilityLevel;
    }

    public final List<WarningGroup> component2() {
        return this.schema;
    }

    public final List<WarningGroup> component3() {
        return this.interceptors;
    }

    public final List<WarningGroup> component4() {
        return this.log;
    }

    public final WarningsSnapshot copy(int capabilityLevel, List<WarningGroup> schema, List<WarningGroup> interceptors, List<WarningGroup> log) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(log, "log");
        return new WarningsSnapshot(capabilityLevel, schema, interceptors, log);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarningsSnapshot)) {
            return false;
        }
        WarningsSnapshot warningsSnapshot = (WarningsSnapshot) other;
        return this.capabilityLevel == warningsSnapshot.capabilityLevel && Intrinsics.areEqual(this.schema, warningsSnapshot.schema) && Intrinsics.areEqual(this.interceptors, warningsSnapshot.interceptors) && Intrinsics.areEqual(this.log, warningsSnapshot.log);
    }

    public final int getCapabilityLevel() {
        return this.capabilityLevel;
    }

    public final List<WarningGroup> getInterceptors() {
        return this.interceptors;
    }

    public final List<WarningGroup> getLog() {
        return this.log;
    }

    public final List<WarningGroup> getSchema() {
        return this.schema;
    }

    public final int getTotalCount() {
        Iterator it2 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) this.schema, (Iterable) this.interceptors), (Iterable) this.log).iterator();
        int count = 0;
        while (it2.hasNext()) {
            count += ((WarningGroup) it2.next()).getCount();
        }
        return count;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.capabilityLevel) * 31) + this.schema.hashCode()) * 31) + this.interceptors.hashCode()) * 31) + this.log.hashCode();
    }

    public final boolean isEmpty() {
        return this.schema.isEmpty() && this.interceptors.isEmpty() && this.log.isEmpty();
    }

    public String toString() {
        return "WarningsSnapshot(capabilityLevel=" + this.capabilityLevel + ", schema=" + this.schema + ", interceptors=" + this.interceptors + ", log=" + this.log + ")";
    }
}
