package androidx.transition;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import k09j3zn.PGzD6265;
import k09j3zn.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static Transition eszJ2B0a = new AutoTransition();
    public static ThreadLocal aXYSYCVY = new ThreadLocal();
    public static ArrayList eLbhX59K = new ArrayList();

    public static void aXYSYCVY(ViewGroup viewGroup, Transition transition) {
        if (eLbhX59K.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        eLbhX59K.add(viewGroup);
        if (transition == null) {
            transition = eszJ2B0a;
        }
        Transition transitionClone = transition.clone();
        rjljd6i(viewGroup, transitionClone);
        VI3TfJlk.osx7Pl0E(viewGroup, null);
        oZ7qYn(viewGroup, transitionClone);
    }

    public static void dUI84(VI3TfJlk vI3TfJlk, Transition transition) {
        eLbhX59K(vI3TfJlk, transition);
    }

    public static void eLbhX59K(VI3TfJlk vI3TfJlk, Transition transition) {
        ViewGroup viewGroupZDWsfFRp = vI3TfJlk.zDWsfFRp();
        if (eLbhX59K.contains(viewGroupZDWsfFRp)) {
            return;
        }
        VI3TfJlk vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(viewGroupZDWsfFRp);
        if (transition == null) {
            if (vI3TfJlkELbhX59K != null) {
                vI3TfJlkELbhX59K.aXYSYCVY();
            }
            vI3TfJlk.eszJ2B0a();
            return;
        }
        eLbhX59K.add(viewGroupZDWsfFRp);
        Transition transitionClone = transition.clone();
        if (vI3TfJlkELbhX59K != null && vI3TfJlkELbhX59K.ivfTYNl()) {
            transitionClone.sgCXktTD(true);
        }
        rjljd6i(viewGroupZDWsfFRp, transitionClone);
        vI3TfJlk.eszJ2B0a();
        oZ7qYn(viewGroupZDWsfFRp, transitionClone);
    }

    public static void eszJ2B0a(ViewGroup viewGroup) {
        aXYSYCVY(viewGroup, null);
    }

    public static androidx.collection.MY3jR ivfTYNl() {
        androidx.collection.MY3jR mY3jR;
        WeakReference weakReference = (WeakReference) aXYSYCVY.get();
        if (weakReference != null && (mY3jR = (androidx.collection.MY3jR) weakReference.get()) != null) {
            return mY3jR;
        }
        androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
        aXYSYCVY.set(new WeakReference(mY3jR2));
        return mY3jR2;
    }

    public static void oZ7qYn(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        MY3jR mY3jR = new MY3jR(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(mY3jR);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(mY3jR);
    }

    public static void osx7Pl0E(VI3TfJlk vI3TfJlk) {
        eLbhX59K(vI3TfJlk, eszJ2B0a);
    }

    public static void rjljd6i(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) ivfTYNl().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Transition) it2.next()).pGHyP(viewGroup);
            }
        }
        if (transition != null) {
            transition.oyaOvpOs(viewGroup, true);
        }
        VI3TfJlk vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(viewGroup);
        if (vI3TfJlkELbhX59K != null) {
            vI3TfJlkELbhX59K.aXYSYCVY();
        }
    }

    public static PGzD6265 zDWsfFRp(ViewGroup viewGroup, Transition transition) {
        if (eLbhX59K.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!transition.dhljW()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        eLbhX59K.add(viewGroup);
        Transition transitionClone = transition.clone();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.xAepMXB(transitionClone);
        rjljd6i(viewGroup, transitionSet);
        VI3TfJlk.osx7Pl0E(viewGroup, null);
        oZ7qYn(viewGroup, transitionSet);
        viewGroup.invalidate();
        return transitionSet.eImdmIyv();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public Transition njNibPNp;
        public ViewGroup vo5p9AUA;

        /* JADX INFO: renamed from: androidx.transition.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0718MY3jR extends AAnYcst {
            public final /* synthetic */ androidx.collection.MY3jR eszJ2B0a;

            public C0718MY3jR(androidx.collection.MY3jR mY3jR) {
                this.eszJ2B0a = mY3jR;
            }

            @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
            public void rjljd6i(Transition transition) {
                ((ArrayList) this.eszJ2B0a.get(MY3jR.this.vo5p9AUA)).remove(transition);
                transition.asrpyB(this);
            }
        }

        public MY3jR(Transition transition, ViewGroup viewGroup) {
            this.njNibPNp = transition;
            this.vo5p9AUA = viewGroup;
        }

        public final void eszJ2B0a() {
            this.vo5p9AUA.getViewTreeObserver().removeOnPreDrawListener(this);
            this.vo5p9AUA.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            eszJ2B0a();
            if (!RFQ3AA8.eLbhX59K.remove(this.vo5p9AUA)) {
                return true;
            }
            androidx.collection.MY3jR mY3jRIvfTYNl = RFQ3AA8.ivfTYNl();
            ArrayList arrayList = (ArrayList) mY3jRIvfTYNl.get(this.vo5p9AUA);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                mY3jRIvfTYNl.put(this.vo5p9AUA, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.njNibPNp);
            this.njNibPNp.eLbhX59K(new C0718MY3jR(mY3jRIvfTYNl));
            this.njNibPNp.oyaOvpOs(this.vo5p9AUA, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).pIeOLUO0(this.vo5p9AUA);
                }
            }
            this.njNibPNp.zgyCN88q(this.vo5p9AUA);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            eszJ2B0a();
            RFQ3AA8.eLbhX59K.remove(this.vo5p9AUA);
            ArrayList arrayList = (ArrayList) RFQ3AA8.ivfTYNl().get(this.vo5p9AUA);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).pIeOLUO0(this.vo5p9AUA);
                }
            }
            this.njNibPNp.n84TFkA9(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
