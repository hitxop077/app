package com.paytm.sprint.sdk.sdui.engine;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0004\u0018\u0001`\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0003J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u0016\u0010\u0017R0\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/CustomNodes;", "", "<init>", "()V", "", "type", "Lkotlin/Function1;", "Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeParams;", "", "Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeComposable;", "composable", "register", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", CJRConstants.KEY_ACTION_GET, "(Ljava/lang/String;)Lkotlin/jvm/functions/Function3;", "", "isRegistered", "(Ljava/lang/String;)Z", "unregister", "(Ljava/lang/String;)V", "clearAll", "", "registeredTypes", "()Ljava/util/Set;", "", "registry", "Ljava/util/Map;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomNodes {
    public static final CustomNodes INSTANCE = new CustomNodes();
    private static final Map<String, Function3<CustomNodeParams, androidx.compose.runtime.SFMiYa, Integer, Unit>> registry = new LinkedHashMap();
    public static final int $stable = 8;

    private CustomNodes() {
    }

    public final void clearAll() {
        registry.clear();
    }

    public final Function3<CustomNodeParams, androidx.compose.runtime.SFMiYa, Integer, Unit> get(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return registry.get(type);
    }

    public final boolean isRegistered(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return registry.containsKey(type);
    }

    public final void register(String type, Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> composable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(composable, "composable");
        registry.put(type, composable);
    }

    public final Set<String> registeredTypes() {
        return registry.keySet();
    }

    public final void unregister(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        registry.remove(type);
    }
}
