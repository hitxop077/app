package androidx.navigation.internal;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import u7rjw8k1.B7egvu;
import u7rjw8k1.BcXKTU;
import u7rjw8k1.ZTkvew3;
import u7rjw8k1.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public String aXYSYCVY;
    public Lazy dUI84;
    public final List eLbhX59K;
    public final B7egvu eszJ2B0a;
    public int ivfTYNl;
    public String osx7Pl0E;
    public Map zDWsfFRp;

    public LksRT6(B7egvu destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.eszJ2B0a = destination;
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new LinkedHashMap();
    }

    public static final boolean ivfTYNl(ZTkvew3 zTkvew3, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return !zTkvew3.rJCQt16().contains(key);
    }

    public static final boolean oZ7qYn(ZTkvew3 zTkvew3, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return !zTkvew3.rJCQt16().contains(key);
    }

    public static final ZTkvew3 osx7Pl0E(String str) {
        return new ZTkvew3.MY3jR().zDWsfFRp(str).eszJ2B0a();
    }

    public static final boolean rJCQt16(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return !sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key);
    }

    public final void bsO5Vo(String str) {
        this.aXYSYCVY = str;
    }

    public final void dUI84(String argumentName, u7rjw8k1.Jg4Z0Io9 argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.zDWsfFRp.put(argumentName, argument);
    }

    public final boolean jAM6dcNA(String route, Bundle bundle) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (Intrinsics.areEqual(this.osx7Pl0E, route)) {
            return true;
        }
        B7egvu.AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(route);
        if (Intrinsics.areEqual(this.eszJ2B0a, aAnYcstOyaOvpOs != null ? aAnYcstOyaOvpOs.osx7Pl0E() : null)) {
            return aAnYcstOyaOvpOs.oZ7qYn(bundle);
        }
        return false;
    }

    public final boolean mTWLV(ZTkvew3 zTkvew3, Uri uri, Map map) {
        final Bundle bundleC1pvtY = zTkvew3.c1pvtY(uri, map);
        return u7rjw8k1.XR9Xco.eszJ2B0a(map, new Function1() { // from class: androidx.navigation.internal.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LksRT6.rJCQt16(bundleC1pvtY, (String) obj));
            }
        }).isEmpty();
    }

    public final void n84TFkA9(int i10) {
        this.ivfTYNl = i10;
        this.aXYSYCVY = null;
    }

    public final B7egvu.AAnYcst oyaOvpOs(String route) {
        ZTkvew3 zTkvew3;
        Uri uriEszJ2B0a;
        Bundle bundleBsO5Vo;
        Intrinsics.checkNotNullParameter(route, "route");
        Lazy lazy = this.dUI84;
        if (lazy == null || (zTkvew3 = (ZTkvew3) lazy.getValue()) == null || (bundleBsO5Vo = zTkvew3.bsO5Vo((uriEszJ2B0a = BcXKTU.eszJ2B0a(B7egvu.fdmP9GD.eLbhX59K(route))), this.zDWsfFRp)) == null) {
            return null;
        }
        return new B7egvu.AAnYcst(this.eszJ2B0a, bundleBsO5Vo, zTkvew3.egsKh(), zTkvew3.qLLw0g(uriEszJ2B0a), false, -1);
    }

    public final List q1ORKN() {
        return this.eLbhX59K;
    }

    public final Map qLLw0g() {
        return this.zDWsfFRp;
    }

    public final void rjljd6i(final ZTkvew3 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        List listEszJ2B0a = u7rjw8k1.XR9Xco.eszJ2B0a(this.zDWsfFRp, new Function1() { // from class: androidx.navigation.internal.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LksRT6.oZ7qYn(navDeepLink, (String) obj));
            }
        });
        if (listEszJ2B0a.isEmpty()) {
            this.eLbhX59K.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.z3luKc() + " can't be used to open destination " + this.eszJ2B0a + ".\nFollowing required arguments are missing: " + listEszJ2B0a).toString());
    }

    public final B7egvu.AAnYcst rtsRj(ZnYtB8l navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.eLbhX59K.isEmpty()) {
            return null;
        }
        B7egvu.AAnYcst aAnYcst = null;
        for (ZTkvew3 zTkvew3 : this.eLbhX59K) {
            Uri uriELbhX59K = navDeepLinkRequest.eLbhX59K();
            if (zTkvew3.ydGaB1bU(navDeepLinkRequest)) {
                Bundle bundleBsO5Vo = uriELbhX59K != null ? zTkvew3.bsO5Vo(uriELbhX59K, this.zDWsfFRp) : null;
                int iQLLw0g = zTkvew3.qLLw0g(uriELbhX59K);
                String strEszJ2B0a = navDeepLinkRequest.eszJ2B0a();
                boolean z10 = strEszJ2B0a != null && Intrinsics.areEqual(strEszJ2B0a, zTkvew3.mTWLV());
                String strAXYSYCVY = navDeepLinkRequest.aXYSYCVY();
                int iWtGiK9b = strAXYSYCVY != null ? zTkvew3.wtGiK9b(strAXYSYCVY) : -1;
                if (bundleBsO5Vo == null) {
                    if (z10 || iWtGiK9b > -1) {
                        if (mTWLV(zTkvew3, uriELbhX59K, this.zDWsfFRp)) {
                        }
                    }
                }
                B7egvu.AAnYcst aAnYcst2 = new B7egvu.AAnYcst(this.eszJ2B0a, bundleBsO5Vo, zTkvew3.egsKh(), iQLLw0g, z10, iWtGiK9b);
                if (aAnYcst == null || aAnYcst2.compareTo(aAnYcst) > 0) {
                    aAnYcst = aAnYcst2;
                }
            }
        }
        return aAnYcst;
    }

    public final void sMxPLer(String str) {
        if (str == null) {
            n84TFkA9(0);
        } else {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String strELbhX59K = B7egvu.fdmP9GD.eLbhX59K(str);
            final ZTkvew3 zTkvew3EszJ2B0a = new ZTkvew3.MY3jR().zDWsfFRp(strELbhX59K).eszJ2B0a();
            List listEszJ2B0a = u7rjw8k1.XR9Xco.eszJ2B0a(this.zDWsfFRp, new Function1() { // from class: androidx.navigation.internal.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LksRT6.ivfTYNl(zTkvew3EszJ2B0a, (String) obj));
                }
            });
            if (!listEszJ2B0a.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this.eszJ2B0a + ". Following required arguments are missing: " + listEszJ2B0a).toString());
            }
            this.dUI84 = LazyKt.lazy(new Function0() { // from class: androidx.navigation.internal.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LksRT6.osx7Pl0E(strELbhX59K);
                }
            });
            n84TFkA9(strELbhX59K.hashCode());
        }
        this.osx7Pl0E = str;
    }

    public final int uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final String uYRSwDm() {
        return this.aXYSYCVY;
    }

    public final String yxejkub() {
        return this.osx7Pl0E;
    }

    public final Bundle zPJpxWz(Bundle bundle) {
        Pair[] pairArr;
        if (bundle == null && this.zDWsfFRp.isEmpty()) {
            return null;
        }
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
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        for (Map.Entry entry2 : this.zDWsfFRp.entrySet()) {
            ((u7rjw8k1.Jg4Z0Io9) entry2.getValue()).ivfTYNl((String) entry2.getKey(), bundleAXYSYCVY);
        }
        if (bundle != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundle);
            for (Map.Entry entry3 : this.zDWsfFRp.entrySet()) {
                String str = (String) entry3.getKey();
                u7rjw8k1.Jg4Z0Io9 jg4Z0Io9 = (u7rjw8k1.Jg4Z0Io9) entry3.getValue();
                if (!jg4Z0Io9.eLbhX59K() && !jg4Z0Io9.osx7Pl0E(str, bundleAXYSYCVY)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument savedState. " + jg4Z0Io9.eszJ2B0a().aXYSYCVY() + " expected.").toString());
                }
            }
        }
        return bundleAXYSYCVY;
    }
}
