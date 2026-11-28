package f5kfo1;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g {
    public final TextPaint aXYSYCVY;
    public boolean dUI84;
    public final int eLbhX59K;
    public final CharSequence eszJ2B0a;
    public BoringLayout.Metrics osx7Pl0E;
    public float zDWsfFRp = Float.NaN;
    public float ivfTYNl = Float.NaN;

    public QChIE25g(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = textPaint;
        this.eLbhX59K = i10;
    }

    public final float aXYSYCVY() {
        if (!Float.isNaN(this.zDWsfFRp)) {
            return this.zDWsfFRp;
        }
        BoringLayout.Metrics metricsEszJ2B0a = eszJ2B0a();
        float fCeil = metricsEszJ2B0a != null ? metricsEszJ2B0a.width : -1;
        if (fCeil < 0.0f) {
            CharSequence charSequence = this.eszJ2B0a;
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.aXYSYCVY));
        }
        if (O0DWnU.ivfTYNl(fCeil, this.eszJ2B0a, this.aXYSYCVY)) {
            fCeil += 0.5f;
        }
        this.zDWsfFRp = fCeil;
        return fCeil;
    }

    public final float eLbhX59K() {
        if (!Float.isNaN(this.ivfTYNl)) {
            return this.ivfTYNl;
        }
        float fELbhX59K = O0DWnU.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY);
        this.ivfTYNl = fELbhX59K;
        return fELbhX59K;
    }

    public final BoringLayout.Metrics eszJ2B0a() {
        if (!this.dUI84) {
            this.osx7Pl0E = Lx1jI.eszJ2B0a.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY, VaiTyLF.qLLw0g(this.eLbhX59K));
            this.dUI84 = true;
        }
        return this.osx7Pl0E;
    }
}
