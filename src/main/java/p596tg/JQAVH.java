package p596tg;

import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final CWlPQz9u eszJ2B0a(CWlPQz9u incoming, CWlPQz9u previous, W7Cnq5 country, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(country, "country");
        int iAXYSYCVY = Lx1jI.eszJ2B0a.aXYSYCVY(country);
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        if (vVpVRy.eszJ2B0a(incoming.oZ7qYn(), country, z10) > iAXYSYCVY) {
            return previous;
        }
        String strELbhX59K = vVpVRy.eLbhX59K(incoming.oZ7qYn(), country, z10);
        if (strELbhX59K.length() == 0) {
            return new CWlPQz9u("", ECK8f.eszJ2B0a(0), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
        }
        String strAXYSYCVY = vVpVRy.aXYSYCVY(strELbhX59K, country);
        return new CWlPQz9u(strAXYSYCVY, ECK8f.eszJ2B0a(RangesKt.coerceIn(HicDZW.eszJ2B0a.aXYSYCVY(incoming.oZ7qYn(), Kuh1mAB7.rjljd6i(incoming.dUI84()), strAXYSYCVY), 0, strAXYSYCVY.length())), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
    }
}
