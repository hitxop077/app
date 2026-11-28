package p269io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p269io.ktor.client.RFQ3AA8;
import p499qa.AAnYcst;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {
    public static final MY3jR eszJ2B0a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AAnYcst.class);
        try {
            kTypeTypeOf = Reflection.typeOf(AAnYcst.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new MY3jR("ApplicationPluginRegistry", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final Object aXYSYCVY(RFQ3AA8 rfq3aa8, NUIvmoc plugin) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Object objELbhX59K = eLbhX59K(rfq3aa8, plugin);
        if (objELbhX59K != null) {
            return objELbhX59K;
        }
        throw new IllegalStateException("Plugin " + plugin + " is not installed. Consider using `install(" + plugin.getKey() + ")` in client config first.");
    }

    public static final Object eLbhX59K(RFQ3AA8 rfq3aa8, NUIvmoc plugin) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        AAnYcst aAnYcst = (AAnYcst) rfq3aa8.xh7Miikf().osx7Pl0E(eszJ2B0a);
        if (aAnYcst != null) {
            return aAnYcst.osx7Pl0E(plugin.getKey());
        }
        return null;
    }

    public static final MY3jR eszJ2B0a() {
        return eszJ2B0a;
    }
}
