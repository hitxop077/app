package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN implements JmDWKvbs {
    public final FjjWA4N eszJ2B0a;

    public YcaGN(FjjWA4N fjjWA4N) {
        this.eszJ2B0a = fjjWA4N;
    }

    public final FjjWA4N aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YcaGN) && Intrinsics.areEqual(this.eszJ2B0a, ((YcaGN) obj).eszJ2B0a);
    }

    @Override // androidx.compose.runtime.JmDWKvbs
    public Object eszJ2B0a(ANa7XE aNa7XE) {
        return this.eszJ2B0a.getValue();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "DynamicValueHolder(state=" + this.eszJ2B0a + ')';
    }
}
