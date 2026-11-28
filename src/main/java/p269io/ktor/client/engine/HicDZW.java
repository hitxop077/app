package p269io.ktor.client.engine;

import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import p269io.ktor.client.plugins.ZKBAd;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final Set aXYSYCVY;
    public static final MY3jR eszJ2B0a;

    static {
        KType kTypeMutableCollectionType;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            kTypeMutableCollectionType = Reflection.mutableCollectionType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(GU39Hcg.class, companion.getSTAR())), companion.invariant(Reflection.typeOf(Object.class))));
        } catch (Throwable unused) {
            kTypeMutableCollectionType = null;
        }
        eszJ2B0a = new MY3jR("EngineCapabilities", new p651va.MY3jR(orCreateKotlinClass, kTypeMutableCollectionType));
        aXYSYCVY = SetsKt.setOf(ZKBAd.eszJ2B0a);
    }

    public static final MY3jR eszJ2B0a() {
        return eszJ2B0a;
    }
}
