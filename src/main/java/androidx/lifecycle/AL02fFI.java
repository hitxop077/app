package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AL02fFI implements sw8h7mi.W7Cnq5.AAnYcst {
    public boolean aXYSYCVY;
    public Bundle eLbhX59K;
    public final sw8h7mi.W7Cnq5 eszJ2B0a;
    public final Lazy zDWsfFRp;

    public AL02fFI(sw8h7mi.W7Cnq5 savedStateRegistry, final VaiTyLF viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.eszJ2B0a = savedStateRegistry;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: androidx.lifecycle.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AL02fFI.osx7Pl0E(viewModelStoreOwner);
            }
        });
    }

    public static final SavedStateHandlesVM osx7Pl0E(VaiTyLF vaiTyLF) {
        return ZTkvew3.ivfTYNl(vaiTyLF);
    }

    public final Bundle eLbhX59K(String key) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(key, "key");
        ivfTYNl();
        Bundle bundle = this.eLbhX59K;
        if (bundle == null || !sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key)) {
            return null;
        }
        Bundle bundleRJCQt16 = sw8h7mi.RFQ3AA8.rJCQt16(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key);
        if (bundleRJCQt16 == null) {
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
            bundleRJCQt16 = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            sw8h7mi.Lx1jI.eszJ2B0a(bundleRJCQt16);
        }
        sw8h7mi.Lx1jI.rtsRj(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key);
        if (sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle))) {
            this.eLbhX59K = null;
        }
        return bundleRJCQt16;
    }

    @Override // sw8h7mi.W7Cnq5.AAnYcst
    public Bundle eszJ2B0a() {
        Pair[] pairArr;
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
        Bundle bundle = this.eLbhX59K;
        if (bundle != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundle);
        }
        for (Map.Entry entry2 : zDWsfFRp().getHandles().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleEszJ2B0a2 = ((FsJiNjAN) entry2.getValue()).aXYSYCVY().eszJ2B0a();
            if (!sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleEszJ2B0a2))) {
                sw8h7mi.Lx1jI.uYRSwDm(bundleEszJ2B0a, str, bundleEszJ2B0a2);
            }
        }
        this.aXYSYCVY = false;
        return bundleAXYSYCVY;
    }

    public final void ivfTYNl() {
        Pair[] pairArr;
        if (this.aXYSYCVY) {
            return;
        }
        Bundle bundleEszJ2B0a = this.eszJ2B0a.eszJ2B0a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle bundleEszJ2B0a2 = sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        Bundle bundle = this.eLbhX59K;
        if (bundle != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a2, bundle);
        }
        if (bundleEszJ2B0a != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a2, bundleEszJ2B0a);
        }
        this.eLbhX59K = bundleAXYSYCVY;
        this.aXYSYCVY = true;
        zDWsfFRp();
    }

    public final SavedStateHandlesVM zDWsfFRp() {
        return (SavedStateHandlesVM) this.zDWsfFRp.getValue();
    }
}
