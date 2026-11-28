package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public final Map eszJ2B0a = JmXmcSi.eszJ2B0a(16);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
    }

    public final Object aXYSYCVY(Ab.XbU7b descriptor, MY3jR key, Function0 defaultValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object objEszJ2B0a = eszJ2B0a(descriptor, key);
        if (objEszJ2B0a != null) {
            return objEszJ2B0a;
        }
        Object objInvoke = defaultValue.invoke();
        eLbhX59K(descriptor, key, objInvoke);
        return objInvoke;
    }

    public final void eLbhX59K(Ab.XbU7b descriptor, MY3jR key, Object value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map map = this.eszJ2B0a;
        Object objEszJ2B0a = map.get(descriptor);
        if (objEszJ2B0a == null) {
            objEszJ2B0a = JmXmcSi.eszJ2B0a(2);
            map.put(descriptor, objEszJ2B0a);
        }
        ((Map) objEszJ2B0a).put(key, value);
    }

    public final Object eszJ2B0a(Ab.XbU7b descriptor, MY3jR key) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.eszJ2B0a.get(descriptor);
        Object obj = map != null ? map.get(key) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
