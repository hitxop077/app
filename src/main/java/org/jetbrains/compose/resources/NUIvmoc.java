package org.jetbrains.compose.resources;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class NUIvmoc {
    public final String aXYSYCVY;
    public final long eLbhX59K;
    public final Set eszJ2B0a;
    public final long zDWsfFRp;

    public NUIvmoc(Set qualifiers, String path, long j10, long j11) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(path, "path");
        this.eszJ2B0a = qualifiers;
        this.aXYSYCVY = path;
        this.eLbhX59K = j10;
        this.zDWsfFRp = j11;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Set eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && this.eLbhX59K == nUIvmoc.eLbhX59K && this.zDWsfFRp == nUIvmoc.zDWsfFRp;
    }

    public final long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "ResourceItem(qualifiers=" + this.eszJ2B0a + ", path=" + this.aXYSYCVY + ", offset=" + this.eLbhX59K + ", size=" + this.zDWsfFRp + ")";
    }

    public final long zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
