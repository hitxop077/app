package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class QLaNltKD extends YcaGN {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Transition.EpicenterCallback {
        public final /* synthetic */ Rect eszJ2B0a;

        public MY3jR(Rect rect) {
            this.eszJ2B0a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends Transition.EpicenterCallback {
        public final /* synthetic */ Rect eszJ2B0a;

        public N1vNRFSd(Rect rect) {
            this.eszJ2B0a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.eszJ2B0a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.eszJ2B0a;
        }
    }

    public static boolean wtGiK9b(Transition transition) {
        return (YcaGN.q1ORKN(transition.getTargetIds()) && YcaGN.q1ORKN(transition.getTargetNames()) && YcaGN.q1ORKN(transition.getTargetTypes())) ? false : true;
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
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                aXYSYCVY(transitionSet.getTransitionAt(i10), arrayList);
                i10++;
            }
            return;
        }
        if (wtGiK9b(transition) || !YcaGN.q1ORKN(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.addTarget((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void bsO5Vo(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            qLLw0g(view, rect);
            ((Transition) obj).setEpicenterCallback(new MY3jR(rect));
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean dUI84(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.YcaGN
    public void eTQUrp(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            jdF33N(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void eszJ2B0a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void ivfTYNl(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.YcaGN
    public void jAM6dcNA(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new AAnYcst(view, arrayList));
    }

    public void jdF33N(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                jdF33N(transitionSet.getTransitionAt(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (wtGiK9b(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size) {
            transition.addTarget((View) arrayList2.get(i10));
            i10++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public void mK94T(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            YcaGN.osx7Pl0E(targets, (View) arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        aXYSYCVY(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.YcaGN
    public Object mTWLV(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.YcaGN
    public void n84TFkA9(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new N1vNRFSd(rect));
        }
    }

    @Override // androidx.fragment.app.YcaGN
    public Object nyeBEo(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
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
    public void rtsRj(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).addListener(new RFQ3AA8(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.YcaGN
    public void sMxPLer(Fragment fragment, Object obj, p4g65ppv.N1vNRFSd n1vNRFSd, Runnable runnable) {
        ((Transition) obj).addListener(new LNd998w(runnable));
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean uTIfLNK0() {
        FragmentManager.sxIF4R1(4);
        return false;
    }

    @Override // androidx.fragment.app.YcaGN
    public boolean uYRSwDm(Object obj) {
        if (!FragmentManager.sxIF4R1(2)) {
            return false;
        }
        Objects.toString(obj);
        return false;
    }

    @Override // androidx.fragment.app.YcaGN
    public Object yxejkub(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Transition.TransitionListener {
        public final /* synthetic */ ArrayList aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view, ArrayList arrayList) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.eszJ2B0a.setVisibility(8);
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.aXYSYCVY.get(i10)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Transition.TransitionListener {
        public final /* synthetic */ Runnable eszJ2B0a;

        public LNd998w(Runnable runnable) {
            this.eszJ2B0a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.eszJ2B0a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Transition.TransitionListener {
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

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.eszJ2B0a;
            if (obj != null) {
                QLaNltKD.this.jdF33N(obj, this.aXYSYCVY, null);
            }
            Object obj2 = this.eLbhX59K;
            if (obj2 != null) {
                QLaNltKD.this.jdF33N(obj2, this.zDWsfFRp, null);
            }
            Object obj3 = this.ivfTYNl;
            if (obj3 != null) {
                QLaNltKD.this.jdF33N(obj3, this.osx7Pl0E, null);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }
}
