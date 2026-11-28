package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AfGFIA {
    public int aXYSYCVY;
    public int eszJ2B0a;

    public AfGFIA(ViewGroup viewGroup) {
    }

    public void aXYSYCVY(View view, View view2, int i10) {
        eLbhX59K(view, view2, i10, 0);
    }

    public void eLbhX59K(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.aXYSYCVY = i10;
        } else {
            this.eszJ2B0a = i10;
        }
    }

    public int eszJ2B0a() {
        return this.eszJ2B0a | this.aXYSYCVY;
    }

    public void ivfTYNl(View view, int i10) {
        if (i10 == 1) {
            this.aXYSYCVY = 0;
        } else {
            this.eszJ2B0a = 0;
        }
    }

    public void zDWsfFRp(View view) {
        ivfTYNl(view, 0);
    }
}
