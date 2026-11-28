package Eb;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import p739yb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends AAnYcst {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public final Map eszJ2B0a;
    public final Map ivfTYNl;
    public final boolean osx7Pl0E;
    public final Map zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        Intrinsics.checkNotNullParameter(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.eszJ2B0a = class2ContextualFactory;
        this.aXYSYCVY = polyBase2Serializers;
        this.eLbhX59K = polyBase2DefaultSerializerProvider;
        this.zDWsfFRp = polyBase2NamedSerializers;
        this.ivfTYNl = polyBase2DefaultDeserializerProvider;
        this.osx7Pl0E = z10;
    }

    @Override // Eb.AAnYcst
    public p739yb.AAnYcst aXYSYCVY(KClass kClass, List typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(kClass));
        return null;
    }

    @Override // Eb.AAnYcst
    public void eszJ2B0a(LNd998w collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Iterator it2 = this.eszJ2B0a.entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getValue());
            throw new NoWhenBranchMatchedException();
        }
        for (Map.Entry entry2 : this.aXYSYCVY.entrySet()) {
            KClass kClass = (KClass) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                KClass kClass2 = (KClass) entry3.getKey();
                p739yb.AAnYcst aAnYcst = (p739yb.AAnYcst) entry3.getValue();
                Intrinsics.checkNotNull(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.checkNotNull(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.eLbhX59K(kClass, kClass2, aAnYcst);
            }
        }
        for (Map.Entry entry4 : this.eLbhX59K.entrySet()) {
            KClass kClass3 = (KClass) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            Intrinsics.checkNotNull(kClass3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            collector.aXYSYCVY(kClass3, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1));
        }
        for (Map.Entry entry5 : this.ivfTYNl.entrySet()) {
            KClass kClass4 = (KClass) entry5.getKey();
            Function1 function2 = (Function1) entry5.getValue();
            Intrinsics.checkNotNull(kClass4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            collector.eszJ2B0a(kClass4, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 1));
        }
    }

    @Override // Eb.AAnYcst
    public VI3TfJlk ivfTYNl(KClass baseClass, Object value) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!baseClass.isInstance(value)) {
            return null;
        }
        Map map = (Map) this.aXYSYCVY.get(baseClass);
        p739yb.AAnYcst aAnYcst = map != null ? (p739yb.AAnYcst) map.get(Reflection.getOrCreateKotlinClass(value.getClass())) : null;
        p739yb.AAnYcst aAnYcst2 = aAnYcst instanceof VI3TfJlk ? aAnYcst : null;
        if (aAnYcst2 != null) {
            return aAnYcst2;
        }
        Object obj = this.eLbhX59K.get(baseClass);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (VI3TfJlk) function1.invoke(value);
        }
        return null;
    }

    @Override // Eb.AAnYcst
    public p739yb.MY3jR zDWsfFRp(KClass baseClass, String str) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Map map = (Map) this.zDWsfFRp.get(baseClass);
        p739yb.AAnYcst aAnYcst = map != null ? (p739yb.AAnYcst) map.get(str) : null;
        if (!(aAnYcst instanceof p739yb.AAnYcst)) {
            aAnYcst = null;
        }
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Object obj = this.ivfTYNl.get(baseClass);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (p739yb.MY3jR) function1.invoke(str);
        }
        return null;
    }
}
