package p682wc;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst extends RecyclerView.AXWzg4r {
    public LinearLayoutManager eLbhX59K;
    public boolean eszJ2B0a = false;
    public int aXYSYCVY = 1;
    public int zDWsfFRp = 0;

    public AAnYcst(LinearLayoutManager linearLayoutManager) {
        this.eLbhX59K = linearLayoutManager;
    }

    public abstract void eszJ2B0a(int i10);

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        boolean z10 = this.eLbhX59K.findFirstVisibleItemPosition() + recyclerView.getChildCount() >= this.eLbhX59K.getItemCount();
        int i11 = this.zDWsfFRp;
        if (i11 == 0) {
            this.eszJ2B0a = false;
        }
        if (!this.eszJ2B0a && z10 && i11 != 0) {
            int i12 = this.aXYSYCVY + 1;
            this.aXYSYCVY = i12;
            eszJ2B0a(i12);
            this.eszJ2B0a = true;
        }
        this.zDWsfFRp = i10;
        super.onScrollStateChanged(recyclerView, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        super.onScrolled(recyclerView, i10, i11);
    }
}
