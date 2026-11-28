package androidx.compose.foundation.text;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk implements androidx.compose.ui.text.input.AfGFIA {
    public final androidx.compose.ui.text.input.AfGFIA aXYSYCVY;
    public final int eLbhX59K;
    public final int zDWsfFRp;

    public AjKBk(androidx.compose.ui.text.input.AfGFIA afGFIA, int i10, int i11) {
        this.aXYSYCVY = afGFIA;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }

    @Override // androidx.compose.ui.text.input.AfGFIA
    public int aXYSYCVY(int i10) {
        int iAXYSYCVY = this.aXYSYCVY.aXYSYCVY(i10);
        if (i10 >= 0 && i10 <= this.eLbhX59K) {
            Wg91SLQ.dUI84(iAXYSYCVY, this.zDWsfFRp, i10);
        }
        return iAXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.AfGFIA
    public int eszJ2B0a(int i10) {
        int iEszJ2B0a = this.aXYSYCVY.eszJ2B0a(i10);
        if (i10 >= 0 && i10 <= this.zDWsfFRp) {
            Wg91SLQ.oZ7qYn(iEszJ2B0a, this.eLbhX59K, i10);
        }
        return iEszJ2B0a;
    }
}
