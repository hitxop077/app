package djvjw;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static C1318RFQ3AA8 aXYSYCVY = C1318RFQ3AA8.zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: djvjw.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1318RFQ3AA8 {
        public static final MY3jR eLbhX59K = new MY3jR(null);
        public static final C1318RFQ3AA8 zDWsfFRp = new C1318RFQ3AA8(SetsKt.emptySet(), null, MapsKt.emptyMap());
        public final Map aXYSYCVY;
        public final Set eszJ2B0a;

        /* JADX INFO: renamed from: djvjw.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public C1318RFQ3AA8(Set flags, AAnYcst aAnYcst, Map allowedViolations) {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(allowedViolations, "allowedViolations");
            this.eszJ2B0a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.aXYSYCVY = linkedHashMap;
        }

        public final AAnYcst aXYSYCVY() {
            return null;
        }

        public final Map eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final Set eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static final void dUI84(Fragment fragment, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LNd998w lNd998w = new LNd998w(fragment, viewGroup);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(lNd998w);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_FRAGMENT_TAG_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), lNd998w.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, lNd998w);
        }
    }

    public static final void oZ7qYn(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        N1vNRFSd n1vNRFSd = new N1vNRFSd(fragment);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(n1vNRFSd);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_RETAIN_INSTANCE_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), n1vNRFSd.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, n1vNRFSd);
        }
    }

    public static final void osx7Pl0E(Fragment fragment, String previousFragmentId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousFragmentId, "previousFragmentId");
        djvjw.MY3jR mY3jR = new djvjw.MY3jR(fragment, previousFragmentId);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(mY3jR);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_FRAGMENT_REUSE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), mY3jR.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, mY3jR);
        }
    }

    public static final void q1ORKN(Fragment violatingFragment, Fragment targetFragment, int i10) {
        Intrinsics.checkNotNullParameter(violatingFragment, "violatingFragment");
        Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
        JQAVH jqavh = new JQAVH(violatingFragment, targetFragment, i10);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(jqavh);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(violatingFragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_TARGET_FRAGMENT_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, violatingFragment.getClass(), jqavh.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, jqavh);
        }
    }

    public static final void qLLw0g(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        HicDZW hicDZW = new HicDZW(fragment);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(hicDZW);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_RETAIN_INSTANCE_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), hicDZW.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, hicDZW);
        }
    }

    public static final void rjljd6i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        XbU7b xbU7b = new XbU7b(fragment);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(xbU7b);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_TARGET_FRAGMENT_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), xbU7b.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, xbU7b);
        }
    }

    public static final void uTIfLNK0(Fragment fragment, boolean z10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lx1jI lx1jI = new Lx1jI(fragment, z10);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(lx1jI);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_SET_USER_VISIBLE_HINT) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), lx1jI.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, lx1jI);
        }
    }

    public static final void uYRSwDm(Fragment fragment, ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        SFMiYa sFMiYa = new SFMiYa(fragment, container);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(sFMiYa);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_WRONG_FRAGMENT_CONTAINER) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), sFMiYa.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, sFMiYa);
        }
    }

    public static final void yxejkub(Fragment fragment, Fragment expectedParentFragment, int i10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
        U080F u080f = new U080F(fragment, expectedParentFragment, i10);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(u080f);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_WRONG_NESTED_HIERARCHY) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), u080f.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, u080f);
        }
    }

    public static final void zDWsfFRp(String str, VVpVRy violation) {
        Intrinsics.checkNotNullParameter(violation, "$violation");
        throw violation;
    }

    public static final void zPJpxWz(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        W7Cnq5 w7Cnq5 = new W7Cnq5(fragment);
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.ivfTYNl(w7Cnq5);
        C1318RFQ3AA8 c1318rfq3aa8AXYSYCVY = rfq3aa8.aXYSYCVY(fragment);
        if (c1318rfq3aa8AXYSYCVY.eszJ2B0a().contains(MY3jR.DETECT_TARGET_FRAGMENT_USAGE) && rfq3aa8.rJCQt16(c1318rfq3aa8AXYSYCVY, fragment.getClass(), w7Cnq5.getClass())) {
            rfq3aa8.eLbhX59K(c1318rfq3aa8AXYSYCVY, w7Cnq5);
        }
    }

    public final C1318RFQ3AA8 aXYSYCVY(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.bJd1xA() != null) {
                    C1318RFQ3AA8 c1318rfq3aa8BJd1xA = parentFragmentManager.bJd1xA();
                    Intrinsics.checkNotNull(c1318rfq3aa8BJd1xA);
                    return c1318rfq3aa8BJd1xA;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return aXYSYCVY;
    }

    public final void eLbhX59K(C1318RFQ3AA8 c1318rfq3aa8, final VVpVRy vVpVRy) {
        Fragment fragment = vVpVRy.getFragment();
        final String name = fragment.getClass().getName();
        c1318rfq3aa8.eszJ2B0a().contains(MY3jR.PENALTY_LOG);
        c1318rfq3aa8.aXYSYCVY();
        if (c1318rfq3aa8.eszJ2B0a().contains(MY3jR.PENALTY_DEATH)) {
            mTWLV(fragment, new Runnable() { // from class: djvjw.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.zDWsfFRp(name, vVpVRy);
                }
            });
        }
    }

    public final void ivfTYNl(VVpVRy vVpVRy) {
        if (FragmentManager.sxIF4R1(3)) {
            vVpVRy.getFragment().getClass();
        }
    }

    public final void mTWLV(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerOZ7qYn = fragment.getParentFragmentManager().gGesuy64().oZ7qYn();
        if (Intrinsics.areEqual(handlerOZ7qYn.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerOZ7qYn.post(runnable);
        }
    }

    public final boolean rJCQt16(C1318RFQ3AA8 c1318rfq3aa8, Class cls, Class cls2) {
        Set set = (Set) c1318rfq3aa8.eLbhX59K().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.areEqual(cls2.getSuperclass(), VVpVRy.class) || !CollectionsKt.contains(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
