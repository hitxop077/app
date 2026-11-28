package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public final long aXYSYCVY;
    public final AXWzg4r eLbhX59K;
    public final androidx.compose.foundation.text.VVpVRy eszJ2B0a;
    public final boolean zDWsfFRp;

    public /* synthetic */ JmXmcSi(androidx.compose.foundation.text.VVpVRy vVpVRy, long j10, AXWzg4r aXWzg4r, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVpVRy, j10, aXWzg4r, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return this.eszJ2B0a == jmXmcSi.eszJ2B0a && fu36n3.W7Cnq5.zPJpxWz(this.aXYSYCVY, jmXmcSi.aXYSYCVY) && this.eLbhX59K == jmXmcSi.eLbhX59K && this.zDWsfFRp == jmXmcSi.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + fu36n3.W7Cnq5.yxejkub(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public JmXmcSi(androidx.compose.foundation.text.VVpVRy vVpVRy, long j10, AXWzg4r aXWzg4r, boolean z10) {
        this.eszJ2B0a = vVpVRy;
        this.aXYSYCVY = j10;
        this.eLbhX59K = aXWzg4r;
        this.zDWsfFRp = z10;
    }

    public String toString() {
        return "SelectionHandleInfo(handle=" + this.eszJ2B0a + aOrlEQzSQza.XQMm + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.aXYSYCVY)) + ", anchor=" + this.eLbhX59K + ", visible=" + this.zDWsfFRp + ')';
    }
}
