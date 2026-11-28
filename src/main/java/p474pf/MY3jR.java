package p474pf;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Triple;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final Triple eszJ2B0a(double d10, double d11, double d12) {
        double d13 = d12 * d10;
        double d14 = (d11 * d13) / ((double) 100);
        return new Triple(Double.valueOf(d13), Double.valueOf(d14), Double.valueOf(new BigDecimal(d13 + d14).setScale(2, RoundingMode.HALF_UP).doubleValue()));
    }
}
