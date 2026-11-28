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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bB'\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\fJ/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleParseResult;", "", "schemaVersion", "", "nodes", "", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "contracts", "Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "<init>", "(Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/lang/Integer;Ljava/util/Map;)V", "getSchemaVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNodes", "()Ljava/util/Map;", "getContracts", "copy", "(Ljava/lang/Integer;Ljava/util/Map;)Lcom/paytm/sprint/sdk/template/BundleParseResult;", "component1", "component2", "component3", "(Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;)Lcom/paytm/sprint/sdk/template/BundleParseResult;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BundleParseResult {
    public static final int $stable = 8;
    private final Map<String, BundleNodeContract> contracts;
    private final Map<String, LayoutComponent> nodes;
    private final Integer schemaVersion;

    /* JADX WARN: Multi-variable type inference failed */
    public BundleParseResult(Integer num, Map<String, ? extends LayoutComponent> nodes, Map<String, BundleNodeContract> contracts) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(contracts, "contracts");
        this.schemaVersion = num;
        this.nodes = nodes;
        this.contracts = contracts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BundleParseResult copy$default(BundleParseResult bundleParseResult, Integer num, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bundleParseResult.schemaVersion;
        }
        if ((i10 & 2) != 0) {
            map = bundleParseResult.nodes;
        }
        if ((i10 & 4) != 0) {
            map2 = bundleParseResult.contracts;
        }
        return bundleParseResult.copy(num, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSchemaVersion() {
        return this.schemaVersion;
    }

    public final Map<String, LayoutComponent> component2() {
        return this.nodes;
    }

    public final Map<String, BundleNodeContract> component3() {
        return this.contracts;
    }

    public final BundleParseResult copy(Integer schemaVersion, Map<String, ? extends LayoutComponent> nodes, Map<String, BundleNodeContract> contracts) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(contracts, "contracts");
        return new BundleParseResult(schemaVersion, nodes, contracts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleParseResult)) {
            return false;
        }
        BundleParseResult bundleParseResult = (BundleParseResult) other;
        return Intrinsics.areEqual(this.schemaVersion, bundleParseResult.schemaVersion) && Intrinsics.areEqual(this.nodes, bundleParseResult.nodes) && Intrinsics.areEqual(this.contracts, bundleParseResult.contracts);
    }

    public final Map<String, BundleNodeContract> getContracts() {
        return this.contracts;
    }

    public final Map<String, LayoutComponent> getNodes() {
        return this.nodes;
    }

    public final Integer getSchemaVersion() {
        return this.schemaVersion;
    }

    public int hashCode() {
        Integer num = this.schemaVersion;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.nodes.hashCode()) * 31) + this.contracts.hashCode();
    }

    public String toString() {
        return "BundleParseResult(schemaVersion=" + this.schemaVersion + ", nodes=" + this.nodes + ", contracts=" + this.contracts + ")";
    }

    public static /* synthetic */ BundleParseResult copy$default(BundleParseResult bundleParseResult, Integer num, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bundleParseResult.schemaVersion;
        }
        if ((i10 & 2) != 0) {
            map = bundleParseResult.nodes;
        }
        return bundleParseResult.copy(num, map);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ BundleParseResult copy(Integer schemaVersion, Map nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return copy$default(this, schemaVersion, nodes, null, 4, null);
    }

    public /* synthetic */ BundleParseResult(Integer num, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, map, (i10 & 4) != 0 ? MapsKt.emptyMap() : map2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ BundleParseResult(Integer num, Map nodes) {
        this(num, nodes, MapsKt.emptyMap());
        Intrinsics.checkNotNullParameter(nodes, "nodes");
    }
}
