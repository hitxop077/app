package t3jmd7k;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S implements U080F {
    public static final List aXYSYCVY = new ArrayList(50);
    public final Handler eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements U080F.MY3jR {
        public I1KGSb0S aXYSYCVY;
        public Message eszJ2B0a;

        public AAnYcst() {
        }

        public final void aXYSYCVY() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            I1KGSb0S.uYRSwDm(this);
        }

        public boolean eLbhX59K(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a));
            aXYSYCVY();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // t3jmd7k.U080F.MY3jR
        public void eszJ2B0a() {
            ((Message) t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a)).sendToTarget();
            aXYSYCVY();
        }

        public AAnYcst zDWsfFRp(Message message, I1KGSb0S i1KGSb0S) {
            this.eszJ2B0a = message;
            this.aXYSYCVY = i1KGSb0S;
            return this;
        }
    }

    public I1KGSb0S(Handler handler) {
        this.eszJ2B0a = handler;
    }

    public static AAnYcst uTIfLNK0() {
        AAnYcst aAnYcst;
        List list = aXYSYCVY;
        synchronized (list) {
            try {
                aAnYcst = list.isEmpty() ? new AAnYcst() : (AAnYcst) list.remove(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    public static void uYRSwDm(AAnYcst aAnYcst) {
        List list = aXYSYCVY;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(aAnYcst);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // t3jmd7k.U080F
    public boolean aXYSYCVY(U080F.MY3jR mY3jR) {
        return ((AAnYcst) mY3jR).eLbhX59K(this.eszJ2B0a);
    }

    @Override // t3jmd7k.U080F
    public U080F.MY3jR dUI84(int i10, int i11, int i12, Object obj) {
        return uTIfLNK0().zDWsfFRp(this.eszJ2B0a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // t3jmd7k.U080F
    public boolean eLbhX59K(int i10) {
        return this.eszJ2B0a.hasMessages(i10);
    }

    @Override // t3jmd7k.U080F
    public U080F.MY3jR eszJ2B0a(int i10) {
        return uTIfLNK0().zDWsfFRp(this.eszJ2B0a.obtainMessage(i10), this);
    }

    @Override // t3jmd7k.U080F
    public void ivfTYNl(Object obj) {
        this.eszJ2B0a.removeCallbacksAndMessages(obj);
    }

    @Override // t3jmd7k.U080F
    public boolean oZ7qYn(Runnable runnable) {
        return this.eszJ2B0a.post(runnable);
    }

    @Override // t3jmd7k.U080F
    public U080F.MY3jR osx7Pl0E(int i10, int i11, int i12) {
        return uTIfLNK0().zDWsfFRp(this.eszJ2B0a.obtainMessage(i10, i11, i12), this);
    }

    @Override // t3jmd7k.U080F
    public void qLLw0g(int i10) {
        this.eszJ2B0a.removeMessages(i10);
    }

    @Override // t3jmd7k.U080F
    public boolean rjljd6i(int i10) {
        return this.eszJ2B0a.sendEmptyMessage(i10);
    }

    @Override // t3jmd7k.U080F
    public U080F.MY3jR zDWsfFRp(int i10, Object obj) {
        return uTIfLNK0().zDWsfFRp(this.eszJ2B0a.obtainMessage(i10, obj), this);
    }

    @Override // t3jmd7k.U080F
    public boolean zPJpxWz(int i10, long j10) {
        return this.eszJ2B0a.sendEmptyMessageAtTime(i10, j10);
    }
}
