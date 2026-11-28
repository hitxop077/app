package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/InstanceBoundarySink;", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "root", "Lcom/paytm/sprint/sdk/sdui/engine/ComposeEventSink;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ComposeEventSink;)V", "emit", "", GAUtil.EVENT, "", "payload", "", "sourceId", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class InstanceBoundarySink implements SprintEventSink {
    private final ComposeEventSink root;

    public InstanceBoundarySink(ComposeEventSink root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.SprintEventSink
    public boolean emit(String event, Map<String, String> payload, String sourceId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.root.handles(event)) {
            return this.root.emit(event, payload, sourceId);
        }
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.WARN;
        if (!sprintLogger.isEnabled(level)) {
            return false;
        }
        sprintLogger.log(level, "BundleInstances", "emit '" + event + "' from inside a bundle node stops at its root (not declared there)");
        return false;
    }
}
