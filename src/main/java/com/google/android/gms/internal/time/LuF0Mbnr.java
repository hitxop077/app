package com.google.android.gms.internal.time;

import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LuF0Mbnr extends FjpcyPCD {
    public static final AtomicLong dUI84;
    public static final boolean eLbhX59K;
    public static final boolean ivfTYNl;
    public static final ConcurrentLinkedQueue oZ7qYn;
    public static final AtomicReference osx7Pl0E;
    public static final boolean zDWsfFRp;
    public volatile O4Wup9pT aXYSYCVY;

    static {
        String str = Build.FINGERPRINT;
        eLbhX59K = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zDWsfFRp = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        ivfTYNl = "eng".equals(str3) || "userdebug".equals(str3);
        osx7Pl0E = new AtomicReference();
        dUI84 = new AtomicLong();
        oZ7qYn = new ConcurrentLinkedQueue();
    }

    public LuF0Mbnr(String str) {
        super(str);
        if (eLbhX59K || zDWsfFRp) {
            this.aXYSYCVY = new C0PPI().dUI84(zDWsfFRp());
        } else if (ivfTYNl) {
            this.aXYSYCVY = T7aDR.osx7Pl0E().eszJ2B0a(false).dUI84(zDWsfFRp());
        } else {
            this.aXYSYCVY = null;
        }
    }

    public static O4Wup9pT ivfTYNl(String str) {
        char cCharAt;
        AtomicReference atomicReference = osx7Pl0E;
        if (atomicReference.get() != null) {
            return ((QKCGraM) atomicReference.get()).dUI84(str);
        }
        int length = str.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
            cCharAt = str.charAt(length);
            if (cCharAt == '$') {
                str = str.replace(Typography.dollar, '.');
                break;
            }
        } while (cCharAt != '.');
        LuF0Mbnr luF0Mbnr = new LuF0Mbnr(str);
        IWl30kg.eszJ2B0a.offer(luF0Mbnr);
        if (osx7Pl0E.get() != null) {
            while (true) {
                LuF0Mbnr luF0Mbnr2 = (LuF0Mbnr) IWl30kg.eszJ2B0a.poll();
                if (luF0Mbnr2 == null) {
                    break;
                }
                luF0Mbnr2.aXYSYCVY = ((QKCGraM) osx7Pl0E.get()).dUI84(luF0Mbnr2.zDWsfFRp());
            }
            osx7Pl0E();
        }
        return luF0Mbnr;
    }

    public static void osx7Pl0E() {
        while (true) {
            TeLT1 teLT1 = (TeLT1) oZ7qYn.poll();
            if (teLT1 == null) {
                return;
            }
            dUI84.getAndDecrement();
            O4Wup9pT o4Wup9pTAXYSYCVY = teLT1.aXYSYCVY();
            JnxaAci jnxaAciEszJ2B0a = teLT1.eszJ2B0a();
            if (jnxaAciEszJ2B0a.uTIfLNK0() || o4Wup9pTAXYSYCVY.eLbhX59K(jnxaAciEszJ2B0a.dUI84())) {
                o4Wup9pTAXYSYCVY.aXYSYCVY(jnxaAciEszJ2B0a);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final void aXYSYCVY(JnxaAci jnxaAci) {
        if (this.aXYSYCVY != null) {
            this.aXYSYCVY.aXYSYCVY(jnxaAci);
            return;
        }
        if (dUI84.incrementAndGet() > 20) {
            oZ7qYn.poll();
        }
        oZ7qYn.offer(new TeLT1(this, jnxaAci));
        if (this.aXYSYCVY != null) {
            osx7Pl0E();
        }
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final boolean eLbhX59K(Level level) {
        return this.aXYSYCVY == null || this.aXYSYCVY.eLbhX59K(level);
    }

    @Override // com.google.android.gms.internal.time.FjpcyPCD, com.google.android.gms.internal.time.O4Wup9pT
    public final void eszJ2B0a(RuntimeException runtimeException, JnxaAci jnxaAci) {
        if (this.aXYSYCVY != null) {
            this.aXYSYCVY.eszJ2B0a(runtimeException, jnxaAci);
        }
    }
}
