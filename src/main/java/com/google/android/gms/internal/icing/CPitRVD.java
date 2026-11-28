package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CPitRVD implements OhhnIqrf {
    public final OhhnIqrf[] eszJ2B0a;

    public CPitRVD(OhhnIqrf... ohhnIqrfArr) {
        this.eszJ2B0a = ohhnIqrfArr;
    }

    @Override // com.google.android.gms.internal.icing.OhhnIqrf
    public final boolean aXYSYCVY(Class cls) {
        OhhnIqrf[] ohhnIqrfArr = this.eszJ2B0a;
        for (int i10 = 0; i10 < 2; i10++) {
            if (ohhnIqrfArr[i10].aXYSYCVY(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.icing.OhhnIqrf
    public final Ctz0A eLbhX59K(Class cls) {
        OhhnIqrf[] ohhnIqrfArr = this.eszJ2B0a;
        for (int i10 = 0; i10 < 2; i10++) {
            OhhnIqrf ohhnIqrf = ohhnIqrfArr[i10];
            if (ohhnIqrf.aXYSYCVY(cls)) {
                return ohhnIqrf.eLbhX59K(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
