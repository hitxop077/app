package szvhyr;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends androidx.core.view.insets.MY3jR {
    public int jAM6dcNA;
    public final ColorDrawable mTWLV;
    public boolean rJCQt16;

    public MY3jR(int i10) {
        super(i10);
        this.mTWLV = new ColorDrawable();
        this.jAM6dcNA = 0;
    }

    @Override // androidx.core.view.insets.MY3jR
    public boolean dUI84() {
        return true;
    }

    @Override // androidx.core.view.insets.MY3jR
    public void eszJ2B0a(int i10) {
        if (this.rJCQt16) {
            return;
        }
        rJCQt16(i10);
    }

    public void mTWLV(int i10) {
        this.rJCQt16 = true;
        rJCQt16(i10);
    }

    public final void rJCQt16(int i10) {
        if (this.jAM6dcNA != i10) {
            this.jAM6dcNA = i10;
            this.mTWLV.setColor(i10);
            rjljd6i(this.mTWLV);
        }
    }

    public MY3jR(int i10, int i11) {
        this(i10);
        mTWLV(i11);
    }
}
