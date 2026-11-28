package kotlinx.coroutines.flow;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface UvR31Td {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final UvR31Td aXYSYCVY = new O0DWnU();
        public static final UvR31Td eLbhX59K = new QLaNltKD();

        public static /* synthetic */ UvR31Td aXYSYCVY(MY3jR mY3jR, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 0;
            }
            if ((i10 & 2) != 0) {
                j11 = LongCompanionObject.MAX_VALUE;
            }
            return mY3jR.eszJ2B0a(j10, j11);
        }

        public final UvR31Td eLbhX59K() {
            return aXYSYCVY;
        }

        public final UvR31Td eszJ2B0a(long j10, long j11) {
            return new YcaGN(j10, j11);
        }

        public final UvR31Td zDWsfFRp() {
            return eLbhX59K;
        }
    }

    HicDZW eszJ2B0a(CWlPQz9u cWlPQz9u);
}
