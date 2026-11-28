package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd implements JmDWKvbs {
    public final Function1 eszJ2B0a;

    public ZKBAd(Function1 function1) {
        this.eszJ2B0a = function1;
    }

    public final Function1 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZKBAd) && Intrinsics.areEqual(this.eszJ2B0a, ((ZKBAd) obj).eszJ2B0a);
    }

    @Override // androidx.compose.runtime.JmDWKvbs
    public Object eszJ2B0a(ANa7XE aNa7XE) {
        return this.eszJ2B0a.invoke(aNa7XE);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "ComputedValueHolder(compute=" + this.eszJ2B0a + ')';
    }
}
