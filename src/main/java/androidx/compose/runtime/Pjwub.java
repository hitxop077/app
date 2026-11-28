package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Pjwub implements JmDWKvbs {
    public final Object eszJ2B0a;

    public Pjwub(Object obj) {
        this.eszJ2B0a = obj;
    }

    public final Object aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Pjwub) && Intrinsics.areEqual(this.eszJ2B0a, ((Pjwub) obj).eszJ2B0a);
    }

    @Override // androidx.compose.runtime.JmDWKvbs
    public Object eszJ2B0a(ANa7XE aNa7XE) {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "StaticValueHolder(value=" + this.eszJ2B0a + ')';
    }
}
