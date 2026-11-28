package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MCUSO {
    public final String eszJ2B0a;

    public MCUSO(String str) {
        this.eszJ2B0a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MCUSO) && Intrinsics.areEqual(this.eszJ2B0a, ((MCUSO) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.eszJ2B0a + ')';
    }
}
