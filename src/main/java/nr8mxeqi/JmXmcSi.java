package nr8mxeqi;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public final AXWzg4r[] aXYSYCVY;
    public int eLbhX59K;
    public final int eszJ2B0a;

    public JmXmcSi(AXWzg4r... aXWzg4rArr) {
        this.aXYSYCVY = aXWzg4rArr;
        this.eszJ2B0a = aXWzg4rArr.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JmXmcSi.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.aXYSYCVY, ((JmXmcSi) obj).aXYSYCVY);
    }

    public int hashCode() {
        if (this.eLbhX59K == 0) {
            this.eLbhX59K = 527 + Arrays.hashCode(this.aXYSYCVY);
        }
        return this.eLbhX59K;
    }
}
