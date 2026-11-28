package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg implements O5Z56VT6.AAnYcst {
    public final ItX6BnZf aXYSYCVY;
    public final W7Cnq5.MY3jR.EnumC0684MY3jR dUI84;
    public final W7Cnq5 eszJ2B0a;
    public final IMpOqqn oZ7qYn;
    public List eLbhX59K = new ArrayList();
    public final IdentityHashMap zDWsfFRp = new IdentityHashMap();
    public List ivfTYNl = new ArrayList();
    public MY3jR osx7Pl0E = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public O5Z56VT6 eszJ2B0a;
    }

    public GU39Hcg(W7Cnq5 w7Cnq5, W7Cnq5.MY3jR mY3jR) {
        this.eszJ2B0a = w7Cnq5;
        if (mY3jR.eszJ2B0a) {
            this.aXYSYCVY = new ItX6BnZf.MY3jR();
        } else {
            this.aXYSYCVY = new ItX6BnZf.AAnYcst();
        }
        W7Cnq5.MY3jR.EnumC0684MY3jR enumC0684MY3jR = mY3jR.aXYSYCVY;
        this.dUI84 = enumC0684MY3jR;
        if (enumC0684MY3jR == W7Cnq5.MY3jR.EnumC0684MY3jR.NO_STABLE_IDS) {
            this.oZ7qYn = new IMpOqqn.AAnYcst();
        } else if (enumC0684MY3jR == W7Cnq5.MY3jR.EnumC0684MY3jR.ISOLATED_STABLE_IDS) {
            this.oZ7qYn = new IMpOqqn.MY3jR();
        } else {
            if (enumC0684MY3jR != W7Cnq5.MY3jR.EnumC0684MY3jR.SHARED_STABLE_IDS) {
                throw new IllegalArgumentException("unknown stable id mode");
            }
            this.oZ7qYn = new IMpOqqn.RFQ3AA8();
        }
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void aXYSYCVY(O5Z56VT6 o5z56vt6, int i10, int i11) {
        int iQLLw0g = qLLw0g(o5z56vt6);
        this.eszJ2B0a.notifyItemMoved(i10 + iQLLw0g, i11 + iQLLw0g);
    }

    public void bsO5Vo(RecyclerView recyclerView) {
        if (n84TFkA9(recyclerView)) {
            return;
        }
        this.eLbhX59K.add(new WeakReference(recyclerView));
        Iterator it2 = this.ivfTYNl.iterator();
        while (it2.hasNext()) {
            ((O5Z56VT6) it2.next()).eLbhX59K.onAttachedToRecyclerView(recyclerView);
        }
    }

    public RecyclerView.GMtmhHQ c1pvtY(ViewGroup viewGroup, int i10) {
        return this.aXYSYCVY.eszJ2B0a(i10).ivfTYNl(viewGroup, i10);
    }

    public boolean dUI84(int i10, RecyclerView.GU39Hcg gU39Hcg) {
        if (i10 < 0 || i10 > this.ivfTYNl.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.ivfTYNl.size() + ". Given:" + i10);
        }
        if (rtsRj()) {
            wodoxfe.HicDZW.aXYSYCVY(gU39Hcg.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else {
            gU39Hcg.hasStableIds();
        }
        if (uTIfLNK0(gU39Hcg) != null) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(gU39Hcg, this, this.aXYSYCVY, this.oZ7qYn.eszJ2B0a());
        this.ivfTYNl.add(i10, o5z56vt6);
        Iterator it2 = this.eLbhX59K.iterator();
        while (it2.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((WeakReference) it2.next()).get();
            if (recyclerView != null) {
                gU39Hcg.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (o5z56vt6.eszJ2B0a() > 0) {
            this.eszJ2B0a.notifyItemRangeInserted(qLLw0g(o5z56vt6), o5z56vt6.eszJ2B0a());
        }
        rjljd6i();
        return true;
    }

    public void eImdmIyv(RecyclerView recyclerView) {
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) this.eLbhX59K.get(size);
            if (weakReference.get() != null) {
                if (weakReference.get() == recyclerView) {
                    this.eLbhX59K.remove(size);
                    break;
                }
            } else {
                this.eLbhX59K.remove(size);
            }
        }
        Iterator it2 = this.ivfTYNl.iterator();
        while (it2.hasNext()) {
            ((O5Z56VT6) it2.next()).eLbhX59K.onDetachedFromRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void eLbhX59K(O5Z56VT6 o5z56vt6) {
        rjljd6i();
    }

    public void eTQUrp(RecyclerView.GMtmhHQ gMtmhHQ) {
        jAM6dcNA(gMtmhHQ).eLbhX59K.onViewAttachedToWindow(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void eszJ2B0a(O5Z56VT6 o5z56vt6, int i10, int i11, Object obj) {
        this.eszJ2B0a.notifyItemRangeChanged(i10 + qLLw0g(o5z56vt6), i11, obj);
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void ivfTYNl(O5Z56VT6 o5z56vt6, int i10, int i11) {
        this.eszJ2B0a.notifyItemRangeInserted(i10 + qLLw0g(o5z56vt6), i11);
    }

    public final O5Z56VT6 jAM6dcNA(RecyclerView.GMtmhHQ gMtmhHQ) {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.zDWsfFRp.get(gMtmhHQ);
        if (o5z56vt6 != null) {
            return o5z56vt6;
        }
        throw new IllegalStateException("Cannot find wrapper for " + gMtmhHQ + ", seems like it is not bound by this adapter: " + this);
    }

    public final void jdF33N(MY3jR mY3jR) {
        mY3jR.eLbhX59K = false;
        mY3jR.eszJ2B0a = null;
        mY3jR.aXYSYCVY = -1;
        this.osx7Pl0E = mY3jR;
    }

    public boolean mK94T(RecyclerView.GMtmhHQ gMtmhHQ) {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.zDWsfFRp.get(gMtmhHQ);
        if (o5z56vt6 != null) {
            boolean zOnFailedToRecycleView = o5z56vt6.eLbhX59K.onFailedToRecycleView(gMtmhHQ);
            this.zDWsfFRp.remove(gMtmhHQ);
            return zOnFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + gMtmhHQ + ", seems like it is not bound by this adapter: " + this);
    }

    public int mTWLV(RecyclerView.GU39Hcg gU39Hcg, RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.zDWsfFRp.get(gMtmhHQ);
        if (o5z56vt6 == null) {
            return -1;
        }
        int iQLLw0g = i10 - qLLw0g(o5z56vt6);
        int itemCount = o5z56vt6.eLbhX59K.getItemCount();
        if (iQLLw0g >= 0 && iQLLw0g < itemCount) {
            return o5z56vt6.eLbhX59K.findRelativeAdapterPositionIn(gU39Hcg, gMtmhHQ, iQLLw0g);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + iQLLw0g + " which is out of bounds for the adapter with size " + itemCount + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + gMtmhHQ + "adapter:" + gU39Hcg);
    }

    public final boolean n84TFkA9(RecyclerView recyclerView) {
        Iterator it2 = this.eLbhX59K.iterator();
        while (it2.hasNext()) {
            if (((WeakReference) it2.next()).get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    public void nyeBEo(RecyclerView.GMtmhHQ gMtmhHQ) {
        jAM6dcNA(gMtmhHQ).eLbhX59K.onViewDetachedFromWindow(gMtmhHQ);
    }

    public boolean oZ7qYn(RecyclerView.GU39Hcg gU39Hcg) {
        return dUI84(this.ivfTYNl.size(), gU39Hcg);
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void osx7Pl0E(O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a.notifyDataSetChanged();
        rjljd6i();
    }

    public final int oyaOvpOs(RecyclerView.GU39Hcg gU39Hcg) {
        int size = this.ivfTYNl.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((O5Z56VT6) this.ivfTYNl.get(i10)).eLbhX59K == gU39Hcg) {
                return i10;
            }
        }
        return -1;
    }

    public final MY3jR q1ORKN(int i10) {
        MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR.eLbhX59K) {
            mY3jR = new MY3jR();
        } else {
            mY3jR.eLbhX59K = true;
        }
        int iEszJ2B0a = i10;
        for (O5Z56VT6 o5z56vt6 : this.ivfTYNl) {
            if (o5z56vt6.eszJ2B0a() > iEszJ2B0a) {
                mY3jR.eszJ2B0a = o5z56vt6;
                mY3jR.aXYSYCVY = iEszJ2B0a;
                break;
            }
            iEszJ2B0a -= o5z56vt6.eszJ2B0a();
        }
        if (mY3jR.eszJ2B0a != null) {
            return mY3jR;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i10);
    }

    public final int qLLw0g(O5Z56VT6 o5z56vt6) {
        O5Z56VT6 o5z56vt7;
        Iterator it2 = this.ivfTYNl.iterator();
        int iEszJ2B0a = 0;
        while (it2.hasNext() && (o5z56vt7 = (O5Z56VT6) it2.next()) != o5z56vt6) {
            iEszJ2B0a += o5z56vt7.eszJ2B0a();
        }
        return iEszJ2B0a;
    }

    public int rJCQt16() {
        Iterator it2 = this.ivfTYNl.iterator();
        int iEszJ2B0a = 0;
        while (it2.hasNext()) {
            iEszJ2B0a += ((O5Z56VT6) it2.next()).eszJ2B0a();
        }
        return iEszJ2B0a;
    }

    public final void rjljd6i() {
        RecyclerView.GU39Hcg.MY3jR mY3jRZPJpxWz = zPJpxWz();
        if (mY3jRZPJpxWz != this.eszJ2B0a.getStateRestorationPolicy()) {
            this.eszJ2B0a.zPJpxWz(mY3jRZPJpxWz);
        }
    }

    public boolean rtsRj() {
        return this.dUI84 != W7Cnq5.MY3jR.EnumC0684MY3jR.NO_STABLE_IDS;
    }

    public void sMxPLer(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        MY3jR mY3jRQ1ORKN = q1ORKN(i10);
        this.zDWsfFRp.put(gMtmhHQ, mY3jRQ1ORKN.eszJ2B0a);
        mY3jRQ1ORKN.eszJ2B0a.zDWsfFRp(gMtmhHQ, mY3jRQ1ORKN.aXYSYCVY);
        jdF33N(mY3jRQ1ORKN);
    }

    public final O5Z56VT6 uTIfLNK0(RecyclerView.GU39Hcg gU39Hcg) {
        int iOyaOvpOs = oyaOvpOs(gU39Hcg);
        if (iOyaOvpOs == -1) {
            return null;
        }
        return (O5Z56VT6) this.ivfTYNl.get(iOyaOvpOs);
    }

    public long uYRSwDm(int i10) {
        MY3jR mY3jRQ1ORKN = q1ORKN(i10);
        long jAXYSYCVY = mY3jRQ1ORKN.eszJ2B0a.aXYSYCVY(mY3jRQ1ORKN.aXYSYCVY);
        jdF33N(mY3jRQ1ORKN);
        return jAXYSYCVY;
    }

    public void wtGiK9b(RecyclerView.GMtmhHQ gMtmhHQ) {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.zDWsfFRp.get(gMtmhHQ);
        if (o5z56vt6 != null) {
            o5z56vt6.eLbhX59K.onViewRecycled(gMtmhHQ);
            this.zDWsfFRp.remove(gMtmhHQ);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + gMtmhHQ + ", seems like it is not bound by this adapter: " + this);
    }

    public int yxejkub(int i10) {
        MY3jR mY3jRQ1ORKN = q1ORKN(i10);
        int iELbhX59K = mY3jRQ1ORKN.eszJ2B0a.eLbhX59K(mY3jRQ1ORKN.aXYSYCVY);
        jdF33N(mY3jRQ1ORKN);
        return iELbhX59K;
    }

    @Override // androidx.recyclerview.widget.O5Z56VT6.AAnYcst
    public void zDWsfFRp(O5Z56VT6 o5z56vt6, int i10, int i11) {
        this.eszJ2B0a.notifyItemRangeRemoved(i10 + qLLw0g(o5z56vt6), i11);
    }

    public final RecyclerView.GU39Hcg.MY3jR zPJpxWz() {
        for (O5Z56VT6 o5z56vt6 : this.ivfTYNl) {
            RecyclerView.GU39Hcg.MY3jR stateRestorationPolicy = o5z56vt6.eLbhX59K.getStateRestorationPolicy();
            RecyclerView.GU39Hcg.MY3jR mY3jR = RecyclerView.GU39Hcg.MY3jR.PREVENT;
            if (stateRestorationPolicy == mY3jR || (stateRestorationPolicy == RecyclerView.GU39Hcg.MY3jR.PREVENT_WHEN_EMPTY && o5z56vt6.eszJ2B0a() == 0)) {
                return mY3jR;
            }
        }
        return RecyclerView.GU39Hcg.MY3jR.ALLOW;
    }
}
