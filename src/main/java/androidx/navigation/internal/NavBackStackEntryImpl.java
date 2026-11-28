package androidx.navigation.internal;

import android.os.Bundle;
import androidx.lifecycle.FsJiNjAN;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VX4rr;
import androidx.lifecycle.ZTkvew3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import u7rjw8k1.B7egvu;
import u7rjw8k1.Wg91SLQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NavBackStackEntryImpl {
    public final W7Cnq5 aXYSYCVY;
    public final String dUI84;
    public B7egvu eLbhX59K;
    public final u7rjw8k1.LksRT6 eszJ2B0a;
    public androidx.lifecycle.VI3TfJlk.AAnYcst ivfTYNl;
    public final Bundle oZ7qYn;
    public final Wg91SLQ osx7Pl0E;
    public final androidx.lifecycle.PGzD6265 q1ORKN;
    public final Lazy qLLw0g;
    public final sw8h7mi.HicDZW rjljd6i;
    public androidx.lifecycle.VI3TfJlk.AAnYcst uTIfLNK0;
    public final KpPYc30.RFQ3AA8 uYRSwDm;
    public final Lazy yxejkub;
    public final Bundle zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/navigation/internal/NavBackStackEntryImpl$SavedStateViewModel;", "Landroidx/lifecycle/Q5YIo;", "Landroidx/lifecycle/FsJiNjAN;", "handle", "<init>", "(Landroidx/lifecycle/FsJiNjAN;)V", "njNibPNp", "Landroidx/lifecycle/FsJiNjAN;", "hdY4U1I", "()Landroidx/lifecycle/FsJiNjAN;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavedStateViewModel extends Q5YIo {

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
        public final FsJiNjAN handle;

        public SavedStateViewModel(FsJiNjAN handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.handle = handle;
        }

        /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
        public final FsJiNjAN getHandle() {
            return this.handle;
        }
    }

    public NavBackStackEntryImpl(u7rjw8k1.LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.eszJ2B0a = entry;
        this.aXYSYCVY = entry.eLbhX59K();
        this.eLbhX59K = entry.zDWsfFRp();
        this.zDWsfFRp = entry.dUI84();
        this.ivfTYNl = entry.ivfTYNl();
        this.osx7Pl0E = entry.zPJpxWz();
        this.dUI84 = entry.osx7Pl0E();
        this.oZ7qYn = entry.rjljd6i();
        this.rjljd6i = sw8h7mi.HicDZW.eLbhX59K.aXYSYCVY(entry);
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: androidx.navigation.internal.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavBackStackEntryImpl.zDWsfFRp();
            }
        });
        this.q1ORKN = new androidx.lifecycle.PGzD6265(entry);
        this.uTIfLNK0 = androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED;
        this.uYRSwDm = osx7Pl0E();
        this.yxejkub = LazyKt.lazy(new Function0() { // from class: androidx.navigation.internal.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavBackStackEntryImpl.mTWLV();
            }
        });
    }

    public static final KpPYc30.RFQ3AA8 mTWLV() {
        giothpj5.RFQ3AA8 rfq3aa8 = new giothpj5.RFQ3AA8();
        rfq3aa8.eszJ2B0a(Reflection.getOrCreateKotlinClass(SavedStateViewModel.class), new Function1() { // from class: androidx.navigation.internal.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavBackStackEntryImpl.rJCQt16((giothpj5.MY3jR) obj);
            }
        });
        return rfq3aa8.aXYSYCVY();
    }

    public static final SavedStateViewModel rJCQt16(giothpj5.MY3jR initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new SavedStateViewModel(ZTkvew3.eszJ2B0a(initializer));
    }

    public static final VX4rr zDWsfFRp() {
        return new VX4rr();
    }

    public final giothpj5.LNd998w dUI84() {
        giothpj5.LNd998w lNd998w = new giothpj5.LNd998w(null, 1, null);
        lNd998w.eLbhX59K(ZTkvew3.eszJ2B0a, this.eszJ2B0a);
        lNd998w.eLbhX59K(ZTkvew3.aXYSYCVY, this.eszJ2B0a);
        Bundle bundleIvfTYNl = ivfTYNl();
        if (bundleIvfTYNl != null) {
            lNd998w.eLbhX59K(ZTkvew3.eLbhX59K, bundleIvfTYNl);
        }
        return lNd998w;
    }

    public final Bundle ivfTYNl() {
        Pair[] pairArr;
        if (this.zDWsfFRp == null) {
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
        sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), this.zDWsfFRp);
        return bundleAXYSYCVY;
    }

    public final void jAM6dcNA(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.rjljd6i.ivfTYNl(outBundle);
    }

    public final void n84TFkA9() {
        if (!this.zPJpxWz) {
            this.rjljd6i.eLbhX59K();
            this.zPJpxWz = true;
            if (this.osx7Pl0E != null) {
                ZTkvew3.eLbhX59K(this.eszJ2B0a);
            }
            this.rjljd6i.zDWsfFRp(this.oZ7qYn);
        }
        if (this.ivfTYNl.ordinal() < this.uTIfLNK0.ordinal()) {
            this.q1ORKN.uYRSwDm(this.ivfTYNl);
        } else {
            this.q1ORKN.uYRSwDm(this.uTIfLNK0);
        }
    }

    public final KpPYc30.RFQ3AA8 oZ7qYn() {
        return this.uYRSwDm;
    }

    public final VX4rr osx7Pl0E() {
        return (VX4rr) this.qLLw0g.getValue();
    }

    public final void oyaOvpOs(androidx.lifecycle.VI3TfJlk.AAnYcst maxState) {
        Intrinsics.checkNotNullParameter(maxState, "maxState");
        this.uTIfLNK0 = maxState;
        n84TFkA9();
    }

    public final FsJiNjAN q1ORKN() {
        if (!this.zPJpxWz) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.q1ORKN.aXYSYCVY() != androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return ((SavedStateViewModel) KpPYc30.AAnYcst.zDWsfFRp(KpPYc30.aXYSYCVY, this.eszJ2B0a, qLLw0g(), null, 4, null).zDWsfFRp(Reflection.getOrCreateKotlinClass(SavedStateViewModel.class))).getHandle();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    public final KpPYc30.RFQ3AA8 qLLw0g() {
        return (KpPYc30.RFQ3AA8) this.yxejkub.getValue();
    }

    public final androidx.lifecycle.PGzD6265 rjljd6i() {
        return this.q1ORKN;
    }

    public final void rtsRj(androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.ivfTYNl = aAnYcst;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Reflection.getOrCreateKotlinClass(this.eszJ2B0a.getClass()).getSimpleName());
        sb2.append('(' + this.dUI84 + ')');
        sb2.append(" destination=");
        sb2.append(this.eLbhX59K);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final sw8h7mi.W7Cnq5 uTIfLNK0() {
        return this.rjljd6i.aXYSYCVY();
    }

    public final PNhZ1c uYRSwDm() {
        if (!this.zPJpxWz) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.q1ORKN.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        Wg91SLQ wg91SLQ = this.osx7Pl0E;
        if (wg91SLQ != null) {
            return wg91SLQ.k1RnCK1W(this.dUI84);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final void yxejkub(androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eszJ2B0a.yxejkub(event.getTargetState());
        this.ivfTYNl = event.getTargetState();
        n84TFkA9();
    }

    public final androidx.lifecycle.VI3TfJlk.AAnYcst zPJpxWz() {
        return this.uTIfLNK0;
    }
}
