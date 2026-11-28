package net.one97.paytm.pps;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VI3TfJlk {
    public static boolean eLbhX59K;
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public static final Object aXYSYCVY = new Object();
    public static final List zDWsfFRp = new ArrayList();
    public static final String ivfTYNl = "i2ats";
    public static final String osx7Pl0E = "a2ats";
    public static final String dUI84 = "initats";
    public static final int oZ7qYn = 8;

    public static final Unit oZ7qYn(long j10, long j11, long j12) {
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY(ivfTYNl, String.valueOf(j10), String.valueOf(j11), "", 0, j12);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(long j10, long j11, long j12) {
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY(osx7Pl0E, String.valueOf(j10), String.valueOf(j11), "", 0, j12);
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp() {
        List list;
        synchronized (aXYSYCVY) {
            eLbhX59K = true;
            List list2 = zDWsfFRp;
            list = CollectionsKt.toList(list2);
            list2.clear();
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
    }

    public static final Unit zPJpxWz(long j10) {
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY(dUI84, "", "", "", 0, j10);
        return Unit.INSTANCE;
    }

    public final void dUI84(final long j10, final long j11, final long j12) {
        qLLw0g(new Function0() { // from class: net.one97.paytm.pps.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.oZ7qYn(j10, j11, j12);
            }
        });
    }

    public final void ivfTYNl(final long j10, final long j11, final long j12) {
        qLLw0g(new Function0() { // from class: net.one97.paytm.pps.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.osx7Pl0E(j10, j11, j12);
            }
        });
    }

    public final void qLLw0g(Function0 function0) {
        boolean z10;
        synchronized (aXYSYCVY) {
            if (eLbhX59K) {
                z10 = true;
            } else {
                zDWsfFRp.add(function0);
                z10 = false;
            }
        }
        if (z10) {
            function0.invoke();
        }
    }

    public final void rjljd6i(final long j10) {
        qLLw0g(new Function0() { // from class: net.one97.paytm.pps.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.zPJpxWz(j10);
            }
        });
    }
}
