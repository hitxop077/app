package bcbyb2;

import android.util.SparseArray;
import com.google.android.gms.measurement.internal.zznk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TtSjNo implements kh5243.AAnYcst {
    public final /* synthetic */ QFe8e aXYSYCVY;
    public final /* synthetic */ zznk eszJ2B0a;

    public TtSjNo(QFe8e qFe8e, zznk zznkVar) {
        this.eszJ2B0a = zznkVar;
        this.aXYSYCVY = qFe8e;
    }

    public final void eszJ2B0a() {
        SparseArray sparseArrayCeTXybVl = this.aXYSYCVY.osx7Pl0E().ceTXybVl();
        zznk zznkVar = this.eszJ2B0a;
        sparseArrayCeTXybVl.put(zznkVar.gmzPK, Long.valueOf(zznkVar.vo5p9AUA));
        this.aXYSYCVY.osx7Pl0E().oyaOvpOs(sparseArrayCeTXybVl);
    }

    @Override // kh5243.AAnYcst
    public final void onFailure(Throwable th2) {
        this.aXYSYCVY.q1ORKN();
        this.aXYSYCVY.rjljd6i = false;
        if (!this.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.rD35B)) {
            this.aXYSYCVY.gGesuy64();
            this.aXYSYCVY.dUI84().gA0EO().aXYSYCVY("registerTriggerAsync failed with throwable", th2);
            return;
        }
        int iETQUrp = (this.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.bJd1xA) ? QFe8e.eTQUrp(this.aXYSYCVY, th2) : 2) - 1;
        if (iETQUrp == 0) {
            this.aXYSYCVY.dUI84().d3penA().eLbhX59K("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", O4dWSEah.oyaOvpOs(this.aXYSYCVY.uYRSwDm().jdF33N()), O4dWSEah.oyaOvpOs(th2.toString()));
            this.aXYSYCVY.zPJpxWz = 1;
            this.aXYSYCVY.u4hrVG5i().add(this.eszJ2B0a);
            return;
        }
        if (iETQUrp != 1) {
            if (iETQUrp != 2) {
                return;
            }
            this.aXYSYCVY.dUI84().gA0EO().eLbhX59K("registerTriggerAsync failed. Dropping URI. App ID, Throwable", O4dWSEah.oyaOvpOs(this.aXYSYCVY.uYRSwDm().jdF33N()), th2);
            eszJ2B0a();
            this.aXYSYCVY.zPJpxWz = 1;
            this.aXYSYCVY.gGesuy64();
            return;
        }
        this.aXYSYCVY.u4hrVG5i().add(this.eszJ2B0a);
        if (this.aXYSYCVY.zPJpxWz > 32) {
            this.aXYSYCVY.zPJpxWz = 1;
            this.aXYSYCVY.dUI84().d3penA().eLbhX59K("registerTriggerAsync failed. May try later. App ID, throwable", O4dWSEah.oyaOvpOs(this.aXYSYCVY.uYRSwDm().jdF33N()), O4dWSEah.oyaOvpOs(th2.toString()));
            return;
        }
        this.aXYSYCVY.dUI84().d3penA().zDWsfFRp("registerTriggerAsync failed. App ID, delay in seconds, throwable", O4dWSEah.oyaOvpOs(this.aXYSYCVY.uYRSwDm().jdF33N()), O4dWSEah.oyaOvpOs(String.valueOf(this.aXYSYCVY.zPJpxWz)), O4dWSEah.oyaOvpOs(th2.toString()));
        QFe8e qFe8e = this.aXYSYCVY;
        QFe8e.pwNLHN6(qFe8e, qFe8e.zPJpxWz);
        this.aXYSYCVY.zPJpxWz <<= 1;
    }

    @Override // kh5243.AAnYcst
    public final void onSuccess(Object obj) {
        this.aXYSYCVY.q1ORKN();
        if (!this.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.rD35B)) {
            this.aXYSYCVY.rjljd6i = false;
            this.aXYSYCVY.gGesuy64();
            this.aXYSYCVY.dUI84().jdF33N().aXYSYCVY("registerTriggerAsync ran. uri", this.eszJ2B0a.njNibPNp);
        } else {
            eszJ2B0a();
            this.aXYSYCVY.rjljd6i = false;
            this.aXYSYCVY.zPJpxWz = 1;
            this.aXYSYCVY.dUI84().jdF33N().aXYSYCVY("Successfully registered trigger URI", this.eszJ2B0a.njNibPNp);
            this.aXYSYCVY.gGesuy64();
        }
    }
}
