package androidx.constraintlayout.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r implements O5Z56VT6.MY3jR, O5Z56VT6 {
    public final Function1 aXYSYCVY;
    public fxz8mb.GU39Hcg eLbhX59K;
    public fxz8mb.GU39Hcg ivfTYNl;
    public Object osx7Pl0E;
    public Object zDWsfFRp;

    public AXWzg4r(Function1 baseDimension) {
        Intrinsics.checkNotNullParameter(baseDimension, "baseDimension");
        this.aXYSYCVY = baseDimension;
    }

    public final Object aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final fxz8mb.GU39Hcg eLbhX59K() {
        return this.eLbhX59K;
    }

    public final fxz8mb.GU39Hcg eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final vdb0zgj.AAnYcst ivfTYNl(H8UuVVi state) {
        Intrinsics.checkNotNullParameter(state, "state");
        vdb0zgj.AAnYcst aAnYcst = (vdb0zgj.AAnYcst) this.aXYSYCVY.invoke(state);
        if (zDWsfFRp() != null) {
            aAnYcst.uTIfLNK0(zDWsfFRp());
        } else if (eLbhX59K() != null) {
            fxz8mb.GU39Hcg gU39HcgELbhX59K = eLbhX59K();
            Intrinsics.checkNotNull(gU39HcgELbhX59K);
            aAnYcst.q1ORKN(state.zDWsfFRp(gU39HcgELbhX59K));
        }
        if (aXYSYCVY() != null) {
            aAnYcst.qLLw0g(aXYSYCVY());
            return aAnYcst;
        }
        if (eszJ2B0a() != null) {
            fxz8mb.GU39Hcg gU39HcgEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a);
            aAnYcst.zPJpxWz(state.zDWsfFRp(gU39HcgEszJ2B0a));
        }
        return aAnYcst;
    }

    public final Object zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
