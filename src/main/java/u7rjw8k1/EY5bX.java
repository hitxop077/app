package u7rjw8k1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {
    public final androidx.navigation.internal.AXWzg4r aXYSYCVY;
    public final androidx.activity.ZKBAd dUI84;
    public final androidx.navigation.internal.W7Cnq5 eLbhX59K;
    public final Context eszJ2B0a;
    public KpPYc30 ivfTYNl;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public final Lazy rjljd6i;
    public Activity zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static boolean qLLw0g = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ANa7XE {
        public final HUwff dUI84;
        public final /* synthetic */ EY5bX oZ7qYn;

        public AAnYcst(EY5bX eY5bX, HUwff navigator) {
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            this.oZ7qYn = eY5bX;
            this.dUI84 = navigator;
        }

        public static final Unit oyaOvpOs(AAnYcst aAnYcst, LksRT6 lksRT6, boolean z10) {
            super.rjljd6i(lksRT6, z10);
            return Unit.INSTANCE;
        }

        public static final Unit rtsRj(AAnYcst aAnYcst, LksRT6 lksRT6) {
            super.osx7Pl0E(lksRT6);
            return Unit.INSTANCE;
        }

        @Override // u7rjw8k1.ANa7XE
        public LksRT6 aXYSYCVY(B7egvu destination, Bundle bundle) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return this.oZ7qYn.aXYSYCVY.rJCQt16(destination, bundle);
        }

        public final HUwff jAM6dcNA() {
            return this.dUI84;
        }

        @Override // u7rjw8k1.ANa7XE
        public void osx7Pl0E(final LksRT6 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.oZ7qYn.aXYSYCVY.bzHsCEa(this, entry, new Function0() { // from class: u7rjw8k1.Qq2TyU2J
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EY5bX.AAnYcst.rtsRj(this.njNibPNp, entry);
                }
            });
        }

        @Override // u7rjw8k1.ANa7XE
        public void q1ORKN(LksRT6 backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            this.oZ7qYn.aXYSYCVY.pGHyP(this, backStackEntry);
        }

        @Override // u7rjw8k1.ANa7XE
        public void qLLw0g(LksRT6 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            super.qLLw0g(entry);
            this.oZ7qYn.aXYSYCVY.rCZ0V(entry);
        }

        public final void rJCQt16(LksRT6 backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            super.q1ORKN(backStackEntry);
        }

        @Override // u7rjw8k1.ANa7XE
        public void rjljd6i(final LksRT6 popUpTo, final boolean z10) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            this.oZ7qYn.aXYSYCVY.htsFy(this, popUpTo, z10, new Function0() { // from class: u7rjw8k1.AfGFIA
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EY5bX.AAnYcst.oyaOvpOs(this.njNibPNp, popUpTo, z10);
                }
            });
        }

        @Override // u7rjw8k1.ANa7XE
        public void zPJpxWz(LksRT6 popUpTo, boolean z10) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            super.zPJpxWz(popUpTo, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.activity.ZKBAd {
        public RFQ3AA8() {
            super(false);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            EY5bX.this.d3penA();
        }
    }

    public EY5bX(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new androidx.navigation.internal.AXWzg4r(this, new Function0() { // from class: u7rjw8k1.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.wtGiK9b(this.njNibPNp);
            }
        });
        this.eLbhX59K = new androidx.navigation.internal.W7Cnq5(context);
        for (Object obj : SequencesKt.generateSequence(context, (Function1<? super Context, ? extends Context>) new Function1() { // from class: u7rjw8k1.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EY5bX.oZ7qYn((Context) obj2);
            }
        })) {
            if (((Context) obj) instanceof Activity) {
                this.zDWsfFRp = (Activity) obj;
                this.dUI84 = new RFQ3AA8();
                this.oZ7qYn = true;
                this.aXYSYCVY.sVizei().eLbhX59K(new IJQvNt(this.aXYSYCVY.sVizei()));
                this.aXYSYCVY.sVizei().eLbhX59K(new u7rjw8k1.AAnYcst(this.eszJ2B0a));
                this.rjljd6i = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EY5bX.jdF33N(this.njNibPNp);
                    }
                });
            }
        }
        obj = null;
        this.zDWsfFRp = (Activity) obj;
        this.dUI84 = new RFQ3AA8();
        this.oZ7qYn = true;
        this.aXYSYCVY.sVizei().eLbhX59K(new IJQvNt(this.aXYSYCVY.sVizei()));
        this.aXYSYCVY.sVizei().eLbhX59K(new u7rjw8k1.AAnYcst(this.eszJ2B0a));
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.jdF33N(this.njNibPNp);
            }
        });
    }

    public static /* synthetic */ boolean aNB31q(EY5bX eY5bX, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return eY5bX.ydGaB1bU(i10, z10, z11);
    }

    public static final Unit eTQUrp(u7rjw8k1.RFQ3AA8 anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.ivfTYNl(0);
        anim.osx7Pl0E(0);
        return Unit.INSTANCE;
    }

    public static final KpPYc30 jdF33N(EY5bX eY5bX) {
        KpPYc30 kpPYc30 = eY5bX.ivfTYNl;
        return kpPYc30 == null ? new KpPYc30(eY5bX.eszJ2B0a, eY5bX.aXYSYCVY.sVizei()) : kpPYc30;
    }

    public static final Unit mK94T(B7egvu b7egvu, EY5bX eY5bX, PNhZ1c navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.eszJ2B0a(new Function1() { // from class: u7rjw8k1.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EY5bX.eTQUrp((RFQ3AA8) obj);
            }
        });
        if (b7egvu instanceof Q5YIo) {
            for (B7egvu b7egvu2 : B7egvu.fdmP9GD.ivfTYNl(b7egvu)) {
                B7egvu b7egvuJAM6dcNA = eY5bX.jAM6dcNA();
                if (Intrinsics.areEqual(b7egvu2, b7egvuJAM6dcNA != null ? b7egvuJAM6dcNA.fk0tr() : null)) {
                }
            }
            if (qLLw0g) {
                navOptions.eLbhX59K(Q5YIo.dNE3s.zDWsfFRp(eY5bX.oyaOvpOs()).eImdmIyv(), new Function1() { // from class: u7rjw8k1.ZKBAd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EY5bX.nyeBEo((CpUzy) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(CpUzy popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.eLbhX59K(true);
        return Unit.INSTANCE;
    }

    public static final Context oZ7qYn(Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof ContextWrapper) {
            return ((ContextWrapper) it2).getBaseContext();
        }
        return null;
    }

    public static /* synthetic */ boolean sgXstV(EY5bX eY5bX, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return eY5bX.myMyVU(str, z10, z11);
    }

    public static /* synthetic */ B7egvu uTIfLNK0(EY5bX eY5bX, int i10, B7egvu b7egvu, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i11 & 2) != 0) {
            b7egvu = null;
        }
        return eY5bX.q1ORKN(i10, b7egvu);
    }

    public static final Unit wtGiK9b(EY5bX eY5bX) {
        eY5bX.jNLC3lHE();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ B7egvu yxejkub(EY5bX eY5bX, B7egvu b7egvu, int i10, boolean z10, B7egvu b7egvu2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i11 & 4) != 0) {
            b7egvu2 = null;
        }
        return eY5bX.uYRSwDm(b7egvu, i10, z10, b7egvu2);
    }

    public KpPYc30 bsO5Vo() {
        return (KpPYc30) this.rjljd6i.getValue();
    }

    public final boolean bzHsCEa() {
        Pair[] pairArr;
        Bundle bundleDUI84;
        B7egvu b7egvuJAM6dcNA = jAM6dcNA();
        Intrinsics.checkNotNull(b7egvuJAM6dcNA);
        int iEImdmIyv = b7egvuJAM6dcNA.eImdmIyv();
        for (Q5YIo q5YIoFk0tr = b7egvuJAM6dcNA.fk0tr(); q5YIoFk0tr != null; q5YIoFk0tr = q5YIoFk0tr.fk0tr()) {
            if (q5YIoFk0tr.baBvqf() != iEImdmIyv) {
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
                Activity activity = this.zDWsfFRp;
                if (activity != null) {
                    Intrinsics.checkNotNull(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.zDWsfFRp;
                        Intrinsics.checkNotNull(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.zDWsfFRp;
                            Intrinsics.checkNotNull(activity3);
                            Intent intent = activity3.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                            sw8h7mi.Lx1jI.q1ORKN(bundleEszJ2B0a, "android-support-nav:controller:deepLinkIntent", intent);
                            Q5YIo q5YIoANB31q = this.aXYSYCVY.aNB31q();
                            Activity activity4 = this.zDWsfFRp;
                            Intrinsics.checkNotNull(activity4);
                            Intent intent2 = activity4.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                            B7egvu.AAnYcst aAnYcstOFBLnx7 = q5YIoANB31q.oFBLnx7(RNKsLmd.eszJ2B0a(intent2), true, true, q5YIoANB31q);
                            if ((aAnYcstOFBLnx7 != null ? aAnYcstOFBLnx7.dUI84() : null) != null && (bundleDUI84 = aAnYcstOFBLnx7.osx7Pl0E().dUI84(aAnYcstOFBLnx7.dUI84())) != null) {
                                sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundleDUI84);
                            }
                        }
                    }
                }
                VX4rr.qLLw0g(new VX4rr(this), q5YIoFk0tr.eImdmIyv(), null, 2, null).rjljd6i(bundleAXYSYCVY).osx7Pl0E().sMxPLer();
                Activity activity5 = this.zDWsfFRp;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            iEImdmIyv = q5YIoFk0tr.eImdmIyv();
        }
        return false;
    }

    public boolean c1pvtY(Intent intent) {
        int[] intArray;
        Pair[] pairArr;
        Q5YIo q5YIoANB31q;
        B7egvu.AAnYcst aAnYcstOFBLnx7;
        Pair[] pairArr2;
        Bundle bundle;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        ArrayList arrayList = null;
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception unused) {
                intent.toString();
                intArray = null;
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList2 = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList2.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle2 != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundle2);
        }
        if ((intArray == null || intArray.length == 0) && (aAnYcstOFBLnx7 = (q5YIoANB31q = this.aXYSYCVY.aNB31q()).oFBLnx7(RNKsLmd.eszJ2B0a(intent), true, true, q5YIoANB31q)) != null) {
            B7egvu b7egvuOsx7Pl0E = aAnYcstOFBLnx7.osx7Pl0E();
            int[] iArrQ1ORKN = B7egvu.q1ORKN(b7egvuOsx7Pl0E, null, 1, null);
            Bundle bundleDUI84 = b7egvuOsx7Pl0E.dUI84(aAnYcstOFBLnx7.dUI84());
            if (bundleDUI84 != null) {
                sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundleDUI84);
            }
            intArray = iArrQ1ORKN;
        } else {
            arrayList = parcelableArrayList;
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strMTWLV = mTWLV(intArray);
        if (strMTWLV != null) {
            androidx.navigation.internal.AAnYcst.eszJ2B0a.eszJ2B0a("NavController", "Could not find destination " + strMTWLV + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        sw8h7mi.Lx1jI.q1ORKN(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), "android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i10 = 0; i10 < length; i10++) {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr2 = new Pair[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry2 : mapEmptyMap2.entrySet()) {
                    arrayList3.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                }
                pairArr2 = (Pair[]) arrayList3.toArray(new Pair[0]);
            }
            Bundle bundleAXYSYCVY2 = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY2);
            sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundleAXYSYCVY);
            if (arrayList != null && (bundle = (Bundle) arrayList.get(i10)) != null) {
                sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundle);
            }
            bundleArr[i10] = bundleAXYSYCVY2;
        }
        int flags = intent.getFlags();
        int i11 = 268435456 & flags;
        if (i11 == 0 || (flags & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0) {
            return eImdmIyv(intArray, bundleArr, i11 != 0);
        }
        intent.addFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        ypmo8tp.GMtmhHQ gMtmhHQELbhX59K = ypmo8tp.GMtmhHQ.dUI84(this.eszJ2B0a).eLbhX59K(intent);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQELbhX59K, "addNextIntentWithParentStack(...)");
        gMtmhHQELbhX59K.sMxPLer();
        Activity activity = this.zDWsfFRp;
        if (activity != null) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        return true;
    }

    public boolean ceTXybVl() {
        Intent intent;
        if (rtsRj() != 1) {
            return d3penA();
        }
        Activity activity = this.zDWsfFRp;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? gOqrBax() : bzHsCEa();
    }

    public boolean d3penA() {
        return this.aXYSYCVY.dhljW();
    }

    public final boolean eImdmIyv(int[] iArr, Bundle[] bundleArr, boolean z10) {
        B7egvu b7egvuKOOHmYh;
        Q5YIo q5YIo;
        int i10 = 0;
        if (z10) {
            if (!this.aXYSYCVY.z3luKc().isEmpty()) {
                Q5YIo q5YIoFIz14cTt = this.aXYSYCVY.fIz14cTt();
                Intrinsics.checkNotNull(q5YIoFIz14cTt);
                aNB31q(this, q5YIoFIz14cTt.eImdmIyv(), true, false, 4, null);
            }
            while (i10 < iArr.length) {
                int i11 = iArr[i10];
                int i12 = i10 + 1;
                Bundle bundle = bundleArr[i10];
                final B7egvu b7egvuUTIfLNK0 = uTIfLNK0(this, i11, null, 2, null);
                if (b7egvuUTIfLNK0 == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + B7egvu.fdmP9GD.zDWsfFRp(this.eLbhX59K, i11) + " cannot be found from the current destination " + jAM6dcNA());
                }
                z3luKc(b7egvuUTIfLNK0, bundle, VaiTyLF.eszJ2B0a(new Function1() { // from class: u7rjw8k1.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EY5bX.mK94T(b7egvuUTIfLNK0, this, (PNhZ1c) obj);
                    }
                }), null);
                i10 = i12;
            }
            this.osx7Pl0E = true;
            return true;
        }
        Q5YIo q5YIoFIz14cTt2 = this.aXYSYCVY.fIz14cTt();
        int length = iArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            Bundle bundle2 = bundleArr[i13];
            if (i13 == 0) {
                b7egvuKOOHmYh = this.aXYSYCVY.fIz14cTt();
            } else {
                Intrinsics.checkNotNull(q5YIoFIz14cTt2);
                b7egvuKOOHmYh = q5YIoFIz14cTt2.kOOHmYh(i14);
            }
            if (b7egvuKOOHmYh == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + B7egvu.fdmP9GD.zDWsfFRp(this.eLbhX59K, i14) + " cannot be found in graph " + q5YIoFIz14cTt2);
            }
            if (i13 == iArr.length - 1) {
                FtRxP0tp.MY3jR mY3jR = new FtRxP0tp.MY3jR();
                Q5YIo q5YIoFIz14cTt3 = this.aXYSYCVY.fIz14cTt();
                Intrinsics.checkNotNull(q5YIoFIz14cTt3);
                z3luKc(b7egvuKOOHmYh, bundle2, FtRxP0tp.MY3jR.qLLw0g(mY3jR, q5YIoFIz14cTt3.eImdmIyv(), true, false, 4, null).aXYSYCVY(0).eLbhX59K(0).eszJ2B0a(), null);
            } else if (b7egvuKOOHmYh instanceof Q5YIo) {
                while (true) {
                    q5YIo = (Q5YIo) b7egvuKOOHmYh;
                    Intrinsics.checkNotNull(q5YIo);
                    if (!(q5YIo.kOOHmYh(q5YIo.baBvqf()) instanceof Q5YIo)) {
                        break;
                    }
                    b7egvuKOOHmYh = q5YIo.kOOHmYh(q5YIo.baBvqf());
                }
                q5YIoFIz14cTt2 = q5YIo;
            }
        }
        this.osx7Pl0E = true;
        return true;
    }

    public void egsKh(Db8eU7XV directions) {
        Intrinsics.checkNotNullParameter(directions, "directions");
        gA0EO(directions.eszJ2B0a(), directions.getArguments(), null);
    }

    public boolean f4bPf(int i10, boolean z10) {
        return this.aXYSYCVY.pXVfQS(i10, z10);
    }

    public void fIz14cTt(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.eszJ2B0a.getClassLoader());
        }
        this.aXYSYCVY.zgyCN88q(bundle);
        if (bundle != null) {
            Boolean boolDUI84 = sw8h7mi.RFQ3AA8.dUI84(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), "android-support-nav:controller:deepLinkHandled");
            this.osx7Pl0E = boolDUI84 != null ? boolDUI84.booleanValue() : false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[LOOP:0: B:30:0x00ba->B:32:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x015b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0162  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x018b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x01be  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x016e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x018b, please report this as an issue */
    public void fk0tr(int i10, Bundle bundle, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR) {
        int iAXYSYCVY;
        Bundle bundleAXYSYCVY;
        B7egvu b7egvuUTIfLNK0;
        B7egvu.MY3jR mY3jR2;
        String strZDWsfFRp;
        Map mapEmptyMap;
        ArrayList arrayList;
        Pair[] pairArr;
        Pair[] pairArr2;
        B7egvu b7egvuFIz14cTt = this.aXYSYCVY.z3luKc().isEmpty() ? this.aXYSYCVY.fIz14cTt() : ((LksRT6) this.aXYSYCVY.z3luKc().last()).zDWsfFRp();
        if (b7egvuFIz14cTt == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        NUIvmoc nUIvmocYxejkub = b7egvuFIz14cTt.yxejkub(i10);
        if (nUIvmocYxejkub != null) {
            if (ftRxP0tp == null) {
                ftRxP0tp = nUIvmocYxejkub.eLbhX59K();
            }
            iAXYSYCVY = nUIvmocYxejkub.aXYSYCVY();
            Bundle bundleEszJ2B0a = nUIvmocYxejkub.eszJ2B0a();
            if (bundleEszJ2B0a != null) {
                Map mapEmptyMap2 = MapsKt.emptyMap();
                if (mapEmptyMap2.isEmpty()) {
                    pairArr2 = new Pair[0];
                } else {
                    ArrayList arrayList2 = new ArrayList(mapEmptyMap2.size());
                    for (Map.Entry entry : mapEmptyMap2.entrySet()) {
                        arrayList2.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr2 = (Pair[]) arrayList2.toArray(new Pair[0]);
                }
                bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundleEszJ2B0a);
            }
            if (bundle != null) {
                if (bundleAXYSYCVY == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                    if (mapEmptyMap.isEmpty()) {
                        pairArr = new Pair[0];
                    } else {
                        arrayList = new ArrayList(mapEmptyMap.size());
                        for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                            arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                        }
                        pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                    }
                    bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                    sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
                }
                sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundle);
            }
            if (iAXYSYCVY != 0 && ftRxP0tp != null && (ftRxP0tp.ivfTYNl() != -1 || ftRxP0tp.osx7Pl0E() != null || ftRxP0tp.dUI84() != null)) {
                if (ftRxP0tp.osx7Pl0E() != null) {
                    String strOsx7Pl0E = ftRxP0tp.osx7Pl0E();
                    Intrinsics.checkNotNull(strOsx7Pl0E);
                    sgXstV(this, strOsx7Pl0E, ftRxP0tp.rjljd6i(), false, 4, null);
                    return;
                } else if (ftRxP0tp.dUI84() != null) {
                    KClass kClassDUI84 = ftRxP0tp.dUI84();
                    Intrinsics.checkNotNull(kClassDUI84);
                    f4bPf(arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(kClassDUI84)), ftRxP0tp.rjljd6i());
                    return;
                } else {
                    if (ftRxP0tp.ivfTYNl() != -1) {
                        f4bPf(ftRxP0tp.ivfTYNl(), ftRxP0tp.rjljd6i());
                        return;
                    }
                    return;
                }
            }
            if (iAXYSYCVY != 0) {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            }
            b7egvuUTIfLNK0 = uTIfLNK0(this, iAXYSYCVY, null, 2, null);
            if (b7egvuUTIfLNK0 == null) {
                z3luKc(b7egvuUTIfLNK0, bundleAXYSYCVY, ftRxP0tp, mY3jR);
                return;
            }
            mY3jR2 = B7egvu.fdmP9GD;
            strZDWsfFRp = mY3jR2.zDWsfFRp(this.eLbhX59K, iAXYSYCVY);
            if (nUIvmocYxejkub == null) {
                throw new IllegalArgumentException("Navigation action/destination " + strZDWsfFRp + " cannot be found from the current destination " + b7egvuFIz14cTt);
            }
            throw new IllegalArgumentException(("Navigation destination " + strZDWsfFRp + " referenced from action " + mY3jR2.zDWsfFRp(this.eLbhX59K, i10) + " cannot be found from the current destination " + b7egvuFIz14cTt).toString());
        }
        iAXYSYCVY = i10;
        bundleAXYSYCVY = null;
        if (bundle != null) {
            if (bundleAXYSYCVY == null) {
                mapEmptyMap = MapsKt.emptyMap();
                if (mapEmptyMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    arrayList = new ArrayList(mapEmptyMap.size());
                    while (r5.hasNext()) {
                        arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            }
            sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), bundle);
        }
        if (iAXYSYCVY != 0) {
        }
        if (iAXYSYCVY != 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        b7egvuUTIfLNK0 = uTIfLNK0(this, iAXYSYCVY, null, 2, null);
        if (b7egvuUTIfLNK0 == null) {
            z3luKc(b7egvuUTIfLNK0, bundleAXYSYCVY, ftRxP0tp, mY3jR);
            return;
        }
        mY3jR2 = B7egvu.fdmP9GD;
        strZDWsfFRp = mY3jR2.zDWsfFRp(this.eLbhX59K, iAXYSYCVY);
        if (nUIvmocYxejkub == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strZDWsfFRp + " cannot be found from the current destination " + b7egvuFIz14cTt);
        }
        throw new IllegalArgumentException(("Navigation destination " + strZDWsfFRp + " referenced from action " + mY3jR2.zDWsfFRp(this.eLbhX59K, i10) + " cannot be found from the current destination " + b7egvuFIz14cTt).toString());
    }

    public void gA0EO(int i10, Bundle bundle, FtRxP0tp ftRxP0tp) {
        fk0tr(i10, bundle, ftRxP0tp, null);
    }

    public final boolean gOqrBax() {
        Pair[] pairArr;
        int i10 = 0;
        if (!this.osx7Pl0E) {
            return false;
        }
        Activity activity = this.zDWsfFRp;
        Intrinsics.checkNotNull(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        Intrinsics.checkNotNull(intArray);
        List<Integer> mutableList = ArraysKt.toMutableList(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        if (mutableList.size() < 2) {
            return false;
        }
        int iIntValue = ((Number) CollectionsKt.removeLast(mutableList)).intValue();
        if (parcelableArrayList != null) {
        }
        B7egvu b7egvuYxejkub = yxejkub(this, oyaOvpOs(), iIntValue, false, null, 4, null);
        if (b7egvuYxejkub instanceof Q5YIo) {
            iIntValue = Q5YIo.dNE3s.zDWsfFRp((Q5YIo) b7egvuYxejkub).eImdmIyv();
        }
        B7egvu b7egvuJAM6dcNA = jAM6dcNA();
        if (b7egvuJAM6dcNA == null || iIntValue != b7egvuJAM6dcNA.eImdmIyv()) {
            return false;
        }
        VX4rr vX4rrZPJpxWz = zPJpxWz();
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
        Intrinsics.checkNotNull(intent);
        sw8h7mi.Lx1jI.q1ORKN(bundleEszJ2B0a, "android-support-nav:controller:deepLinkIntent", intent);
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundle);
        }
        vX4rrZPJpxWz.rjljd6i(bundleAXYSYCVY);
        for (Object obj : mutableList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            vX4rrZPJpxWz.ivfTYNl(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i10) : null);
            i10 = i11;
        }
        vX4rrZPJpxWz.osx7Pl0E().sMxPLer();
        Activity activity2 = this.zDWsfFRp;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    public void hOK23P5(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.aXYSYCVY.cNOKsX(owner);
    }

    public B7egvu jAM6dcNA() {
        return this.aXYSYCVY.d3penA();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public final void jNLC3lHE() {
        boolean z10;
        androidx.activity.ZKBAd zKBAd = this.dUI84;
        if (this.oZ7qYn) {
            z10 = rtsRj() > 1;
        }
        zKBAd.setEnabled(z10);
    }

    public void m7KrVcu(int i10) {
        this.aXYSYCVY.pIeOLUO0(bsO5Vo().aXYSYCVY(i10), null);
    }

    public final String mTWLV(int[] iArr) {
        return this.aXYSYCVY.gA0EO(iArr);
    }

    public final boolean myMyVU(String route, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.aXYSYCVY.zlPyDfl(route, z10, z11);
    }

    public final androidx.navigation.internal.W7Cnq5 n84TFkA9() {
        return this.eLbhX59K;
    }

    public Q5YIo oyaOvpOs() {
        return this.aXYSYCVY.f4bPf();
    }

    public final B7egvu q1ORKN(int i10, B7egvu b7egvu) {
        return this.aXYSYCVY.eTQUrp(i10, b7egvu);
    }

    public final AAnYcst qLLw0g(HUwff navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return new AAnYcst(this, navigator);
    }

    public final Context rJCQt16() {
        return this.eszJ2B0a;
    }

    public final boolean rjljd6i() {
        Activity activity;
        if (this.osx7Pl0E || (activity = this.zDWsfFRp) == null) {
            return false;
        }
        Intrinsics.checkNotNull(activity);
        return c1pvtY(activity.getIntent());
    }

    public void rrOpSI(int i10, Bundle bundle) {
        this.aXYSYCVY.pIeOLUO0(bsO5Vo().aXYSYCVY(i10), bundle);
    }

    public final int rtsRj() {
        ArrayDeque arrayDequeZ3luKc = this.aXYSYCVY.z3luKc();
        int i10 = 0;
        if (arrayDequeZ3luKc != null && arrayDequeZ3luKc.isEmpty()) {
            return 0;
        }
        Iterator<E> it2 = arrayDequeZ3luKc.iterator();
        while (it2.hasNext()) {
            if (!(((LksRT6) it2.next()).zDWsfFRp() instanceof Q5YIo) && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    public LzHtV sMxPLer() {
        return this.aXYSYCVY.ydGaB1bU();
    }

    public Bundle sVizei() {
        Pair[] pairArr;
        Bundle bundleK1RnCK1W = this.aXYSYCVY.k1RnCK1W();
        if (this.osx7Pl0E) {
            if (bundleK1RnCK1W == null) {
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
                bundleK1RnCK1W = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                sw8h7mi.Lx1jI.eszJ2B0a(bundleK1RnCK1W);
            }
            sw8h7mi.Lx1jI.eLbhX59K(sw8h7mi.Lx1jI.eszJ2B0a(bundleK1RnCK1W), "android-support-nav:controller:deepLinkHandled", this.osx7Pl0E);
        }
        return bundleK1RnCK1W;
    }

    public final B7egvu uYRSwDm(B7egvu b7egvu, int i10, boolean z10, B7egvu b7egvu2) {
        Intrinsics.checkNotNullParameter(b7egvu, "<this>");
        return this.aXYSYCVY.wtGiK9b(b7egvu, i10, z10, b7egvu2);
    }

    public final boolean ydGaB1bU(int i10, boolean z10, boolean z11) {
        return this.aXYSYCVY.supclA(i10, z10, z11);
    }

    public void yiLiUsMh(androidx.lifecycle.PNhZ1c viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        this.aXYSYCVY.u4hrVG5i(viewModelStore);
    }

    public final void z3luKc(B7egvu b7egvu, Bundle bundle, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR) {
        this.aXYSYCVY.kOOHmYh(b7egvu, bundle, ftRxP0tp, mY3jR);
    }

    public VX4rr zPJpxWz() {
        return new VX4rr(this);
    }
}
