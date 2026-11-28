package com.paytm.sprint.sdk.template;

import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010*\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleInstance;", "", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "node", "instanceKey", "root", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "on", "", "Lkotlinx/serialization/json/JsonObject;", "contract", "Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "isNetwork", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/util/Map;Lcom/paytm/sprint/sdk/template/BundleNodeContract;Z)V", "getBundle", "()Ljava/lang/String;", "getNode", "getInstanceKey", "getRoot", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getOn", "()Ljava/util/Map;", "getContract", "()Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "()Z", "outerSink", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "getOuterSink", "()Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "setOuterSink", "(Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;)V", "callerRevision", "Lkotlin/Pair;", "", "getCallerRevision$sprint_sdk_release", "()Lkotlin/Pair;", "setCallerRevision$sprint_sdk_release", "(Lkotlin/Pair;)V", "localDefault", "key", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleInstance {
    public static final int $stable = 8;
    private final String bundle;
    private Pair<Long, Long> callerRevision;
    private final BundleNodeContract contract;
    private final String instanceKey;
    private final boolean isNetwork;
    private final String node;
    private final Map<String, JsonObject> on;
    private SprintEventSink outerSink;
    private final LayoutComponent root;

    public BundleInstance(String bundle, String node, String instanceKey, LayoutComponent root, Map<String, JsonObject> on2, BundleNodeContract bundleNodeContract, boolean z10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(instanceKey, "instanceKey");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(on2, "on");
        this.bundle = bundle;
        this.node = node;
        this.instanceKey = instanceKey;
        this.root = root;
        this.on = on2;
        this.contract = bundleNodeContract;
        this.isNetwork = z10;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final Pair<Long, Long> getCallerRevision$sprint_sdk_release() {
        return this.callerRevision;
    }

    public final BundleNodeContract getContract() {
        return this.contract;
    }

    public final String getInstanceKey() {
        return this.instanceKey;
    }

    public final String getNode() {
        return this.node;
    }

    public final Map<String, JsonObject> getOn() {
        return this.on;
    }

    public final SprintEventSink getOuterSink() {
        return this.outerSink;
    }

    public final LayoutComponent getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: isNetwork, reason: from getter */
    public final boolean getIsNetwork() {
        return this.isNetwork;
    }

    public final Object localDefault(String key) {
        Map<String, JsonElement> local;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(key, "key");
        BundleNodeContract bundleNodeContract = this.contract;
        if (bundleNodeContract == null || (local = bundleNodeContract.getLocal()) == null || (jsonElement = local.get(StringsKt.removePrefix(key, (CharSequence) BindsValue.LOCAL_PREFIX))) == null) {
            return null;
        }
        return BundleInstances.INSTANCE.plainValue(jsonElement);
    }

    public final void setCallerRevision$sprint_sdk_release(Pair<Long, Long> pair) {
        this.callerRevision = pair;
    }

    public final void setOuterSink(SprintEventSink sprintEventSink) {
        this.outerSink = sprintEventSink;
    }
}
