package irvr1b;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final Rational eszJ2B0a = new Rational(4, 3);
    public static final Rational aXYSYCVY = new Rational(3, 4);
    public static final Rational eLbhX59K = new Rational(16, 9);
    public static final Rational zDWsfFRp = new Rational(9, 16);

    /* JADX INFO: renamed from: irvr1b.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1460MY3jR implements Comparator {
        public final Rational gmzPK;
        public final Rational njNibPNp;
        public final RectF vo5p9AUA;

        public C1460MY3jR(Rational rational, Rational rational2) {
            this.njNibPNp = rational;
            this.gmzPK = rational2 == null ? new Rational(4, 3) : rational2;
            this.vo5p9AUA = zDWsfFRp(rational);
        }

        public final float aXYSYCVY(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        public final float eLbhX59K(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFZDWsfFRp = zDWsfFRp(rational);
            RectF rectFZDWsfFRp2 = zDWsfFRp(rational2);
            boolean zIvfTYNl = ivfTYNl(rectFZDWsfFRp, this.vo5p9AUA);
            boolean zIvfTYNl2 = ivfTYNl(rectFZDWsfFRp2, this.vo5p9AUA);
            if (zIvfTYNl && zIvfTYNl2) {
                return (int) Math.signum(aXYSYCVY(rectFZDWsfFRp) - aXYSYCVY(rectFZDWsfFRp2));
            }
            if (zIvfTYNl) {
                return -1;
            }
            if (zIvfTYNl2) {
                return 1;
            }
            return -((int) Math.signum(eLbhX59K(rectFZDWsfFRp, this.vo5p9AUA) - eLbhX59K(rectFZDWsfFRp2, this.vo5p9AUA)));
        }

        public final boolean ivfTYNl(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }

        public final RectF zDWsfFRp(Rational rational) {
            if (rational.floatValue() == this.gmzPK.floatValue()) {
                return new RectF(0.0f, 0.0f, this.gmzPK.getNumerator(), this.gmzPK.getDenominator());
            }
            return rational.floatValue() > this.gmzPK.floatValue() ? new RectF(0.0f, 0.0f, this.gmzPK.getNumerator(), (rational.getDenominator() * this.gmzPK.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.gmzPK.getDenominator()) / rational.getDenominator(), this.gmzPK.getDenominator());
        }
    }

    public static boolean aXYSYCVY(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (jo3h9.LNd998w.eLbhX59K(size) >= jo3h9.LNd998w.eLbhX59K(size2)) {
            return eLbhX59K(size, rational);
        }
        return false;
    }

    public static boolean eLbhX59K(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return zDWsfFRp(Math.max(0, height + (-16)), width, rational) || zDWsfFRp(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return zDWsfFRp(height, width, rational);
        }
        if (height % 16 == 0) {
            return zDWsfFRp(width, height, rational2);
        }
        return false;
    }

    public static boolean eszJ2B0a(Size size, Rational rational) {
        return aXYSYCVY(size, rational, jo3h9.LNd998w.eLbhX59K);
    }

    public static boolean zDWsfFRp(int i10, int i11, Rational rational) {
        wodoxfe.HicDZW.eszJ2B0a(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }
}
