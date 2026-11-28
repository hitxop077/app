package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends JmXmcSi {
    public static final Pattern ivfTYNl = Pattern.compile("geo:([\\-0-9.]+),([\\-0-9.]+)(?:,([\\-0-9.]+))?(?:\\?(.*))?", 2);

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public VVpVRy rjljd6i(VI3TfJlk vI3TfJlk) {
        Matcher matcher = ivfTYNl.matcher(JmXmcSi.eLbhX59K(vI3TfJlk));
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(4);
        try {
            double d10 = Double.parseDouble(matcher.group(1));
            if (d10 <= 90.0d && d10 >= -90.0d) {
                double d11 = Double.parseDouble(matcher.group(2));
                if (d11 <= 180.0d && d11 >= -180.0d) {
                    double d12 = 0.0d;
                    if (matcher.group(3) != null) {
                        double d13 = Double.parseDouble(matcher.group(3));
                        if (d13 < 0.0d) {
                            return null;
                        }
                        d12 = d13;
                    }
                    return new VVpVRy(d10, d11, d12, strGroup);
                }
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
