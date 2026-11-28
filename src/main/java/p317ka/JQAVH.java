package p317ka;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {
    public static final MY3jR eszJ2B0a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(p651va.MY3jR.class);
        try {
            kTypeTypeOf = Reflection.typeOf(p651va.MY3jR.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new MY3jR("BodyTypeAttributeKey", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final MY3jR eszJ2B0a() {
        return eszJ2B0a;
    }
}
