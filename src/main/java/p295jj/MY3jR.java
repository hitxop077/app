package p295jj;

import android.content.Context;
import android.widget.OverScroller;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends RFQ3AA8 {
    public boolean aXYSYCVY = false;
    public OverScroller eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = new OverScroller(context);
    }

    @Override // p295jj.RFQ3AA8
    public void aXYSYCVY(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.eszJ2B0a.fling(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19);
    }

    @Override // p295jj.RFQ3AA8
    public boolean dUI84() {
        return this.eszJ2B0a.isFinished();
    }

    @Override // p295jj.RFQ3AA8
    public void eLbhX59K(boolean z10) {
        this.eszJ2B0a.forceFinished(z10);
    }

    @Override // p295jj.RFQ3AA8
    public int ivfTYNl() {
        return this.eszJ2B0a.getCurrY();
    }

    @Override // p295jj.RFQ3AA8
    public int zDWsfFRp() {
        return this.eszJ2B0a.getCurrX();
    }
}
