package aa9a0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements HicDZW {
    public final XbU7b aXYSYCVY;
    public final Throwable eLbhX59K;
    public final coil3.SFMiYa eszJ2B0a;

    public N1vNRFSd(coil3.SFMiYa sFMiYa, XbU7b xbU7b, Throwable th2) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = th2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K);
    }

    public final Throwable eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // aa9a0.HicDZW
    public XbU7b getRequest() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        coil3.SFMiYa sFMiYa = this.eszJ2B0a;
        return ((((sFMiYa == null ? 0 : sFMiYa.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    @Override // aa9a0.HicDZW
    public coil3.SFMiYa sgXstV() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ErrorResult(image=" + this.eszJ2B0a + ", request=" + this.aXYSYCVY + ", throwable=" + this.eLbhX59K + ')';
    }
}
