package com.paytm.sprint.sdk.debug;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u001e\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J!\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nHÆ\u0003Ju\u0010\u001a\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032 \b\u0002\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R)\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/debug/StateTabSnapshot;", "", "groups", "", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/debug/StateTabRow;", "initialState", "forms", "raw", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getGroups", "()Ljava/util/List;", "getInitialState", "getForms", "getRaw", "()Ljava/util/Map;", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StateTabSnapshot {
    public static final int $stable = 8;
    private final List<Pair<String, List<StateTabRow>>> forms;
    private final List<Pair<String, List<StateTabRow>>> groups;
    private final List<StateTabRow> initialState;
    private final Map<String, Object> raw;

    /* JADX WARN: Multi-variable type inference failed */
    public StateTabSnapshot(List<? extends Pair<String, ? extends List<StateTabRow>>> groups, List<StateTabRow> initialState, List<? extends Pair<String, ? extends List<StateTabRow>>> forms, Map<String, ? extends Object> raw) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(forms, "forms");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.groups = groups;
        this.initialState = initialState;
        this.forms = forms;
        this.raw = raw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateTabSnapshot copy$default(StateTabSnapshot stateTabSnapshot, List list, List list2, List list3, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = stateTabSnapshot.groups;
        }
        if ((i10 & 2) != 0) {
            list2 = stateTabSnapshot.initialState;
        }
        if ((i10 & 4) != 0) {
            list3 = stateTabSnapshot.forms;
        }
        if ((i10 & 8) != 0) {
            map = stateTabSnapshot.raw;
        }
        return stateTabSnapshot.copy(list, list2, list3, map);
    }

    public final List<Pair<String, List<StateTabRow>>> component1() {
        return this.groups;
    }

    public final List<StateTabRow> component2() {
        return this.initialState;
    }

    public final List<Pair<String, List<StateTabRow>>> component3() {
        return this.forms;
    }

    public final Map<String, Object> component4() {
        return this.raw;
    }

    public final StateTabSnapshot copy(List<? extends Pair<String, ? extends List<StateTabRow>>> groups, List<StateTabRow> initialState, List<? extends Pair<String, ? extends List<StateTabRow>>> forms, Map<String, ? extends Object> raw) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(forms, "forms");
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new StateTabSnapshot(groups, initialState, forms, raw);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateTabSnapshot)) {
            return false;
        }
        StateTabSnapshot stateTabSnapshot = (StateTabSnapshot) other;
        return Intrinsics.areEqual(this.groups, stateTabSnapshot.groups) && Intrinsics.areEqual(this.initialState, stateTabSnapshot.initialState) && Intrinsics.areEqual(this.forms, stateTabSnapshot.forms) && Intrinsics.areEqual(this.raw, stateTabSnapshot.raw);
    }

    public final List<Pair<String, List<StateTabRow>>> getForms() {
        return this.forms;
    }

    public final List<Pair<String, List<StateTabRow>>> getGroups() {
        return this.groups;
    }

    public final List<StateTabRow> getInitialState() {
        return this.initialState;
    }

    public final Map<String, Object> getRaw() {
        return this.raw;
    }

    public int hashCode() {
        return (((((this.groups.hashCode() * 31) + this.initialState.hashCode()) * 31) + this.forms.hashCode()) * 31) + this.raw.hashCode();
    }

    public final boolean isEmpty() {
        return this.groups.isEmpty() && this.initialState.isEmpty() && this.forms.isEmpty();
    }

    public String toString() {
        return "StateTabSnapshot(groups=" + this.groups + ", initialState=" + this.initialState + ", forms=" + this.forms + ", raw=" + this.raw + ")";
    }
}
