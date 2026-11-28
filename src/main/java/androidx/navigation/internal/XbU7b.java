package androidx.navigation.internal;

import android.os.Bundle;
import androidx.navigation.NavControllerViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u7rjw8k1.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final int aXYSYCVY;
    public final Bundle eLbhX59K;
    public final String eszJ2B0a;
    public final Bundle zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public XbU7b(u7rjw8k1.LksRT6 entry, int i10) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.eszJ2B0a = entry.osx7Pl0E();
        this.aXYSYCVY = i10;
        this.eLbhX59K = entry.aXYSYCVY();
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        this.zDWsfFRp = bundleAXYSYCVY;
        entry.q1ORKN(bundleAXYSYCVY);
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final Bundle eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final Bundle ivfTYNl() {
        Pair[] pairArr;
        Pair[] pairArr2;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        sw8h7mi.Lx1jI.mTWLV(bundleEszJ2B0a, "nav-entry-state:id", this.eszJ2B0a);
        sw8h7mi.Lx1jI.dUI84(bundleEszJ2B0a, "nav-entry-state:destination-id", this.aXYSYCVY);
        Bundle bundleAXYSYCVY2 = this.eLbhX59K;
        if (bundleAXYSYCVY2 == null) {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr2 = new Pair[0];
            } else {
                ArrayList arrayList2 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry2 : mapEmptyMap2.entrySet()) {
                    arrayList2.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                }
                pairArr2 = (Pair[]) arrayList2.toArray(new Pair[0]);
            }
            bundleAXYSYCVY2 = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY2);
        }
        sw8h7mi.Lx1jI.uYRSwDm(bundleEszJ2B0a, "nav-entry-state:args", bundleAXYSYCVY2);
        sw8h7mi.Lx1jI.uYRSwDm(bundleEszJ2B0a, "nav-entry-state:saved-state", this.zDWsfFRp);
        return bundleAXYSYCVY;
    }

    public final u7rjw8k1.LksRT6 zDWsfFRp(W7Cnq5 context, B7egvu destination, Bundle bundle, androidx.lifecycle.VI3TfJlk.AAnYcst hostLifecycleState, NavControllerViewModel navControllerViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
        return u7rjw8k1.LksRT6.i2VlO.eszJ2B0a(context, destination, bundle, hostLifecycleState, navControllerViewModel, this.eszJ2B0a, this.zDWsfFRp);
    }

    public XbU7b(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = sw8h7mi.RFQ3AA8.jAM6dcNA(sw8h7mi.RFQ3AA8.eszJ2B0a(state), "nav-entry-state:id");
        this.aXYSYCVY = sw8h7mi.RFQ3AA8.zPJpxWz(sw8h7mi.RFQ3AA8.eszJ2B0a(state), "nav-entry-state:destination-id");
        this.eLbhX59K = sw8h7mi.RFQ3AA8.yxejkub(sw8h7mi.RFQ3AA8.eszJ2B0a(state), "nav-entry-state:args");
        this.zDWsfFRp = sw8h7mi.RFQ3AA8.yxejkub(sw8h7mi.RFQ3AA8.eszJ2B0a(state), "nav-entry-state:saved-state");
    }
}
