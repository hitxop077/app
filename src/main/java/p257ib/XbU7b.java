package p257ib;

import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final Collection eszJ2B0a = SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(QChIE25g.class, QChIE25g.class.getClassLoader()).iterator()));

    public static final void aXYSYCVY(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    public static final Collection eszJ2B0a() {
        return eszJ2B0a;
    }
}
