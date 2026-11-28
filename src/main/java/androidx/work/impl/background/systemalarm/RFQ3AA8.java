package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.H8UuVVi;
import androidx.work.impl.RkdvoZ;
import androidx.work.impl.constraints.HicDZW;
import androidx.work.impl.constraints.JQAVH;
import androidx.work.impl.constraints.XbU7b;
import androidx.work.impl.utils.AfGFIA;
import androidx.work.impl.utils.QLaNltKD;
import java.util.concurrent.Executor;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.UjGBKKw;
import weea2.JmXmcSi;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements XbU7b, QLaNltKD.MY3jR {
    public static final String cOkM2 = H8UuVVi.rjljd6i("DelayMetCommandHandler");
    public final UjGBKKw bBHqyf;
    public final RkdvoZ ca3iT;
    public final Executor dNE3s;
    public final Object fdmP9GD;
    public final VVpVRy gmzPK;
    public PowerManager.WakeLock i2VlO;
    public final Context njNibPNp;
    public final Executor pz7TsV;
    public final int vo5p9AUA;
    public int vskcqLTQ;
    public final HicDZW xINpNt2d;
    public volatile IDClkQ0 xnFvJEz;
    public final LNd998w zYD7SXW6;
    public boolean zigsCJW;

    public RFQ3AA8(Context context, int i10, LNd998w lNd998w, RkdvoZ rkdvoZ) {
        this.njNibPNp = context;
        this.vo5p9AUA = i10;
        this.zYD7SXW6 = lNd998w;
        this.gmzPK = rkdvoZ.eszJ2B0a();
        this.ca3iT = rkdvoZ;
        v1rhqhyl.VVpVRy vVpVRyWtGiK9b = lNd998w.dUI84().wtGiK9b();
        this.pz7TsV = lNd998w.osx7Pl0E().zDWsfFRp();
        this.dNE3s = lNd998w.osx7Pl0E().eLbhX59K();
        this.bBHqyf = lNd998w.osx7Pl0E().eszJ2B0a();
        this.xINpNt2d = new HicDZW(vVpVRyWtGiK9b);
        this.zigsCJW = false;
        this.vskcqLTQ = 0;
        this.fdmP9GD = new Object();
    }

    public void dUI84(boolean z10) {
        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "onExecuted " + this.gmzPK + ", " + z10);
        ivfTYNl();
        if (z10) {
            this.dNE3s.execute(new LNd998w.AAnYcst(this.zYD7SXW6, MY3jR.ivfTYNl(this.njNibPNp, this.gmzPK), this.vo5p9AUA));
        }
        if (this.zigsCJW) {
            this.dNE3s.execute(new LNd998w.AAnYcst(this.zYD7SXW6, MY3jR.aXYSYCVY(this.njNibPNp), this.vo5p9AUA));
        }
    }

    @Override // androidx.work.impl.constraints.XbU7b
    public void eLbhX59K(JmXmcSi jmXmcSi, androidx.work.impl.constraints.AAnYcst aAnYcst) {
        if (aAnYcst instanceof androidx.work.impl.constraints.AAnYcst.MY3jR) {
            this.pz7TsV.execute(new nedtf1r.RFQ3AA8(this));
        } else {
            this.pz7TsV.execute(new nedtf1r.AAnYcst(this));
        }
    }

    @Override // androidx.work.impl.utils.QLaNltKD.MY3jR
    public void eszJ2B0a(VVpVRy vVpVRy) {
        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Exceeded time limits on execution for " + vVpVRy);
        this.pz7TsV.execute(new nedtf1r.AAnYcst(this));
    }

    public final void ivfTYNl() {
        synchronized (this.fdmP9GD) {
            try {
                if (this.xnFvJEz != null) {
                    this.xnFvJEz.dUI84(null);
                }
                this.zYD7SXW6.oZ7qYn().aXYSYCVY(this.gmzPK);
                PowerManager.WakeLock wakeLock = this.i2VlO;
                if (wakeLock != null && wakeLock.isHeld()) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Releasing wakelock " + this.i2VlO + "for WorkSpec " + this.gmzPK);
                    this.i2VlO.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn() {
        if (this.vskcqLTQ != 0) {
            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Already started work for " + this.gmzPK);
            return;
        }
        this.vskcqLTQ = 1;
        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "onAllConstraintsMet for " + this.gmzPK);
        if (this.zYD7SXW6.ivfTYNl().yxejkub(this.ca3iT)) {
            this.zYD7SXW6.oZ7qYn().eszJ2B0a(this.gmzPK, 600000L, this);
        } else {
            ivfTYNl();
        }
    }

    public void osx7Pl0E() {
        String strAXYSYCVY = this.gmzPK.aXYSYCVY();
        this.i2VlO = AfGFIA.aXYSYCVY(this.njNibPNp, strAXYSYCVY + " (" + this.vo5p9AUA + ")");
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = cOkM2;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Acquiring wakelock " + this.i2VlO + "for WorkSpec " + strAXYSYCVY);
        this.i2VlO.acquire();
        JmXmcSi jmXmcSiSMxPLer = this.zYD7SXW6.dUI84().jdF33N().bsO5Vo().sMxPLer(strAXYSYCVY);
        if (jmXmcSiSMxPLer == null) {
            this.pz7TsV.execute(new nedtf1r.AAnYcst(this));
            return;
        }
        boolean zQ1ORKN = jmXmcSiSMxPLer.q1ORKN();
        this.zigsCJW = zQ1ORKN;
        if (zQ1ORKN) {
            this.xnFvJEz = JQAVH.eLbhX59K(this.xINpNt2d, jmXmcSiSMxPLer, this.bBHqyf, this);
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(str, "No constraints for " + strAXYSYCVY);
        this.pz7TsV.execute(new nedtf1r.RFQ3AA8(this));
    }

    public final void rjljd6i() {
        String strAXYSYCVY = this.gmzPK.aXYSYCVY();
        if (this.vskcqLTQ >= 2) {
            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Already stopped work for " + strAXYSYCVY);
            return;
        }
        this.vskcqLTQ = 2;
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = cOkM2;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Stopping work for WorkSpec " + strAXYSYCVY);
        this.dNE3s.execute(new LNd998w.AAnYcst(this.zYD7SXW6, MY3jR.osx7Pl0E(this.njNibPNp, this.gmzPK), this.vo5p9AUA));
        if (!this.zYD7SXW6.ivfTYNl().qLLw0g(this.gmzPK.aXYSYCVY())) {
            H8UuVVi.ivfTYNl().eszJ2B0a(str, "Processor does not have WorkSpec " + strAXYSYCVY + ". No need to reschedule");
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(str, "WorkSpec " + strAXYSYCVY + " needs to be rescheduled");
        this.dNE3s.execute(new LNd998w.AAnYcst(this.zYD7SXW6, MY3jR.ivfTYNl(this.njNibPNp, this.gmzPK), this.vo5p9AUA));
    }
}
