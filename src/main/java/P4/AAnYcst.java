package P4;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements ReadOnlyProperty {
    public final Function1 aXYSYCVY;
    public final p763z6.AAnYcst eLbhX59K;
    public final p763z6.AAnYcst eszJ2B0a;
    public final Lazy zDWsfFRp;

    public AAnYcst(final int i10, p763z6.AAnYcst currentPerformanceClass, Function1 fallbackValueProvider) {
        Intrinsics.checkNotNullParameter(currentPerformanceClass, "currentPerformanceClass");
        Intrinsics.checkNotNullParameter(fallbackValueProvider, "fallbackValueProvider");
        this.eszJ2B0a = currentPerformanceClass;
        this.aXYSYCVY = fallbackValueProvider;
        for (p763z6.AAnYcst aAnYcst : p763z6.AAnYcst.values()) {
            if (aAnYcst.getCode() == i10) {
                this.eLbhX59K = aAnYcst;
                this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: P4.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(AAnYcst.zDWsfFRp(i10, this));
                    }
                });
            }
        }
        aAnYcst = null;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: P4.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AAnYcst.zDWsfFRp(i10, this));
            }
        });
    }

    public static final boolean zDWsfFRp(int i10, AAnYcst aAnYcst) {
        if (i10 == 0) {
            return false;
        }
        if (i10 == -1 || aAnYcst.eLbhX59K == null) {
            return ((Boolean) aAnYcst.aXYSYCVY.invoke(aAnYcst.eszJ2B0a)).booleanValue();
        }
        return aAnYcst.eszJ2B0a.getCode() >= aAnYcst.eLbhX59K.getCode();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Boolean getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return Boolean.valueOf(eLbhX59K());
    }

    public final boolean eLbhX59K() {
        return ((Boolean) this.zDWsfFRp.getValue()).booleanValue();
    }

    public /* synthetic */ AAnYcst(int i10, p763z6.AAnYcst aAnYcst, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? p763z6.AAnYcst.Provider.eszJ2B0a() : aAnYcst, function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String key, Function1 fallbackValueProvider) {
        this(FtRxP0tp.eLbhX59K().getGTMInt(key, -1), null, fallbackValueProvider, 2, null);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallbackValueProvider, "fallbackValueProvider");
    }
}
