package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class CuakH3s9 {
    public static final bwv65fs.XbU7b eszJ2B0a = new bwv65fs.XbU7b();

    public static final kotlinx.coroutines.QLaNltKD eszJ2B0a(Q5YIo q5YIo) {
        bwv65fs.AAnYcst aAnYcstEszJ2B0a;
        Intrinsics.checkNotNullParameter(q5YIo, "<this>");
        synchronized (eszJ2B0a) {
            aAnYcstEszJ2B0a = (bwv65fs.AAnYcst) q5YIo.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (aAnYcstEszJ2B0a == null) {
                aAnYcstEszJ2B0a = bwv65fs.RFQ3AA8.eszJ2B0a();
                q5YIo.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", aAnYcstEszJ2B0a);
            }
        }
        return aAnYcstEszJ2B0a;
    }
}
