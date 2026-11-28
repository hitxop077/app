package L0;

import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static boolean eszJ2B0a(AtomicReference atomicReference, String str) {
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean z10 = DynamiteModule.eszJ2B0a(B0.HicDZW.eLbhX59K().aXYSYCVY(), str) > 0;
        atomicReference.set(Boolean.valueOf(z10));
        return z10;
    }
}
