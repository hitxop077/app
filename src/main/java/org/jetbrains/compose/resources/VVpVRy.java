package org.jetbrains.compose.resources;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class VVpVRy implements Bv3FS {
    public final String njNibPNp;

    public VVpVRy(String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.njNibPNp = region;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VVpVRy.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.njNibPNp, ((VVpVRy) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public String toString() {
        return "RegionQualifier(region='" + this.njNibPNp + "')";
    }
}
