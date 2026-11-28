package com.paytm.sprint.sdk.motion;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J,\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintRiveInputRegistry;", "", "<init>", "()V", "controllers", "", "", "Lcom/paytm/sprint/sdk/motion/RiveInputController;", "register", "", "id", "controller", "unregister", "dispatch", "targetId", "input", "value", "stateMachine", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintRiveInputRegistry {
    public static final SprintRiveInputRegistry INSTANCE = new SprintRiveInputRegistry();
    private static final Map<String, RiveInputController> controllers = new LinkedHashMap();
    public static final int $stable = 8;

    private SprintRiveInputRegistry() {
    }

    public static /* synthetic */ void dispatch$default(SprintRiveInputRegistry sprintRiveInputRegistry, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        sprintRiveInputRegistry.dispatch(str, str2, str3, str4);
    }

    public final void dispatch(String targetId, String input, String value, String stateMachine) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(input, "input");
        RiveInputController riveInputController = controllers.get(StringsKt.removePrefix(targetId, (CharSequence) "#"));
        if (riveInputController != null) {
            riveInputController.applyInput(input, value, stateMachine);
        }
    }

    public final void register(String id2, RiveInputController controller) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(controller, "controller");
        controllers.put(id2, controller);
    }

    public final void unregister(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        controllers.remove(id2);
    }
}
