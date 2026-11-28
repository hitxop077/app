package p010a6;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import com.paytm.notification.RFQ3AA8;
import p190g6.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public VVpVRy(XbU7b xbU7b, JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
    }

    public static RFQ3AA8 eLbhX59K(XbU7b xbU7b, Context context, MY3jR mY3jR) {
        return (RFQ3AA8) HicDZW.ivfTYNl(xbU7b.dUI84(context, mY3jR));
    }

    public static VVpVRy eszJ2B0a(XbU7b xbU7b, JQAVH jqavh, JQAVH jqavh2) {
        return new VVpVRy(xbU7b, jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get(), (MY3jR) this.zDWsfFRp.get());
    }
}
