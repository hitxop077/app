package S1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public XbU7b eszJ2B0a;

    public N1vNRFSd(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
    }

    public final XbU7b eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b == null) {
            return 0;
        }
        return xbU7b.hashCode();
    }

    public String toString() {
        return "DisplayMetadata(metadata=" + this.eszJ2B0a + ")";
    }
}
