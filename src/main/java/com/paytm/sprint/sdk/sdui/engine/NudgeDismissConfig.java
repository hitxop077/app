package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NudgeDismissConfig;", "", "afterMs", "", "on", "", "", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getAfterMs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOn", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/engine/NudgeDismissConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NudgeDismissConfig {
    public static final int $stable = 0;
    private final Integer afterMs;
    private final List<String> on;

    public NudgeDismissConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NudgeDismissConfig copy$default(NudgeDismissConfig nudgeDismissConfig, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = nudgeDismissConfig.afterMs;
        }
        if ((i10 & 2) != 0) {
            list = nudgeDismissConfig.on;
        }
        return nudgeDismissConfig.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAfterMs() {
        return this.afterMs;
    }

    public final List<String> component2() {
        return this.on;
    }

    public final NudgeDismissConfig copy(Integer afterMs, List<String> on2) {
        Intrinsics.checkNotNullParameter(on2, "on");
        return new NudgeDismissConfig(afterMs, on2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeDismissConfig)) {
            return false;
        }
        NudgeDismissConfig nudgeDismissConfig = (NudgeDismissConfig) other;
        return Intrinsics.areEqual(this.afterMs, nudgeDismissConfig.afterMs) && Intrinsics.areEqual(this.on, nudgeDismissConfig.on);
    }

    public final Integer getAfterMs() {
        return this.afterMs;
    }

    public final List<String> getOn() {
        return this.on;
    }

    public int hashCode() {
        Integer num = this.afterMs;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.on.hashCode();
    }

    public String toString() {
        return "NudgeDismissConfig(afterMs=" + this.afterMs + ", on=" + this.on + ")";
    }

    public NudgeDismissConfig(Integer num, List<String> on2) {
        Intrinsics.checkNotNullParameter(on2, "on");
        this.afterMs = num;
        this.on = on2;
    }

    public /* synthetic */ NudgeDismissConfig(Integer num, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
