package E1;

import C1.SFMiYa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public static RFQ3AA8 eLbhX59K = new RFQ3AA8();
    public final ArrayList eszJ2B0a = new ArrayList();
    public final ArrayList aXYSYCVY = new ArrayList();

    public static RFQ3AA8 ivfTYNl() {
        return eLbhX59K;
    }

    public void aXYSYCVY(SFMiYa sFMiYa) {
        this.eszJ2B0a.add(sFMiYa);
    }

    public boolean dUI84() {
        return this.aXYSYCVY.size() > 0;
    }

    public Collection eLbhX59K() {
        return Collections.unmodifiableCollection(this.eszJ2B0a);
    }

    public Collection eszJ2B0a() {
        return Collections.unmodifiableCollection(this.aXYSYCVY);
    }

    public void osx7Pl0E(SFMiYa sFMiYa) {
        boolean zDUI84 = dUI84();
        this.aXYSYCVY.add(sFMiYa);
        if (zDUI84) {
            return;
        }
        GU39Hcg.ivfTYNl().osx7Pl0E();
    }

    public void zDWsfFRp(SFMiYa sFMiYa) {
        boolean zDUI84 = dUI84();
        this.eszJ2B0a.remove(sFMiYa);
        this.aXYSYCVY.remove(sFMiYa);
        if (!zDUI84 || dUI84()) {
            return;
        }
        GU39Hcg.ivfTYNl().dUI84();
    }
}
