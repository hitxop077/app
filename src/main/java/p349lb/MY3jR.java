package p349lb;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: lb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1543MY3jR {
        public static /* synthetic */ boolean aXYSYCVY(MY3jR mY3jR, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return mY3jR.eszJ2B0a(obj);
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            mY3jR.dUI84(obj);
        }

        public static /* synthetic */ Object eszJ2B0a(MY3jR mY3jR, Object obj, Continuation continuation, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return mY3jR.osx7Pl0E(obj, continuation);
        }
    }

    void dUI84(Object obj);

    boolean eszJ2B0a(Object obj);

    boolean ivfTYNl();

    Object osx7Pl0E(Object obj, Continuation continuation);
}
