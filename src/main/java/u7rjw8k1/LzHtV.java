package u7rjw8k1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LzHtV {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final Map eLbhX59K = new LinkedHashMap();
    public final Map eszJ2B0a = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(String str) {
            return str != null && str.length() > 0;
        }

        public final String eszJ2B0a(Class navigatorClass) {
            Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
            String strValue = (String) LzHtV.eLbhX59K.get(navigatorClass);
            if (strValue == null) {
                HUwff.AAnYcst aAnYcst = (HUwff.AAnYcst) navigatorClass.getAnnotation(HUwff.AAnYcst.class);
                strValue = aAnYcst != null ? aAnYcst.value() : null;
                if (!aXYSYCVY(strValue)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + navigatorClass.getSimpleName()).toString());
                }
                LzHtV.eLbhX59K.put(navigatorClass, strValue);
            }
            Intrinsics.checkNotNull(strValue);
            return strValue;
        }

        public MY3jR() {
        }
    }

    public HUwff aXYSYCVY(String name, HUwff navigator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (!aXYSYCVY.aXYSYCVY(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        HUwff hUwff = (HUwff) this.eszJ2B0a.get(name);
        if (Intrinsics.areEqual(hUwff, navigator)) {
            return navigator;
        }
        boolean z10 = false;
        if (hUwff != null && hUwff.ivfTYNl()) {
            z10 = true;
        }
        if (z10) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + hUwff).toString());
        }
        if (!navigator.ivfTYNl()) {
            return (HUwff) this.eszJ2B0a.put(name, navigator);
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    public final HUwff eLbhX59K(HUwff navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return aXYSYCVY(aXYSYCVY.eszJ2B0a(navigator.getClass()), navigator);
    }

    public final Map ivfTYNl() {
        return MapsKt.toMap(this.eszJ2B0a);
    }

    public HUwff zDWsfFRp(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!aXYSYCVY.aXYSYCVY(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        HUwff hUwff = (HUwff) this.eszJ2B0a.get(name);
        if (hUwff != null) {
            return hUwff;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + name + "\". You must call NavController.addNavigator() for each navigation type.");
    }
}
