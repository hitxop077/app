package androidx.compose.material.ripple;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final Map eszJ2B0a = new LinkedHashMap();
    public final Map aXYSYCVY = new LinkedHashMap();

    public final RippleHostView aXYSYCVY(JQAVH jqavh) {
        return (RippleHostView) this.eszJ2B0a.get(jqavh);
    }

    public final void eLbhX59K(JQAVH jqavh) {
        RippleHostView rippleHostView = (RippleHostView) this.eszJ2B0a.get(jqavh);
        if (rippleHostView != null) {
        }
        this.eszJ2B0a.remove(jqavh);
    }

    public final JQAVH eszJ2B0a(RippleHostView rippleHostView) {
        return (JQAVH) this.aXYSYCVY.get(rippleHostView);
    }

    public final void zDWsfFRp(JQAVH jqavh, RippleHostView rippleHostView) {
        this.eszJ2B0a.put(jqavh, rippleHostView);
        this.aXYSYCVY.put(rippleHostView, jqavh);
    }
}
