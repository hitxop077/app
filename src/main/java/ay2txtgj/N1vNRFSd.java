package ay2txtgj;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: renamed from: ay2txtgj.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0752MY3jR {
            public final CopyOnWriteArrayList eszJ2B0a = new CopyOnWriteArrayList();

            /* JADX INFO: renamed from: ay2txtgj.N1vNRFSd$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0753MY3jR {
                public final MY3jR aXYSYCVY;
                public boolean eLbhX59K;
                public final Handler eszJ2B0a;

                public C0753MY3jR(Handler handler, MY3jR mY3jR) {
                    this.eszJ2B0a = handler;
                    this.aXYSYCVY = mY3jR;
                }

                public void zDWsfFRp() {
                    this.eLbhX59K = true;
                }
            }

            public void aXYSYCVY(Handler handler, MY3jR mY3jR) {
                t3jmd7k.MY3jR.ivfTYNl(handler);
                t3jmd7k.MY3jR.ivfTYNl(mY3jR);
                zDWsfFRp(mY3jR);
                this.eszJ2B0a.add(new C0753MY3jR(handler, mY3jR));
            }

            public void eLbhX59K(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C0753MY3jR c0753MY3jR : this.eszJ2B0a) {
                    if (c0753MY3jR.eLbhX59K) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c0753MY3jR.eszJ2B0a.post(new Runnable() { // from class: ay2txtgj.LNd998w
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0753MY3jR.aXYSYCVY.yxejkub(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            public void zDWsfFRp(MY3jR mY3jR) {
                for (C0753MY3jR c0753MY3jR : this.eszJ2B0a) {
                    if (c0753MY3jR.aXYSYCVY == mY3jR) {
                        c0753MY3jR.zDWsfFRp();
                        this.eszJ2B0a.remove(c0753MY3jR);
                    }
                }
            }
        }

        void yxejkub(int i10, long j10, long j11);
    }

    void dUI84(MY3jR mY3jR);

    void eLbhX59K(Handler handler, MY3jR mY3jR);

    I1KGSb0S osx7Pl0E();
}
