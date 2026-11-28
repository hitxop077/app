package dklu2j7;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends gqjl703.MY3jR {
    public final View aXYSYCVY;
    public final String eLbhX59K;
    public final String zDWsfFRp;

    public RFQ3AA8(View view, Context context) {
        this.aXYSYCVY = view;
        this.eLbhX59K = context.getString(n6gcj6.Lx1jI.cast_closed_captions);
        this.zDWsfFRp = context.getString(n6gcj6.Lx1jI.cast_closed_captions_unavailable);
        view.setEnabled(false);
    }

    private final void ivfTYNl() {
        eszJ2B0a();
        this.aXYSYCVY.setEnabled(false);
        this.aXYSYCVY.setContentDescription(this.zDWsfFRp);
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        this.aXYSYCVY.setEnabled(true);
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        this.aXYSYCVY.setEnabled(false);
        super.zDWsfFRp();
    }
}
