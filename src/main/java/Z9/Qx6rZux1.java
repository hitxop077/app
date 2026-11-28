package Z9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Qx6rZux1 implements FUFQHvXg {
    public final String eszJ2B0a;

    public Qx6rZux1(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.eszJ2B0a = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Qx6rZux1) && Intrinsics.areEqual(this.eszJ2B0a, ((Qx6rZux1) obj).eszJ2B0a);
    }

    public final int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final String toString() {
        return "Error(reason=" + this.eszJ2B0a + ")";
    }
}
