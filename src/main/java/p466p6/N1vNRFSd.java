package p466p6;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public Map eszJ2B0a;

    public N1vNRFSd(Map map) {
        this.eszJ2B0a = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
    }

    public final Map eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Map map = this.eszJ2B0a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return "CustomDimension(customDimension=" + this.eszJ2B0a + ")";
    }
}
