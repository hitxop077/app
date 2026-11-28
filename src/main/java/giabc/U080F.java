package giabc;

import coil3.decode.O5Z56VT6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements HicDZW {
    public final String aXYSYCVY;
    public final coil3.decode.XbU7b eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;

    public U080F(O5Z56VT6 o5z56vt6, String str, coil3.decode.XbU7b xbU7b) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = str;
        this.eLbhX59K = xbU7b;
    }

    public final O5Z56VT6 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && this.eLbhX59K == u080f.eLbhX59K;
    }

    public final coil3.decode.XbU7b eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "SourceFetchResult(source=" + this.eszJ2B0a + ", mimeType=" + this.aXYSYCVY + ", dataSource=" + this.eLbhX59K + ')';
    }
}
