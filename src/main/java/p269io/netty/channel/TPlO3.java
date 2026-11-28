package p269io.netty.channel;

import Ia.JmXmcSi;
import Ia.RFQ3AA8;
import java.util.concurrent.TimeUnit;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TPlO3 extends RFQ3AA8 implements IMpOqqn {
    public final N1vNRFSd njNibPNp;
    public final JQAVH vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            Throwable thOsx7Pl0E = hicDZW.osx7Pl0E();
            if (thOsx7Pl0E != null) {
                TPlO3.this.jdF33N(thOsx7Pl0E);
            }
        }
    }

    public TPlO3(N1vNRFSd n1vNRFSd, boolean z10) {
        VVpVRy.eLbhX59K(n1vNRFSd, "channel");
        this.njNibPNp = n1vNRFSd;
        if (z10) {
            this.vo5p9AUA = new MY3jR();
        } else {
            this.vo5p9AUA = null;
        }
    }

    public static void wtGiK9b() {
        throw new IllegalStateException("void future");
    }

    @Override // Ia.AXWzg4r, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // Ia.PGzD6265
    /* JADX INFO: renamed from: d3penA, reason: merged with bridge method [inline-methods] */
    public boolean q1ORKN(Void r10) {
        return false;
    }

    @Override // p269io.netty.channel.IMpOqqn
    public N1vNRFSd dUI84() {
        return this.njNibPNp;
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public TPlO3 eszJ2B0a(JmXmcSi jmXmcSi) {
        wtGiK9b();
        return this;
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: gA0EO, reason: merged with bridge method [inline-methods] */
    public Void bsO5Vo() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // Ia.AXWzg4r
    public boolean jAM6dcNA() {
        return false;
    }

    public final void jdF33N(Throwable th2) {
        if (this.vo5p9AUA == null || !this.njNibPNp.isRegistered()) {
            return;
        }
        this.njNibPNp.pipeline().eTQUrp(th2);
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
    public TPlO3 c1pvtY() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        return this;
    }

    @Override // Ia.AXWzg4r
    public Throwable osx7Pl0E() {
        return null;
    }

    @Override // Ia.PGzD6265
    public boolean oyaOvpOs(Throwable th2) {
        jdF33N(th2);
        return false;
    }

    @Override // Ia.AXWzg4r
    public boolean rjljd6i(long j10, TimeUnit timeUnit) {
        wtGiK9b();
        return false;
    }

    @Override // Ia.PGzD6265
    public boolean rtsRj() {
        return true;
    }

    @Override // p269io.netty.channel.IMpOqqn
    public boolean uYRSwDm() {
        return false;
    }

    @Override // p269io.netty.channel.IMpOqqn, Ia.PGzD6265
    /* JADX INFO: renamed from: z3luKc, reason: merged with bridge method [inline-methods] */
    public TPlO3 oZ7qYn(Throwable th2) {
        jdF33N(th2);
        return this;
    }

    @Override // p269io.netty.channel.IMpOqqn
    /* JADX INFO: renamed from: egsKh, reason: merged with bridge method [inline-methods] */
    public TPlO3 zPJpxWz() {
        return this;
    }

    @Override // Ia.PGzD6265
    /* JADX INFO: renamed from: ceTXybVl, reason: merged with bridge method [inline-methods] */
    public TPlO3 eImdmIyv(Void r10) {
        return this;
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: fk0tr, reason: merged with bridge method [inline-methods] */
    public TPlO3 uTIfLNK0(JmXmcSi jmXmcSi) {
        return this;
    }
}
