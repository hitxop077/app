package w7alo;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import j05nfv3.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR extends Paint {
    public MY3jR() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(Lx1jI.eLbhX59K(i10, 0, 255));
        } else {
            setColor((Lx1jI.eLbhX59K(i10, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    public MY3jR(int i10) {
        super(i10);
    }

    public MY3jR(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public MY3jR(int i10, PorterDuff.Mode mode) {
        super(i10);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
