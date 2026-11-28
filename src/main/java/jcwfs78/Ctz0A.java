package jcwfs78;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Ctz0A implements OnCompleteListener {
    public final AAnYcst gmzPK;
    public final XbU7b njNibPNp;
    public final int vo5p9AUA;
    public final long xINpNt2d;
    public final long zYD7SXW6;

    public Ctz0A(XbU7b xbU7b, int i10, AAnYcst aAnYcst, long j10, long j11, String str, String str2) {
        this.njNibPNp = xbU7b;
        this.vo5p9AUA = i10;
        this.gmzPK = aAnYcst;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = j11;
    }

    public static ConnectionTelemetryConfiguration aXYSYCVY(KpPYc30 kpPYc30, f5zilcb.RFQ3AA8 rfq3aa8, int i10) {
        int[] iArrQ1ORKN;
        int[] iArrYxejkub;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationSgXstV = rfq3aa8.sgXstV();
        if (connectionTelemetryConfigurationSgXstV == null || !connectionTelemetryConfigurationSgXstV.egsKh() || ((iArrQ1ORKN = connectionTelemetryConfigurationSgXstV.q1ORKN()) != null ? !an89d.AAnYcst.eszJ2B0a(iArrQ1ORKN, i10) : !((iArrYxejkub = connectionTelemetryConfigurationSgXstV.yxejkub()) == null || !an89d.AAnYcst.eszJ2B0a(iArrYxejkub, i10))) || kpPYc30.rJCQt16() >= connectionTelemetryConfigurationSgXstV.qLLw0g()) {
            return null;
        }
        return connectionTelemetryConfigurationSgXstV;
    }

    public static Ctz0A eszJ2B0a(XbU7b xbU7b, int i10, AAnYcst aAnYcst) {
        boolean zEgsKh;
        if (!xbU7b.ivfTYNl()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationEszJ2B0a = f5zilcb.SFMiYa.aXYSYCVY().eszJ2B0a();
        if (rootTelemetryConfigurationEszJ2B0a == null) {
            zEgsKh = true;
        } else {
            if (!rootTelemetryConfigurationEszJ2B0a.yxejkub()) {
                return null;
            }
            zEgsKh = rootTelemetryConfigurationEszJ2B0a.egsKh();
            KpPYc30 kpPYc30OyaOvpOs = xbU7b.oyaOvpOs(aAnYcst);
            if (kpPYc30OyaOvpOs != null) {
                if (!(kpPYc30OyaOvpOs.rtsRj() instanceof f5zilcb.RFQ3AA8)) {
                    return null;
                }
                f5zilcb.RFQ3AA8 rfq3aa8 = (f5zilcb.RFQ3AA8) kpPYc30OyaOvpOs.rtsRj();
                if (rfq3aa8.aNB31q() && !rfq3aa8.ivfTYNl()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationAXYSYCVY = aXYSYCVY(kpPYc30OyaOvpOs, rfq3aa8, i10);
                    if (connectionTelemetryConfigurationAXYSYCVY == null) {
                        return null;
                    }
                    kpPYc30OyaOvpOs.jdF33N();
                    zEgsKh = connectionTelemetryConfigurationAXYSYCVY.fIz14cTt();
                }
            }
        }
        return new Ctz0A(xbU7b, i10, aAnYcst, zEgsKh ? System.currentTimeMillis() : 0L, zEgsKh ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
  0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        KpPYc30 kpPYc30OyaOvpOs;
        int iFIz14cTt;
        int i10;
        int i11;
        int iQ1ORKN;
        long j10;
        long j11;
        if (this.njNibPNp.ivfTYNl()) {
            RootTelemetryConfiguration rootTelemetryConfigurationEszJ2B0a = f5zilcb.SFMiYa.aXYSYCVY().eszJ2B0a();
            if ((rootTelemetryConfigurationEszJ2B0a == null || rootTelemetryConfigurationEszJ2B0a.yxejkub()) && (kpPYc30OyaOvpOs = this.njNibPNp.oyaOvpOs(this.gmzPK)) != null && (kpPYc30OyaOvpOs.rtsRj() instanceof f5zilcb.RFQ3AA8)) {
                f5zilcb.RFQ3AA8 rfq3aa8 = (f5zilcb.RFQ3AA8) kpPYc30OyaOvpOs.rtsRj();
                int i12 = 0;
                boolean zEgsKh = this.zYD7SXW6 > 0;
                int iGA0EO = rfq3aa8.gA0EO();
                int iYxejkub = 100;
                if (rootTelemetryConfigurationEszJ2B0a != null) {
                    zEgsKh &= rootTelemetryConfigurationEszJ2B0a.egsKh();
                    int iQLLw0g = rootTelemetryConfigurationEszJ2B0a.qLLw0g();
                    int iQ1ORKN2 = rootTelemetryConfigurationEszJ2B0a.q1ORKN();
                    iFIz14cTt = rootTelemetryConfigurationEszJ2B0a.fIz14cTt();
                    if (rfq3aa8.aNB31q() && !rfq3aa8.ivfTYNl()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationAXYSYCVY = aXYSYCVY(kpPYc30OyaOvpOs, rfq3aa8, this.vo5p9AUA);
                        if (connectionTelemetryConfigurationAXYSYCVY == null) {
                            return;
                        }
                        boolean z10 = connectionTelemetryConfigurationAXYSYCVY.fIz14cTt() && this.zYD7SXW6 > 0;
                        iQ1ORKN2 = connectionTelemetryConfigurationAXYSYCVY.qLLw0g();
                        zEgsKh = z10;
                    }
                    i11 = iQLLw0g;
                    i10 = iQ1ORKN2;
                } else {
                    iFIz14cTt = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                XbU7b xbU7b = this.njNibPNp;
                int iElapsedRealtime = -1;
                if (task.jAM6dcNA()) {
                    iQ1ORKN = 0;
                } else if (task.mTWLV()) {
                    i12 = iYxejkub;
                    iQ1ORKN = -1;
                } else {
                    Exception excUTIfLNK0 = task.uTIfLNK0();
                    if (excUTIfLNK0 instanceof ApiException) {
                        Status status = ((ApiException) excUTIfLNK0).getStatus();
                        iYxejkub = status.yxejkub();
                        ConnectionResult connectionResultQLLw0g = status.qLLw0g();
                        if (connectionResultQLLw0g == null) {
                            i12 = iYxejkub;
                            iQ1ORKN = -1;
                        } else {
                            iQ1ORKN = connectionResultQLLw0g.q1ORKN();
                            i12 = iYxejkub;
                        }
                    } else {
                        i12 = 101;
                        iQ1ORKN = -1;
                    }
                }
                if (zEgsKh) {
                    long j12 = this.zYD7SXW6;
                    long j13 = this.xINpNt2d;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                xbU7b.gA0EO(new MethodInvocation(this.vo5p9AUA, i12, iQ1ORKN, j10, j11, null, null, iGA0EO, iElapsedRealtime), iFIz14cTt, i11, i10);
            }
        }
    }
}
