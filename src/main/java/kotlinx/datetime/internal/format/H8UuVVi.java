package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi implements AAnYcst {
    public final KMutableProperty1 eszJ2B0a;

    public H8UuVVi(KMutableProperty1 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.eszJ2B0a = property;
    }

    @Override // kotlinx.datetime.internal.format.AAnYcst
    public Object aXYSYCVY(Object obj) {
        return AAnYcst.MY3jR.eszJ2B0a(this, obj);
    }

    @Override // kotlinx.datetime.internal.format.parser.MY3jR
    public Object eLbhX59K(Object obj, Object obj2) {
        V v10 = this.eszJ2B0a.get(obj);
        if (v10 == 0) {
            this.eszJ2B0a.set(obj, obj2);
            return null;
        }
        if (Intrinsics.areEqual(v10, obj2)) {
            return null;
        }
        return v10;
    }

    @Override // kotlinx.datetime.internal.format.AAnYcst
    public Object eszJ2B0a(Object obj) {
        return this.eszJ2B0a.get(obj);
    }

    @Override // kotlinx.datetime.internal.format.parser.MY3jR
    public String getName() {
        return this.eszJ2B0a.getName();
    }
}
