package com.paytm.sprint.sdk.sdui.engine;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006R&\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/AnimationControllerRegistry;", "", "<init>", "()V", "callbacks", "", "", "Lkotlin/Function1;", "", "register", "nodeId", "callback", "Lkotlin/ParameterName;", "name", "animationId", "unregister", "fire", "targetId", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimationControllerRegistry {
    public static final AnimationControllerRegistry INSTANCE = new AnimationControllerRegistry();
    private static final Map<String, Function1<String, Unit>> callbacks = new LinkedHashMap();
    public static final int $stable = 8;

    private AnimationControllerRegistry() {
    }

    public final void fire(String targetId, String animationId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(animationId, "animationId");
        Function1<String, Unit> function1 = callbacks.get(StringsKt.removePrefix(targetId, (CharSequence) "#"));
        if (function1 != null) {
            function1.invoke(animationId);
        }
    }

    public final void register(String nodeId, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callbacks.put(nodeId, callback);
    }

    public final void unregister(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        callbacks.remove(nodeId);
    }
}
