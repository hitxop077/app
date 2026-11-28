package p279j3;

import com.paytm.android.chat.utils.ItX6BnZf;
import java.math.RoundingMode;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final double eszJ2B0a;

    public AAnYcst(double d10, int i10, int i11) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public final double aXYSYCVY() {
        return eLbhX59K();
    }

    public final double eLbhX59K() {
        return ItX6BnZf.zDWsfFRp(Double.valueOf(zDWsfFRp() + ivfTYNl()), 2, RoundingMode.HALF_EVEN);
    }

    public final double eszJ2B0a() {
        return zDWsfFRp();
    }

    public final double ivfTYNl() {
        if (this.eszJ2B0a <= 0.0d || zDWsfFRp() <= 0.0d) {
            return 0.0d;
        }
        return ItX6BnZf.zDWsfFRp(Double.valueOf(this.eszJ2B0a - (zDWsfFRp() * ((double) this.aXYSYCVY))), 2, RoundingMode.HALF_EVEN);
    }

    public final double zDWsfFRp() {
        int i10;
        double d10 = this.eszJ2B0a;
        if (d10 <= 0.0d || (i10 = this.aXYSYCVY) <= 0) {
            return 0.0d;
        }
        return ItX6BnZf.zDWsfFRp(Double.valueOf(d10 / ((double) i10)), 2, RoundingMode.FLOOR);
    }

    public /* synthetic */ AAnYcst(double d10, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, i10, (i12 & 4) != 0 ? 2 : i11);
    }
}
