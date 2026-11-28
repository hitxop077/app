package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MHwrO {
    public static final MHwrO aXYSYCVY = new MHwrO(new MY3jR("Failure occurred while trying to finish a future."));
    public final Throwable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Throwable {
        public MY3jR(String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public MHwrO(Throwable th2) {
        th2.getClass();
        this.eszJ2B0a = th2;
    }
}
