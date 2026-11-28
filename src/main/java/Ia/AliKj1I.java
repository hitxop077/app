package Ia;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I {
    public int aXYSYCVY;
    public PGzD6265 eLbhX59K;
    public int eszJ2B0a;
    public final JmXmcSi ivfTYNl = new MY3jR();
    public final VVpVRy osx7Pl0E;
    public Throwable zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {

        /* JADX INFO: renamed from: Ia.AliKj1I$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC0079MY3jR implements Runnable {
            public final /* synthetic */ AXWzg4r njNibPNp;

            public RunnableC0079MY3jR(AXWzg4r aXWzg4r) {
                this.njNibPNp = aXWzg4r;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.eLbhX59K(this.njNibPNp);
            }
        }

        public MY3jR() {
        }

        public final void eLbhX59K(AXWzg4r aXWzg4r) {
            AliKj1I.eLbhX59K(AliKj1I.this);
            if (!aXWzg4r.jAM6dcNA() && AliKj1I.this.zDWsfFRp == null) {
                AliKj1I.this.zDWsfFRp = aXWzg4r.osx7Pl0E();
            }
            if (AliKj1I.this.aXYSYCVY != AliKj1I.this.eszJ2B0a || AliKj1I.this.eLbhX59K == null) {
                return;
            }
            AliKj1I.this.uTIfLNK0();
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (AliKj1I.this.osx7Pl0E.jNLC3lHE()) {
                eLbhX59K(aXWzg4r);
            } else {
                AliKj1I.this.osx7Pl0E.execute(new RunnableC0079MY3jR(aXWzg4r));
            }
        }
    }

    public AliKj1I(VVpVRy vVpVRy) {
        this.osx7Pl0E = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "executor");
    }

    public static /* synthetic */ int eLbhX59K(AliKj1I aliKj1I) {
        int i10 = aliKj1I.aXYSYCVY + 1;
        aliKj1I.aXYSYCVY = i10;
        return i10;
    }

    public void q1ORKN(PGzD6265 pGzD6265) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "aggregatePromise");
        qLLw0g();
        if (this.eLbhX59K != null) {
            throw new IllegalStateException("Already finished");
        }
        this.eLbhX59K = pGzD6265;
        if (this.aXYSYCVY == this.eszJ2B0a) {
            uTIfLNK0();
        }
    }

    public final void qLLw0g() {
        if (!this.osx7Pl0E.jNLC3lHE()) {
            throw new IllegalStateException("Must be called from EventExecutor thread");
        }
    }

    public void rjljd6i(AXWzg4r aXWzg4r) {
        zPJpxWz();
        qLLw0g();
        this.eszJ2B0a++;
        aXWzg4r.eszJ2B0a(this.ivfTYNl);
    }

    public final boolean uTIfLNK0() {
        Throwable th2 = this.zDWsfFRp;
        return th2 == null ? this.eLbhX59K.q1ORKN(null) : this.eLbhX59K.oyaOvpOs(th2);
    }

    public final void zPJpxWz() {
        if (this.eLbhX59K != null) {
            throw new IllegalStateException("Adding promises is not allowed after finished adding");
        }
    }
}
