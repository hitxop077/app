package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Dr1V6Z2y extends SFMiYa {
    public boolean gmzPK;
    public final /* synthetic */ VPdoP xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dr1V6Z2y(VPdoP vPdoP, boolean z10, boolean z11) {
        super("log");
        this.xINpNt2d = vPdoP;
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        NkLCk.qLLw0g("log", 1, list);
        if (list.size() == 1) {
            this.xINpNt2d.gmzPK.eszJ2B0a(HTS2B1Po.INFO, zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp(), Collections.EMPTY_LIST, this.gmzPK, this.zYD7SXW6);
            return O5Z56VT6.mTWLV;
        }
        HTS2B1Po hTS2B1PoZza = HTS2B1Po.zza(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()));
        String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).zDWsfFRp();
        if (list.size() == 2) {
            this.xINpNt2d.gmzPK.eszJ2B0a(hTS2B1PoZza, strZDWsfFRp, Collections.EMPTY_LIST, this.gmzPK, this.zYD7SXW6);
            return O5Z56VT6.mTWLV;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 2; i10 < Math.min(list.size(), 5); i10++) {
            arrayList.add(zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10)).zDWsfFRp());
        }
        this.xINpNt2d.gmzPK.eszJ2B0a(hTS2B1PoZza, strZDWsfFRp, arrayList, this.gmzPK, this.zYD7SXW6);
        return O5Z56VT6.mTWLV;
    }
}
