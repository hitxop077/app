package fe6rs;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AL02fFI {
    public static final AtomicReference eszJ2B0a = new AtomicReference(null);

    public static void aXYSYCVY(ZQB7k zQB7k) {
        AtomicReference atomicReference = eszJ2B0a;
        while (!androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, null, zQB7k) && atomicReference.get() == null) {
        }
    }

    public static ZQB7k eszJ2B0a() {
        return (ZQB7k) eszJ2B0a.get();
    }
}
