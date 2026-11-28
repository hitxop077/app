package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends LksRT6 {
    public static TimeInterpolator rtsRj;
    public ArrayList oZ7qYn = new ArrayList();
    public ArrayList rjljd6i = new ArrayList();
    public ArrayList zPJpxWz = new ArrayList();
    public ArrayList qLLw0g = new ArrayList();
    public ArrayList q1ORKN = new ArrayList();
    public ArrayList uTIfLNK0 = new ArrayList();
    public ArrayList uYRSwDm = new ArrayList();
    public ArrayList yxejkub = new ArrayList();
    public ArrayList mTWLV = new ArrayList();
    public ArrayList rJCQt16 = new ArrayList();
    public ArrayList jAM6dcNA = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ ArrayList njNibPNp;

        public AAnYcst(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it2 = this.njNibPNp.iterator();
            while (it2.hasNext()) {
                HicDZW.this.bzHsCEa((C0679HicDZW) it2.next());
            }
            this.njNibPNp.clear();
            HicDZW.this.uYRSwDm.remove(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class GU39Hcg extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewPropertyAnimator aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ C0679HicDZW eszJ2B0a;

        public GU39Hcg(C0679HicDZW c0679HicDZW, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.eszJ2B0a = c0679HicDZW;
            this.aXYSYCVY = viewPropertyAnimator;
            this.eLbhX59K = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.aXYSYCVY.setListener(null);
            this.eLbhX59K.setAlpha(1.0f);
            this.eLbhX59K.setTranslationX(0.0f);
            this.eLbhX59K.setTranslationY(0.0f);
            HicDZW.this.z3luKc(this.eszJ2B0a.aXYSYCVY, false);
            HicDZW.this.jAM6dcNA.remove(this.eszJ2B0a.aXYSYCVY);
            HicDZW.this.akPTh9t();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HicDZW.this.egsKh(this.eszJ2B0a.aXYSYCVY, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH {
        public int aXYSYCVY;
        public int eLbhX59K;
        public RecyclerView.GMtmhHQ eszJ2B0a;
        public int ivfTYNl;
        public int zDWsfFRp;

        public JQAVH(RecyclerView.GMtmhHQ gMtmhHQ, int i10, int i11, int i12, int i13) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewPropertyAnimator aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ RecyclerView.GMtmhHQ eszJ2B0a;

        public LNd998w(RecyclerView.GMtmhHQ gMtmhHQ, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = viewPropertyAnimator;
            this.eLbhX59K = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.aXYSYCVY.setListener(null);
            this.eLbhX59K.setAlpha(1.0f);
            HicDZW.this.f4bPf(this.eszJ2B0a);
            HicDZW.this.rJCQt16.remove(this.eszJ2B0a);
            HicDZW.this.akPTh9t();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HicDZW.this.myMyVU(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ ArrayList njNibPNp;

        public MY3jR(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (JQAVH jqavh : this.njNibPNp) {
                HicDZW.this.jNLC3lHE(jqavh.eszJ2B0a, jqavh.aXYSYCVY, jqavh.eLbhX59K, jqavh.zDWsfFRp, jqavh.ivfTYNl);
            }
            this.njNibPNp.clear();
            HicDZW.this.uTIfLNK0.remove(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ ViewPropertyAnimator eLbhX59K;
        public final /* synthetic */ RecyclerView.GMtmhHQ eszJ2B0a;

        public N1vNRFSd(RecyclerView.GMtmhHQ gMtmhHQ, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = view;
            this.eLbhX59K = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.aXYSYCVY.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eLbhX59K.setListener(null);
            HicDZW.this.gA0EO(this.eszJ2B0a);
            HicDZW.this.yxejkub.remove(this.eszJ2B0a);
            HicDZW.this.akPTh9t();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HicDZW.this.fk0tr(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ ArrayList njNibPNp;

        public RFQ3AA8(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it2 = this.njNibPNp.iterator();
            while (it2.hasNext()) {
                HicDZW.this.gOqrBax((RecyclerView.GMtmhHQ) it2.next());
            }
            this.njNibPNp.clear();
            HicDZW.this.q1ORKN.remove(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class W7Cnq5 extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewPropertyAnimator aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ C0679HicDZW eszJ2B0a;

        public W7Cnq5(C0679HicDZW c0679HicDZW, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.eszJ2B0a = c0679HicDZW;
            this.aXYSYCVY = viewPropertyAnimator;
            this.eLbhX59K = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.aXYSYCVY.setListener(null);
            this.eLbhX59K.setAlpha(1.0f);
            this.eLbhX59K.setTranslationX(0.0f);
            this.eLbhX59K.setTranslationY(0.0f);
            HicDZW.this.z3luKc(this.eszJ2B0a.eszJ2B0a, true);
            HicDZW.this.jAM6dcNA.remove(this.eszJ2B0a.eszJ2B0a);
            HicDZW.this.akPTh9t();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HicDZW.this.egsKh(this.eszJ2B0a.eszJ2B0a, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ RecyclerView.GMtmhHQ eszJ2B0a;
        public final /* synthetic */ ViewPropertyAnimator ivfTYNl;
        public final /* synthetic */ int zDWsfFRp;

        public XbU7b(RecyclerView.GMtmhHQ gMtmhHQ, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = i10;
            this.eLbhX59K = view;
            this.zDWsfFRp = i11;
            this.ivfTYNl = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.aXYSYCVY != 0) {
                this.eLbhX59K.setTranslationX(0.0f);
            }
            if (this.zDWsfFRp != 0) {
                this.eLbhX59K.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.ivfTYNl.setListener(null);
            HicDZW.this.ceTXybVl(this.eszJ2B0a);
            HicDZW.this.mTWLV.remove(this.eszJ2B0a);
            HicDZW.this.akPTh9t();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HicDZW.this.d3penA(this.eszJ2B0a);
        }
    }

    public void akPTh9t() {
        if (mTWLV()) {
            return;
        }
        rjljd6i();
    }

    public void bzHsCEa(C0679HicDZW c0679HicDZW) {
        RecyclerView.GMtmhHQ gMtmhHQ = c0679HicDZW.eszJ2B0a;
        View view = gMtmhHQ == null ? null : gMtmhHQ.itemView;
        RecyclerView.GMtmhHQ gMtmhHQ2 = c0679HicDZW.aXYSYCVY;
        View view2 = gMtmhHQ2 != null ? gMtmhHQ2.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(uTIfLNK0());
            this.jAM6dcNA.add(c0679HicDZW.eszJ2B0a);
            duration.translationX(c0679HicDZW.ivfTYNl - c0679HicDZW.eLbhX59K);
            duration.translationY(c0679HicDZW.osx7Pl0E - c0679HicDZW.zDWsfFRp);
            duration.alpha(0.0f).setListener(new W7Cnq5(c0679HicDZW, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.jAM6dcNA.add(c0679HicDZW.aXYSYCVY);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(uTIfLNK0()).alpha(1.0f).setListener(new GU39Hcg(c0679HicDZW, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean dUI84(RecyclerView.GMtmhHQ gMtmhHQ, List list) {
        return !list.isEmpty() || super.dUI84(gMtmhHQ, list);
    }

    public final boolean dhljW(C0679HicDZW c0679HicDZW, RecyclerView.GMtmhHQ gMtmhHQ) {
        boolean z10 = false;
        if (c0679HicDZW.aXYSYCVY == gMtmhHQ) {
            c0679HicDZW.aXYSYCVY = null;
        } else {
            if (c0679HicDZW.eszJ2B0a != gMtmhHQ) {
                return false;
            }
            c0679HicDZW.eszJ2B0a = null;
            z10 = true;
        }
        gMtmhHQ.itemView.setAlpha(1.0f);
        gMtmhHQ.itemView.setTranslationX(0.0f);
        gMtmhHQ.itemView.setTranslationY(0.0f);
        z3luKc(gMtmhHQ, z10);
        return true;
    }

    @Override // androidx.recyclerview.widget.LksRT6
    public boolean eTQUrp(RecyclerView.GMtmhHQ gMtmhHQ) {
        pXVfQS(gMtmhHQ);
        gMtmhHQ.itemView.setAlpha(0.0f);
        this.rjljd6i.add(gMtmhHQ);
        return true;
    }

    public void gOqrBax(RecyclerView.GMtmhHQ gMtmhHQ) {
        View view = gMtmhHQ.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.yxejkub.add(gMtmhHQ);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(q1ORKN()).setListener(new N1vNRFSd(gMtmhHQ, view, viewPropertyAnimatorAnimate)).start();
    }

    public final void htsFy(C0679HicDZW c0679HicDZW) {
        RecyclerView.GMtmhHQ gMtmhHQ = c0679HicDZW.eszJ2B0a;
        if (gMtmhHQ != null) {
            dhljW(c0679HicDZW, gMtmhHQ);
        }
        RecyclerView.GMtmhHQ gMtmhHQ2 = c0679HicDZW.aXYSYCVY;
        if (gMtmhHQ2 != null) {
            dhljW(c0679HicDZW, gMtmhHQ2);
        }
    }

    public void jNLC3lHE(RecyclerView.GMtmhHQ gMtmhHQ, int i10, int i11, int i12, int i13) {
        View view = gMtmhHQ.itemView;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mTWLV.add(gMtmhHQ);
        viewPropertyAnimatorAnimate.setDuration(uYRSwDm()).setListener(new XbU7b(gMtmhHQ, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.LksRT6
    public boolean jdF33N(RecyclerView.GMtmhHQ gMtmhHQ) {
        pXVfQS(gMtmhHQ);
        this.oZ7qYn.add(gMtmhHQ);
        return true;
    }

    public final void kOOHmYh(RecyclerView.GMtmhHQ gMtmhHQ) {
        View view = gMtmhHQ.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.rJCQt16.add(gMtmhHQ);
        viewPropertyAnimatorAnimate.setDuration(yxejkub()).alpha(0.0f).setListener(new LNd998w(gMtmhHQ, viewPropertyAnimatorAnimate, view)).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean mTWLV() {
        return (this.rjljd6i.isEmpty() && this.qLLw0g.isEmpty() && this.zPJpxWz.isEmpty() && this.oZ7qYn.isEmpty() && this.mTWLV.isEmpty() && this.rJCQt16.isEmpty() && this.yxejkub.isEmpty() && this.jAM6dcNA.isEmpty() && this.uTIfLNK0.isEmpty() && this.q1ORKN.isEmpty() && this.uYRSwDm.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public void n84TFkA9() {
        boolean zIsEmpty = this.oZ7qYn.isEmpty();
        boolean zIsEmpty2 = this.zPJpxWz.isEmpty();
        boolean zIsEmpty3 = this.qLLw0g.isEmpty();
        boolean zIsEmpty4 = this.rjljd6i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it2 = this.oZ7qYn.iterator();
        while (it2.hasNext()) {
            kOOHmYh((RecyclerView.GMtmhHQ) it2.next());
        }
        this.oZ7qYn.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.zPJpxWz);
            this.uTIfLNK0.add(arrayList);
            this.zPJpxWz.clear();
            MY3jR mY3jR = new MY3jR(arrayList);
            if (zIsEmpty) {
                mY3jR.run();
            } else {
                B7egvu.gbFHS2(((JQAVH) arrayList.get(0)).eszJ2B0a.itemView, mY3jR, yxejkub());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.qLLw0g);
            this.uYRSwDm.add(arrayList2);
            this.qLLw0g.clear();
            AAnYcst aAnYcst = new AAnYcst(arrayList2);
            if (zIsEmpty) {
                aAnYcst.run();
            } else {
                B7egvu.gbFHS2(((C0679HicDZW) arrayList2.get(0)).eszJ2B0a.itemView, aAnYcst, yxejkub());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.rjljd6i);
        this.q1ORKN.add(arrayList3);
        this.rjljd6i.clear();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            rfq3aa8.run();
        } else {
            B7egvu.gbFHS2(((RecyclerView.GMtmhHQ) arrayList3.get(0)).itemView, rfq3aa8, (!zIsEmpty ? yxejkub() : 0L) + Math.max(!zIsEmpty2 ? uYRSwDm() : 0L, zIsEmpty3 ? 0L : uTIfLNK0()));
        }
    }

    @Override // androidx.recyclerview.widget.LksRT6
    public boolean nyeBEo(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.GMtmhHQ gMtmhHQ2, int i10, int i11, int i12, int i13) {
        if (gMtmhHQ == gMtmhHQ2) {
            return wtGiK9b(gMtmhHQ, i10, i11, i12, i13);
        }
        float translationX = gMtmhHQ.itemView.getTranslationX();
        float translationY = gMtmhHQ.itemView.getTranslationY();
        float alpha = gMtmhHQ.itemView.getAlpha();
        pXVfQS(gMtmhHQ);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        gMtmhHQ.itemView.setTranslationX(translationX);
        gMtmhHQ.itemView.setTranslationY(translationY);
        gMtmhHQ.itemView.setAlpha(alpha);
        if (gMtmhHQ2 != null) {
            pXVfQS(gMtmhHQ2);
            gMtmhHQ2.itemView.setTranslationX(-i14);
            gMtmhHQ2.itemView.setTranslationY(-i15);
            gMtmhHQ2.itemView.setAlpha(0.0f);
        }
        this.qLLw0g.add(new C0679HicDZW(gMtmhHQ, gMtmhHQ2, i10, i11, i12, i13));
        return true;
    }

    public final void oqgjooY(List list, RecyclerView.GMtmhHQ gMtmhHQ) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0679HicDZW c0679HicDZW = (C0679HicDZW) list.get(size);
            if (dhljW(c0679HicDZW, gMtmhHQ) && c0679HicDZW.eszJ2B0a == null && c0679HicDZW.aXYSYCVY == null) {
                list.remove(c0679HicDZW);
            }
        }
    }

    public final void pXVfQS(RecyclerView.GMtmhHQ gMtmhHQ) {
        if (rtsRj == null) {
            rtsRj = new ValueAnimator().getInterpolator();
        }
        gMtmhHQ.itemView.animate().setInterpolator(rtsRj);
        zPJpxWz(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public void qLLw0g() {
        int size = this.zPJpxWz.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            JQAVH jqavh = (JQAVH) this.zPJpxWz.get(size);
            View view = jqavh.eszJ2B0a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            ceTXybVl(jqavh.eszJ2B0a);
            this.zPJpxWz.remove(size);
        }
        for (int size2 = this.oZ7qYn.size() - 1; size2 >= 0; size2--) {
            f4bPf((RecyclerView.GMtmhHQ) this.oZ7qYn.get(size2));
            this.oZ7qYn.remove(size2);
        }
        int size3 = this.rjljd6i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.GMtmhHQ gMtmhHQ = (RecyclerView.GMtmhHQ) this.rjljd6i.get(size3);
            gMtmhHQ.itemView.setAlpha(1.0f);
            gA0EO(gMtmhHQ);
            this.rjljd6i.remove(size3);
        }
        for (int size4 = this.qLLw0g.size() - 1; size4 >= 0; size4--) {
            htsFy((C0679HicDZW) this.qLLw0g.get(size4));
        }
        this.qLLw0g.clear();
        if (mTWLV()) {
            for (int size5 = this.uTIfLNK0.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.uTIfLNK0.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    JQAVH jqavh2 = (JQAVH) arrayList.get(size6);
                    View view2 = jqavh2.eszJ2B0a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    ceTXybVl(jqavh2.eszJ2B0a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.uTIfLNK0.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.q1ORKN.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.q1ORKN.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.GMtmhHQ gMtmhHQ2 = (RecyclerView.GMtmhHQ) arrayList2.get(size8);
                    gMtmhHQ2.itemView.setAlpha(1.0f);
                    gA0EO(gMtmhHQ2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.q1ORKN.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.uYRSwDm.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.uYRSwDm.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    htsFy((C0679HicDZW) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.uYRSwDm.remove(arrayList3);
                    }
                }
            }
            wZvYQ(this.rJCQt16);
            wZvYQ(this.mTWLV);
            wZvYQ(this.yxejkub);
            wZvYQ(this.jAM6dcNA);
            rjljd6i();
        }
    }

    public void wZvYQ(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.GMtmhHQ) list.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.LksRT6
    public boolean wtGiK9b(RecyclerView.GMtmhHQ gMtmhHQ, int i10, int i11, int i12, int i13) {
        View view = gMtmhHQ.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) gMtmhHQ.itemView.getTranslationY());
        pXVfQS(gMtmhHQ);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            ceTXybVl(gMtmhHQ);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.zPJpxWz.add(new JQAVH(gMtmhHQ, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public void zPJpxWz(RecyclerView.GMtmhHQ gMtmhHQ) {
        View view = gMtmhHQ.itemView;
        view.animate().cancel();
        int size = this.zPJpxWz.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((JQAVH) this.zPJpxWz.get(size)).eszJ2B0a == gMtmhHQ) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                ceTXybVl(gMtmhHQ);
                this.zPJpxWz.remove(size);
            }
        }
        oqgjooY(this.qLLw0g, gMtmhHQ);
        if (this.oZ7qYn.remove(gMtmhHQ)) {
            view.setAlpha(1.0f);
            f4bPf(gMtmhHQ);
        }
        if (this.rjljd6i.remove(gMtmhHQ)) {
            view.setAlpha(1.0f);
            gA0EO(gMtmhHQ);
        }
        for (int size2 = this.uYRSwDm.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.uYRSwDm.get(size2);
            oqgjooY(arrayList, gMtmhHQ);
            if (arrayList.isEmpty()) {
                this.uYRSwDm.remove(size2);
            }
        }
        for (int size3 = this.uTIfLNK0.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.uTIfLNK0.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((JQAVH) arrayList2.get(size4)).eszJ2B0a == gMtmhHQ) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    ceTXybVl(gMtmhHQ);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.uTIfLNK0.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.q1ORKN.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.q1ORKN.get(size5);
            if (arrayList3.remove(gMtmhHQ)) {
                view.setAlpha(1.0f);
                gA0EO(gMtmhHQ);
                if (arrayList3.isEmpty()) {
                    this.q1ORKN.remove(size5);
                }
            }
        }
        this.rJCQt16.remove(gMtmhHQ);
        this.yxejkub.remove(gMtmhHQ);
        this.jAM6dcNA.remove(gMtmhHQ);
        this.mTWLV.remove(gMtmhHQ);
        akPTh9t();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C0679HicDZW {
        public RecyclerView.GMtmhHQ aXYSYCVY;
        public int eLbhX59K;
        public RecyclerView.GMtmhHQ eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public C0679HicDZW(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.GMtmhHQ gMtmhHQ2) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = gMtmhHQ2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.eszJ2B0a + ", newHolder=" + this.aXYSYCVY + ", fromX=" + this.eLbhX59K + ", fromY=" + this.zDWsfFRp + ", toX=" + this.ivfTYNl + ", toY=" + this.osx7Pl0E + '}';
        }

        public C0679HicDZW(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.GMtmhHQ gMtmhHQ2, int i10, int i11, int i12, int i13) {
            this(gMtmhHQ, gMtmhHQ2);
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
            this.ivfTYNl = i12;
            this.osx7Pl0E = i13;
        }
    }
}
