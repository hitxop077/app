package o6e1e5;

import androidx.camera.core.impl.ArqY6z;
import androidx.camera.core.impl.D4KLUvX;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface NUIvmoc extends ArqY6z {
    public static final D4KLUvX.MY3jR aNB31q = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor z3luKc(Executor executor) {
        return (Executor) zDWsfFRp(aNB31q, executor);
    }
}
