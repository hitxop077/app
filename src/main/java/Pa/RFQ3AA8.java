package Pa;

import Qa.Gyx10a;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends Gyx10a {
    public final Handler eLbhX59K;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Runnable, Ra.RFQ3AA8 {
        public volatile boolean gmzPK;
        public final Handler njNibPNp;
        public final Runnable vo5p9AUA;

        public AAnYcst(Handler handler, Runnable runnable) {
            this.njNibPNp = handler;
            this.vo5p9AUA = runnable;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.njNibPNp.removeCallbacks(this);
            this.gmzPK = true;
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.gmzPK;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.vo5p9AUA.run();
            } catch (Throwable th2) {
                Za.MY3jR.mTWLV(th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Gyx10a.AAnYcst {
        public volatile boolean gmzPK;
        public final Handler njNibPNp;
        public final boolean vo5p9AUA;

        public MY3jR(Handler handler, boolean z10) {
            this.njNibPNp = handler;
            this.vo5p9AUA = z10;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.gmzPK = true;
            this.njNibPNp.removeCallbacksAndMessages(this);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.gmzPK;
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.gmzPK) {
                return Ra.RFQ3AA8.eszJ2B0a();
            }
            AAnYcst aAnYcst = new AAnYcst(this.njNibPNp, Za.MY3jR.jAM6dcNA(runnable));
            Message messageObtain = Message.obtain(this.njNibPNp, aAnYcst);
            messageObtain.obj = this;
            if (this.vo5p9AUA) {
                messageObtain.setAsynchronous(true);
            }
            this.njNibPNp.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
            if (!this.gmzPK) {
                return aAnYcst;
            }
            this.njNibPNp.removeCallbacks(aAnYcst);
            return Ra.RFQ3AA8.eszJ2B0a();
        }
    }

    public RFQ3AA8(Handler handler, boolean z10) {
        this.eLbhX59K = handler;
        this.zDWsfFRp = z10;
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new MY3jR(this.eLbhX59K, this.zDWsfFRp);
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        AAnYcst aAnYcst = new AAnYcst(this.eLbhX59K, Za.MY3jR.jAM6dcNA(runnable));
        Message messageObtain = Message.obtain(this.eLbhX59K, aAnYcst);
        if (this.zDWsfFRp) {
            messageObtain.setAsynchronous(true);
        }
        this.eLbhX59K.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
        return aAnYcst;
    }
}
