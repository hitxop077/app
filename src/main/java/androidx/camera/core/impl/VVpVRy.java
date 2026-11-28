package androidx.camera.core.impl;

import hby71.NwCF.cGjUweLtXwkulA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class VVpVRy extends ANa7XE {
    public final Object eszJ2B0a;

    public VVpVRy(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.eszJ2B0a = obj;
    }

    @Override // androidx.camera.core.impl.ANa7XE
    public Object aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ANa7XE) {
            return this.eszJ2B0a.equals(((ANa7XE) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return cGjUweLtXwkulA.ldtWoRsjeQ + this.eszJ2B0a + "}";
    }
}
