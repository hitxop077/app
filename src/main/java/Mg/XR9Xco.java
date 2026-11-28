package Mg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XR9Xco {
    public final VVpVRy eszJ2B0a;

    public XR9Xco(VVpVRy headerSummary) {
        Intrinsics.checkNotNullParameter(headerSummary, "headerSummary");
        this.eszJ2B0a = headerSummary;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XR9Xco) && Intrinsics.areEqual(this.eszJ2B0a, ((XR9Xco) obj).eszJ2B0a);
    }

    public final VVpVRy eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "UTHSpendSummary(headerSummary=" + this.eszJ2B0a + ")";
    }
}
