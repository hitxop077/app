package p534rf;

import Je.JQAVH;
import java.util.Map;
import java.util.NavigableMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final JQAVH eszJ2B0a;

    public RFQ3AA8(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public final Pair aXYSYCVY(String str, Double d10, double d11, boolean z10, NavigableMap suffixes) {
        Intrinsics.checkNotNullParameter(suffixes, "suffixes");
        if (d10 == null || d10.doubleValue() <= 0.0d) {
            return new Pair(Boolean.FALSE, null);
        }
        if (d11 <= d10.doubleValue()) {
            return new Pair(Boolean.FALSE, null);
        }
        Boolean bool = Boolean.TRUE;
        if (str == null) {
            str = z10 ? this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_gallary_scanmax_limit_error, eszJ2B0a((long) d10.doubleValue(), suffixes)) : this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_global_receiver_max_limit_error, eszJ2B0a((long) d10.doubleValue(), suffixes));
        }
        return new Pair(bool, str);
    }

    public final String eszJ2B0a(long j10, NavigableMap navigableMap) {
        StringBuilder sb2;
        try {
            if (j10 < 1000) {
                return String.valueOf(j10);
            }
            Map.Entry entryFloorEntry = navigableMap.floorEntry(Long.valueOf(j10));
            Long l10 = (Long) entryFloorEntry.getKey();
            String str = (String) entryFloorEntry.getValue();
            long j11 = 10;
            long jLongValue = j10 / (l10.longValue() / j11);
            if (jLongValue >= 100 || jLongValue / 10.0d == jLongValue / j11) {
                long j12 = jLongValue / j11;
                sb2 = new StringBuilder();
                sb2.append(j12);
                sb2.append(str);
            } else {
                sb2 = new StringBuilder();
                sb2.append(jLongValue / 10.0d);
                sb2.append(str);
            }
            return sb2.toString();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return String.valueOf(j10);
        }
    }
}
