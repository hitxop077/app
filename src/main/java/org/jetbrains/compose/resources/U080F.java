package org.jetbrains.compose.resources;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class U080F {
    public final VVpVRy aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final JQAVH eszJ2B0a;
    public final LNd998w zDWsfFRp;

    public U080F(JQAVH language, VVpVRy region, ItX6BnZf theme, LNd998w density) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(density, "density");
        this.eszJ2B0a = language;
        this.aXYSYCVY = region;
        this.eLbhX59K = theme;
        this.zDWsfFRp = density;
    }

    public final JQAVH aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final VVpVRy eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || U080F.class != obj.getClass()) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && this.eLbhX59K == u080f.eLbhX59K && this.zDWsfFRp == u080f.zDWsfFRp;
    }

    public final LNd998w eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public final ItX6BnZf zDWsfFRp() {
        return this.eLbhX59K;
    }
}
