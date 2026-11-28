package u7rjw8k1;

import android.app.Application;
import android.os.Bundle;
import androidx.navigation.internal.NavBackStackEntryImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 implements androidx.lifecycle.RkdvoZ, androidx.lifecycle.VaiTyLF, androidx.lifecycle.SFMiYa, sw8h7mi.JQAVH {
    public static final MY3jR i2VlO = new MY3jR(null);
    public final Lazy dNE3s;
    public final String fdmP9GD;
    public final Bundle gmzPK;
    public final androidx.navigation.internal.W7Cnq5 njNibPNp;
    public final NavBackStackEntryImpl pz7TsV;
    public B7egvu vo5p9AUA;
    public final Bundle vskcqLTQ;
    public final Wg91SLQ xINpNt2d;
    public androidx.lifecycle.VI3TfJlk.AAnYcst zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LksRT6 aXYSYCVY(MY3jR mY3jR, androidx.navigation.internal.W7Cnq5 w7Cnq5, B7egvu b7egvu, Bundle bundle, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst, Wg91SLQ wg91SLQ, String str, Bundle bundle2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                bundle = null;
            }
            if ((i10 & 8) != 0) {
                aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
            }
            if ((i10 & 16) != 0) {
                wg91SLQ = null;
            }
            if ((i10 & 32) != 0) {
                str = mY3jR.eLbhX59K();
            }
            if ((i10 & 64) != 0) {
                bundle2 = null;
            }
            return mY3jR.eszJ2B0a(w7Cnq5, b7egvu, bundle, aAnYcst, wg91SLQ, str, bundle2);
        }

        public final String eLbhX59K() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final LksRT6 eszJ2B0a(androidx.navigation.internal.W7Cnq5 w7Cnq5, B7egvu destination, Bundle bundle, androidx.lifecycle.VI3TfJlk.AAnYcst hostLifecycleState, Wg91SLQ wg91SLQ, String id2, Bundle bundle2) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
            Intrinsics.checkNotNullParameter(id2, "id");
            return new LksRT6(w7Cnq5, destination, bundle, hostLifecycleState, wg91SLQ, id2, bundle2, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LksRT6(androidx.navigation.internal.W7Cnq5 w7Cnq5, B7egvu b7egvu, Bundle bundle, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst, Wg91SLQ wg91SLQ, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, b7egvu, bundle, aAnYcst, wg91SLQ, str, bundle2);
    }

    public static final androidx.lifecycle.FsJiNjAN uTIfLNK0(LksRT6 lksRT6) {
        return lksRT6.pz7TsV.q1ORKN();
    }

    public final Bundle aXYSYCVY() {
        return this.pz7TsV.ivfTYNl();
    }

    public final Bundle dUI84() {
        return this.gmzPK;
    }

    public final androidx.navigation.internal.W7Cnq5 eLbhX59K() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof LksRT6)) {
            LksRT6 lksRT6 = (LksRT6) obj;
            if (Intrinsics.areEqual(this.fdmP9GD, lksRT6.fdmP9GD) && Intrinsics.areEqual(this.vo5p9AUA, lksRT6.vo5p9AUA) && Intrinsics.areEqual(getLifecycle(), lksRT6.getLifecycle()) && Intrinsics.areEqual(getSavedStateRegistry(), lksRT6.getSavedStateRegistry())) {
                if (Intrinsics.areEqual(this.gmzPK, lksRT6.gmzPK)) {
                    return true;
                }
                Bundle bundle = this.gmzPK;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        Object obj2 = this.gmzPK.get(str);
                        Bundle bundle2 = lksRT6.gmzPK;
                        if (!Intrinsics.areEqual(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.SFMiYa
    public giothpj5.MY3jR getDefaultViewModelCreationExtras() {
        giothpj5.LNd998w lNd998wDUI84 = this.pz7TsV.dUI84();
        androidx.navigation.internal.W7Cnq5 w7Cnq5 = this.njNibPNp;
        Object objEszJ2B0a = w7Cnq5 != null ? w7Cnq5.eszJ2B0a() : null;
        Application application = objEszJ2B0a instanceof Application ? (Application) objEszJ2B0a : null;
        if (application != null) {
            lNd998wDUI84.eLbhX59K(androidx.lifecycle.KpPYc30.MY3jR.APPLICATION_KEY, application);
        }
        return lNd998wDUI84;
    }

    @Override // androidx.lifecycle.SFMiYa
    public androidx.lifecycle.KpPYc30.RFQ3AA8 getDefaultViewModelProviderFactory() {
        return this.pz7TsV.oZ7qYn();
    }

    @Override // androidx.lifecycle.RkdvoZ
    public androidx.lifecycle.VI3TfJlk getLifecycle() {
        return this.pz7TsV.rjljd6i();
    }

    @Override // sw8h7mi.JQAVH
    public sw8h7mi.W7Cnq5 getSavedStateRegistry() {
        return this.pz7TsV.uTIfLNK0();
    }

    @Override // androidx.lifecycle.VaiTyLF
    public androidx.lifecycle.PNhZ1c getViewModelStore() {
        return this.pz7TsV.uYRSwDm();
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.fdmP9GD.hashCode() * 31) + this.vo5p9AUA.hashCode();
        Bundle bundle = this.gmzPK;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                int i10 = iHashCode * 31;
                Object obj = this.gmzPK.get((String) it2.next());
                iHashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + getLifecycle().hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    public final androidx.lifecycle.VI3TfJlk.AAnYcst ivfTYNl() {
        return this.zYD7SXW6;
    }

    public final void mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.pz7TsV.oyaOvpOs(value);
    }

    public final androidx.lifecycle.VI3TfJlk.AAnYcst oZ7qYn() {
        return this.pz7TsV.zPJpxWz();
    }

    public final String osx7Pl0E() {
        return this.fdmP9GD;
    }

    public final void q1ORKN(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.pz7TsV.jAM6dcNA(outBundle);
    }

    public final void qLLw0g(androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.pz7TsV.yxejkub(event);
    }

    public final void rJCQt16() {
        this.pz7TsV.n84TFkA9();
    }

    public final Bundle rjljd6i() {
        return this.vskcqLTQ;
    }

    public String toString() {
        return this.pz7TsV.toString();
    }

    public final void uYRSwDm(B7egvu b7egvu) {
        Intrinsics.checkNotNullParameter(b7egvu, "<set-?>");
        this.vo5p9AUA = b7egvu;
    }

    public final void yxejkub(androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.zYD7SXW6 = aAnYcst;
    }

    public final B7egvu zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public final Wg91SLQ zPJpxWz() {
        return this.xINpNt2d;
    }

    public LksRT6(androidx.navigation.internal.W7Cnq5 w7Cnq5, B7egvu b7egvu, Bundle bundle, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst, Wg91SLQ wg91SLQ, String str, Bundle bundle2) {
        this.njNibPNp = w7Cnq5;
        this.vo5p9AUA = b7egvu;
        this.gmzPK = bundle;
        this.zYD7SXW6 = aAnYcst;
        this.xINpNt2d = wg91SLQ;
        this.fdmP9GD = str;
        this.vskcqLTQ = bundle2;
        this.pz7TsV = new NavBackStackEntryImpl(this);
        this.dNE3s = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LksRT6.uTIfLNK0(this.njNibPNp);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LksRT6(LksRT6 entry, Bundle bundle) {
        this(entry.njNibPNp, entry.vo5p9AUA, bundle, entry.zYD7SXW6, entry.xINpNt2d, entry.fdmP9GD, entry.vskcqLTQ);
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.pz7TsV.rtsRj(entry.zYD7SXW6);
        this.pz7TsV.oyaOvpOs(entry.oZ7qYn());
    }
}
