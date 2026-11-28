package coil3.disk;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import p090cr.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: coil3.disk.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.eLbhX59K();
        }
    });

    public static final MY3jR aXYSYCVY() {
        return (MY3jR) eszJ2B0a.getValue();
    }

    public static final MY3jR eLbhX59K() {
        return new MY3jR.C0815MY3jR().aXYSYCVY(Bv3FS.gmzPK.yxejkub("coil3_disk_cache")).eszJ2B0a();
    }

    public static final MY3jR zDWsfFRp() {
        return aXYSYCVY();
    }
}
