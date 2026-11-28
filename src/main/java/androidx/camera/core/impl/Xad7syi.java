package androidx.camera.core.impl;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Xad7syi {
    public final Set aXYSYCVY;
    public final Set eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Set aXYSYCVY;
        public Set eLbhX59K;
        public boolean eszJ2B0a = true;

        public AAnYcst aXYSYCVY(Set set) {
            this.eLbhX59K = new HashSet(set);
            return this;
        }

        public AAnYcst eLbhX59K(Set set) {
            this.aXYSYCVY = new HashSet(set);
            return this;
        }

        public Xad7syi eszJ2B0a() {
            return new Xad7syi(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public AAnYcst zDWsfFRp(boolean z10) {
            this.eszJ2B0a = z10;
            return this;
        }
    }

    public static Xad7syi aXYSYCVY() {
        return new AAnYcst().zDWsfFRp(true).eszJ2B0a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Xad7syi)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Xad7syi xad7syi = (Xad7syi) obj;
        return this.eszJ2B0a == xad7syi.eszJ2B0a && Objects.equals(this.aXYSYCVY, xad7syi.aXYSYCVY) && Objects.equals(this.eLbhX59K, xad7syi.eLbhX59K);
    }

    public boolean eszJ2B0a(Class cls, boolean z10) {
        if (this.aXYSYCVY.contains(cls)) {
            return true;
        }
        return !this.eLbhX59K.contains(cls) && this.eszJ2B0a && z10;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.eszJ2B0a), this.aXYSYCVY, this.eLbhX59K);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.eszJ2B0a + ", forceEnabledQuirks=" + this.aXYSYCVY + ", forceDisabledQuirks=" + this.eLbhX59K + '}';
    }

    public Xad7syi(boolean z10, Set set, Set set2) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = set == null ? Collections.EMPTY_SET : new HashSet(set);
        this.eLbhX59K = set2 == null ? Collections.EMPTY_SET : new HashSet(set2);
    }
}
