package p257ib;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.MNBnd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JmXmcSi {
    public static final MNBnd aXYSYCVY;
    public static final JmXmcSi eszJ2B0a;

    static {
        JmXmcSi jmXmcSi = new JmXmcSi();
        eszJ2B0a = jmXmcSi;
        Qq2TyU2J.osx7Pl0E("kotlinx.coroutines.fast.service.loader", true);
        aXYSYCVY = jmXmcSi.eszJ2B0a();
    }

    public final MNBnd eszJ2B0a() {
        Object next;
        MNBnd mNBndIvfTYNl;
        try {
            List list = SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(AXWzg4r.class, AXWzg4r.class.getClassLoader()).iterator()));
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iEszJ2B0a = ((AXWzg4r) next).eszJ2B0a();
                    do {
                        Object next2 = it2.next();
                        int iEszJ2B0a2 = ((AXWzg4r) next2).eszJ2B0a();
                        if (iEszJ2B0a < iEszJ2B0a2) {
                            next = next2;
                            iEszJ2B0a = iEszJ2B0a2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            AXWzg4r aXWzg4r = (AXWzg4r) next;
            if (aXWzg4r != null && (mNBndIvfTYNl = Jg4Z0Io9.ivfTYNl(aXWzg4r, list)) != null) {
                return mNBndIvfTYNl;
            }
            return Jg4Z0Io9.aXYSYCVY(null, null, 3, null);
        } catch (Throwable th2) {
            return Jg4Z0Io9.aXYSYCVY(th2, null, 2, null);
        }
    }
}
