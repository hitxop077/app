package p123e0;

import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.PerfSession;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p307k0.Lx1jI;
import p307k0.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final Trace eszJ2B0a;

    public GU39Hcg(Trace trace) {
        this.eszJ2B0a = trace;
    }

    public VVpVRy eszJ2B0a() {
        VVpVRy.AAnYcst aAnYcstD3penA = VVpVRy.oG3PNj().f4bPf(this.eszJ2B0a.osx7Pl0E()).ceTXybVl(this.eszJ2B0a.oZ7qYn().ivfTYNl()).d3penA(this.eszJ2B0a.oZ7qYn().zDWsfFRp(this.eszJ2B0a.ivfTYNl()));
        for (Counter counter : this.eszJ2B0a.zDWsfFRp().values()) {
            aAnYcstD3penA.fk0tr(counter.aXYSYCVY(), counter.eszJ2B0a());
        }
        List listRjljd6i = this.eszJ2B0a.rjljd6i();
        if (!listRjljd6i.isEmpty()) {
            Iterator it2 = listRjljd6i.iterator();
            while (it2.hasNext()) {
                aAnYcstD3penA.wtGiK9b(new GU39Hcg((Trace) it2.next()).eszJ2B0a());
            }
        }
        aAnYcstD3penA.gA0EO(this.eszJ2B0a.getAttributes());
        Lx1jI[] lx1jIArrAXYSYCVY = PerfSession.aXYSYCVY(this.eszJ2B0a.dUI84());
        if (lx1jIArrAXYSYCVY != null) {
            aAnYcstD3penA.mK94T(Arrays.asList(lx1jIArrAXYSYCVY));
        }
        return (VVpVRy) aAnYcstD3penA.jAM6dcNA();
    }
}
