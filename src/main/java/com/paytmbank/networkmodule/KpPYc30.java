package com.paytmbank.networkmodule;

import android.os.Handler;
import android.os.HandlerThread;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class KpPYc30 {
    public static Db8eU7XV aXYSYCVY;
    public static final Runnable dUI84;
    public static boolean eLbhX59K;
    public static final KpPYc30 eszJ2B0a = new KpPYc30();
    public static final Handler ivfTYNl;
    public static final androidx.lifecycle.AfGFIA osx7Pl0E;
    public static final List zDWsfFRp;

    static {
        Db8eU7XV db8eU7XV = Db8eU7XV.UNDEFINED;
        aXYSYCVY = db8eU7XV;
        List listSynchronizedList = Collections.synchronizedList(new DrXCNOo9());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        zDWsfFRp = listSynchronizedList;
        HandlerThread handlerThread = new HandlerThread("timerThread", 10);
        osx7Pl0E = new androidx.lifecycle.AfGFIA(db8eU7XV);
        handlerThread.start();
        ivfTYNl = new Handler(handlerThread.getLooper());
        dUI84 = new Runnable() { // from class: com.paytmbank.networkmodule.D4KLUvX
            @Override // java.lang.Runnable
            public final void run() {
                KpPYc30.ivfTYNl();
            }
        };
    }

    public static void aXYSYCVY(ItX6BnZf itX6BnZf) {
        synchronized (eszJ2B0a) {
            try {
                Runnable runnable = itX6BnZf.rJCQt16;
                if (runnable != null && !itX6BnZf.nyeBEo && aXYSYCVY != Db8eU7XV.NO_INTERNET) {
                    Handler handler = ivfTYNl;
                    if (handler != null) {
                        handler.postDelayed(runnable, PBNetworkModule.getConnectionThreshold());
                    }
                    itX6BnZf.eTQUrp++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void dUI84(Db8eU7XV state) {
        Intrinsics.checkNotNullParameter(state, "state");
        aXYSYCVY = state;
        osx7Pl0E.postValue(state);
        aXYSYCVY.name();
    }

    public static void eLbhX59K(Db8eU7XV db8eU7XV) {
        Db8eU7XV db8eU7XV2;
        List list = zDWsfFRp;
        list.add(new Q5YIo(db8eU7XV, System.currentTimeMillis()));
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (System.currentTimeMillis() - ((Q5YIo) listIterator.next()).aXYSYCVY > PBNetworkModule.getNetworkStateExpiry()) {
                listIterator.remove();
            }
        }
        rjljd6i();
        Iterator it2 = zDWsfFRp.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            Db8eU7XV db8eU7XV3 = ((Q5YIo) it2.next()).eszJ2B0a;
            if (db8eU7XV3 == Db8eU7XV.GOOD) {
                i10++;
            }
            if (db8eU7XV3 == Db8eU7XV.POOR) {
                i11++;
            }
        }
        if (i10 > i11) {
            db8eU7XV2 = Db8eU7XV.GOOD;
        } else {
            db8eU7XV2 = i11 > i10 ? Db8eU7XV.POOR : Db8eU7XV.UNDEFINED;
        }
        db8eU7XV2.name();
        if (db8eU7XV2 != aXYSYCVY) {
            dUI84(db8eU7XV2);
        }
        if (eLbhX59K) {
            ivfTYNl.removeCallbacks(dUI84);
        }
        ivfTYNl.postDelayed(dUI84, PBNetworkModule.getNetworkStateExpiry());
        eLbhX59K = true;
    }

    public static final void eszJ2B0a() {
        synchronized (eszJ2B0a) {
            try {
                Handler handler = ivfTYNl;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                zDWsfFRp.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void ivfTYNl() {
        synchronized (eszJ2B0a) {
            Db8eU7XV db8eU7XV = Db8eU7XV.UNDEFINED;
            dUI84(db8eU7XV);
            Objects.toString(db8eU7XV);
            eLbhX59K = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void oZ7qYn(String str, ItX6BnZf itX6BnZf) {
        synchronized (eszJ2B0a) {
            Db8eU7XV db8eU7XV = Db8eU7XV.POOR;
            eLbhX59K(db8eU7XV);
            itX6BnZf.wtGiK9b = db8eU7XV;
            aXYSYCVY(itX6BnZf);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void osx7Pl0E(ItX6BnZf matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        synchronized (eszJ2B0a) {
            try {
                Runnable runnable = matrix.rJCQt16;
                if (runnable != null) {
                    Handler handler = ivfTYNl;
                    if (handler != null) {
                        handler.removeCallbacks(runnable);
                    }
                    matrix.rJCQt16 = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void rjljd6i() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = zDWsfFRp.iterator();
        while (it2.hasNext()) {
            sb2.append(((Q5YIo) it2.next()).eszJ2B0a.name());
            sb2.append(", ");
        }
    }

    public static final void zDWsfFRp(final String domainName, final ItX6BnZf matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        matrix.rJCQt16 = new Runnable() { // from class: com.paytmbank.networkmodule.IJQvNt
            @Override // java.lang.Runnable
            public final void run() {
                KpPYc30.oZ7qYn(domainName, matrix);
            }
        };
        aXYSYCVY(matrix);
    }
}
