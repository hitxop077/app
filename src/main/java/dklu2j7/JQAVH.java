package dklu2j7;

import android.content.Context;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends gqjl703.MY3jR {
    public final ImageView aXYSYCVY;
    public final String eLbhX59K;
    public final Context ivfTYNl;
    public pdtz1zs.MY3jR osx7Pl0E;
    public final String zDWsfFRp;

    public JQAVH(ImageView imageView, Context context) {
        this.aXYSYCVY = imageView;
        Context applicationContext = context.getApplicationContext();
        this.ivfTYNl = applicationContext;
        this.eLbhX59K = applicationContext.getString(n6gcj6.Lx1jI.cast_mute);
        this.zDWsfFRp = applicationContext.getString(n6gcj6.Lx1jI.cast_unmute);
        imageView.setEnabled(false);
        this.osx7Pl0E = null;
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new HicDZW(this);
        }
        super.eLbhX59K(aAnYcst);
        aAnYcst.eLbhX59K(this.osx7Pl0E);
        ivfTYNl();
    }

    public final void ivfTYNl() {
        n6gcj6.MY3jR.eLbhX59K(this.ivfTYNl).aXYSYCVY().eLbhX59K();
        this.aXYSYCVY.setEnabled(false);
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        this.aXYSYCVY.setEnabled(false);
        n6gcj6.MY3jR.eLbhX59K(this.ivfTYNl).aXYSYCVY().eLbhX59K();
        super.zDWsfFRp();
    }
}
