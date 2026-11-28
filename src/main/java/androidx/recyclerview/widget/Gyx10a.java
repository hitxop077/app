package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a extends RecyclerView.GU39Hcg {
    final LNd998w mDiffer;
    private final LNd998w.AAnYcst mListener;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LNd998w.AAnYcst {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.LNd998w.AAnYcst
        public void eszJ2B0a(List list, List list2) {
            Gyx10a.this.onCurrentListChanged(list, list2);
        }
    }

    public Gyx10a(JQAVH.XbU7b xbU7b) {
        MY3jR mY3jR = new MY3jR();
        this.mListener = mY3jR;
        LNd998w lNd998w = new LNd998w(new AAnYcst(this), new RFQ3AA8.MY3jR(xbU7b).eszJ2B0a());
        this.mDiffer = lNd998w;
        lNd998w.eszJ2B0a(mY3jR);
    }

    public List getCurrentList() {
        return this.mDiffer.aXYSYCVY();
    }

    public Object getItem(int i10) {
        return this.mDiffer.aXYSYCVY().get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mDiffer.aXYSYCVY().size();
    }

    public void submitList(List<Object> list) {
        this.mDiffer.ivfTYNl(list);
    }

    public void submitList(List list, Runnable runnable) {
        this.mDiffer.osx7Pl0E(list, runnable);
    }

    public Gyx10a(RFQ3AA8 rfq3aa8) {
        MY3jR mY3jR = new MY3jR();
        this.mListener = mY3jR;
        LNd998w lNd998w = new LNd998w(new AAnYcst(this), rfq3aa8);
        this.mDiffer = lNd998w;
        lNd998w.eszJ2B0a(mY3jR);
    }

    public void onCurrentListChanged(List<Object> list, List<Object> list2) {
    }
}
