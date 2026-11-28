package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface VVpVRy extends MkXy0K3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VVpVRy {
        public final Function1 njNibPNp;

        public MY3jR(Function1 function1) {
            this.njNibPNp = function1;
        }

        @Override // kotlinx.coroutines.VVpVRy
        public void aXYSYCVY(Throwable th2) {
            this.njNibPNp.invoke(th2);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + FsJiNjAN.eszJ2B0a(this.njNibPNp) + '@' + FsJiNjAN.aXYSYCVY(this) + ']';
        }
    }

    void aXYSYCVY(Throwable th2);
}
