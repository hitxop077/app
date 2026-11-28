package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VvCWING implements OF8EsBO {
    public OF8EsBO[] eszJ2B0a;

    public VvCWING(OF8EsBO... oF8EsBOArr) {
        this.eszJ2B0a = oF8EsBOArr;
    }

    @Override // com.google.android.gms.internal.measurement.OF8EsBO
    public final boolean aXYSYCVY(Class cls) {
        for (OF8EsBO oF8EsBO : this.eszJ2B0a) {
            if (oF8EsBO.aXYSYCVY(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.OF8EsBO
    public final TBnnG9V eszJ2B0a(Class cls) {
        for (OF8EsBO oF8EsBO : this.eszJ2B0a) {
            if (oF8EsBO.aXYSYCVY(cls)) {
                return oF8EsBO.eszJ2B0a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
    }
}
