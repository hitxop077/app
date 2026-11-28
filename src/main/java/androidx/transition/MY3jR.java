package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.YcaGN;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import k09j3zn.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends YcaGN {

    /* JADX INFO: renamed from: androidx.transition.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0717MY3jR extends Transition.XbU7b {
        public final /* synthetic */ Rect eszJ2B0a;

        public C0717MY3jR(Rect rect) {
            this.eszJ2B0a = rect;
        }

        @Override // androidx.transition.Transition.XbU7b
        public Rect eszJ2B0a(Transition transition) {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends Transition.XbU7b {
        public final /* synthetic */ Rect eszJ2B0a;

        public N1vNRFSd(Rect rect) {
            this.eszJ2B0a = rect;
        }

        @Override // androidx.transition.Transition.XbU7b
        public Rect eszJ2B0a(Transition transition) {
            Rect rect = this.eszJ2B0a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.transition.AAnYcst {
        public final /* synthetic */ ArrayList aXYSYCVY;
        public final /* synthetic */ Object eLbhX59K;
        public final /* synthetic */ Object eszJ2B0a;
        public final /* synthetic */ Object ivfTYNl;
        public final /* synthetic */ ArrayList osx7Pl0E;
        public final /* synthetic */ ArrayList zDWsfFRp;

        public RFQ3AA8(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = arrayList;
            this.eLbhX59K = obj2;
            this.zDWsfFRp = arrayList2;
            this.ivfTYNl = obj3;
            this.osx7Pl0E = arrayList3;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
            Object obj = this.eszJ2B0a;
            if (obj != null) {
                MY3jR.this.gA0EO(obj, this.aXYSYCVY, null);
            }
            Object obj2 = this.eLbhX59K;
            if (obj2 != null) {
                MY3jR.this.gA0EO(obj2, this.zDWsfFRp, null);
            }
            Object obj3 = this.ivfTYNl;
            if (obj3 != null) {
                MY3jR.this.gA0EO(obj3, this.osx7Pl0E, null);
            }
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            transition.asrpyB(this);
        }
    }

    public static boolean jdF33N(Transition transition) {
        return (YcaGN.q1ORKN(transition.gOqrBax()) && YcaGN.q1ORKN(transition.bzHsCEa()) && YcaGN.q1ORKN(transition.jNLC3lHE())) ? false : true;
    }

    public static /* synthetic */ void wtGiK9b(Runnable runnable, Transition transition, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            transition.cancel();
            runnable2.run();
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void aXYSYCVY(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iHFmLjv = transitionSet.hFmLjv();
            while (i10 < iHFmLjv) {
                aXYSYCVY(transitionSet.sxIF4R1(i10), arrayList);
                i10++;
            }
            return;
        }
        if (jdF33N(transition) || !YcaGN.q1ORKN(transition.kOOHmYh())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.ivfTYNl((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void bsO5Vo(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            qLLw0g(view, rect);
            ((Transition) obj).rE2D9ww(new C0717MY3jR(rect));
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void c1pvtY(Fragment fragment, Object obj, p4g65ppv.N1vNRFSd n1vNRFSd, final Runnable runnable, final Runnable runnable2) {
        final Transition transition = (Transition) obj;
        n1vNRFSd.eLbhX59K(new p4g65ppv.N1vNRFSd.MY3jR() { // from class: k09j3zn.LNd998w
            @Override // p4g65ppv.N1vNRFSd.MY3jR
            public final void onCancel() {
                androidx.transition.MY3jR.wtGiK9b(runnable, transition, runnable2);
            }
        });
        transition.eLbhX59K(new LNd998w(runnable2));
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean dUI84(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.YcaGN
    public void eLbhX59K(Object obj) {
        ((PGzD6265) obj).zDWsfFRp();
    }

    @Override // androidx.fragment.app.YcaGN
    public void eTQUrp(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.kOOHmYh().clear();
            transitionSet.kOOHmYh().addAll(arrayList2);
            gA0EO(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void eszJ2B0a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).ivfTYNl(view);
        }
    }

    public void gA0EO(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iHFmLjv = transitionSet.hFmLjv();
            while (i10 < iHFmLjv) {
                gA0EO(transitionSet.sxIF4R1(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (jdF33N(transition)) {
            return;
        }
        List listKOOHmYh = transition.kOOHmYh();
        if (listKOOHmYh.size() == arrayList.size() && listKOOHmYh.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                transition.ivfTYNl((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.k1RnCK1W((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void ivfTYNl(ViewGroup viewGroup, Object obj) {
        androidx.transition.RFQ3AA8.aXYSYCVY(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.YcaGN
    public void jAM6dcNA(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).eLbhX59K(new AAnYcst(view, arrayList));
    }

    @Override // androidx.fragment.app.YcaGN
    public void mK94T(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List listKOOHmYh = transitionSet.kOOHmYh();
        listKOOHmYh.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            YcaGN.osx7Pl0E(listKOOHmYh, (View) arrayList.get(i10));
        }
        listKOOHmYh.add(view);
        arrayList.add(view);
        aXYSYCVY(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.YcaGN
    public Object mTWLV(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.xAepMXB((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.xAepMXB((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.xAepMXB((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.YcaGN
    public void n84TFkA9(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).rE2D9ww(new N1vNRFSd(rect));
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public Object nyeBEo(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.xAepMXB((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.YcaGN
    public Object oZ7qYn(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.YcaGN
    public void oyaOvpOs(Object obj, float f10) {
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        if (pGzD6265.eszJ2B0a()) {
            long jELbhX59K = (long) (f10 * pGzD6265.eLbhX59K());
            if (jELbhX59K == 0) {
                jELbhX59K = 1;
            }
            if (jELbhX59K == pGzD6265.eLbhX59K()) {
                jELbhX59K = pGzD6265.eLbhX59K() - 1;
            }
            pGzD6265.dUI84(jELbhX59K);
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void rtsRj(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).eLbhX59K(new RFQ3AA8(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.YcaGN
    public void sMxPLer(Fragment fragment, Object obj, p4g65ppv.N1vNRFSd n1vNRFSd, Runnable runnable) {
        c1pvtY(fragment, obj, n1vNRFSd, null, runnable);
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean uTIfLNK0() {
        return true;
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean uYRSwDm(Object obj) {
        boolean zDhljW = ((Transition) obj).dhljW();
        if (!zDhljW) {
            Objects.toString(obj);
        }
        return zDhljW;
    }

    @Override // androidx.fragment.app.YcaGN
    public Object yxejkub(Object obj, Object obj2, Object obj3) {
        Transition transitionIxFdeR = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (transitionIxFdeR != null && transition != null) {
            transitionIxFdeR = new TransitionSet().xAepMXB(transitionIxFdeR).xAepMXB(transition).ixFdeR(1);
        } else if (transitionIxFdeR == null) {
            transitionIxFdeR = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return transitionIxFdeR;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transitionIxFdeR != null) {
            transitionSet.xAepMXB(transitionIxFdeR);
        }
        transitionSet.xAepMXB(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.YcaGN
    public void zDWsfFRp(Object obj, Runnable runnable) {
        ((PGzD6265) obj).qLLw0g(runnable);
    }

    @Override // androidx.fragment.app.YcaGN
    public Object zPJpxWz(ViewGroup viewGroup, Object obj) {
        return androidx.transition.RFQ3AA8.zDWsfFRp(viewGroup, (Transition) obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Transition.HicDZW {
        public final /* synthetic */ ArrayList aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view, ArrayList arrayList) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = arrayList;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
            transition.asrpyB(this);
            transition.eLbhX59K(this);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            transition.asrpyB(this);
            this.eszJ2B0a.setVisibility(8);
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.aXYSYCVY.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Transition.HicDZW {
        public final /* synthetic */ Runnable eszJ2B0a;

        public LNd998w(Runnable runnable) {
            this.eszJ2B0a = runnable;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            this.eszJ2B0a.run();
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
        }
    }
}
