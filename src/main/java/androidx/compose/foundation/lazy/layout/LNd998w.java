package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Object eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11, Object obj) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = obj;
            if (i10 < 0) {
                throw new IllegalArgumentException(("startIndex should be >= 0, but was " + i10).toString());
            }
            if (i11 > 0) {
                return;
            }
            throw new IllegalArgumentException(("size should be >0, but was " + i11).toString());
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Object eLbhX59K() {
            return this.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    int aXYSYCVY();

    void eszJ2B0a(int i10, int i11, Function1 function1);

    MY3jR get(int i10);
}
