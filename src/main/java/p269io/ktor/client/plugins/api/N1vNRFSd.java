package p269io.ktor.client.plugins.api;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import p269io.ktor.client.RFQ3AA8;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements AAnYcst {
    public final Function1 aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Function0 eszJ2B0a;

    public N1vNRFSd(String name, Function0 createConfiguration, Function1 body) {
        KType kTypeTypeOf;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createConfiguration, "createConfiguration");
        Intrinsics.checkNotNullParameter(body, "body");
        this.eszJ2B0a = createConfiguration;
        this.aXYSYCVY = body;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(W7Cnq5.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            KTypeParameter kTypeParameterTypeParameter = Reflection.typeParameter(Reflection.getOrCreateKotlinClass(N1vNRFSd.class), "PluginConfigT", KVariance.INVARIANT, false);
            Reflection.setUpperBounds(kTypeParameterTypeParameter, Reflection.typeOf(Object.class));
            kTypeTypeOf = Reflection.typeOf(W7Cnq5.class, companion.invariant(Reflection.typeOf(kTypeParameterTypeParameter)));
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        this.eLbhX59K = new MY3jR(name, new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    @Override // p269io.ktor.client.plugins.NUIvmoc
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void aXYSYCVY(W7Cnq5 plugin, RFQ3AA8 scope) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(scope, "scope");
        plugin.eeLOeo0r(scope);
    }

    @Override // p269io.ktor.client.plugins.NUIvmoc
    public MY3jR getKey() {
        return this.eLbhX59K;
    }

    @Override // p269io.ktor.client.plugins.NUIvmoc
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 eszJ2B0a(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object objInvoke = this.eszJ2B0a.invoke();
        block.invoke(objInvoke);
        return new W7Cnq5(getKey(), objInvoke, this.aXYSYCVY);
    }
}
