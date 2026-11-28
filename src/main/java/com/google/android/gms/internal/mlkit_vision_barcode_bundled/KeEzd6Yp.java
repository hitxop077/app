package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KeEzd6Yp implements AWBQ0Hz {
    public final AWBQ0Hz[] eszJ2B0a;

    public KeEzd6Yp(AWBQ0Hz... aWBQ0HzArr) {
        this.eszJ2B0a = aWBQ0HzArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AWBQ0Hz
    public final A1EmNsWL aXYSYCVY(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            AWBQ0Hz aWBQ0Hz = this.eszJ2B0a[i10];
            if (aWBQ0Hz.eLbhX59K(cls)) {
                return aWBQ0Hz.aXYSYCVY(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AWBQ0Hz
    public final boolean eLbhX59K(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.eszJ2B0a[i10].eLbhX59K(cls)) {
                return true;
            }
        }
        return false;
    }
}
