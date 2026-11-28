package pahtxf;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.core.impl.DuA2vx;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import w1kfa9.NkLCk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public final CaptureSessionOnClosedNotCalledQuirk eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(NkLCk nkLCk);
    }

    public GU39Hcg(DuA2vx duA2vx) {
        this.eszJ2B0a = (CaptureSessionOnClosedNotCalledQuirk) duA2vx.aXYSYCVY(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    public final void aXYSYCVY(Set set) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            NkLCk nkLCk = (NkLCk) it2.next();
            nkLCk.eLbhX59K().oyaOvpOs(nkLCk);
        }
    }

    public void eLbhX59K(NkLCk nkLCk, List list, List list2, MY3jR mY3jR) {
        NkLCk nkLCk2;
        NkLCk nkLCk3;
        if (zDWsfFRp()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext() && (nkLCk3 = (NkLCk) it2.next()) != nkLCk) {
                linkedHashSet.add(nkLCk3);
            }
            aXYSYCVY(linkedHashSet);
        }
        mY3jR.eszJ2B0a(nkLCk);
        if (zDWsfFRp()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it3 = list2.iterator();
            while (it3.hasNext() && (nkLCk2 = (NkLCk) it3.next()) != nkLCk) {
                linkedHashSet2.add(nkLCk2);
            }
            eszJ2B0a(linkedHashSet2);
        }
    }

    public final void eszJ2B0a(Set set) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            NkLCk nkLCk = (NkLCk) it2.next();
            nkLCk.eLbhX59K().rtsRj(nkLCk);
        }
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a != null;
    }
}
