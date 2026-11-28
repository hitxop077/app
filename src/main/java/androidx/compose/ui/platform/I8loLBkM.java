package androidx.compose.ui.platform;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I8loLBkM implements androidx.compose.ui.node.VaiTyLF {
    public androidx.compose.ui.semantics.GU39Hcg fdmP9GD;
    public Float gmzPK;
    public final int njNibPNp;
    public final List vo5p9AUA;
    public androidx.compose.ui.semantics.GU39Hcg xINpNt2d;
    public Float zYD7SXW6;

    public I8loLBkM(int i10, List list, Float f10, Float f11, androidx.compose.ui.semantics.GU39Hcg gU39Hcg, androidx.compose.ui.semantics.GU39Hcg gU39Hcg2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = list;
        this.gmzPK = f10;
        this.zYD7SXW6 = f11;
        this.xINpNt2d = gU39Hcg;
        this.fdmP9GD = gU39Hcg2;
    }

    public final Float aXYSYCVY() {
        return this.gmzPK;
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return this.vo5p9AUA.contains(this);
    }

    public final void dUI84(Float f10) {
        this.gmzPK = f10;
    }

    public final Float eLbhX59K() {
        return this.zYD7SXW6;
    }

    public final androidx.compose.ui.semantics.GU39Hcg eszJ2B0a() {
        return this.xINpNt2d;
    }

    public final androidx.compose.ui.semantics.GU39Hcg ivfTYNl() {
        return this.fdmP9GD;
    }

    public final void oZ7qYn(Float f10) {
        this.zYD7SXW6 = f10;
    }

    public final void osx7Pl0E(androidx.compose.ui.semantics.GU39Hcg gU39Hcg) {
        this.xINpNt2d = gU39Hcg;
    }

    public final void rjljd6i(androidx.compose.ui.semantics.GU39Hcg gU39Hcg) {
        this.fdmP9GD = gU39Hcg;
    }

    public final int zDWsfFRp() {
        return this.njNibPNp;
    }
}
