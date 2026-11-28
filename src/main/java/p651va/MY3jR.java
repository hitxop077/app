package p651va;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final KType aXYSYCVY;
    public final KClass eszJ2B0a;

    public MY3jR(KClass type, KType kType) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.eszJ2B0a = type;
        this.aXYSYCVY = kType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        KType kType = this.aXYSYCVY;
        if (kType == null) {
            MY3jR mY3jR = (MY3jR) obj;
            if (mY3jR.aXYSYCVY == null) {
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a);
            }
        }
        return Intrinsics.areEqual(kType, ((MY3jR) obj).aXYSYCVY);
    }

    public final KClass eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        KType kType = this.aXYSYCVY;
        return kType != null ? kType.hashCode() : this.eszJ2B0a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TypeInfo(");
        Object obj = this.aXYSYCVY;
        if (obj == null) {
            obj = this.eszJ2B0a;
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }
}
