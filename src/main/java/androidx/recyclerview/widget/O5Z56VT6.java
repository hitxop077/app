package androidx.recyclerview.widget;

import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class O5Z56VT6 {
    public final IMpOqqn.LNd998w aXYSYCVY;
    public final RecyclerView.GU39Hcg eLbhX59K;
    public final ItX6BnZf.RFQ3AA8 eszJ2B0a;
    public int ivfTYNl;
    public RecyclerView.JQAVH osx7Pl0E = new MY3jR();
    public final AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(O5Z56VT6 o5z56vt6, int i10, int i11);

        void eLbhX59K(O5Z56VT6 o5z56vt6);

        void eszJ2B0a(O5Z56VT6 o5z56vt6, int i10, int i11, Object obj);

        void ivfTYNl(O5Z56VT6 o5z56vt6, int i10, int i11);

        void osx7Pl0E(O5Z56VT6 o5z56vt6);

        void zDWsfFRp(O5Z56VT6 o5z56vt6, int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.ivfTYNl = o5z56vt6.eLbhX59K.getItemCount();
            O5Z56VT6 o5z56vt7 = O5Z56VT6.this;
            o5z56vt7.zDWsfFRp.osx7Pl0E(o5z56vt7);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.zDWsfFRp.eszJ2B0a(o5z56vt6, i10, i11, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.ivfTYNl += i11;
            o5z56vt6.zDWsfFRp.ivfTYNl(o5z56vt6, i10, i11);
            O5Z56VT6 o5z56vt7 = O5Z56VT6.this;
            if (o5z56vt7.ivfTYNl <= 0 || o5z56vt7.eLbhX59K.getStateRestorationPolicy() != RecyclerView.GU39Hcg.MY3jR.PREVENT_WHEN_EMPTY) {
                return;
            }
            O5Z56VT6 o5z56vt8 = O5Z56VT6.this;
            o5z56vt8.zDWsfFRp.eLbhX59K(o5z56vt8);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeMoved(int i10, int i11, int i12) {
            wodoxfe.HicDZW.aXYSYCVY(i12 == 1, "moving more than 1 item is not supported in RecyclerView");
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.zDWsfFRp.aXYSYCVY(o5z56vt6, i10, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeRemoved(int i10, int i11) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.ivfTYNl -= i11;
            o5z56vt6.zDWsfFRp.zDWsfFRp(o5z56vt6, i10, i11);
            O5Z56VT6 o5z56vt7 = O5Z56VT6.this;
            if (o5z56vt7.ivfTYNl >= 1 || o5z56vt7.eLbhX59K.getStateRestorationPolicy() != RecyclerView.GU39Hcg.MY3jR.PREVENT_WHEN_EMPTY) {
                return;
            }
            O5Z56VT6 o5z56vt8 = O5Z56VT6.this;
            o5z56vt8.zDWsfFRp.eLbhX59K(o5z56vt8);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onStateRestorationPolicyChanged() {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.zDWsfFRp.eLbhX59K(o5z56vt6);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            o5z56vt6.zDWsfFRp.eszJ2B0a(o5z56vt6, i10, i11, obj);
        }
    }

    public O5Z56VT6(RecyclerView.GU39Hcg gU39Hcg, AAnYcst aAnYcst, ItX6BnZf itX6BnZf, IMpOqqn.LNd998w lNd998w) {
        this.eLbhX59K = gU39Hcg;
        this.zDWsfFRp = aAnYcst;
        this.eszJ2B0a = itX6BnZf.aXYSYCVY(this);
        this.aXYSYCVY = lNd998w;
        this.ivfTYNl = gU39Hcg.getItemCount();
        gU39Hcg.registerAdapterDataObserver(this.osx7Pl0E);
    }

    public long aXYSYCVY(int i10) {
        return this.aXYSYCVY.eszJ2B0a(this.eLbhX59K.getItemId(i10));
    }

    public int eLbhX59K(int i10) {
        return this.eszJ2B0a.eszJ2B0a(this.eLbhX59K.getItemViewType(i10));
    }

    public int eszJ2B0a() {
        return this.ivfTYNl;
    }

    public RecyclerView.GMtmhHQ ivfTYNl(ViewGroup viewGroup, int i10) {
        return this.eLbhX59K.onCreateViewHolder(viewGroup, this.eszJ2B0a.aXYSYCVY(i10));
    }

    public void zDWsfFRp(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        this.eLbhX59K.bindViewHolder(gMtmhHQ, i10);
    }
}
