package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class O0DWnU implements androidx.work.AfGFIA {
    public static final String eLbhX59K = androidx.work.H8UuVVi.rjljd6i("WorkProgressUpdater");
    public final k5en3m.AAnYcst aXYSYCVY;
    public final WorkDatabase eszJ2B0a;

    public O0DWnU(WorkDatabase workDatabase, k5en3m.AAnYcst aAnYcst) {
        this.eszJ2B0a = workDatabase;
        this.aXYSYCVY = aAnYcst;
    }

    public static /* synthetic */ Void aXYSYCVY(O0DWnU o0DWnU, UUID uuid, androidx.work.XbU7b xbU7b) {
        o0DWnU.getClass();
        String string = uuid.toString();
        androidx.work.H8UuVVi h8UuVViIvfTYNl = androidx.work.H8UuVVi.ivfTYNl();
        String str = eLbhX59K;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Updating progress for " + uuid + " (" + xbU7b + ")");
        o0DWnU.eszJ2B0a.beginTransaction();
        try {
            weea2.JmXmcSi jmXmcSiSMxPLer = o0DWnU.eszJ2B0a.bsO5Vo().sMxPLer(string);
            if (jmXmcSiSMxPLer == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (jmXmcSiSMxPLer.aXYSYCVY == androidx.work.QLaNltKD.RFQ3AA8.RUNNING) {
                o0DWnU.eszJ2B0a.n84TFkA9().aXYSYCVY(new weea2.Gyx10a(string, xbU7b));
            } else {
                androidx.work.H8UuVVi.ivfTYNl().qLLw0g(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            o0DWnU.eszJ2B0a.setTransactionSuccessful();
            o0DWnU.eszJ2B0a.endTransaction();
            return null;
        } catch (Throwable th2) {
            try {
                androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(eLbhX59K, "Error updating Worker progress", th2);
                throw th2;
            } catch (Throwable th3) {
                o0DWnU.eszJ2B0a.endTransaction();
                throw th3;
            }
        }
    }

    @Override // androidx.work.AfGFIA
    public kh5243.N1vNRFSd eszJ2B0a(Context context, final UUID uuid, final androidx.work.XbU7b xbU7b) {
        return androidx.work.Jg4Z0Io9.osx7Pl0E(this.aXYSYCVY.zDWsfFRp(), "updateProgress", new Function0() { // from class: androidx.work.impl.utils.UvR31Td
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O0DWnU.aXYSYCVY(this.njNibPNp, uuid, xbU7b);
            }
        });
    }
}
