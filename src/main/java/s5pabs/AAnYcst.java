package s5pabs;

import android.os.Bundle;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p4g65ppv.LNd998w;
import sw8h7mi.JQAVH;
import sw8h7mi.Lx1jI;
import sw8h7mi.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public final Function0 aXYSYCVY;
    public boolean dUI84;
    public final RFQ3AA8 eLbhX59K;
    public final JQAVH eszJ2B0a;
    public boolean ivfTYNl;
    public boolean oZ7qYn;
    public Bundle osx7Pl0E;
    public final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(JQAVH owner, Function0 onAttach) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onAttach, "onAttach");
        this.eszJ2B0a = owner;
        this.aXYSYCVY = onAttach;
        this.eLbhX59K = new RFQ3AA8();
        this.zDWsfFRp = new LinkedHashMap();
        this.oZ7qYn = true;
    }

    public static final void dUI84(AAnYcst aAnYcst, RkdvoZ rkdvoZ, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == VI3TfJlk.MY3jR.ON_START) {
            aAnYcst.oZ7qYn = true;
        } else if (event == VI3TfJlk.MY3jR.ON_STOP) {
            aAnYcst.oZ7qYn = false;
        }
    }

    public final Bundle eLbhX59K(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.dUI84) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.osx7Pl0E;
        if (bundle == null) {
            return null;
        }
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        Bundle bundleYxejkub = sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) ? sw8h7mi.RFQ3AA8.yxejkub(bundleEszJ2B0a, key) : null;
        Lx1jI.rtsRj(Lx1jI.eszJ2B0a(bundle), key);
        if (sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle))) {
            this.osx7Pl0E = null;
        }
        return bundleYxejkub;
    }

    public final boolean ivfTYNl() {
        return this.oZ7qYn;
    }

    public final void oZ7qYn(Bundle bundle) {
        if (!this.ivfTYNl) {
            osx7Pl0E();
        }
        if (this.eszJ2B0a.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.eszJ2B0a.getLifecycle().aXYSYCVY()).toString());
        }
        if (this.dUI84) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleYxejkub = null;
        if (bundle != null) {
            Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
            if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleYxejkub = sw8h7mi.RFQ3AA8.yxejkub(bundleEszJ2B0a, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.osx7Pl0E = bundleYxejkub;
        this.dUI84 = true;
    }

    public final void osx7Pl0E() {
        if (this.eszJ2B0a.getLifecycle().aXYSYCVY() != VI3TfJlk.AAnYcst.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.ivfTYNl) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.aXYSYCVY.invoke();
        this.eszJ2B0a.getLifecycle().eszJ2B0a(new XR9Xco() { // from class: s5pabs.MY3jR
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
                AAnYcst.dUI84(this.njNibPNp, rkdvoZ, mY3jR);
            }
        });
        this.ivfTYNl = true;
    }

    public final void qLLw0g(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.eLbhX59K) {
        }
    }

    public final void rjljd6i(Bundle outBundle) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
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
        Bundle bundleAXYSYCVY = LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleEszJ2B0a = Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        Bundle bundle = this.osx7Pl0E;
        if (bundle != null) {
            Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundle);
        }
        synchronized (this.eLbhX59K) {
            try {
                for (Map.Entry entry2 : this.zDWsfFRp.entrySet()) {
                    Lx1jI.uYRSwDm(bundleEszJ2B0a, (String) entry2.getKey(), ((W7Cnq5.AAnYcst) entry2.getValue()).eszJ2B0a());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleAXYSYCVY))) {
            return;
        }
        Lx1jI.uYRSwDm(Lx1jI.eszJ2B0a(outBundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleAXYSYCVY);
    }

    public final W7Cnq5.AAnYcst zDWsfFRp(String key) {
        W7Cnq5.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.eLbhX59K) {
            Iterator it2 = this.zDWsfFRp.entrySet().iterator();
            do {
                aAnYcst = null;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                W7Cnq5.AAnYcst aAnYcst2 = (W7Cnq5.AAnYcst) entry.getValue();
                if (Intrinsics.areEqual(str, key)) {
                    aAnYcst = aAnYcst2;
                }
            } while (aAnYcst == null);
        }
        return aAnYcst;
    }

    public final void zPJpxWz(String key, W7Cnq5.AAnYcst provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (this.eLbhX59K) {
            if (this.zDWsfFRp.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.zDWsfFRp.put(key, provider);
            Unit unit = Unit.INSTANCE;
        }
    }
}
