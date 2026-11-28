package p625uf;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public String aXYSYCVY;
    public Double eLbhX59K;
    public final String eszJ2B0a;
    public Double ivfTYNl;
    public Double oZ7qYn;
    public String osx7Pl0E;
    public String zDWsfFRp;
    public String dUI84 = "";
    public String rjljd6i = "";

    public MY3jR(String str) {
        this.eszJ2B0a = str;
    }

    public final String aXYSYCVY() {
        if (this.oZ7qYn == null) {
            return this.dUI84;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{eszJ2B0a()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Double dUI84() {
        return StringsKt.toDoubleOrNull(this.rjljd6i);
    }

    public final Double eLbhX59K() {
        return this.ivfTYNl;
    }

    public final Double eszJ2B0a() {
        Double d10 = this.ivfTYNl;
        if (d10 == null) {
            return null;
        }
        double dDoubleValue = d10.doubleValue();
        Double d11 = this.oZ7qYn;
        return Double.valueOf(new BigDecimal(dDoubleValue + (d11 != null ? d11.doubleValue() : 0.0d)).setScale(2, RoundingMode.HALF_UP).doubleValue());
    }

    public final Double ivfTYNl() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.rjljd6i;
    }

    public final String osx7Pl0E() {
        return this.oZ7qYn != null ? ZTkvew3.osx7Pl0E(String.valueOf(eszJ2B0a())) : this.aXYSYCVY;
    }

    public final void q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strUYRSwDm = VVpVRy.uYRSwDm(value);
        if (strUYRSwDm == null) {
            strUYRSwDm = "";
        }
        this.rjljd6i = strUYRSwDm;
    }

    public final void qLLw0g(Double d10) {
        this.oZ7qYn = d10;
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final void zPJpxWz(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strUYRSwDm = VVpVRy.uYRSwDm(value);
        if (strUYRSwDm != null && StringsKt.endsWith$default(strUYRSwDm, ".", false, 2, (Object) null)) {
            strUYRSwDm = StringsKt.dropLast(strUYRSwDm, 1);
        }
        if (VVpVRy.z3luKc(strUYRSwDm)) {
            Intrinsics.checkNotNull(strUYRSwDm);
        } else {
            strUYRSwDm = "";
        }
        this.dUI84 = strUYRSwDm;
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(strUYRSwDm);
        this.aXYSYCVY = strOsx7Pl0E;
        Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        this.eLbhX59K = doubleOrNull;
        this.zDWsfFRp = this.dUI84;
        this.ivfTYNl = doubleOrNull;
        this.osx7Pl0E = this.aXYSYCVY;
    }
}
