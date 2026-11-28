package p410nb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.QChIE25g;
import p257ib.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
    public static boolean gmzPK;
    public static final MY3jR njNibPNp = new MY3jR();
    public static final Object vo5p9AUA = new Object();
    public static final List zYD7SXW6 = new ArrayList();
    public static final Map xINpNt2d = new LinkedHashMap();

    public MY3jR() {
        super(QChIE25g.mK94T);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MY3jR) || (obj instanceof AAnYcst);
    }

    @Override // kotlinx.coroutines.QChIE25g
    public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        if (jAM6dcNA(th2)) {
            throw Lx1jI.INSTANCE;
        }
    }

    public final boolean jAM6dcNA(Throwable th2) {
        synchronized (vo5p9AUA) {
            if (!gmzPK) {
                return false;
            }
            if (njNibPNp.oyaOvpOs(th2)) {
                return true;
            }
            zYD7SXW6.add(th2);
            return false;
        }
    }

    public final boolean oyaOvpOs(Throwable th2) {
        Iterator it2 = xINpNt2d.values().iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(th2);
            z10 = true;
        }
        return z10;
    }
}
