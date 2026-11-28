package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QChIE25g implements androidx.work.VVpVRy {
    public static final String zDWsfFRp = androidx.work.H8UuVVi.rjljd6i("WMFgUpdater");
    public final w9r8y.MY3jR aXYSYCVY;
    public final weea2.Jg4Z0Io9 eLbhX59K;
    public final k5en3m.AAnYcst eszJ2B0a;

    public QChIE25g(WorkDatabase workDatabase, w9r8y.MY3jR mY3jR, k5en3m.AAnYcst aAnYcst) {
        this.aXYSYCVY = mY3jR;
        this.eszJ2B0a = aAnYcst;
        this.eLbhX59K = workDatabase.bsO5Vo();
    }

    public static /* synthetic */ Void aXYSYCVY(QChIE25g qChIE25g, UUID uuid, androidx.work.Bv3FS bv3FS, Context context) {
        qChIE25g.getClass();
        String string = uuid.toString();
        weea2.JmXmcSi jmXmcSiSMxPLer = qChIE25g.eLbhX59K.sMxPLer(string);
        if (jmXmcSiSMxPLer == null || jmXmcSiSMxPLer.aXYSYCVY.isFinished()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        qChIE25g.aXYSYCVY.eszJ2B0a(string, bv3FS);
        context.startService(androidx.work.impl.foreground.MY3jR.ivfTYNl(context, weea2.RkdvoZ.eszJ2B0a(jmXmcSiSMxPLer), bv3FS));
        return null;
    }

    @Override // androidx.work.VVpVRy
    public kh5243.N1vNRFSd eszJ2B0a(final Context context, final UUID uuid, final androidx.work.Bv3FS bv3FS) {
        return androidx.work.Jg4Z0Io9.osx7Pl0E(this.eszJ2B0a.zDWsfFRp(), "setForegroundAsync", new Function0() { // from class: androidx.work.impl.utils.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QChIE25g.aXYSYCVY(this.njNibPNp, uuid, bv3FS, context);
            }
        });
    }
}
