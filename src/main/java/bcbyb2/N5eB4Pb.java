package bcbyb2;

import com.google.android.gms.internal.measurement.HTS2B1Po;
import com.google.android.gms.internal.measurement.IgMXFwQt;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N5eB4Pb implements IgMXFwQt {
    public final /* synthetic */ BUkEd eszJ2B0a;

    public N5eB4Pb(BUkEd bUkEd) {
        this.eszJ2B0a = bUkEd;
    }

    @Override // com.google.android.gms.internal.measurement.IgMXFwQt
    public final void eszJ2B0a(HTS2B1Po hTS2B1Po, String str, List list, boolean z10, boolean z11) {
        IY86dI iY86dIJdF33N;
        int i10 = MwFCYRl.eszJ2B0a[hTS2B1Po.ordinal()];
        if (i10 == 1) {
            iY86dIJdF33N = this.eszJ2B0a.dUI84().jdF33N();
        } else if (i10 != 2) {
            if (i10 != 3) {
                iY86dIJdF33N = i10 != 4 ? this.eszJ2B0a.dUI84().egsKh() : this.eszJ2B0a.dUI84().ceTXybVl();
            } else if (z10) {
                iY86dIJdF33N = this.eszJ2B0a.dUI84().myMyVU();
            } else {
                iY86dIJdF33N = !z11 ? this.eszJ2B0a.dUI84().f4bPf() : this.eszJ2B0a.dUI84().d3penA();
            }
        } else if (z10) {
            iY86dIJdF33N = this.eszJ2B0a.dUI84().z3luKc();
        } else {
            iY86dIJdF33N = !z11 ? this.eszJ2B0a.dUI84().fk0tr() : this.eszJ2B0a.dUI84().gA0EO();
        }
        int size = list.size();
        if (size == 1) {
            iY86dIJdF33N.aXYSYCVY(str, list.get(0));
            return;
        }
        if (size == 2) {
            iY86dIJdF33N.eLbhX59K(str, list.get(0), list.get(1));
        } else if (size != 3) {
            iY86dIJdF33N.eszJ2B0a(str);
        } else {
            iY86dIJdF33N.zDWsfFRp(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
