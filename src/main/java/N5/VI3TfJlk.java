package N5;

import android.content.ContextWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static boolean aXYSYCVY;
    public static IDClkQ0 eLbhX59K;
    public static final LinkedHashSet eszJ2B0a = new LinkedHashSet();
    public static final QLaNltKD zDWsfFRp = YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a().plus(S104V.aXYSYCVY(null, 1, null)));

    public static void aXYSYCVY(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashSet linkedHashSet = eszJ2B0a;
        if (linkedHashSet.isEmpty() || aXYSYCVY) {
            return;
        }
        if (!((Boolean) SFMiYa.aXYSYCVY.getValue()).booleanValue()) {
            aXYSYCVY = true;
            eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(zDWsfFRp, null, null, new U080F(null), 3, null);
        } else {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                ((O5.N1vNRFSd) it2.next()).eszJ2B0a();
            }
        }
    }

    public static void eLbhX59K(O5.N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashSet linkedHashSet = eszJ2B0a;
        linkedHashSet.remove(listener);
        linkedHashSet.size();
        if (linkedHashSet.isEmpty() && aXYSYCVY) {
            IDClkQ0 iDClkQ0 = eLbhX59K;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            eLbhX59K = null;
            aXYSYCVY = false;
        }
    }

    public static void eszJ2B0a(O5.N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashSet linkedHashSet = eszJ2B0a;
        linkedHashSet.add(listener);
        linkedHashSet.size();
    }
}
