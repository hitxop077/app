package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class C0PPI implements J.AAnYcst {
    public static final I.N1vNRFSd zDWsfFRp = new I.N1vNRFSd() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.FjpcyPCD
        @Override // I.AAnYcst
        public final void eszJ2B0a(Object obj, Object obj2) {
            I.N1vNRFSd n1vNRFSd = C0PPI.zDWsfFRp;
            throw new I.RFQ3AA8("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    public final Map eszJ2B0a = new HashMap();
    public final Map aXYSYCVY = new HashMap();
    public final I.N1vNRFSd eLbhX59K = zDWsfFRp;

    public final QKCGraM aXYSYCVY() {
        return new QKCGraM(new HashMap(this.eszJ2B0a), new HashMap(this.aXYSYCVY), this.eLbhX59K);
    }

    @Override // J.AAnYcst
    public final /* bridge */ /* synthetic */ J.AAnYcst eszJ2B0a(Class cls, I.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.put(cls, n1vNRFSd);
        this.aXYSYCVY.remove(cls);
        return this;
    }
}
