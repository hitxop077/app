package dklu2j7;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends gqjl703.MY3jR {
    public final View aXYSYCVY;
    public final int eLbhX59K;

    public SFMiYa(View view, int i10) {
        this.aXYSYCVY = view;
        this.eLbhX59K = i10;
        view.setEnabled(false);
    }

    private final void ivfTYNl() {
        eszJ2B0a();
        this.aXYSYCVY.setVisibility(this.eLbhX59K);
        this.aXYSYCVY.setEnabled(false);
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        this.aXYSYCVY.setEnabled(false);
        super.zDWsfFRp();
    }
}
