package androidx.fragment.app;

import Jk.lHPv.dmEsJK;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ZTkvew3 {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final ViewGroup eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public final boolean eszJ2B0a;

        public boolean aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final void dUI84(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.aXYSYCVY) {
                osx7Pl0E(container);
            }
            this.aXYSYCVY = true;
        }

        public abstract void eLbhX59K(ViewGroup viewGroup);

        public final void eszJ2B0a(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.eLbhX59K) {
                eLbhX59K(container);
            }
            this.eLbhX59K = true;
        }

        public void ivfTYNl(androidx.activity.AAnYcst backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void osx7Pl0E(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public abstract void zDWsfFRp(ViewGroup viewGroup);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class LNd998w {
        public MY3jR aXYSYCVY;
        public boolean dUI84;
        public final Fragment eLbhX59K;
        public AAnYcst eszJ2B0a;
        public boolean ivfTYNl;
        public boolean oZ7qYn;
        public boolean osx7Pl0E;
        public final List qLLw0g;
        public boolean rjljd6i;
        public final List zDWsfFRp;
        public final List zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        public enum AAnYcst {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static final MY3jR Companion = new MY3jR(null);

            /* JADX INFO: renamed from: androidx.fragment.app.ZTkvew3$LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0602AAnYcst {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[AAnYcst.values().length];
                    try {
                        iArr[AAnYcst.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AAnYcst.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AAnYcst.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AAnYcst.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR {
                public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final AAnYcst aXYSYCVY(int i10) {
                    if (i10 == 0) {
                        return AAnYcst.VISIBLE;
                    }
                    if (i10 == 4) {
                        return AAnYcst.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return AAnYcst.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                public final AAnYcst eszJ2B0a(View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? AAnYcst.INVISIBLE : aXYSYCVY(view.getVisibility());
                }

                public MY3jR() {
                }
            }

            @JvmStatic
            public static final AAnYcst from(int i10) {
                return Companion.aXYSYCVY(i10);
            }

            public final void applyState(View view, ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                FragmentManager.sxIF4R1(2);
                int i10 = C0602AAnYcst.eszJ2B0a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.sxIF4R1(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(view);
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.sxIF4R1(2)) {
                            view.toString();
                            Objects.toString(container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class RFQ3AA8 {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MY3jR.values().length];
                try {
                    iArr[MY3jR.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MY3jR.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MY3jR.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public LNd998w(AAnYcst finalState, MY3jR lifecycleImpact, Fragment fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.eszJ2B0a = finalState;
            this.aXYSYCVY = lifecycleImpact;
            this.eLbhX59K = fragment;
            this.zDWsfFRp = new ArrayList();
            this.rjljd6i = true;
            ArrayList arrayList = new ArrayList();
            this.zPJpxWz = arrayList;
            this.qLLw0g = arrayList;
        }

        public final void aXYSYCVY(AAnYcst effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.zPJpxWz.add(effect);
        }

        public final AAnYcst dUI84() {
            return this.eszJ2B0a;
        }

        public final void eLbhX59K(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.oZ7qYn = false;
            if (this.ivfTYNl) {
                return;
            }
            this.ivfTYNl = true;
            if (this.zPJpxWz.isEmpty()) {
                zDWsfFRp();
                return;
            }
            Iterator it2 = CollectionsKt.toList(this.qLLw0g).iterator();
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).eszJ2B0a(container);
            }
        }

        public final void eszJ2B0a(Runnable listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.zDWsfFRp.add(listener);
        }

        public final void ivfTYNl(AAnYcst effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (this.zPJpxWz.remove(effect) && this.zPJpxWz.isEmpty()) {
                zDWsfFRp();
            }
        }

        public final void jAM6dcNA(boolean z10) {
            this.dUI84 = z10;
        }

        public void mTWLV() {
            this.oZ7qYn = true;
        }

        public final Fragment oZ7qYn() {
            return this.eLbhX59K;
        }

        public final List osx7Pl0E() {
            return this.qLLw0g;
        }

        public final boolean q1ORKN() {
            return this.osx7Pl0E;
        }

        public final boolean qLLw0g() {
            return this.ivfTYNl;
        }

        public final void rJCQt16(boolean z10) {
            this.rjljd6i = z10;
        }

        public final MY3jR rjljd6i() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.eszJ2B0a + " lifecycleImpact = " + this.aXYSYCVY + " fragment = " + this.eLbhX59K + '}';
        }

        public final boolean uTIfLNK0() {
            return this.dUI84;
        }

        public final boolean uYRSwDm() {
            return this.oZ7qYn;
        }

        public final void yxejkub(AAnYcst finalState, MY3jR lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i10 = RFQ3AA8.eszJ2B0a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.eszJ2B0a == AAnYcst.REMOVED) {
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(this.eLbhX59K);
                        Objects.toString(this.aXYSYCVY);
                    }
                    this.eszJ2B0a = AAnYcst.VISIBLE;
                    this.aXYSYCVY = MY3jR.ADDING;
                    this.rjljd6i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.eLbhX59K);
                    Objects.toString(this.eszJ2B0a);
                    Objects.toString(this.aXYSYCVY);
                }
                this.eszJ2B0a = AAnYcst.REMOVED;
                this.aXYSYCVY = MY3jR.REMOVING;
                this.rjljd6i = true;
                return;
            }
            if (i10 == 3 && this.eszJ2B0a != AAnYcst.REMOVED) {
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.eLbhX59K);
                    Objects.toString(this.eszJ2B0a);
                    Objects.toString(finalState);
                }
                this.eszJ2B0a = finalState;
            }
        }

        public void zDWsfFRp() {
            this.oZ7qYn = false;
            if (this.osx7Pl0E) {
                return;
            }
            if (FragmentManager.sxIF4R1(2)) {
                toString();
            }
            this.osx7Pl0E = true;
            Iterator it2 = this.zDWsfFRp.iterator();
            while (it2.hasNext()) {
                ((Runnable) it2.next()).run();
            }
        }

        public final boolean zPJpxWz() {
            return this.rjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZTkvew3 aXYSYCVY(ViewGroup container, ZQB7k factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            int i10 = nzq191.AAnYcst.special_effects_controller_view_tag;
            Object tag = container.getTag(i10);
            if (tag instanceof ZTkvew3) {
                return (ZTkvew3) tag;
            }
            ZTkvew3 zTkvew3EszJ2B0a = factory.eszJ2B0a(container);
            Intrinsics.checkNotNullExpressionValue(zTkvew3EszJ2B0a, "factory.createController(container)");
            container.setTag(i10, zTkvew3EszJ2B0a);
            return zTkvew3EszJ2B0a;
        }

        public final ZTkvew3 eszJ2B0a(ViewGroup container, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            ZQB7k zQB7kCSo0B = fragmentManager.cSo0B();
            Intrinsics.checkNotNullExpressionValue(zQB7kCSo0B, "fragmentManager.specialEffectsControllerFactory");
            return aXYSYCVY(container, zQB7kCSo0B);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.MY3jR.values().length];
            try {
                iArr[LNd998w.MY3jR.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class RFQ3AA8 extends LNd998w {
        public final I1KGSb0S q1ORKN;

        /* JADX WARN: Illegal instructions before constructor call */
        public RFQ3AA8(LNd998w.AAnYcst finalState, LNd998w.MY3jR lifecycleImpact, I1KGSb0S fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentQLLw0g = fragmentStateManager.qLLw0g();
            Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentQLLw0g);
            this.q1ORKN = fragmentStateManager;
        }

        @Override // androidx.fragment.app.ZTkvew3.LNd998w
        public void mTWLV() {
            if (uYRSwDm()) {
                return;
            }
            super.mTWLV();
            if (rjljd6i() != LNd998w.MY3jR.ADDING) {
                if (rjljd6i() == LNd998w.MY3jR.REMOVING) {
                    Fragment fragmentQLLw0g = this.q1ORKN.qLLw0g();
                    Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentQLLw0g.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragmentQLLw0g.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentQLLw0g2 = this.q1ORKN.qLLw0g();
            Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentQLLw0g2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentQLLw0g2.setFocusedView(viewFindFocus);
                if (FragmentManager.sxIF4R1(2)) {
                    viewFindFocus.toString();
                    fragmentQLLw0g2.toString();
                }
            }
            View viewRequireView2 = oZ7qYn().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                if (FragmentManager.sxIF4R1(2)) {
                    fragmentQLLw0g2.toString();
                    viewRequireView2.toString();
                }
                this.q1ORKN.aXYSYCVY();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                if (FragmentManager.sxIF4R1(2)) {
                    viewRequireView2.toString();
                }
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentQLLw0g2.getPostOnViewCreatedAlpha());
            if (FragmentManager.sxIF4R1(2)) {
                fragmentQLLw0g2.getPostOnViewCreatedAlpha();
            }
        }

        @Override // androidx.fragment.app.ZTkvew3.LNd998w
        public void zDWsfFRp() {
            super.zDWsfFRp();
            oZ7qYn().mTransitioning = false;
            this.q1ORKN.uTIfLNK0();
        }
    }

    public ZTkvew3(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.eszJ2B0a = container;
        this.aXYSYCVY = new ArrayList();
        this.eLbhX59K = new ArrayList();
    }

    public static final ZTkvew3 bsO5Vo(ViewGroup viewGroup, ZQB7k zQB7k) {
        return dUI84.aXYSYCVY(viewGroup, zQB7k);
    }

    public static final ZTkvew3 n84TFkA9(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return dUI84.eszJ2B0a(viewGroup, fragmentManager);
    }

    public static final void rjljd6i(ZTkvew3 this$0, RFQ3AA8 operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.aXYSYCVY.remove(operation);
        this$0.eLbhX59K.remove(operation);
    }

    public final boolean c1pvtY(List list) {
        Iterator it2 = list.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            if (!((LNd998w) it2.next()).oZ7qYn().mTransitioning) {
                z10 = false;
            }
        }
        return z10;
    }

    public final void dUI84(LNd998w.AAnYcst aAnYcst, LNd998w.MY3jR mY3jR, I1KGSb0S i1KGSb0S) {
        synchronized (this.aXYSYCVY) {
            try {
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g, "fragmentStateManager.fragment");
                LNd998w lNd998wYxejkub = yxejkub(fragmentQLLw0g);
                if (lNd998wYxejkub == null) {
                    if (i1KGSb0S.qLLw0g().mTransitioning || i1KGSb0S.qLLw0g().mRemoving) {
                        Fragment fragmentQLLw0g2 = i1KGSb0S.qLLw0g();
                        Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g2, "fragmentStateManager.fragment");
                        lNd998wYxejkub = mTWLV(fragmentQLLw0g2);
                    } else {
                        lNd998wYxejkub = null;
                    }
                }
                if (lNd998wYxejkub != null) {
                    lNd998wYxejkub.yxejkub(aAnYcst, mY3jR);
                    return;
                }
                final RFQ3AA8 rfq3aa8 = new RFQ3AA8(aAnYcst, mY3jR, i1KGSb0S);
                this.aXYSYCVY.add(rfq3aa8);
                rfq3aa8.eszJ2B0a(new Runnable() { // from class: androidx.fragment.app.Kuh1mAB7
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZTkvew3.oZ7qYn(this.njNibPNp, rfq3aa8);
                    }
                });
                rfq3aa8.eszJ2B0a(new Runnable() { // from class: androidx.fragment.app.ECK8f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZTkvew3.rjljd6i(this.njNibPNp, rfq3aa8);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean eImdmIyv() {
        return !this.aXYSYCVY.isEmpty();
    }

    public final void eLbhX59K(LNd998w operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.zPJpxWz()) {
            LNd998w.AAnYcst aAnYcstDUI84 = operation.dUI84();
            View viewRequireView = operation.oZ7qYn().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "operation.fragment.requireView()");
            aAnYcstDUI84.applyState(viewRequireView, this.eszJ2B0a);
            operation.rJCQt16(false);
        }
    }

    public final void eTQUrp(androidx.activity.AAnYcst backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        if (FragmentManager.sxIF4R1(2)) {
            backEvent.eszJ2B0a();
        }
        List list = this.eLbhX59K;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((LNd998w) it2.next()).osx7Pl0E());
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AAnYcst) list2.get(i10)).ivfTYNl(backEvent, this.eszJ2B0a);
        }
    }

    public void ivfTYNl(List operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = operations.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((LNd998w) it2.next()).osx7Pl0E());
        }
        List list = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AAnYcst) list.get(i10)).zDWsfFRp(this.eszJ2B0a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            eLbhX59K((LNd998w) operations.get(i11));
        }
        List list2 = CollectionsKt.toList(operations);
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            LNd998w lNd998w = (LNd998w) list2.get(i12);
            if (lNd998w.osx7Pl0E().isEmpty()) {
                lNd998w.zDWsfFRp();
            }
        }
    }

    public final void jAM6dcNA() {
        if (this.osx7Pl0E) {
            FragmentManager.sxIF4R1(2);
            this.osx7Pl0E = false;
            uYRSwDm();
        }
    }

    public final void jdF33N(boolean z10) {
        this.ivfTYNl = z10;
    }

    public final void mK94T() {
        Object objPrevious;
        synchronized (this.aXYSYCVY) {
            try {
                wtGiK9b();
                List list = this.aXYSYCVY;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    LNd998w lNd998w = (LNd998w) objPrevious;
                    LNd998w.AAnYcst.MY3jR mY3jR = LNd998w.AAnYcst.Companion;
                    View view = lNd998w.oZ7qYn().mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    LNd998w.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(view);
                    LNd998w.AAnYcst aAnYcstDUI84 = lNd998w.dUI84();
                    LNd998w.AAnYcst aAnYcst = LNd998w.AAnYcst.VISIBLE;
                    if (aAnYcstDUI84 == aAnYcst && aAnYcstEszJ2B0a != aAnYcst) {
                        break;
                    }
                }
                LNd998w lNd998w2 = (LNd998w) objPrevious;
                Fragment fragmentOZ7qYn = lNd998w2 != null ? lNd998w2.oZ7qYn() : null;
                this.osx7Pl0E = fragmentOZ7qYn != null ? fragmentOZ7qYn.isPostponed() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final LNd998w mTWLV(Fragment fragment) {
        Object next;
        Iterator it2 = this.eLbhX59K.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            LNd998w lNd998w = (LNd998w) next;
            if (Intrinsics.areEqual(lNd998w.oZ7qYn(), fragment) && !lNd998w.qLLw0g()) {
                return (LNd998w) next;
            }
        }
        next = null;
        return (LNd998w) next;
    }

    public final void nyeBEo(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((LNd998w) list.get(i10)).mTWLV();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((LNd998w) it2.next()).osx7Pl0E());
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((AAnYcst) list2.get(i11)).dUI84(this.eszJ2B0a);
        }
    }

    public final void osx7Pl0E() {
        FragmentManager.sxIF4R1(3);
        nyeBEo(this.eLbhX59K);
        ivfTYNl(this.eLbhX59K);
    }

    public final ViewGroup oyaOvpOs() {
        return this.eszJ2B0a;
    }

    public final void q1ORKN(I1KGSb0S fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(fragmentStateManager.qLLw0g());
        }
        dUI84(LNd998w.AAnYcst.REMOVED, LNd998w.MY3jR.REMOVING, fragmentStateManager);
    }

    public final void qLLw0g(I1KGSb0S fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(fragmentStateManager.qLLw0g());
        }
        dUI84(LNd998w.AAnYcst.GONE, LNd998w.MY3jR.NONE, fragmentStateManager);
    }

    public final void rJCQt16() {
        FragmentManager.sxIF4R1(2);
        boolean zIsAttachedToWindow = this.eszJ2B0a.isAttachedToWindow();
        synchronized (this.aXYSYCVY) {
            try {
                wtGiK9b();
                nyeBEo(this.aXYSYCVY);
                List<LNd998w> mutableList = CollectionsKt.toMutableList((Collection) this.eLbhX59K);
                Iterator it2 = mutableList.iterator();
                while (it2.hasNext()) {
                    ((LNd998w) it2.next()).jAM6dcNA(false);
                }
                for (LNd998w lNd998w : mutableList) {
                    if (FragmentManager.sxIF4R1(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.eszJ2B0a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(lNd998w);
                    }
                    lNd998w.eLbhX59K(this.eszJ2B0a);
                }
                List<LNd998w> mutableList2 = CollectionsKt.toMutableList((Collection) this.aXYSYCVY);
                Iterator it3 = mutableList2.iterator();
                while (it3.hasNext()) {
                    ((LNd998w) it3.next()).jAM6dcNA(false);
                }
                for (LNd998w lNd998w2 : mutableList2) {
                    if (FragmentManager.sxIF4R1(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Container ");
                            sb3.append(this.eszJ2B0a);
                            sb3.append(" is not attached to window. ");
                        }
                        Objects.toString(lNd998w2);
                    }
                    lNd998w2.eLbhX59K(this.eszJ2B0a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean sMxPLer(List list) {
        boolean z10;
        List list2 = list;
        Iterator it2 = list2.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                LNd998w lNd998w = (LNd998w) it2.next();
                if (!lNd998w.osx7Pl0E().isEmpty()) {
                    List listOsx7Pl0E = lNd998w.osx7Pl0E();
                    if (!(listOsx7Pl0E instanceof Collection) || !listOsx7Pl0E.isEmpty()) {
                        Iterator it3 = listOsx7Pl0E.iterator();
                        do {
                            if (!it3.hasNext()) {
                                break;
                            }
                        } while (((AAnYcst) it3.next()).aXYSYCVY());
                    } else {
                        break;
                    }
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                CollectionsKt.addAll(arrayList, ((LNd998w) it4.next()).osx7Pl0E());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void uTIfLNK0(I1KGSb0S fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(fragmentStateManager.qLLw0g());
        }
        dUI84(LNd998w.AAnYcst.VISIBLE, LNd998w.MY3jR.NONE, fragmentStateManager);
    }

    public final void uYRSwDm() {
        if (this.osx7Pl0E) {
            return;
        }
        if (!this.eszJ2B0a.isAttachedToWindow()) {
            rJCQt16();
            this.ivfTYNl = false;
            return;
        }
        synchronized (this.aXYSYCVY) {
            try {
                List<LNd998w> mutableList = CollectionsKt.toMutableList((Collection) this.eLbhX59K);
                this.eLbhX59K.clear();
                for (LNd998w lNd998w : mutableList) {
                    lNd998w.jAM6dcNA(!this.aXYSYCVY.isEmpty() && lNd998w.oZ7qYn().mTransitioning);
                }
                for (LNd998w lNd998w2 : mutableList) {
                    if (this.zDWsfFRp) {
                        if (FragmentManager.sxIF4R1(2)) {
                            Objects.toString(lNd998w2);
                        }
                        lNd998w2.zDWsfFRp();
                    } else {
                        if (FragmentManager.sxIF4R1(2)) {
                            Objects.toString(lNd998w2);
                        }
                        lNd998w2.eLbhX59K(this.eszJ2B0a);
                    }
                    this.zDWsfFRp = false;
                    if (!lNd998w2.q1ORKN()) {
                        this.eLbhX59K.add(lNd998w2);
                    }
                }
                if (!this.aXYSYCVY.isEmpty()) {
                    wtGiK9b();
                    List mutableList2 = CollectionsKt.toMutableList((Collection) this.aXYSYCVY);
                    if (mutableList2.isEmpty()) {
                        return;
                    }
                    this.aXYSYCVY.clear();
                    this.eLbhX59K.addAll(mutableList2);
                    FragmentManager.sxIF4R1(2);
                    zDWsfFRp(mutableList2, this.ivfTYNl);
                    boolean zSMxPLer = sMxPLer(mutableList2);
                    boolean zC1pvtY = c1pvtY(mutableList2);
                    this.zDWsfFRp = zC1pvtY && !zSMxPLer;
                    FragmentManager.sxIF4R1(2);
                    if (!zC1pvtY) {
                        nyeBEo(mutableList2);
                        ivfTYNl(mutableList2);
                    } else if (zSMxPLer) {
                        nyeBEo(mutableList2);
                        int size = mutableList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            eLbhX59K((LNd998w) mutableList2.get(i10));
                        }
                    }
                    this.ivfTYNl = false;
                    FragmentManager.sxIF4R1(2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void wtGiK9b() {
        for (LNd998w lNd998w : this.aXYSYCVY) {
            if (lNd998w.rjljd6i() == LNd998w.MY3jR.ADDING) {
                View viewRequireView = lNd998w.oZ7qYn().requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                lNd998w.yxejkub(LNd998w.AAnYcst.Companion.aXYSYCVY(viewRequireView.getVisibility()), LNd998w.MY3jR.NONE);
            }
        }
    }

    public final LNd998w yxejkub(Fragment fragment) {
        Object next;
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            LNd998w lNd998w = (LNd998w) next;
            if (Intrinsics.areEqual(lNd998w.oZ7qYn(), fragment) && !lNd998w.qLLw0g()) {
                return (LNd998w) next;
            }
        }
        next = null;
        return (LNd998w) next;
    }

    public abstract void zDWsfFRp(List list, boolean z10);

    public final void zPJpxWz(LNd998w.AAnYcst finalState, I1KGSb0S fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(fragmentStateManager.qLLw0g());
        }
        dUI84(finalState, LNd998w.MY3jR.ADDING, fragmentStateManager);
    }

    public static final void oZ7qYn(ZTkvew3 zTkvew3, RFQ3AA8 operation) {
        Intrinsics.checkNotNullParameter(zTkvew3, AKXHYEfN.yZOZCRfTh);
        Intrinsics.checkNotNullParameter(operation, "$operation");
        if (zTkvew3.aXYSYCVY.contains(operation)) {
            LNd998w.AAnYcst aAnYcstDUI84 = operation.dUI84();
            View view = operation.oZ7qYn().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            aAnYcstDUI84.applyState(view, zTkvew3.eszJ2B0a);
        }
    }

    public final LNd998w.MY3jR rtsRj(I1KGSb0S fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentQLLw0g = fragmentStateManager.qLLw0g();
        Intrinsics.checkNotNullExpressionValue(fragmentQLLw0g, dmEsJK.fInkEpCaH);
        LNd998w lNd998wYxejkub = yxejkub(fragmentQLLw0g);
        LNd998w.MY3jR mY3jRRjljd6i = lNd998wYxejkub != null ? lNd998wYxejkub.rjljd6i() : null;
        LNd998w lNd998wMTWLV = mTWLV(fragmentQLLw0g);
        LNd998w.MY3jR mY3jRRjljd6i2 = lNd998wMTWLV != null ? lNd998wMTWLV.rjljd6i() : null;
        int i10 = mY3jRRjljd6i == null ? -1 : N1vNRFSd.eszJ2B0a[mY3jRRjljd6i.ordinal()];
        return (i10 == -1 || i10 == 1) ? mY3jRRjljd6i2 : mY3jRRjljd6i;
    }
}
