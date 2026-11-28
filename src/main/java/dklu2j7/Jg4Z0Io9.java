package dklu2j7;

import android.hardware.display.VirtualDisplay;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements pdtz1zs.RFQ3AA8 {
    public static final mo6arccs.AAnYcst zDWsfFRp = new mo6arccs.AAnYcst("CastRemoteDisplayApiImpl");
    public VirtualDisplay aXYSYCVY;
    public final PGzD6265 eLbhX59K = new AXWzg4r(this);
    public final com.google.android.gms.common.api.MY3jR eszJ2B0a;

    public Jg4Z0Io9(com.google.android.gms.common.api.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static /* bridge */ /* synthetic */ void aXYSYCVY(Jg4Z0Io9 jg4Z0Io9) {
        VirtualDisplay virtualDisplay = jg4Z0Io9.aXYSYCVY;
        if (virtualDisplay != null) {
            if (virtualDisplay.getDisplay() != null) {
                mo6arccs.AAnYcst aAnYcst = zDWsfFRp;
                int displayId = virtualDisplay.getDisplay().getDisplayId();
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("releasing virtual display: ");
                sb2.append(displayId);
                aAnYcst.eszJ2B0a(sb2.toString(), new Object[0]);
            }
            virtualDisplay.release();
        }
        jg4Z0Io9.aXYSYCVY = null;
    }
}
