package com.paytm.sprint.sdk.template;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/template/LoadState;", "", "Cached", "Loading", "Missing", "Failed", "Lcom/paytm/sprint/sdk/template/LoadState$Cached;", "Lcom/paytm/sprint/sdk/template/LoadState$Failed;", "Lcom/paytm/sprint/sdk/template/LoadState$Loading;", "Lcom/paytm/sprint/sdk/template/LoadState$Missing;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LoadState {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\n\u0010\u000bB'\b\u0017\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\fJ/\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003JF\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/template/LoadState$Cached;", "Lcom/paytm/sprint/sdk/template/LoadState;", "nodes", "", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "version", "", "contracts", "Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "<init>", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/util/Map;)V", "(Ljava/util/Map;Ljava/lang/Integer;)V", "getNodes", "()Ljava/util/Map;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContracts", "copy", "(Ljava/util/Map;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/template/LoadState$Cached;", "component1", "component2", "component3", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/template/LoadState$Cached;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cached implements LoadState {
        public static final int $stable = 8;
        private final Map<String, BundleNodeContract> contracts;
        private final Map<String, LayoutComponent> nodes;
        private final Integer version;

        /* JADX WARN: Multi-variable type inference failed */
        public Cached(Map<String, ? extends LayoutComponent> nodes, Integer num, Map<String, BundleNodeContract> contracts) {
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(contracts, "contracts");
            this.nodes = nodes;
            this.version = num;
            this.contracts = contracts;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Cached copy$default(Cached cached, Map map, Integer num, Map map2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = cached.nodes;
            }
            if ((i10 & 2) != 0) {
                num = cached.version;
            }
            if ((i10 & 4) != 0) {
                map2 = cached.contracts;
            }
            return cached.copy(map, num, map2);
        }

        public final Map<String, LayoutComponent> component1() {
            return this.nodes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getVersion() {
            return this.version;
        }

        public final Map<String, BundleNodeContract> component3() {
            return this.contracts;
        }

        public final Cached copy(Map<String, ? extends LayoutComponent> nodes, Integer version, Map<String, BundleNodeContract> contracts) {
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(contracts, "contracts");
            return new Cached(nodes, version, contracts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cached)) {
                return false;
            }
            Cached cached = (Cached) other;
            return Intrinsics.areEqual(this.nodes, cached.nodes) && Intrinsics.areEqual(this.version, cached.version) && Intrinsics.areEqual(this.contracts, cached.contracts);
        }

        public final Map<String, BundleNodeContract> getContracts() {
            return this.contracts;
        }

        public final Map<String, LayoutComponent> getNodes() {
            return this.nodes;
        }

        public final Integer getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = this.nodes.hashCode() * 31;
            Integer num = this.version;
            return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.contracts.hashCode();
        }

        public String toString() {
            return "Cached(nodes=" + this.nodes + ", version=" + this.version + ", contracts=" + this.contracts + ")";
        }

        public static /* synthetic */ Cached copy$default(Cached cached, Map map, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = cached.nodes;
            }
            if ((i10 & 2) != 0) {
                num = cached.version;
            }
            return cached.copy(map, num);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public final /* synthetic */ Cached copy(Map nodes, Integer version) {
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            return copy$default(this, nodes, version, null, 4, null);
        }

        public /* synthetic */ Cached(Map map, Integer num, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(map, num, (i10 & 4) != 0 ? MapsKt.emptyMap() : map2);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
        public /* synthetic */ Cached(Map nodes, Integer num) {
            this(nodes, num, MapsKt.emptyMap());
            Intrinsics.checkNotNullParameter(nodes, "nodes");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/template/LoadState$Failed;", "Lcom/paytm/sprint/sdk/template/LoadState;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements LoadState {
        public static final int $stable = 8;
        private final Throwable cause;

        public Failed(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = failed.cause;
            }
            return failed.copy(th2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final Failed copy(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Failed(cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.cause, ((Failed) other).cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public String toString() {
            return "Failed(cause=" + this.cause + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/template/LoadState$Loading;", "Lcom/paytm/sprint/sdk/template/LoadState;", "<init>", "()V", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Loading implements LoadState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -1739025037;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/template/LoadState$Missing;", "Lcom/paytm/sprint/sdk/template/LoadState;", "<init>", "()V", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Missing implements LoadState {
        public static final int $stable = 0;
        public static final Missing INSTANCE = new Missing();

        private Missing() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Missing);
        }

        public int hashCode() {
            return -1006226019;
        }

        public String toString() {
            return "Missing";
        }
    }
}
