package com.paytm.sprint.sdk.motion;

import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.SprintEventPayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\b"}, d2 = {"populateRiveEventOverlay", "", "overlay", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", GAUtil.EVENT, "Lcom/paytm/sprint/sdk/motion/SprintRiveEvent;", "riveEventActionBindsValue", "parent", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RiveEventOverlayKt {
    public static final void populateRiveEventOverlay(BindsValue overlay, SprintRiveEvent event) {
        String string;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof SprintRiveEvent.Custom) {
            SprintRiveEvent.Custom custom = (SprintRiveEvent.Custom) event;
            overlay.setValue(SprintEventPayload.KEY_NAME, custom.getName());
            for (Map.Entry<String, Object> entry : custom.getProperties().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String str = "event.payload." + key;
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                overlay.setValue(str, string);
            }
            return;
        }
        if (event instanceof SprintRiveEvent.StateChanged) {
            overlay.setValue(SprintEventPayload.KEY_NAME, "stateChange");
            SprintRiveEvent.StateChanged stateChanged = (SprintRiveEvent.StateChanged) event;
            overlay.setValue("event.stateMachine", stateChanged.getStateMachine());
            overlay.setValue("event.state", stateChanged.getState());
            return;
        }
        if (Intrinsics.areEqual(event, SprintRiveEvent.Stopped.INSTANCE)) {
            overlay.setValue(SprintEventPayload.KEY_NAME, "stopped");
            return;
        }
        if (Intrinsics.areEqual(event, SprintRiveEvent.LoopCompleted.INSTANCE)) {
            overlay.setValue(SprintEventPayload.KEY_NAME, "loopCompleted");
            return;
        }
        if (event instanceof SprintRiveEvent.LoadFailed) {
            overlay.setValue(SprintEventPayload.KEY_NAME, "loadFailed");
            overlay.setValue("event.reason", ((SprintRiveEvent.LoadFailed) event).getReason());
        } else if (!Intrinsics.areEqual(event, SprintRiveEvent.Started.INSTANCE) && !Intrinsics.areEqual(event, SprintRiveEvent.Paused.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final BindsValue riveEventActionBindsValue(BindsValue parent, SprintRiveEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(event, "event");
        BindsValue bindsValue = new BindsValue(parent, null, null, null, null, null, 62, null);
        populateRiveEventOverlay(bindsValue, event);
        return bindsValue;
    }
}
