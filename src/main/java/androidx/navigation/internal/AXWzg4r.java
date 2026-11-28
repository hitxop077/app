package androidx.navigation.internal;

import android.os.Bundle;
import androidx.navigation.NavControllerViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import u7rjw8k1.B7egvu;
import u7rjw8k1.EY5bX;
import u7rjw8k1.FtRxP0tp;
import u7rjw8k1.HUwff;
import u7rjw8k1.LzHtV;
import u7rjw8k1.PNhZ1c;
import u7rjw8k1.Q5YIo;
import u7rjw8k1.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r {
    public static final MY3jR nyeBEo = new MY3jR(null);
    public Function0 aXYSYCVY;
    public Function1 bsO5Vo;
    public final Map c1pvtY;
    public final ItX6BnZf dUI84;
    public int eImdmIyv;
    public Q5YIo eLbhX59K;
    public final AliKj1I eTQUrp;
    public final EY5bX eszJ2B0a;
    public Bundle[] ivfTYNl;
    public androidx.lifecycle.VI3TfJlk.AAnYcst jAM6dcNA;
    public final List mK94T;
    public NavControllerViewModel mTWLV;
    public final Map n84TFkA9;
    public final CWlPQz9u oZ7qYn;
    public final ArrayDeque osx7Pl0E;
    public LzHtV oyaOvpOs;
    public final Map q1ORKN;
    public final Map qLLw0g;
    public final List rJCQt16;
    public final ItX6BnZf rjljd6i;
    public final androidx.lifecycle.LksRT6 rtsRj;
    public Function1 sMxPLer;
    public final Map uTIfLNK0;
    public final Map uYRSwDm;
    public androidx.lifecycle.RkdvoZ yxejkub;
    public Bundle zDWsfFRp;
    public final CWlPQz9u zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AXWzg4r(EY5bX navController, Function0 updateOnBackPressedCallbackEnabledCallback) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(updateOnBackPressedCallbackEnabledCallback, "updateOnBackPressedCallbackEnabledCallback");
        this.eszJ2B0a = navController;
        this.aXYSYCVY = updateOnBackPressedCallbackEnabledCallback;
        this.osx7Pl0E = new ArrayDeque();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(CollectionsKt.emptyList());
        this.dUI84 = itX6BnZfEszJ2B0a;
        this.oZ7qYn = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(CollectionsKt.emptyList());
        this.rjljd6i = itX6BnZfEszJ2B0a2;
        this.zPJpxWz = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        this.qLLw0g = new LinkedHashMap();
        this.q1ORKN = new LinkedHashMap();
        this.uTIfLNK0 = new LinkedHashMap();
        this.uYRSwDm = new LinkedHashMap();
        this.rJCQt16 = new ArrayList();
        this.jAM6dcNA = androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED;
        this.rtsRj = new androidx.lifecycle.XR9Xco() { // from class: androidx.navigation.internal.Lx1jI
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                AXWzg4r.yiLiUsMh(this.njNibPNp, rkdvoZ, mY3jR);
            }
        };
        this.oyaOvpOs = new LzHtV();
        this.n84TFkA9 = new LinkedHashMap();
        this.c1pvtY = new LinkedHashMap();
        this.mK94T = new ArrayList();
        this.eTQUrp = RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
    }

    public static final boolean asrpyB(String str, String str2) {
        return Intrinsics.areEqual(str2, str);
    }

    public static final B7egvu bsO5Vo(B7egvu destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Q5YIo q5YIoFk0tr = destination.fk0tr();
        if (q5YIoFk0tr == null || q5YIoFk0tr.baBvqf() != destination.eImdmIyv()) {
            return null;
        }
        return destination.fk0tr();
    }

    public static /* synthetic */ boolean e13FQ6(AXWzg4r aXWzg4r, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return aXWzg4r.supclA(i10, z10, z11);
    }

    public static final int hOK23P5(B7egvu it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eImdmIyv();
    }

    public static final Unit jNLC3lHE(Ref.BooleanRef booleanRef, AXWzg4r aXWzg4r, B7egvu b7egvu, Bundle bundle, u7rjw8k1.LksRT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        booleanRef.element = true;
        uYRSwDm(aXWzg4r, b7egvu, bundle, it2, null, 8, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ B7egvu jdF33N(AXWzg4r aXWzg4r, B7egvu b7egvu, int i10, boolean z10, B7egvu b7egvu2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            b7egvu2 = null;
        }
        return aXWzg4r.wtGiK9b(b7egvu, i10, z10, b7egvu2);
    }

    public static final Unit mK94T(Ref.BooleanRef booleanRef, List list, Ref.IntRef intRef, AXWzg4r aXWzg4r, Bundle bundle, u7rjw8k1.LksRT6 entry) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(entry, "entry");
        booleanRef.element = true;
        int iIndexOf = list.indexOf(entry);
        if (iIndexOf != -1) {
            int i10 = iIndexOf + 1;
            listEmptyList = list.subList(intRef.element, i10);
            intRef.element = i10;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        aXWzg4r.uTIfLNK0(entry.zDWsfFRp(), bundle, entry, listEmptyList);
        return Unit.INSTANCE;
    }

    public static final boolean n84TFkA9(AXWzg4r aXWzg4r, B7egvu destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return !aXWzg4r.uTIfLNK0.containsKey(Integer.valueOf(destination.eImdmIyv()));
    }

    public static /* synthetic */ B7egvu nyeBEo(AXWzg4r aXWzg4r, int i10, B7egvu b7egvu, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            b7egvu = null;
        }
        return aXWzg4r.eTQUrp(i10, b7egvu);
    }

    public static final Unit oqgjooY(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final B7egvu oyaOvpOs(B7egvu destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Q5YIo q5YIoFk0tr = destination.fk0tr();
        if (q5YIoFk0tr == null || q5YIoFk0tr.baBvqf() != destination.eImdmIyv()) {
            return null;
        }
        return destination.fk0tr();
    }

    public static final Unit rtsRj(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, AXWzg4r aXWzg4r, boolean z10, ArrayDeque arrayDeque, u7rjw8k1.LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        booleanRef.element = true;
        booleanRef2.element = true;
        aXWzg4r.ajI4U(entry, z10, arrayDeque);
        return Unit.INSTANCE;
    }

    public static final boolean sMxPLer(AXWzg4r aXWzg4r, B7egvu destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return !aXWzg4r.uTIfLNK0.containsKey(Integer.valueOf(destination.eImdmIyv()));
    }

    public static /* synthetic */ void uYRSwDm(AXWzg4r aXWzg4r, B7egvu b7egvu, Bundle bundle, u7rjw8k1.LksRT6 lksRT6, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        aXWzg4r.uTIfLNK0(b7egvu, bundle, lksRT6, list);
    }

    public static /* synthetic */ void yRhi0ouT(AXWzg4r aXWzg4r, u7rjw8k1.LksRT6 lksRT6, boolean z10, ArrayDeque arrayDeque, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        aXWzg4r.ajI4U(lksRT6, z10, arrayDeque);
    }

    public static final void yiLiUsMh(AXWzg4r aXWzg4r, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        aXWzg4r.jAM6dcNA = event.getTargetState();
        if (aXWzg4r.eLbhX59K != null) {
            Iterator it2 = CollectionsKt.toMutableList((Collection) aXWzg4r.osx7Pl0E).iterator();
            while (it2.hasNext()) {
                ((u7rjw8k1.LksRT6) it2.next()).qLLw0g(event);
            }
        }
    }

    public static final Unit yxejkub(PNhZ1c navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.dUI84(true);
        return Unit.INSTANCE;
    }

    public final u7rjw8k1.LksRT6 aB0u11(u7rjw8k1.LksRT6 child) {
        Intrinsics.checkNotNullParameter(child, "child");
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.qLLw0g.remove(child);
        if (lksRT6 == null) {
            return null;
        }
        androidx.navigation.internal.MY3jR mY3jR = (androidx.navigation.internal.MY3jR) this.q1ORKN.get(lksRT6);
        Integer numValueOf = mY3jR != null ? Integer.valueOf(mY3jR.eszJ2B0a()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            EY5bX.AAnYcst aAnYcst = (EY5bX.AAnYcst) this.n84TFkA9.get(this.oyaOvpOs.zDWsfFRp(lksRT6.zDWsfFRp().wtGiK9b()));
            if (aAnYcst != null) {
                aAnYcst.osx7Pl0E(lksRT6);
            }
            this.q1ORKN.remove(lksRT6);
        }
        return lksRT6;
    }

    public final Q5YIo aNB31q() {
        B7egvu b7egvuZDWsfFRp;
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.osx7Pl0E.lastOrNull();
        if (lksRT6 == null || (b7egvuZDWsfFRp = lksRT6.zDWsfFRp()) == null) {
            b7egvuZDWsfFRp = this.eLbhX59K;
            Intrinsics.checkNotNull(b7egvuZDWsfFRp);
        }
        Q5YIo q5YIo = b7egvuZDWsfFRp instanceof Q5YIo ? (Q5YIo) b7egvuZDWsfFRp : null;
        if (q5YIo != null) {
            return q5YIo;
        }
        Q5YIo q5YIoFk0tr = b7egvuZDWsfFRp.fk0tr();
        Intrinsics.checkNotNull(q5YIoFk0tr);
        return q5YIoFk0tr;
    }

    public final void ajI4U(u7rjw8k1.LksRT6 popUpTo, boolean z10, ArrayDeque savedState) {
        NavControllerViewModel navControllerViewModel;
        CWlPQz9u cWlPQz9uZDWsfFRp;
        Set set;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.osx7Pl0E.last();
        if (!Intrinsics.areEqual(lksRT6, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.zDWsfFRp() + ", which is not the top of the back stack (" + lksRT6.zDWsfFRp() + ')').toString());
        }
        CollectionsKt.removeLast(this.osx7Pl0E);
        EY5bX.AAnYcst aAnYcst = (EY5bX.AAnYcst) this.n84TFkA9.get(ydGaB1bU().zDWsfFRp(lksRT6.zDWsfFRp().wtGiK9b()));
        boolean z11 = true;
        if ((aAnYcst == null || (cWlPQz9uZDWsfFRp = aAnYcst.zDWsfFRp()) == null || (set = (Set) cWlPQz9uZDWsfFRp.getValue()) == null || !set.contains(lksRT6)) && !this.q1ORKN.containsKey(lksRT6)) {
            z11 = false;
        }
        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = lksRT6.getLifecycle().aXYSYCVY();
        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst2 = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
        if (aAnYcstAXYSYCVY.isAtLeast(aAnYcst2)) {
            if (z10) {
                lksRT6.mTWLV(aAnYcst2);
                savedState.addFirst(new u7rjw8k1.RkdvoZ(lksRT6));
            }
            if (z11) {
                lksRT6.mTWLV(aAnYcst2);
            } else {
                lksRT6.mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED);
                aB0u11(lksRT6);
            }
        }
        if (z10 || z11 || (navControllerViewModel = this.mTWLV) == null) {
            return;
        }
        navControllerViewModel.hdY4U1I(lksRT6.osx7Pl0E());
    }

    public final void akPTh9t(Bundle bundle) {
        Bundle bundle2 = this.zDWsfFRp;
        if (bundle2 != null) {
            Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle2);
            if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:navigatorState:names")) {
                for (String str : sw8h7mi.RFQ3AA8.oyaOvpOs(bundleEszJ2B0a, "android-support-nav:controller:navigatorState:names")) {
                    HUwff hUwffZDWsfFRp = this.oyaOvpOs.zDWsfFRp(str);
                    if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, str)) {
                        hUwffZDWsfFRp.q1ORKN(sw8h7mi.RFQ3AA8.yxejkub(bundleEszJ2B0a, str));
                    }
                }
            }
        }
        Bundle[] bundleArr = this.ivfTYNl;
        if (bundleArr != null) {
            for (Bundle bundle3 : bundleArr) {
                u7rjw8k1.RkdvoZ rkdvoZ = new u7rjw8k1.RkdvoZ(bundle3);
                B7egvu b7egvuNyeBEo = nyeBEo(this, rkdvoZ.aXYSYCVY(), null, 2, null);
                if (b7egvuNyeBEo == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + B7egvu.fdmP9GD.zDWsfFRp(sgXstV(), rkdvoZ.aXYSYCVY()) + " cannot be found from the current destination " + d3penA());
                }
                u7rjw8k1.LksRT6 lksRT6ZDWsfFRp = rkdvoZ.zDWsfFRp(sgXstV(), b7egvuNyeBEo, myMyVU(), this.mTWLV);
                HUwff hUwffZDWsfFRp2 = this.oyaOvpOs.zDWsfFRp(b7egvuNyeBEo.wtGiK9b());
                Map map = this.n84TFkA9;
                Object objQLLw0g = map.get(hUwffZDWsfFRp2);
                if (objQLLw0g == null) {
                    objQLLw0g = this.eszJ2B0a.qLLw0g(hUwffZDWsfFRp2);
                    map.put(hUwffZDWsfFRp2, objQLLw0g);
                }
                this.osx7Pl0E.add(lksRT6ZDWsfFRp);
                ((EY5bX.AAnYcst) objQLLw0g).rJCQt16(lksRT6ZDWsfFRp);
                Q5YIo q5YIoFk0tr = lksRT6ZDWsfFRp.zDWsfFRp().fk0tr();
                if (q5YIoFk0tr != null) {
                    gOqrBax(lksRT6ZDWsfFRp, egsKh(q5YIoFk0tr.eImdmIyv()));
                }
            }
            this.aXYSYCVY.invoke();
            this.ivfTYNl = null;
        }
        Collection collectionValues = this.oyaOvpOs.ivfTYNl().values();
        ArrayList<HUwff> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((HUwff) obj).ivfTYNl()) {
                arrayList.add(obj);
            }
        }
        for (HUwff hUwff : arrayList) {
            Map map2 = this.n84TFkA9;
            Object objQLLw0g2 = map2.get(hUwff);
            if (objQLLw0g2 == null) {
                objQLLw0g2 = this.eszJ2B0a.qLLw0g(hUwff);
                map2.put(hUwff, objQLLw0g2);
            }
            hUwff.rjljd6i((EY5bX.AAnYcst) objQLLw0g2);
        }
        if (this.eLbhX59K == null || !this.osx7Pl0E.isEmpty()) {
            jAM6dcNA();
        } else {
            if (this.eszJ2B0a.rjljd6i()) {
                return;
            }
            Q5YIo q5YIo = this.eLbhX59K;
            Intrinsics.checkNotNull(q5YIo);
            kOOHmYh(q5YIo, bundle, null, null);
        }
    }

    public final boolean ax4dV(int i10, Bundle bundle, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR) {
        if (!this.uTIfLNK0.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        final String str = (String) this.uTIfLNK0.get(Integer.valueOf(i10));
        CollectionsKt.removeAll(this.uTIfLNK0.values(), new Function1() { // from class: androidx.navigation.internal.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AXWzg4r.asrpyB(str, (String) obj));
            }
        });
        return eImdmIyv(m7KrVcu((ArrayDeque) TypeIntrinsics.asMutableMap(this.uYRSwDm).remove(str)), bundle, ftRxP0tp, mY3jR);
    }

    public final boolean baBvqf(int i10, boolean z10, boolean z11) {
        return supclA(i10, z10, z11) && jAM6dcNA();
    }

    public final void bzHsCEa(EY5bX.AAnYcst state, u7rjw8k1.LksRT6 entry, Function0 superCallback) {
        NavControllerViewModel navControllerViewModel;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(superCallback, "superCallback");
        boolean zAreEqual = Intrinsics.areEqual(this.c1pvtY.get(entry), Boolean.TRUE);
        superCallback.invoke();
        this.c1pvtY.remove(entry);
        if (this.osx7Pl0E.contains(entry)) {
            if (state.ivfTYNl()) {
                return;
            }
            sgCXktTD();
            this.dUI84.eLbhX59K(CollectionsKt.toMutableList((Collection) this.osx7Pl0E));
            this.rjljd6i.eLbhX59K(iQPti());
            return;
        }
        aB0u11(entry);
        if (entry.getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
            entry.mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED);
        }
        ArrayDeque arrayDeque = this.osx7Pl0E;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<E> it2 = arrayDeque.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((u7rjw8k1.LksRT6) it2.next()).osx7Pl0E(), entry.osx7Pl0E())) {
                }
            }
            if (!zAreEqual && (navControllerViewModel = this.mTWLV) != null) {
                navControllerViewModel.hdY4U1I(entry.osx7Pl0E());
            }
        } else if (!zAreEqual) {
            navControllerViewModel.hdY4U1I(entry.osx7Pl0E());
        }
        sgCXktTD();
        this.rjljd6i.eLbhX59K(iQPti());
    }

    public final boolean c1pvtY(List popOperations, B7egvu foundDestination, boolean z10, boolean z11) {
        final AXWzg4r aXWzg4r;
        final boolean z12;
        Intrinsics.checkNotNullParameter(popOperations, "popOperations");
        Intrinsics.checkNotNullParameter(foundDestination, "foundDestination");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it2 = popOperations.iterator();
        while (true) {
            if (!it2.hasNext()) {
                aXWzg4r = this;
                z12 = z11;
                break;
            }
            HUwff hUwff = (HUwff) it2.next();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            aXWzg4r = this;
            z12 = z11;
            gbFHS2(hUwff, (u7rjw8k1.LksRT6) this.osx7Pl0E.last(), z12, new Function1() { // from class: androidx.navigation.internal.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AXWzg4r.rtsRj(booleanRef2, booleanRef, aXWzg4r, z12, arrayDeque, (u7rjw8k1.LksRT6) obj);
                }
            });
            if (!booleanRef2.element) {
                break;
            }
            z11 = z12;
        }
        if (z12) {
            if (!z10) {
                for (B7egvu b7egvu : SequencesKt.takeWhile(SequencesKt.generateSequence(foundDestination, (Function1<? super B7egvu, ? extends B7egvu>) new Function1() { // from class: androidx.navigation.internal.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AXWzg4r.oyaOvpOs((B7egvu) obj);
                    }
                }), new Function1() { // from class: androidx.navigation.internal.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(AXWzg4r.n84TFkA9(this.njNibPNp, (B7egvu) obj));
                    }
                })) {
                    Map map = aXWzg4r.uTIfLNK0;
                    Integer numValueOf = Integer.valueOf(b7egvu.eImdmIyv());
                    u7rjw8k1.RkdvoZ rkdvoZ = (u7rjw8k1.RkdvoZ) arrayDeque.firstOrNull();
                    map.put(numValueOf, rkdvoZ != null ? rkdvoZ.eLbhX59K() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                u7rjw8k1.RkdvoZ rkdvoZ2 = (u7rjw8k1.RkdvoZ) arrayDeque.first();
                Iterator it3 = SequencesKt.takeWhile(SequencesKt.generateSequence(nyeBEo(this, rkdvoZ2.aXYSYCVY(), null, 2, null), (Function1<? super B7egvu, ? extends B7egvu>) new Function1() { // from class: androidx.navigation.internal.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AXWzg4r.bsO5Vo((B7egvu) obj);
                    }
                }), new Function1() { // from class: androidx.navigation.internal.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(AXWzg4r.sMxPLer(this.njNibPNp, (B7egvu) obj));
                    }
                }).iterator();
                while (it3.hasNext()) {
                    aXWzg4r.uTIfLNK0.put(Integer.valueOf(((B7egvu) it3.next()).eImdmIyv()), rkdvoZ2.eLbhX59K());
                }
                if (aXWzg4r.uTIfLNK0.values().contains(rkdvoZ2.eLbhX59K())) {
                    aXWzg4r.uYRSwDm.put(rkdvoZ2.eLbhX59K(), arrayDeque);
                }
            }
        }
        aXWzg4r.aXYSYCVY.invoke();
        return booleanRef.element;
    }

    public final void cNOKsX(androidx.lifecycle.RkdvoZ owner) {
        androidx.lifecycle.VI3TfJlk lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.areEqual(owner, this.yxejkub)) {
            return;
        }
        androidx.lifecycle.RkdvoZ rkdvoZ = this.yxejkub;
        if (rkdvoZ != null && (lifecycle = rkdvoZ.getLifecycle()) != null) {
            lifecycle.zDWsfFRp(this.rtsRj);
        }
        this.yxejkub = owner;
        owner.getLifecycle().eszJ2B0a(this.rtsRj);
    }

    public final u7rjw8k1.LksRT6 ceTXybVl() {
        return (u7rjw8k1.LksRT6) this.osx7Pl0E.lastOrNull();
    }

    public final boolean cn2fu(Object route, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(route, "route");
        return qCP0O(fk0tr(route), z10, z11);
    }

    public final B7egvu d3penA() {
        u7rjw8k1.LksRT6 lksRT6CeTXybVl = ceTXybVl();
        if (lksRT6CeTXybVl != null) {
            return lksRT6CeTXybVl.zDWsfFRp();
        }
        return null;
    }

    public final boolean dhljW() {
        if (this.osx7Pl0E.isEmpty()) {
            return false;
        }
        B7egvu b7egvuD3penA = d3penA();
        Intrinsics.checkNotNull(b7egvuD3penA);
        return pXVfQS(b7egvuD3penA.eImdmIyv(), true);
    }

    public final boolean eImdmIyv(final List list, final Bundle bundle, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR) {
        u7rjw8k1.LksRT6 lksRT6;
        B7egvu b7egvuZDWsfFRp;
        ArrayList<List> arrayList = new ArrayList();
        ArrayList<u7rjw8k1.LksRT6> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!(((u7rjw8k1.LksRT6) obj).zDWsfFRp() instanceof Q5YIo)) {
                arrayList2.add(obj);
            }
        }
        for (u7rjw8k1.LksRT6 lksRT7 : arrayList2) {
            List list2 = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (Intrinsics.areEqual((list2 == null || (lksRT6 = (u7rjw8k1.LksRT6) CollectionsKt.last(list2)) == null || (b7egvuZDWsfFRp = lksRT6.zDWsfFRp()) == null) ? null : b7egvuZDWsfFRp.wtGiK9b(), lksRT7.zDWsfFRp().wtGiK9b())) {
                list2.add(lksRT7);
            } else {
                arrayList.add(CollectionsKt.mutableListOf(lksRT7));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List list3 : arrayList) {
            HUwff hUwffZDWsfFRp = this.oyaOvpOs.zDWsfFRp(((u7rjw8k1.LksRT6) CollectionsKt.first(list3)).zDWsfFRp().wtGiK9b());
            final Ref.IntRef intRef = new Ref.IntRef();
            wZvYQ(hUwffZDWsfFRp, list3, ftRxP0tp, mY3jR, new Function1() { // from class: androidx.navigation.internal.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AXWzg4r.mK94T(booleanRef, list, intRef, this, bundle, (u7rjw8k1.LksRT6) obj2);
                }
            });
        }
        return booleanRef.element;
    }

    public final B7egvu eTQUrp(int i10, B7egvu b7egvu) {
        B7egvu b7egvuZDWsfFRp;
        Q5YIo q5YIo = this.eLbhX59K;
        if (q5YIo == null) {
            return null;
        }
        Intrinsics.checkNotNull(q5YIo);
        if (q5YIo.eImdmIyv() == i10) {
            if (b7egvu == null) {
                return this.eLbhX59K;
            }
            if (Intrinsics.areEqual(this.eLbhX59K, b7egvu) && b7egvu.fk0tr() == null) {
                return this.eLbhX59K;
            }
        }
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.osx7Pl0E.lastOrNull();
        if (lksRT6 == null || (b7egvuZDWsfFRp = lksRT6.zDWsfFRp()) == null) {
            b7egvuZDWsfFRp = this.eLbhX59K;
            Intrinsics.checkNotNull(b7egvuZDWsfFRp);
        }
        return wtGiK9b(b7egvuZDWsfFRp, i10, false, b7egvu);
    }

    public final u7rjw8k1.LksRT6 egsKh(int i10) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.osx7Pl0E;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((u7rjw8k1.LksRT6) objPrevious).zDWsfFRp().eImdmIyv() != i10);
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) objPrevious;
        if (lksRT6 != null) {
            return lksRT6;
        }
        throw new IllegalArgumentException(("No destination with ID " + i10 + " is on the NavController's back stack. The current destination is " + d3penA()).toString());
    }

    public final Q5YIo f4bPf() {
        Q5YIo q5YIo = this.eLbhX59K;
        if (q5YIo == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.checkNotNull(q5YIo, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return q5YIo;
    }

    public final Q5YIo fIz14cTt() {
        return this.eLbhX59K;
    }

    public final String fk0tr(Object route) {
        Intrinsics.checkNotNullParameter(route, "route");
        B7egvu b7egvuJdF33N = jdF33N(this, f4bPf(), arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(Reflection.getOrCreateKotlinClass(route.getClass()))), true, null, 8, null);
        if (b7egvuJdF33N == null) {
            throw new IllegalArgumentException(("Destination with route " + Reflection.getOrCreateKotlinClass(route.getClass()).getSimpleName() + " cannot be found in navigation graph " + this.eLbhX59K).toString());
        }
        Map mapMTWLV = b7egvuJdF33N.mTWLV();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapMTWLV.size()));
        for (Map.Entry entry : mapMTWLV.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((u7rjw8k1.Jg4Z0Io9) entry.getValue()).eszJ2B0a());
        }
        return arrjw.LNd998w.zDWsfFRp(route, linkedHashMap);
    }

    public final String gA0EO(int[] deepLink) {
        Q5YIo q5YIo;
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Q5YIo q5YIo2 = this.eLbhX59K;
        int length = deepLink.length;
        int i10 = 0;
        while (true) {
            B7egvu b7egvuKOOHmYh = null;
            if (i10 >= length) {
                return null;
            }
            int i11 = deepLink[i10];
            if (i10 == 0) {
                Q5YIo q5YIo3 = this.eLbhX59K;
                Intrinsics.checkNotNull(q5YIo3);
                if (q5YIo3.eImdmIyv() == i11) {
                    b7egvuKOOHmYh = this.eLbhX59K;
                }
            } else {
                Intrinsics.checkNotNull(q5YIo2);
                b7egvuKOOHmYh = q5YIo2.kOOHmYh(i11);
            }
            if (b7egvuKOOHmYh == null) {
                return B7egvu.fdmP9GD.zDWsfFRp(sgXstV(), i11);
            }
            if (i10 != deepLink.length - 1 && (b7egvuKOOHmYh instanceof Q5YIo)) {
                while (true) {
                    q5YIo = (Q5YIo) b7egvuKOOHmYh;
                    Intrinsics.checkNotNull(q5YIo);
                    if (!(q5YIo.kOOHmYh(q5YIo.baBvqf()) instanceof Q5YIo)) {
                        break;
                    }
                    b7egvuKOOHmYh = q5YIo.kOOHmYh(q5YIo.baBvqf());
                }
                q5YIo2 = q5YIo;
            }
            i10++;
        }
    }

    public final void gOqrBax(u7rjw8k1.LksRT6 child, u7rjw8k1.LksRT6 parent) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.qLLw0g.put(child, parent);
        if (this.q1ORKN.get(parent) == null) {
            this.q1ORKN.put(parent, new androidx.navigation.internal.MY3jR(0));
        }
        Object obj = this.q1ORKN.get(parent);
        Intrinsics.checkNotNull(obj);
        ((androidx.navigation.internal.MY3jR) obj).eLbhX59K();
    }

    public final void gbFHS2(HUwff navigator, u7rjw8k1.LksRT6 popUpTo, boolean z10, Function1 handler) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.sMxPLer = handler;
        navigator.uYRSwDm(popUpTo, z10);
        this.sMxPLer = null;
    }

    public final void htsFy(EY5bX.AAnYcst state, u7rjw8k1.LksRT6 popUpTo, boolean z10, final Function0 superCallback) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(superCallback, "superCallback");
        HUwff hUwffZDWsfFRp = this.oyaOvpOs.zDWsfFRp(popUpTo.zDWsfFRp().wtGiK9b());
        this.c1pvtY.put(popUpTo, Boolean.valueOf(z10));
        if (!Intrinsics.areEqual(hUwffZDWsfFRp, state.jAM6dcNA())) {
            Object obj = this.n84TFkA9.get(hUwffZDWsfFRp);
            Intrinsics.checkNotNull(obj);
            ((EY5bX.AAnYcst) obj).rjljd6i(popUpTo, z10);
        } else {
            Function1 function1 = this.sMxPLer;
            if (function1 == null) {
                oFBLnx7(popUpTo, new Function0() { // from class: androidx.navigation.internal.NUIvmoc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AXWzg4r.oqgjooY(superCallback);
                    }
                });
            } else {
                function1.invoke(popUpTo);
                superCallback.invoke();
            }
        }
    }

    public final List iQPti() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.n84TFkA9.values().iterator();
        while (it2.hasNext()) {
            Iterable iterable = (Iterable) ((EY5bX.AAnYcst) it2.next()).zDWsfFRp().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) obj;
                if (!arrayList.contains(lksRT6) && !lksRT6.oZ7qYn().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayDeque arrayDeque = this.osx7Pl0E;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayDeque) {
            u7rjw8k1.LksRT6 lksRT7 = (u7rjw8k1.LksRT6) obj2;
            if (!arrayList.contains(lksRT7) && lksRT7.oZ7qYn().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        CollectionsKt.addAll(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((u7rjw8k1.LksRT6) obj3).zDWsfFRp() instanceof Q5YIo)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean jAM6dcNA() {
        while (!this.osx7Pl0E.isEmpty() && (((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp() instanceof Q5YIo)) {
            yRhi0ouT(this, (u7rjw8k1.LksRT6) this.osx7Pl0E.last(), false, null, 6, null);
        }
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.osx7Pl0E.lastOrNull();
        if (lksRT6 != null) {
            this.mK94T.add(lksRT6);
        }
        this.eImdmIyv++;
        sgCXktTD();
        int i10 = this.eImdmIyv - 1;
        this.eImdmIyv = i10;
        if (i10 == 0) {
            List<u7rjw8k1.LksRT6> mutableList = CollectionsKt.toMutableList((Collection) this.mK94T);
            this.mK94T.clear();
            for (u7rjw8k1.LksRT6 lksRT7 : mutableList) {
                Iterator it2 = CollectionsKt.toList(this.rJCQt16).iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    lksRT7.zDWsfFRp();
                    lksRT7.aXYSYCVY();
                    throw null;
                }
                this.eTQUrp.eLbhX59K(lksRT7);
            }
            this.dUI84.eLbhX59K(CollectionsKt.toMutableList((Collection) this.osx7Pl0E));
            this.rjljd6i.eLbhX59K(iQPti());
        }
        return lksRT6 != null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    public final void kOOHmYh(final B7egvu node, Bundle bundle, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR) {
        boolean z10;
        boolean z11;
        boolean zSupclA;
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator it2 = this.n84TFkA9.values().iterator();
        while (it2.hasNext()) {
            ((EY5bX.AAnYcst) it2.next()).uYRSwDm(true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (ftRxP0tp == null) {
            z10 = false;
        } else {
            if (ftRxP0tp.osx7Pl0E() != null) {
                String strOsx7Pl0E = ftRxP0tp.osx7Pl0E();
                Intrinsics.checkNotNull(strOsx7Pl0E);
                zSupclA = qCP0O(strOsx7Pl0E, ftRxP0tp.rjljd6i(), ftRxP0tp.qLLw0g());
            } else if (ftRxP0tp.dUI84() != null) {
                KClass kClassDUI84 = ftRxP0tp.dUI84();
                Intrinsics.checkNotNull(kClassDUI84);
                zSupclA = supclA(arrjw.LNd998w.eLbhX59K(p739yb.Gyx10a.eszJ2B0a(kClassDUI84)), ftRxP0tp.rjljd6i(), ftRxP0tp.qLLw0g());
            } else if (ftRxP0tp.oZ7qYn() != null) {
                Object objOZ7qYn = ftRxP0tp.oZ7qYn();
                Intrinsics.checkNotNull(objOZ7qYn);
                zSupclA = cn2fu(objOZ7qYn, ftRxP0tp.rjljd6i(), ftRxP0tp.qLLw0g());
            } else if (ftRxP0tp.ivfTYNl() != -1) {
                zSupclA = supclA(ftRxP0tp.ivfTYNl(), ftRxP0tp.rjljd6i(), ftRxP0tp.qLLw0g());
            } else {
                z10 = false;
            }
            z10 = zSupclA;
        }
        final Bundle bundleDUI84 = node.dUI84(bundle);
        if (ftRxP0tp != null && ftRxP0tp.q1ORKN() && this.uTIfLNK0.containsKey(Integer.valueOf(node.eImdmIyv()))) {
            booleanRef.element = ax4dV(node.eImdmIyv(), bundleDUI84, ftRxP0tp, mY3jR);
            z11 = false;
        } else {
            z11 = ftRxP0tp != null && ftRxP0tp.zPJpxWz() && rrOpSI(node, bundle);
            if (!z11) {
                wZvYQ(this.oyaOvpOs.zDWsfFRp(node.wtGiK9b()), CollectionsKt.listOf(u7rjw8k1.LksRT6.MY3jR.aXYSYCVY(u7rjw8k1.LksRT6.i2VlO, sgXstV(), node, bundleDUI84, myMyVU(), this.mTWLV, null, null, 96, null)), ftRxP0tp, mY3jR, new Function1() { // from class: androidx.navigation.internal.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AXWzg4r.jNLC3lHE(booleanRef, this, node, bundleDUI84, (u7rjw8k1.LksRT6) obj);
                    }
                });
            }
        }
        this.aXYSYCVY.invoke();
        Iterator it3 = this.n84TFkA9.values().iterator();
        while (it3.hasNext()) {
            ((EY5bX.AAnYcst) it3.next()).uYRSwDm(false);
        }
        if (z10 || booleanRef.element || z11) {
            jAM6dcNA();
        } else {
            sgCXktTD();
        }
    }

    public final List m7KrVcu(ArrayDeque arrayDeque) {
        B7egvu b7egvuF4bPf;
        ArrayList arrayList = new ArrayList();
        u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) this.osx7Pl0E.lastOrNull();
        if (lksRT6 == null || (b7egvuF4bPf = lksRT6.zDWsfFRp()) == null) {
            b7egvuF4bPf = f4bPf();
        }
        if (arrayDeque != null) {
            Iterator<E> it2 = arrayDeque.iterator();
            B7egvu b7egvu = b7egvuF4bPf;
            while (it2.hasNext()) {
                u7rjw8k1.RkdvoZ rkdvoZ = (u7rjw8k1.RkdvoZ) it2.next();
                B7egvu b7egvuJdF33N = jdF33N(this, b7egvu, rkdvoZ.aXYSYCVY(), true, null, 8, null);
                if (b7egvuJdF33N == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + B7egvu.fdmP9GD.zDWsfFRp(sgXstV(), rkdvoZ.aXYSYCVY()) + " cannot be found from the current destination " + b7egvu).toString());
                }
                arrayList.add(rkdvoZ.zDWsfFRp(sgXstV(), b7egvuJdF33N, myMyVU(), this.mTWLV));
                b7egvu = b7egvuJdF33N;
            }
        }
        return arrayList;
    }

    public final boolean mTWLV(int i10) {
        Iterator it2 = this.n84TFkA9.values().iterator();
        while (it2.hasNext()) {
            ((EY5bX.AAnYcst) it2.next()).uYRSwDm(true);
        }
        boolean zAx4dV = ax4dV(i10, null, VaiTyLF.eszJ2B0a(new Function1() { // from class: androidx.navigation.internal.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AXWzg4r.yxejkub((PNhZ1c) obj);
            }
        }), null);
        Iterator it3 = this.n84TFkA9.values().iterator();
        while (it3.hasNext()) {
            ((EY5bX.AAnYcst) it3.next()).uYRSwDm(false);
        }
        return zAx4dV && supclA(i10, true, false);
    }

    public final androidx.lifecycle.VI3TfJlk.AAnYcst myMyVU() {
        return this.yxejkub == null ? androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED : this.jAM6dcNA;
    }

    public final void oFBLnx7(u7rjw8k1.LksRT6 popUpTo, Function0 onComplete) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        int iIndexOf = this.osx7Pl0E.indexOf(popUpTo);
        if (iIndexOf < 0) {
            AAnYcst.eszJ2B0a.eszJ2B0a("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i10 = iIndexOf + 1;
        if (i10 != this.osx7Pl0E.size()) {
            supclA(((u7rjw8k1.LksRT6) this.osx7Pl0E.get(i10)).zDWsfFRp().eImdmIyv(), true, false);
        }
        yRhi0ouT(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        this.aXYSYCVY.invoke();
        jAM6dcNA();
    }

    public final void pGHyP(EY5bX.AAnYcst state, u7rjw8k1.LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        HUwff hUwffZDWsfFRp = this.oyaOvpOs.zDWsfFRp(backStackEntry.zDWsfFRp().wtGiK9b());
        if (!Intrinsics.areEqual(hUwffZDWsfFRp, state.jAM6dcNA())) {
            Object obj = this.n84TFkA9.get(hUwffZDWsfFRp);
            if (obj != null) {
                ((EY5bX.AAnYcst) obj).q1ORKN(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.zDWsfFRp().wtGiK9b() + " should already be created").toString());
        }
        Function1 function1 = this.bsO5Vo;
        if (function1 != null) {
            function1.invoke(backStackEntry);
            state.rJCQt16(backStackEntry);
            return;
        }
        AAnYcst.eszJ2B0a.eszJ2B0a("NavController", "Ignoring add of destination " + backStackEntry.zDWsfFRp() + " outside of the call to navigate(). ");
    }

    public final void pIeOLUO0(Q5YIo graph, Bundle bundle) {
        AXWzg4r aXWzg4r;
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (!this.osx7Pl0E.isEmpty() && myMyVU() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        if (!Intrinsics.areEqual(this.eLbhX59K, graph)) {
            Q5YIo q5YIo = this.eLbhX59K;
            if (q5YIo != null) {
                for (Integer num : new ArrayList(this.uTIfLNK0.keySet())) {
                    Intrinsics.checkNotNull(num);
                    mTWLV(num.intValue());
                }
                aXWzg4r = this;
                e13FQ6(aXWzg4r, q5YIo.eImdmIyv(), true, false, 4, null);
            } else {
                aXWzg4r = this;
            }
            aXWzg4r.eLbhX59K = graph;
            akPTh9t(bundle);
            return;
        }
        int iJAM6dcNA = graph.dhljW().jAM6dcNA();
        for (int i10 = 0; i10 < iJAM6dcNA; i10++) {
            B7egvu b7egvu = (B7egvu) graph.dhljW().rtsRj(i10);
            Q5YIo q5YIo2 = this.eLbhX59K;
            Intrinsics.checkNotNull(q5YIo2);
            int iUTIfLNK0 = q5YIo2.dhljW().uTIfLNK0(i10);
            Q5YIo q5YIo3 = this.eLbhX59K;
            Intrinsics.checkNotNull(q5YIo3);
            q5YIo3.dhljW().rJCQt16(iUTIfLNK0, b7egvu);
        }
        for (u7rjw8k1.LksRT6 lksRT6 : this.osx7Pl0E) {
            List<B7egvu> listAsReversed = CollectionsKt.asReversed(SequencesKt.toList(B7egvu.fdmP9GD.ivfTYNl(lksRT6.zDWsfFRp())));
            B7egvu b7egvuKOOHmYh = this.eLbhX59K;
            Intrinsics.checkNotNull(b7egvuKOOHmYh);
            for (B7egvu b7egvu2 : listAsReversed) {
                if (!Intrinsics.areEqual(b7egvu2, this.eLbhX59K) || !Intrinsics.areEqual(b7egvuKOOHmYh, graph)) {
                    if (b7egvuKOOHmYh instanceof Q5YIo) {
                        b7egvuKOOHmYh = ((Q5YIo) b7egvuKOOHmYh).kOOHmYh(b7egvu2.eImdmIyv());
                        Intrinsics.checkNotNull(b7egvuKOOHmYh);
                    }
                }
            }
            lksRT6.uYRSwDm(b7egvuKOOHmYh);
        }
    }

    public final boolean pXVfQS(int i10, boolean z10) {
        return baBvqf(i10, z10, false);
    }

    public final boolean qCP0O(String route, boolean z10, boolean z11) {
        Object objPrevious;
        boolean zCeTXybVl;
        Intrinsics.checkNotNullParameter(route, "route");
        if (this.osx7Pl0E.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = this.osx7Pl0E;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) objPrevious;
            zCeTXybVl = lksRT6.zDWsfFRp().ceTXybVl(route, lksRT6.aXYSYCVY());
            if (z10 || !zCeTXybVl) {
                arrayList.add(this.oyaOvpOs.zDWsfFRp(lksRT6.zDWsfFRp().wtGiK9b()));
            }
        } while (!zCeTXybVl);
        u7rjw8k1.LksRT6 lksRT7 = (u7rjw8k1.LksRT6) objPrevious;
        B7egvu b7egvuZDWsfFRp = lksRT7 != null ? lksRT7.zDWsfFRp() : null;
        if (b7egvuZDWsfFRp != null) {
            return c1pvtY(arrayList, b7egvuZDWsfFRp, z10, z11);
        }
        AAnYcst.eszJ2B0a.eszJ2B0a("NavController", "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    public final void rCZ0V(u7rjw8k1.LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.osx7Pl0E.contains(entry)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        entry.mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
    }

    public final u7rjw8k1.LksRT6 rJCQt16(B7egvu destination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return u7rjw8k1.LksRT6.MY3jR.aXYSYCVY(u7rjw8k1.LksRT6.i2VlO, sgXstV(), destination, bundle, myMyVU(), this.mTWLV, null, null, 96, null);
    }

    public final boolean rrOpSI(B7egvu b7egvu, Bundle bundle) {
        int iNextIndex;
        B7egvu b7egvuZDWsfFRp;
        u7rjw8k1.LksRT6 lksRT6CeTXybVl = ceTXybVl();
        ArrayDeque arrayDeque = this.osx7Pl0E;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((u7rjw8k1.LksRT6) listIterator.previous()).zDWsfFRp() == b7egvu) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return false;
        }
        if (b7egvu instanceof Q5YIo) {
            List list = SequencesKt.toList(SequencesKt.map(Q5YIo.dNE3s.aXYSYCVY((Q5YIo) b7egvu), new Function1() { // from class: androidx.navigation.internal.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AXWzg4r.hOK23P5((B7egvu) obj));
                }
            }));
            if (this.osx7Pl0E.size() - iNextIndex != list.size()) {
                return false;
            }
            ArrayDeque arrayDeque2 = this.osx7Pl0E;
            Iterable iterableSubList = arrayDeque2.subList(iNextIndex, arrayDeque2.size());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSubList, 10));
            Iterator it2 = iterableSubList.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((u7rjw8k1.LksRT6) it2.next()).zDWsfFRp().eImdmIyv()));
            }
            if (!Intrinsics.areEqual(arrayList, list)) {
                return false;
            }
        } else if (lksRT6CeTXybVl == null || (b7egvuZDWsfFRp = lksRT6CeTXybVl.zDWsfFRp()) == null || b7egvu.eImdmIyv() != b7egvuZDWsfFRp.eImdmIyv()) {
            return false;
        }
        ArrayDeque<u7rjw8k1.LksRT6> arrayDeque3 = new ArrayDeque();
        while (CollectionsKt.getLastIndex(this.osx7Pl0E) >= iNextIndex) {
            u7rjw8k1.LksRT6 lksRT6 = (u7rjw8k1.LksRT6) CollectionsKt.removeLast(this.osx7Pl0E);
            aB0u11(lksRT6);
            arrayDeque3.addFirst(new u7rjw8k1.LksRT6(lksRT6, lksRT6.zDWsfFRp().dUI84(bundle)));
        }
        for (u7rjw8k1.LksRT6 lksRT7 : arrayDeque3) {
            Q5YIo q5YIoFk0tr = lksRT7.zDWsfFRp().fk0tr();
            if (q5YIoFk0tr != null) {
                gOqrBax(lksRT7, egsKh(q5YIoFk0tr.eImdmIyv()));
            }
            this.osx7Pl0E.add(lksRT7);
        }
        for (u7rjw8k1.LksRT6 lksRT8 : arrayDeque3) {
            this.oyaOvpOs.zDWsfFRp(lksRT8.zDWsfFRp().wtGiK9b()).zPJpxWz(lksRT8);
        }
        return true;
    }

    public final LzHtV sVizei() {
        return this.oyaOvpOs;
    }

    public final void sgCXktTD() {
        androidx.navigation.internal.MY3jR mY3jR;
        CWlPQz9u cWlPQz9uZDWsfFRp;
        Set set;
        List<u7rjw8k1.LksRT6> mutableList = CollectionsKt.toMutableList((Collection) this.osx7Pl0E);
        if (mutableList.isEmpty()) {
            return;
        }
        List listMutableListOf = CollectionsKt.mutableListOf(((u7rjw8k1.LksRT6) CollectionsKt.last(mutableList)).zDWsfFRp());
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt.last(listMutableListOf) instanceof u7rjw8k1.Lx1jI) {
            Iterator it2 = CollectionsKt.reversed(mutableList).iterator();
            while (it2.hasNext()) {
                B7egvu b7egvuZDWsfFRp = ((u7rjw8k1.LksRT6) it2.next()).zDWsfFRp();
                arrayList.add(b7egvuZDWsfFRp);
                if (!(b7egvuZDWsfFRp instanceof u7rjw8k1.Lx1jI) && !(b7egvuZDWsfFRp instanceof Q5YIo)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (u7rjw8k1.LksRT6 lksRT6 : CollectionsKt.reversed(mutableList)) {
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcstOZ7qYn = lksRT6.oZ7qYn();
            B7egvu b7egvuZDWsfFRp2 = lksRT6.zDWsfFRp();
            B7egvu b7egvu = (B7egvu) CollectionsKt.firstOrNull(listMutableListOf);
            if (b7egvu != null && b7egvu.eImdmIyv() == b7egvuZDWsfFRp2.eImdmIyv()) {
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
                if (aAnYcstOZ7qYn != aAnYcst) {
                    EY5bX.AAnYcst aAnYcst2 = (EY5bX.AAnYcst) this.n84TFkA9.get(ydGaB1bU().zDWsfFRp(lksRT6.zDWsfFRp().wtGiK9b()));
                    if (Intrinsics.areEqual((aAnYcst2 == null || (cWlPQz9uZDWsfFRp = aAnYcst2.zDWsfFRp()) == null || (set = (Set) cWlPQz9uZDWsfFRp.getValue()) == null) ? null : Boolean.valueOf(set.contains(lksRT6)), Boolean.TRUE) || ((mY3jR = (androidx.navigation.internal.MY3jR) this.q1ORKN.get(lksRT6)) != null && mY3jR.aXYSYCVY() == 0)) {
                        map.put(lksRT6, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
                    } else {
                        map.put(lksRT6, aAnYcst);
                    }
                }
                B7egvu b7egvu2 = (B7egvu) CollectionsKt.firstOrNull((List) arrayList);
                if (b7egvu2 != null && b7egvu2.eImdmIyv() == b7egvuZDWsfFRp2.eImdmIyv()) {
                    CollectionsKt.removeFirst(arrayList);
                }
                CollectionsKt.removeFirst(listMutableListOf);
                Q5YIo q5YIoFk0tr = b7egvuZDWsfFRp2.fk0tr();
                if (q5YIoFk0tr != null) {
                    listMutableListOf.add(q5YIoFk0tr);
                }
            } else if (arrayList.isEmpty() || b7egvuZDWsfFRp2.eImdmIyv() != ((B7egvu) CollectionsKt.first((List) arrayList)).eImdmIyv()) {
                lksRT6.mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED);
            } else {
                B7egvu b7egvu3 = (B7egvu) CollectionsKt.removeFirst(arrayList);
                if (aAnYcstOZ7qYn == androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED) {
                    lksRT6.mTWLV(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED);
                } else {
                    androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst3 = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                    if (aAnYcstOZ7qYn != aAnYcst3) {
                        map.put(lksRT6, aAnYcst3);
                    }
                }
                Q5YIo q5YIoFk0tr2 = b7egvu3.fk0tr();
                if (q5YIoFk0tr2 != null && !arrayList.contains(q5YIoFk0tr2)) {
                    arrayList.add(q5YIoFk0tr2);
                }
            }
        }
        for (u7rjw8k1.LksRT6 lksRT7 : mutableList) {
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst4 = (androidx.lifecycle.VI3TfJlk.AAnYcst) map.get(lksRT7);
            if (aAnYcst4 != null) {
                lksRT7.mTWLV(aAnYcst4);
            } else {
                lksRT7.rJCQt16();
            }
        }
    }

    public final W7Cnq5 sgXstV() {
        return this.eszJ2B0a.n84TFkA9();
    }

    public final boolean supclA(int i10, boolean z10, boolean z11) {
        B7egvu b7egvuZDWsfFRp;
        if (this.osx7Pl0E.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = CollectionsKt.reversed(this.osx7Pl0E).iterator();
        do {
            if (!it2.hasNext()) {
                b7egvuZDWsfFRp = null;
                break;
            }
            b7egvuZDWsfFRp = ((u7rjw8k1.LksRT6) it2.next()).zDWsfFRp();
            HUwff hUwffZDWsfFRp = this.oyaOvpOs.zDWsfFRp(b7egvuZDWsfFRp.wtGiK9b());
            if (z10 || b7egvuZDWsfFRp.eImdmIyv() != i10) {
                arrayList.add(hUwffZDWsfFRp);
            }
        } while (b7egvuZDWsfFRp.eImdmIyv() != i10);
        if (b7egvuZDWsfFRp != null) {
            return c1pvtY(arrayList, b7egvuZDWsfFRp, z10, z11);
        }
        String strZDWsfFRp = B7egvu.fdmP9GD.zDWsfFRp(sgXstV(), i10);
        AAnYcst.eszJ2B0a.eszJ2B0a("NavController", "Ignoring popBackStack to destination " + strZDWsfFRp + " as it was not found on the current back stack");
        return false;
    }

    public final void u4hrVG5i(androidx.lifecycle.PNhZ1c viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        NavControllerViewModel navControllerViewModel = this.mTWLV;
        NavControllerViewModel.Companion mY3jR = NavControllerViewModel.INSTANCE;
        if (Intrinsics.areEqual(navControllerViewModel, mY3jR.eszJ2B0a(viewModelStore))) {
            return;
        }
        if (!this.osx7Pl0E.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.mTWLV = mY3jR.eszJ2B0a(viewModelStore);
    }

    public final void uTIfLNK0(B7egvu b7egvu, Bundle bundle, u7rjw8k1.LksRT6 lksRT6, List list) {
        Bundle bundle2;
        ArrayDeque<u7rjw8k1.LksRT6> arrayDeque;
        B7egvu b7egvuZDWsfFRp;
        List list2;
        Q5YIo q5YIo;
        Object objPrevious;
        Object objPrevious2;
        List list3 = list;
        B7egvu b7egvuZDWsfFRp2 = lksRT6.zDWsfFRp();
        if (!(b7egvuZDWsfFRp2 instanceof u7rjw8k1.Lx1jI)) {
            while (!this.osx7Pl0E.isEmpty() && (((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp() instanceof u7rjw8k1.Lx1jI) && e13FQ6(this, ((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp().eImdmIyv(), true, false, 4, null)) {
            }
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        Object obj = null;
        if (b7egvu instanceof Q5YIo) {
            B7egvu b7egvu2 = b7egvuZDWsfFRp2;
            while (true) {
                Intrinsics.checkNotNull(b7egvu2);
                Q5YIo q5YIoFk0tr = b7egvu2.fk0tr();
                if (q5YIoFk0tr != null) {
                    ListIterator listIterator = list3.listIterator(list3.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!Intrinsics.areEqual(((u7rjw8k1.LksRT6) objPrevious2).zDWsfFRp(), q5YIoFk0tr));
                    u7rjw8k1.LksRT6 lksRT6AXYSYCVY = (u7rjw8k1.LksRT6) objPrevious2;
                    if (lksRT6AXYSYCVY == null) {
                        bundle2 = bundle;
                        b7egvuZDWsfFRp = b7egvuZDWsfFRp2;
                        lksRT6AXYSYCVY = u7rjw8k1.LksRT6.MY3jR.aXYSYCVY(u7rjw8k1.LksRT6.i2VlO, sgXstV(), q5YIoFk0tr, bundle2, myMyVU(), this.mTWLV, null, null, 96, null);
                    } else {
                        bundle2 = bundle;
                        b7egvuZDWsfFRp = b7egvuZDWsfFRp2;
                    }
                    arrayDeque2.addFirst(lksRT6AXYSYCVY);
                    if (this.osx7Pl0E.isEmpty() || ((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp() != q5YIoFk0tr) {
                        list2 = list;
                        arrayDeque = arrayDeque2;
                    } else {
                        list2 = list;
                        arrayDeque = arrayDeque2;
                        yRhi0ouT(this, (u7rjw8k1.LksRT6) this.osx7Pl0E.last(), false, null, 6, null);
                    }
                } else {
                    bundle2 = bundle;
                    arrayDeque = arrayDeque2;
                    b7egvuZDWsfFRp = b7egvuZDWsfFRp2;
                    list2 = list3;
                }
                if (q5YIoFk0tr == null || q5YIoFk0tr == b7egvu) {
                    break;
                }
                list3 = list2;
                b7egvu2 = q5YIoFk0tr;
                arrayDeque2 = arrayDeque;
                b7egvuZDWsfFRp2 = b7egvuZDWsfFRp;
            }
        } else {
            bundle2 = bundle;
            arrayDeque = arrayDeque2;
            b7egvuZDWsfFRp = b7egvuZDWsfFRp2;
            list2 = list3;
            lksRT6 = lksRT6;
        }
        B7egvu b7egvuZDWsfFRp3 = arrayDeque.isEmpty() ? b7egvuZDWsfFRp : ((u7rjw8k1.LksRT6) arrayDeque.first()).zDWsfFRp();
        while (b7egvuZDWsfFRp3 != null && eTQUrp(b7egvuZDWsfFRp3.eImdmIyv(), b7egvuZDWsfFRp3) != b7egvuZDWsfFRp3) {
            Q5YIo q5YIoFk0tr2 = b7egvuZDWsfFRp3.fk0tr();
            if (q5YIoFk0tr2 != null) {
                Bundle bundle3 = (bundle2 == null || !sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle2))) ? bundle2 : null;
                ListIterator listIterator2 = list2.listIterator(list2.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!Intrinsics.areEqual(((u7rjw8k1.LksRT6) objPrevious).zDWsfFRp(), q5YIoFk0tr2));
                u7rjw8k1.LksRT6 lksRT6AXYSYCVY2 = (u7rjw8k1.LksRT6) objPrevious;
                if (lksRT6AXYSYCVY2 == null) {
                    q5YIo = q5YIoFk0tr2;
                    lksRT6AXYSYCVY2 = u7rjw8k1.LksRT6.MY3jR.aXYSYCVY(u7rjw8k1.LksRT6.i2VlO, sgXstV(), q5YIo, q5YIoFk0tr2.dUI84(bundle3), myMyVU(), this.mTWLV, null, null, 96, null);
                } else {
                    q5YIo = q5YIoFk0tr2;
                }
                arrayDeque.addFirst(lksRT6AXYSYCVY2);
            } else {
                q5YIo = q5YIoFk0tr2;
            }
            b7egvuZDWsfFRp3 = q5YIo;
        }
        if (!arrayDeque.isEmpty()) {
            b7egvuZDWsfFRp = ((u7rjw8k1.LksRT6) arrayDeque.first()).zDWsfFRp();
        }
        while (!this.osx7Pl0E.isEmpty() && (((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp() instanceof Q5YIo)) {
            B7egvu b7egvuZDWsfFRp4 = ((u7rjw8k1.LksRT6) this.osx7Pl0E.last()).zDWsfFRp();
            Intrinsics.checkNotNull(b7egvuZDWsfFRp4, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((Q5YIo) b7egvuZDWsfFRp4).dhljW().ivfTYNl(b7egvuZDWsfFRp.eImdmIyv()) != null) {
                break;
            } else {
                yRhi0ouT(this, (u7rjw8k1.LksRT6) this.osx7Pl0E.last(), false, null, 6, null);
            }
        }
        u7rjw8k1.LksRT6 lksRT7 = (u7rjw8k1.LksRT6) this.osx7Pl0E.firstOrNull();
        if (lksRT7 == null) {
            lksRT7 = (u7rjw8k1.LksRT6) arrayDeque.firstOrNull();
        }
        if (!Intrinsics.areEqual(lksRT7 != null ? lksRT7.zDWsfFRp() : null, this.eLbhX59K)) {
            ListIterator listIterator3 = list2.listIterator(list2.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                B7egvu b7egvuZDWsfFRp5 = ((u7rjw8k1.LksRT6) objPrevious3).zDWsfFRp();
                Q5YIo q5YIo2 = this.eLbhX59K;
                Intrinsics.checkNotNull(q5YIo2);
                if (Intrinsics.areEqual(b7egvuZDWsfFRp5, q5YIo2)) {
                    obj = objPrevious3;
                    break;
                }
            }
            u7rjw8k1.LksRT6 lksRT6AXYSYCVY3 = (u7rjw8k1.LksRT6) obj;
            if (lksRT6AXYSYCVY3 == null) {
                u7rjw8k1.LksRT6.MY3jR mY3jR = u7rjw8k1.LksRT6.i2VlO;
                W7Cnq5 w7Cnq5SgXstV = sgXstV();
                Q5YIo q5YIo3 = this.eLbhX59K;
                Intrinsics.checkNotNull(q5YIo3);
                Q5YIo q5YIo4 = this.eLbhX59K;
                Intrinsics.checkNotNull(q5YIo4);
                lksRT6AXYSYCVY3 = u7rjw8k1.LksRT6.MY3jR.aXYSYCVY(mY3jR, w7Cnq5SgXstV, q5YIo3, q5YIo4.dUI84(bundle2), myMyVU(), this.mTWLV, null, null, 96, null);
            }
            arrayDeque.addFirst(lksRT6AXYSYCVY3);
        }
        for (u7rjw8k1.LksRT6 lksRT8 : arrayDeque) {
            Object obj2 = this.n84TFkA9.get(this.oyaOvpOs.zDWsfFRp(lksRT8.zDWsfFRp().wtGiK9b()));
            if (obj2 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + b7egvu.wtGiK9b() + " should already be created").toString());
            }
            ((EY5bX.AAnYcst) obj2).rJCQt16(lksRT8);
        }
        this.osx7Pl0E.addAll(arrayDeque);
        this.osx7Pl0E.add(lksRT6);
        for (u7rjw8k1.LksRT6 lksRT9 : CollectionsKt.plus((Collection<? extends u7rjw8k1.LksRT6>) arrayDeque, lksRT6)) {
            Q5YIo q5YIoFk0tr3 = lksRT9.zDWsfFRp().fk0tr();
            if (q5YIoFk0tr3 != null) {
                gOqrBax(lksRT9, egsKh(q5YIoFk0tr3.eImdmIyv()));
            }
        }
    }

    public final void wZvYQ(HUwff navigator, List entries, FtRxP0tp ftRxP0tp, HUwff.MY3jR mY3jR, Function1 handler) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.bsO5Vo = handler;
        navigator.dUI84(entries, ftRxP0tp, mY3jR);
        this.bsO5Vo = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [u7rjw8k1.B7egvu, u7rjw8k1.Q5YIo] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, u7rjw8k1.Q5YIo] */
    public final B7egvu wtGiK9b(B7egvu destination, int i10, boolean z10, B7egvu b7egvu) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.eImdmIyv() == i10 && (b7egvu == null || (Intrinsics.areEqual(destination, b7egvu) && Intrinsics.areEqual(destination.fk0tr(), b7egvu.fk0tr())))) {
            return destination;
        }
        ?? Fk0tr = destination instanceof Q5YIo ? (Q5YIo) destination : 0;
        if (Fk0tr == 0) {
            Fk0tr = destination.fk0tr();
            Intrinsics.checkNotNull(Fk0tr);
        }
        return Fk0tr.oqgjooY(i10, Fk0tr, z10, b7egvu);
    }

    public final LzHtV ydGaB1bU() {
        return this.oyaOvpOs;
    }

    public final ArrayDeque z3luKc() {
        return this.osx7Pl0E;
    }

    public final void zgyCN88q(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        this.zDWsfFRp = sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:navigatorState") ? sw8h7mi.RFQ3AA8.yxejkub(bundleEszJ2B0a, "android-support-nav:controller:navigatorState") : null;
        int i10 = 0;
        this.ivfTYNl = sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:backStack") ? (Bundle[]) sw8h7mi.RFQ3AA8.mTWLV(bundleEszJ2B0a, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.uYRSwDm.clear();
        if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:backStackDestIds") && sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:backStackIds")) {
            int[] iArrQLLw0g = sw8h7mi.RFQ3AA8.qLLw0g(bundleEszJ2B0a, "android-support-nav:controller:backStackDestIds");
            List listOyaOvpOs = sw8h7mi.RFQ3AA8.oyaOvpOs(bundleEszJ2B0a, "android-support-nav:controller:backStackIds");
            int length = iArrQLLw0g.length;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                this.uTIfLNK0.put(Integer.valueOf(iArrQLLw0g[i10]), !Intrinsics.areEqual(listOyaOvpOs.get(i11), "") ? (String) listOyaOvpOs.get(i11) : null);
                i10++;
                i11 = i12;
            }
        }
        if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:backStackStates")) {
            for (String str : sw8h7mi.RFQ3AA8.oyaOvpOs(bundleEszJ2B0a, "android-support-nav:controller:backStackStates")) {
                if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, "android-support-nav:controller:backStackStates:" + str)) {
                    List listMTWLV = sw8h7mi.RFQ3AA8.mTWLV(bundleEszJ2B0a, "android-support-nav:controller:backStackStates:" + str);
                    Map map = this.uYRSwDm;
                    ArrayDeque arrayDeque = new ArrayDeque(listMTWLV.size());
                    Iterator it2 = listMTWLV.iterator();
                    while (it2.hasNext()) {
                        arrayDeque.add(new u7rjw8k1.RkdvoZ((Bundle) it2.next()));
                    }
                    map.put(str, arrayDeque);
                }
            }
        }
    }

    public final boolean zlPyDfl(String route, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(route, "route");
        return qCP0O(route, z10, z11) && jAM6dcNA();
    }

    public final Bundle k1RnCK1W() {
        Pair[] pairArr;
        Bundle bundleAXYSYCVY;
        Pair[] pairArr2;
        Pair[] pairArr3;
        Pair[] pairArr4;
        Pair[] pairArr5;
        ArrayList arrayList = new ArrayList();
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
        Bundle bundleAXYSYCVY2 = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY2);
        for (Map.Entry entry2 : this.oyaOvpOs.ivfTYNl().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleUTIfLNK0 = ((HUwff) entry2.getValue()).uTIfLNK0();
            if (bundleUTIfLNK0 != null) {
                arrayList.add(str);
                sw8h7mi.Lx1jI.uYRSwDm(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY2), str, bundleUTIfLNK0);
            }
        }
        if (arrayList.isEmpty()) {
            bundleAXYSYCVY = null;
        } else {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr5 = new Pair[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry3 : mapEmptyMap2.entrySet()) {
                    arrayList3.add(TuplesKt.to((String) entry3.getKey(), entry3.getValue()));
                }
                pairArr5 = (Pair[]) arrayList3.toArray(new Pair[0]);
            }
            bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr5, pairArr5.length));
            Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            sw8h7mi.Lx1jI.jAM6dcNA(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY2), "android-support-nav:controller:navigatorState:names", arrayList);
            sw8h7mi.Lx1jI.uYRSwDm(bundleEszJ2B0a, "android-support-nav:controller:navigatorState", bundleAXYSYCVY2);
        }
        if (!this.osx7Pl0E.isEmpty()) {
            if (bundleAXYSYCVY == null) {
                Map mapEmptyMap3 = MapsKt.emptyMap();
                if (mapEmptyMap3.isEmpty()) {
                    pairArr4 = new Pair[0];
                } else {
                    ArrayList arrayList4 = new ArrayList(mapEmptyMap3.size());
                    for (Map.Entry entry4 : mapEmptyMap3.entrySet()) {
                        arrayList4.add(TuplesKt.to((String) entry4.getKey(), entry4.getValue()));
                    }
                    pairArr4 = (Pair[]) arrayList4.toArray(new Pair[0]);
                }
                bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr4, pairArr4.length));
                sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<E> it2 = this.osx7Pl0E.iterator();
            while (it2.hasNext()) {
                arrayList5.add(new u7rjw8k1.RkdvoZ((u7rjw8k1.LksRT6) it2.next()).osx7Pl0E());
            }
            sw8h7mi.Lx1jI.yxejkub(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), "android-support-nav:controller:backStack", arrayList5);
        }
        if (!this.uTIfLNK0.isEmpty()) {
            if (bundleAXYSYCVY == null) {
                Map mapEmptyMap4 = MapsKt.emptyMap();
                if (mapEmptyMap4.isEmpty()) {
                    pairArr3 = new Pair[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(mapEmptyMap4.size());
                    for (Map.Entry entry5 : mapEmptyMap4.entrySet()) {
                        arrayList6.add(TuplesKt.to((String) entry5.getKey(), entry5.getValue()));
                    }
                    pairArr3 = (Pair[]) arrayList6.toArray(new Pair[0]);
                }
                bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr3, pairArr3.length));
                sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            }
            int[] iArr = new int[this.uTIfLNK0.size()];
            ArrayList arrayList7 = new ArrayList();
            int i10 = 0;
            for (Map.Entry entry6 : this.uTIfLNK0.entrySet()) {
                int iIntValue = ((Number) entry6.getKey()).intValue();
                String str2 = (String) entry6.getValue();
                int i11 = i10 + 1;
                iArr[i10] = iIntValue;
                if (str2 == null) {
                    str2 = "";
                }
                arrayList7.add(str2);
                i10 = i11;
            }
            Bundle bundleEszJ2B0a2 = sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            sw8h7mi.Lx1jI.oZ7qYn(bundleEszJ2B0a2, "android-support-nav:controller:backStackDestIds", iArr);
            sw8h7mi.Lx1jI.jAM6dcNA(bundleEszJ2B0a2, lqJkkIVotwJU.YGQRJEwBQWmsx, arrayList7);
        }
        if (!this.uYRSwDm.isEmpty()) {
            if (bundleAXYSYCVY == null) {
                Map mapEmptyMap5 = MapsKt.emptyMap();
                if (mapEmptyMap5.isEmpty()) {
                    pairArr2 = new Pair[0];
                } else {
                    ArrayList arrayList8 = new ArrayList(mapEmptyMap5.size());
                    for (Map.Entry entry7 : mapEmptyMap5.entrySet()) {
                        arrayList8.add(TuplesKt.to((String) entry7.getKey(), entry7.getValue()));
                    }
                    pairArr2 = (Pair[]) arrayList8.toArray(new Pair[0]);
                }
                bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Map.Entry entry8 : this.uYRSwDm.entrySet()) {
                String str3 = (String) entry8.getKey();
                ArrayDeque arrayDeque = (ArrayDeque) entry8.getValue();
                arrayList9.add(str3);
                ArrayList arrayList10 = new ArrayList();
                Iterator<E> it3 = arrayDeque.iterator();
                while (it3.hasNext()) {
                    arrayList10.add(((u7rjw8k1.RkdvoZ) it3.next()).osx7Pl0E());
                }
                sw8h7mi.Lx1jI.yxejkub(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), "android-support-nav:controller:backStackStates:" + str3, arrayList10);
            }
            sw8h7mi.Lx1jI.jAM6dcNA(sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY), "android-support-nav:controller:backStackStates", arrayList9);
        }
        return bundleAXYSYCVY;
    }
}
