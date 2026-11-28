package wavr5b6k;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy implements Spannable {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final TextDirectionHeuristic aXYSYCVY;
        public final int eLbhX59K;
        public final TextPaint eszJ2B0a;
        public final PrecomputedText.Params ivfTYNl;
        public final int zDWsfFRp;

        /* JADX INFO: renamed from: wavr5b6k.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2313MY3jR {
            public final TextPaint eszJ2B0a;
            public int eLbhX59K = 1;
            public int zDWsfFRp = 1;
            public TextDirectionHeuristic aXYSYCVY = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C2313MY3jR(TextPaint textPaint) {
                this.eszJ2B0a = textPaint;
            }

            public C2313MY3jR aXYSYCVY(int i10) {
                this.eLbhX59K = i10;
                return this;
            }

            public C2313MY3jR eLbhX59K(int i10) {
                this.zDWsfFRp = i10;
                return this;
            }

            public MY3jR eszJ2B0a() {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            }

            public C2313MY3jR zDWsfFRp(TextDirectionHeuristic textDirectionHeuristic) {
                this.aXYSYCVY = textDirectionHeuristic;
                return this;
            }
        }

        public MY3jR(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.ivfTYNl = Bv3FS.eszJ2B0a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.ivfTYNl = null;
            }
            this.eszJ2B0a = textPaint;
            this.aXYSYCVY = textDirectionHeuristic;
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
        }

        public int aXYSYCVY() {
            return this.eLbhX59K;
        }

        public int eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return eszJ2B0a(mY3jR) && this.aXYSYCVY == mY3jR.zDWsfFRp();
        }

        public boolean eszJ2B0a(MY3jR mY3jR) {
            if (this.eLbhX59K != mY3jR.aXYSYCVY() || this.zDWsfFRp != mY3jR.eLbhX59K() || this.eszJ2B0a.getTextSize() != mY3jR.ivfTYNl().getTextSize() || this.eszJ2B0a.getTextScaleX() != mY3jR.ivfTYNl().getTextScaleX() || this.eszJ2B0a.getTextSkewX() != mY3jR.ivfTYNl().getTextSkewX() || this.eszJ2B0a.getLetterSpacing() != mY3jR.ivfTYNl().getLetterSpacing() || !TextUtils.equals(this.eszJ2B0a.getFontFeatureSettings(), mY3jR.ivfTYNl().getFontFeatureSettings()) || this.eszJ2B0a.getFlags() != mY3jR.ivfTYNl().getFlags() || !this.eszJ2B0a.getTextLocales().equals(mY3jR.ivfTYNl().getTextLocales())) {
                return false;
            }
            if (this.eszJ2B0a.getTypeface() == null) {
                return mY3jR.ivfTYNl().getTypeface() == null;
            }
            return this.eszJ2B0a.getTypeface().equals(mY3jR.ivfTYNl().getTypeface());
        }

        public int hashCode() {
            return wodoxfe.LNd998w.aXYSYCVY(Float.valueOf(this.eszJ2B0a.getTextSize()), Float.valueOf(this.eszJ2B0a.getTextScaleX()), Float.valueOf(this.eszJ2B0a.getTextSkewX()), Float.valueOf(this.eszJ2B0a.getLetterSpacing()), Integer.valueOf(this.eszJ2B0a.getFlags()), this.eszJ2B0a.getTextLocales(), this.eszJ2B0a.getTypeface(), Boolean.valueOf(this.eszJ2B0a.isElegantTextHeight()), this.aXYSYCVY, Integer.valueOf(this.eLbhX59K), Integer.valueOf(this.zDWsfFRp));
        }

        public TextPaint ivfTYNl() {
            return this.eszJ2B0a;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.eszJ2B0a.getTextSize());
            sb2.append(", textScaleX=" + this.eszJ2B0a.getTextScaleX());
            sb2.append(", textSkewX=" + this.eszJ2B0a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.eszJ2B0a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.eszJ2B0a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.eszJ2B0a.getTextLocales());
            sb2.append(", typeface=" + this.eszJ2B0a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.eszJ2B0a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.aXYSYCVY);
            sb2.append(", breakStrategy=" + this.eLbhX59K);
            sb2.append(", hyphenationFrequency=" + this.zDWsfFRp);
            sb2.append("}");
            return sb2.toString();
        }

        public TextDirectionHeuristic zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public MY3jR(PrecomputedText.Params params) {
            this.eszJ2B0a = params.getTextPaint();
            this.aXYSYCVY = params.getTextDirection();
            this.eLbhX59K = params.getBreakStrategy();
            this.zDWsfFRp = params.getHyphenationFrequency();
            this.ivfTYNl = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
