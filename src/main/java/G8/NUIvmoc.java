package G8;

import android.content.Context;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class NUIvmoc extends p497q7.Lx1jI {
    public static final NUIvmoc rtsRj = new NUIvmoc();

    public final String i79wcYC(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.##").format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final ArrayList vZVj6pRS(Context context) {
        return new ArrayList();
    }

    public final String x2wCHV(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.00").format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String yTRok27e(double d10) {
        if (StringsKt.indexOf$default((CharSequence) i79wcYC(d10), ".", 0, false, 6, (Object) null) > 0) {
            if (d10 >= 1.0d || d10 <= 0.0d) {
                return x2wCHV(d10);
            }
            return "0" + x2wCHV(d10);
        }
        if (d10 >= 1.0d || d10 <= 0.0d) {
            return i79wcYC(d10);
        }
        return "0" + i79wcYC(d10);
    }
}
