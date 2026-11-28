package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.FjjWA4N;
import androidx.core.view.HTDmd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends FjjWA4N.AAnYcst {
    public final int[] fdmP9GD;
    public final View gmzPK;
    public int xINpNt2d;
    public int zYD7SXW6;

    public N1vNRFSd(View view) {
        super(0);
        this.fdmP9GD = new int[2];
        this.gmzPK = view;
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public void aXYSYCVY(FjjWA4N fjjWA4N) {
        this.gmzPK.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public void eLbhX59K(FjjWA4N fjjWA4N) {
        this.gmzPK.getLocationOnScreen(this.fdmP9GD);
        this.zYD7SXW6 = this.fdmP9GD[1];
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public FjjWA4N.MY3jR ivfTYNl(FjjWA4N fjjWA4N, FjjWA4N.MY3jR mY3jR) {
        this.gmzPK.getLocationOnScreen(this.fdmP9GD);
        int i10 = this.zYD7SXW6 - this.fdmP9GD[1];
        this.xINpNt2d = i10;
        this.gmzPK.setTranslationY(i10);
        return mY3jR;
    }

    @Override // androidx.core.view.FjjWA4N.AAnYcst
    public HTDmd zDWsfFRp(HTDmd hTDmd, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            FjjWA4N fjjWA4N = (FjjWA4N) it2.next();
            if ((fjjWA4N.zDWsfFRp() & HTDmd.VI3TfJlk.eLbhX59K()) != 0) {
                this.gmzPK.setTranslationY(dkax3h0.MY3jR.eLbhX59K(this.xINpNt2d, 0, fjjWA4N.eLbhX59K()));
                break;
            }
        }
        return hTDmd;
    }
}
