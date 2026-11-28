package bcbyb2;

import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RB7yZ implements Runnable {
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 njNibPNp;
    public final /* synthetic */ QFe8e vo5p9AUA;

    public RB7yZ(QFe8e qFe8e, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = mkXy0K3;
        this.vo5p9AUA = qFe8e;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        IeaDhWyT ieaDhWyTRtsRj = this.vo5p9AUA.rtsRj();
        if (ieaDhWyTRtsRj.osx7Pl0E().f4bPf().nyeBEo()) {
            if (!ieaDhWyTRtsRj.osx7Pl0E().c1pvtY(ieaDhWyTRtsRj.zzb().currentTimeMillis()) && ieaDhWyTRtsRj.osx7Pl0E().rtsRj.eszJ2B0a() != 0) {
                lValueOf = Long.valueOf(ieaDhWyTRtsRj.osx7Pl0E().rtsRj.eszJ2B0a());
            }
            if (lValueOf != null) {
                this.vo5p9AUA.eszJ2B0a.d3penA().rrOpSI(this.njNibPNp, lValueOf.longValue());
            }
            try {
                this.njNibPNp.zPJpxWz(null);
            } catch (RemoteException e10) {
                this.vo5p9AUA.eszJ2B0a.dUI84().gA0EO().aXYSYCVY("getSessionId failed with exception", e10);
                return;
            }
        }
        ieaDhWyTRtsRj.dUI84().f4bPf().eszJ2B0a("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf != null) {
            this.vo5p9AUA.eszJ2B0a.d3penA().rrOpSI(this.njNibPNp, lValueOf.longValue());
        } else {
            this.njNibPNp.zPJpxWz(null);
        }
    }
}
