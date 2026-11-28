package androidx.camera.core.impl;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface CkUmZ9 {
    public static final CkUmZ9 eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum AAnYcst {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CkUmZ9 {
        @Override // androidx.camera.core.impl.CkUmZ9
        public D4KLUvX eszJ2B0a(AAnYcst aAnYcst, int i10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        CkUmZ9 eszJ2B0a(Context context);
    }

    D4KLUvX eszJ2B0a(AAnYcst aAnYcst, int i10);
}
