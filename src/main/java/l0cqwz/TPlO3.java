package l0cqwz;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TPlO3 implements ZnYtB8l, androidx.camera.core.AAnYcst.MY3jR, FtRxP0tp.MY3jR {
    public final PGzD6265 aXYSYCVY;
    public AliKj1I eLbhX59K;
    public final List ivfTYNl;
    public ZQB7k zDWsfFRp;
    public final Deque eszJ2B0a = new ArrayDeque();
    public boolean osx7Pl0E = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ VVpVRy eszJ2B0a;

        public MY3jR(VVpVRy vVpVRy) {
            this.eszJ2B0a = vVpVRy;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            TPlO3.this.aXYSYCVY.aXYSYCVY();
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (this.eszJ2B0a.aXYSYCVY()) {
                return;
            }
            int iOsx7Pl0E = ((androidx.camera.core.impl.CuakH3s9) this.eszJ2B0a.eszJ2B0a().get(0)).osx7Pl0E();
            if (th2 instanceof nuw20tz.TPlO3) {
                TPlO3.this.eLbhX59K.zPJpxWz(ZnYtB8l.MY3jR.eLbhX59K(iOsx7Pl0E, (nuw20tz.TPlO3) th2));
            } else {
                TPlO3.this.eLbhX59K.zPJpxWz(ZnYtB8l.MY3jR.eLbhX59K(iOsx7Pl0E, new nuw20tz.TPlO3(2, "Failed to submit capture request", th2)));
            }
            TPlO3.this.aXYSYCVY.aXYSYCVY();
        }
    }

    public TPlO3(PGzD6265 pGzD6265) {
        irvr1b.LksRT6.aXYSYCVY();
        this.aXYSYCVY = pGzD6265;
        this.ivfTYNl = new ArrayList();
    }

    public static /* synthetic */ void rjljd6i(TPlO3 tPlO3) {
        tPlO3.zDWsfFRp = null;
        tPlO3.qLLw0g();
    }

    @Override // l0cqwz.ZnYtB8l
    public void aXYSYCVY() {
        irvr1b.LksRT6.aXYSYCVY();
        this.osx7Pl0E = false;
        qLLw0g();
    }

    @Override // l0cqwz.ZnYtB8l
    public void dUI84(FtRxP0tp ftRxP0tp) {
        irvr1b.LksRT6.aXYSYCVY();
        this.eszJ2B0a.offer(ftRxP0tp);
        qLLw0g();
    }

    @Override // l0cqwz.ZnYtB8l
    public void eLbhX59K() {
        irvr1b.LksRT6.aXYSYCVY();
        nuw20tz.TPlO3 tPlO3 = new nuw20tz.TPlO3(3, "Camera is closed.", null);
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((FtRxP0tp) it2.next()).c1pvtY(tPlO3);
        }
        this.eszJ2B0a.clear();
        Iterator it3 = new ArrayList(this.ivfTYNl).iterator();
        while (it3.hasNext()) {
            ((ZQB7k) it3.next()).q1ORKN(tPlO3);
        }
    }

    @Override // l0cqwz.ZnYtB8l
    public void eszJ2B0a() {
        irvr1b.LksRT6.aXYSYCVY();
        this.osx7Pl0E = true;
        ZQB7k zQB7k = this.zDWsfFRp;
        if (zQB7k != null) {
            zQB7k.uTIfLNK0();
        }
    }

    @Override // l0cqwz.FtRxP0tp.MY3jR
    public void ivfTYNl(FtRxP0tp ftRxP0tp) {
        irvr1b.LksRT6.aXYSYCVY();
        BcXKTU.eszJ2B0a("TakePictureManagerImpl", "Add a new request for retrying.");
        this.eszJ2B0a.addFirst(ftRxP0tp);
        qLLw0g();
    }

    @Override // androidx.camera.core.AAnYcst.MY3jR
    public void osx7Pl0E(androidx.camera.core.LNd998w lNd998w) {
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.Db8eU7XV
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.qLLw0g();
            }
        });
    }

    public final kh5243.N1vNRFSd q1ORKN(VVpVRy vVpVRy) {
        irvr1b.LksRT6.aXYSYCVY();
        this.aXYSYCVY.eszJ2B0a();
        kh5243.N1vNRFSd n1vNRFSdELbhX59K = this.aXYSYCVY.eLbhX59K(vVpVRy.eszJ2B0a());
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdELbhX59K, new MY3jR(vVpVRy), dqrdahh.MY3jR.zDWsfFRp());
        return n1vNRFSdELbhX59K;
    }

    public void qLLw0g() {
        FtRxP0tp ftRxP0tp;
        irvr1b.LksRT6.aXYSYCVY();
        if (zPJpxWz() || this.osx7Pl0E || this.eLbhX59K.oZ7qYn() == 0 || (ftRxP0tp = (FtRxP0tp) this.eszJ2B0a.poll()) == null) {
            return;
        }
        ZQB7k zQB7k = new ZQB7k(ftRxP0tp, this);
        uTIfLNK0(zQB7k);
        wodoxfe.N1vNRFSd n1vNRFSdIvfTYNl = this.eLbhX59K.ivfTYNl(ftRxP0tp, zQB7k, zQB7k.yxejkub());
        VVpVRy vVpVRy = (VVpVRy) n1vNRFSdIvfTYNl.eszJ2B0a;
        Objects.requireNonNull(vVpVRy);
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) n1vNRFSdIvfTYNl.aXYSYCVY;
        Objects.requireNonNull(kuh1mAB7);
        this.eLbhX59K.uTIfLNK0(kuh1mAB7);
        zQB7k.rtsRj(q1ORKN(vVpVRy));
    }

    public final void uTIfLNK0(final ZQB7k zQB7k) {
        wodoxfe.HicDZW.rjljd6i(!zPJpxWz());
        this.zDWsfFRp = zQB7k;
        zQB7k.yxejkub().yxejkub(new Runnable() { // from class: l0cqwz.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.rjljd6i(this.njNibPNp);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        this.ivfTYNl.add(zQB7k);
        zQB7k.mTWLV().yxejkub(new Runnable() { // from class: l0cqwz.B7egvu
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ivfTYNl.remove(zQB7k);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
    }

    @Override // l0cqwz.ZnYtB8l
    public void zDWsfFRp(AliKj1I aliKj1I) {
        irvr1b.LksRT6.aXYSYCVY();
        this.eLbhX59K = aliKj1I;
        aliKj1I.qLLw0g(this);
    }

    public boolean zPJpxWz() {
        return this.zDWsfFRp != null;
    }
}
