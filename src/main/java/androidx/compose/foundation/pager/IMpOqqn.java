package androidx.compose.foundation.pager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface IMpOqqn {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final IMpOqqn eszJ2B0a(int i10) {
            if (i10 >= 0) {
                return new PGzD6265(i10);
            }
            throw new IllegalArgumentException(("pages should be greater than or equal to 0. You have used " + i10 + '.').toString());
        }
    }

    int eszJ2B0a(int i10, int i11, float f10, int i12, int i13);
}
