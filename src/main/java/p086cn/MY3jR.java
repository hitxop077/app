package p086cn;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements ReadWriteProperty {
    public Object aXYSYCVY;
    public final Function0 eszJ2B0a;

    /* JADX INFO: renamed from: cn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0791MY3jR {
        public static final C0791MY3jR eszJ2B0a = new C0791MY3jR();
    }

    public MY3jR(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.eszJ2B0a = initializer;
        this.aXYSYCVY = C0791MY3jR.eszJ2B0a;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public Object getValue(Object obj, KProperty property) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj2 = this.aXYSYCVY;
        C0791MY3jR c0791MY3jR = C0791MY3jR.eszJ2B0a;
        if (!Intrinsics.areEqual(obj2, c0791MY3jR)) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (Intrinsics.areEqual(this.aXYSYCVY, c0791MY3jR)) {
                    objInvoke = this.eszJ2B0a.invoke();
                    this.aXYSYCVY = objInvoke;
                } else {
                    objInvoke = this.aXYSYCVY;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objInvoke;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object obj, KProperty property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.aXYSYCVY = obj2;
            Unit unit = Unit.INSTANCE;
        }
    }
}
