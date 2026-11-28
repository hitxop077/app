package p742yf;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p440ob.AliKj1I;
import p440ob.Ctz0A;
import p440ob.DrXCNOo9;
import p440ob.LNd998w;
import p440ob.OhhnIqrf;
import p440ob.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(N1vNRFSd dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.eszJ2B0a = dataSource;
    }

    public final Pair aXYSYCVY(String str, NumpadGradientAnimationConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        List eligibleMccList = config.getEligibleMccList();
        boolean z10 = false;
        if (str == null || StringsKt.isBlank(str) || eligibleMccList.isEmpty() || !eligibleMccList.contains(str)) {
            return new Pair(Boolean.FALSE, 0);
        }
        int maxTimes = config.getMaxTimes();
        int daysThreshold = config.getDaysThreshold();
        Map mutableMap = MapsKt.toMutableMap(this.eszJ2B0a.eLbhX59K());
        Object pair = mutableMap.get("numpad_gradient_animation");
        if (pair == null) {
            pair = new Pair(0, 0L);
        }
        Pair pair2 = (Pair) pair;
        int iIntValue = ((Number) pair2.component1()).intValue();
        long jLongValue = ((Number) pair2.component2()).longValue();
        long jZPJpxWz = p440ob.MY3jR.eszJ2B0a.eszJ2B0a().zPJpxWz();
        if (iIntValue >= maxTimes) {
            if (jLongValue > 0 && eszJ2B0a(jLongValue, daysThreshold)) {
                mutableMap.put("numpad_gradient_animation", new Pair(Integer.valueOf(iIntValue), Long.valueOf(jZPJpxWz)));
                this.eszJ2B0a.zDWsfFRp(mutableMap);
            }
            return new Pair(Boolean.valueOf(z10), Integer.valueOf(config.getLoopCount()));
        }
        mutableMap.put("numpad_gradient_animation", new Pair(Integer.valueOf(iIntValue + 1), Long.valueOf(jZPJpxWz)));
        this.eszJ2B0a.zDWsfFRp(mutableMap);
        z10 = true;
        return new Pair(Boolean.valueOf(z10), Integer.valueOf(config.getLoopCount()));
    }

    public final boolean eszJ2B0a(long j10, int i10) {
        Ctz0A ctz0AEszJ2B0a = Ctz0A.INSTANCE.eszJ2B0a();
        DrXCNOo9 drXCNOo9AXYSYCVY = OhhnIqrf.aXYSYCVY(XR9Xco.INSTANCE.eszJ2B0a(j10), ctz0AEszJ2B0a);
        XR9Xco xR9XcoAXYSYCVY = AliKj1I.aXYSYCVY(OhhnIqrf.eszJ2B0a(new DrXCNOo9(drXCNOo9AXYSYCVY.rjljd6i(), drXCNOo9AXYSYCVY.dUI84(), drXCNOo9AXYSYCVY.osx7Pl0E(), 0, 0, 0, 0), ctz0AEszJ2B0a), i10, LNd998w.INSTANCE.eszJ2B0a(), ctz0AEszJ2B0a);
        DrXCNOo9 drXCNOo9AXYSYCVY2 = OhhnIqrf.aXYSYCVY(p440ob.MY3jR.eszJ2B0a.eszJ2B0a(), ctz0AEszJ2B0a);
        return OhhnIqrf.eszJ2B0a(new DrXCNOo9(drXCNOo9AXYSYCVY2.rjljd6i(), drXCNOo9AXYSYCVY2.dUI84(), drXCNOo9AXYSYCVY2.osx7Pl0E(), 0, 0, 0, 0), ctz0AEszJ2B0a).compareTo(xR9XcoAXYSYCVY) >= 0;
    }
}
