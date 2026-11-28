package p317ka;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final MY3jR eszJ2B0a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Lx1jI.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Lx1jI.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new MY3jR("ResponseAdapterAttributeKey", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final MY3jR eszJ2B0a() {
        return eszJ2B0a;
    }
}
