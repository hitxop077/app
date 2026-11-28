package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public static MY3jR ivfTYNl;
    public RFQ3AA8 eLbhX59K;
    public RFQ3AA8 zDWsfFRp;
    public final Object eszJ2B0a = new Object();
    public final Handler aXYSYCVY = new Handler(Looper.getMainLooper(), new C0859MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(int i10);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0859MY3jR implements Handler.Callback {
        public C0859MY3jR() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            MY3jR.this.zDWsfFRp((RFQ3AA8) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public final WeakReference eszJ2B0a;

        public RFQ3AA8(int i10, AAnYcst aAnYcst) {
            this.eszJ2B0a = new WeakReference(aAnYcst);
            this.aXYSYCVY = i10;
        }

        public boolean eszJ2B0a(AAnYcst aAnYcst) {
            return aAnYcst != null && this.eszJ2B0a.get() == aAnYcst;
        }
    }

    public static MY3jR eLbhX59K() {
        if (ivfTYNl == null) {
            ivfTYNl = new MY3jR();
        }
        return ivfTYNl;
    }

    public void aXYSYCVY(AAnYcst aAnYcst, int i10) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    eszJ2B0a(this.eLbhX59K, i10);
                } else if (dUI84(aAnYcst)) {
                    eszJ2B0a(this.zDWsfFRp, i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean dUI84(AAnYcst aAnYcst) {
        RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        return rfq3aa8 != null && rfq3aa8.eszJ2B0a(aAnYcst);
    }

    public final boolean eszJ2B0a(RFQ3AA8 rfq3aa8, int i10) {
        AAnYcst aAnYcst = (AAnYcst) rfq3aa8.eszJ2B0a.get();
        if (aAnYcst == null) {
            return false;
        }
        this.aXYSYCVY.removeCallbacksAndMessages(rfq3aa8);
        aAnYcst.eszJ2B0a(i10);
        return true;
    }

    public boolean ivfTYNl(AAnYcst aAnYcst) {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                z10 = osx7Pl0E(aAnYcst) || dUI84(aAnYcst);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public void oZ7qYn(AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    this.eLbhX59K = null;
                    if (this.zDWsfFRp != null) {
                        uYRSwDm();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean osx7Pl0E(AAnYcst aAnYcst) {
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        return rfq3aa8 != null && rfq3aa8.eszJ2B0a(aAnYcst);
    }

    public final void q1ORKN(RFQ3AA8 rfq3aa8) {
        int i10 = rfq3aa8.aXYSYCVY;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.aXYSYCVY.removeCallbacksAndMessages(rfq3aa8);
        Handler handler = this.aXYSYCVY;
        handler.sendMessageDelayed(Message.obtain(handler, 0, rfq3aa8), i10);
    }

    public void qLLw0g(AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                    if (rfq3aa8.eLbhX59K) {
                        rfq3aa8.eLbhX59K = false;
                        q1ORKN(rfq3aa8);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rjljd6i(AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    q1ORKN(this.eLbhX59K);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void uTIfLNK0(int i10, AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                    rfq3aa8.aXYSYCVY = i10;
                    this.aXYSYCVY.removeCallbacksAndMessages(rfq3aa8);
                    q1ORKN(this.eLbhX59K);
                    return;
                }
                if (dUI84(aAnYcst)) {
                    this.zDWsfFRp.aXYSYCVY = i10;
                } else {
                    this.zDWsfFRp = new RFQ3AA8(i10, aAnYcst);
                }
                RFQ3AA8 rfq3aa9 = this.eLbhX59K;
                if (rfq3aa9 == null || !eszJ2B0a(rfq3aa9, 4)) {
                    this.eLbhX59K = null;
                    uYRSwDm();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uYRSwDm() {
        RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        if (rfq3aa8 != null) {
            this.eLbhX59K = rfq3aa8;
            this.zDWsfFRp = null;
            AAnYcst aAnYcst = (AAnYcst) rfq3aa8.eszJ2B0a.get();
            if (aAnYcst != null) {
                aAnYcst.show();
            } else {
                this.eLbhX59K = null;
            }
        }
    }

    public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K == rfq3aa8 || this.zDWsfFRp == rfq3aa8) {
                    eszJ2B0a(rfq3aa8, 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void zPJpxWz(AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (osx7Pl0E(aAnYcst)) {
                    RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                    if (!rfq3aa8.eLbhX59K) {
                        rfq3aa8.eLbhX59K = true;
                        this.aXYSYCVY.removeCallbacksAndMessages(rfq3aa8);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
