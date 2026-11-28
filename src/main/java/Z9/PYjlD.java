package Z9;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PYjlD {
    public final XaeRKn aXYSYCVY;
    public final kotlinx.coroutines.QLaNltKD dUI84;
    public final OQ2mkx eLbhX59K;
    public final QKCGraM eszJ2B0a;
    public final TelephonyManager ivfTYNl;
    public volatile Rule oZ7qYn;
    public final AtomicBoolean osx7Pl0E;
    public volatile int rjljd6i;
    public final Context zDWsfFRp;
    public volatile boolean zPJpxWz;

    public PYjlD(Context context, QKCGraM onUnsafe, XaeRKn onSafe, OQ2mkx log) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onUnsafe, "onUnsafe");
        Intrinsics.checkNotNullParameter(onSafe, "onSafe");
        Intrinsics.checkNotNullParameter(log, "log");
        this.eszJ2B0a = onUnsafe;
        this.aXYSYCVY = onSafe;
        this.eLbhX59K = log;
        Context applicationContext = context.getApplicationContext();
        this.zDWsfFRp = applicationContext;
        Object systemService = applicationContext.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        this.ivfTYNl = (TelephonyManager) systemService;
        this.osx7Pl0E = new AtomicBoolean(false);
        this.dUI84 = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
    }

    public static final void eszJ2B0a(PYjlD pYjlD, int i10) {
        if (pYjlD.osx7Pl0E.get() && i10 != pYjlD.rjljd6i) {
            pYjlD.rjljd6i = i10;
            if (i10 == 0) {
                boolean z10 = pYjlD.zPJpxWz;
                pYjlD.zPJpxWz = false;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(pYjlD.dUI84, null, null, new OSWQdga(z10, pYjlD, null), 3, null);
            } else if (i10 == 1) {
                pYjlD.eLbhX59K.invoke("CALL_MONITOR", "Ringing");
            } else {
                if (i10 != 2) {
                    return;
                }
                pYjlD.zPJpxWz = true;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(pYjlD.dUI84, null, null, new ItX6BnZf(pYjlD, null), 3, null);
            }
        }
    }

    public final void aXYSYCVY(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        this.oZ7qYn = ruleObject;
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this.zDWsfFRp, "android.permission.READ_PHONE_STATE") != 0) {
            this.eLbhX59K.invoke("CALL_MONITOR", "READ_PHONE_STATE permission not granted");
            return;
        }
        if (!this.osx7Pl0E.compareAndSet(false, true)) {
            this.eLbhX59K.invoke("CALL_MONITOR", "Already monitoring");
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            this.ivfTYNl.registerTelephonyCallback(this.zDWsfFRp.getMainExecutor(), new IDClkQ0(this));
        } else {
            this.ivfTYNl.listen(new Uax1Qkb(this), 32);
        }
        this.eLbhX59K.invoke("CALL_MONITOR", "Voice call monitoring started");
    }
}
