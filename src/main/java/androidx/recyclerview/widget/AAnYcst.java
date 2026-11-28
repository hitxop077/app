package androidx.recyclerview.widget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements NUIvmoc {
    public final RecyclerView.GU39Hcg eszJ2B0a;

    public AAnYcst(RecyclerView.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = gU39Hcg;
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void aXYSYCVY(int i10, int i11) {
        this.eszJ2B0a.notifyItemRangeRemoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void eLbhX59K(int i10, int i11, Object obj) {
        this.eszJ2B0a.notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void eszJ2B0a(int i10, int i11) {
        this.eszJ2B0a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void zDWsfFRp(int i10, int i11) {
        this.eszJ2B0a.notifyItemMoved(i10, i11);
    }
}
