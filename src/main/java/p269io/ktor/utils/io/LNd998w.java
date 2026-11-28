package p269io.ktor.utils.io;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface LNd998w {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static /* synthetic */ Object eszJ2B0a(LNd998w lNd998w, int i10, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitContent");
            }
            if ((i11 & 1) != 0) {
                i10 = 1;
            }
            return lNd998w.oZ7qYn(i10, continuation);
        }
    }

    Throwable dUI84();

    Object oZ7qYn(int i10, Continuation continuation);

    void osx7Pl0E(Throwable th2);

    Gyx10a rjljd6i();

    boolean zPJpxWz();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final LNd998w aXYSYCVY = new C1426MY3jR();

        public final LNd998w eszJ2B0a() {
            return aXYSYCVY;
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1426MY3jR implements LNd998w {
            public final Throwable aXYSYCVY;
            public final Gyx10a eLbhX59K = new p591tb.MY3jR();

            @Override // p269io.ktor.utils.io.LNd998w
            public Throwable dUI84() {
                return this.aXYSYCVY;
            }

            @Override // p269io.ktor.utils.io.LNd998w
            public Object oZ7qYn(int i10, Continuation continuation) {
                return Boxing.boxBoolean(false);
            }

            @Override // p269io.ktor.utils.io.LNd998w
            public Gyx10a rjljd6i() {
                return this.eLbhX59K;
            }

            @Override // p269io.ktor.utils.io.LNd998w
            public boolean zPJpxWz() {
                return true;
            }

            @Override // p269io.ktor.utils.io.LNd998w
            public void osx7Pl0E(Throwable th2) {
            }
        }
    }
}
