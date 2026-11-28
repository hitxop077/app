package net.one97.storefront.client.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/client/internal/GlobalCustomWidgetRegistry;", "", "<init>", "()V", "strToId", "", "", "", "idToStr", "next", "idFor", "name", "newEntryAllowed", "", "stringFor", "id", "logMsg", "", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlobalCustomWidgetRegistry {
    public static final GlobalCustomWidgetRegistry INSTANCE = new GlobalCustomWidgetRegistry();
    private static final Map<String, Integer> strToId = new LinkedHashMap();
    private static final Map<Integer, String> idToStr = new LinkedHashMap();
    private static int next = -2;
    public static final int $stable = 8;

    private GlobalCustomWidgetRegistry() {
    }

    public static /* synthetic */ int idFor$default(GlobalCustomWidgetRegistry globalCustomWidgetRegistry, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return globalCustomWidgetRegistry.idFor(str, z10);
    }

    public final int idFor(String name, boolean newEntryAllowed) {
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, Integer> map = strToId;
        Integer num = map.get(name);
        if (num != null) {
            return num.intValue();
        }
        if (!newEntryAllowed) {
            return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
        }
        int i10 = next;
        next = i10 - 1;
        map.put(name, Integer.valueOf(i10));
        idToStr.put(Integer.valueOf(i10), name);
        return i10;
    }

    public final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(Reflection.getOrCreateKotlinClass(GlobalCustomWidgetRegistry.class).getSimpleName(), msg);
    }

    public final String stringFor(int id2) {
        return idToStr.get(Integer.valueOf(id2));
    }
}
