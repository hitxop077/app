package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UnFfHj extends SFMiYa {
    public AAnYcst gmzPK;

    public UnFfHj(AAnYcst aAnYcst) {
        super("internal.registerCallback");
        this.gmzPK = aAnYcst;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        NkLCk.dUI84(this.njNibPNp, 3, list);
        String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
        if (!(o5z56vt6AXYSYCVY instanceof AXWzg4r)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
        if (!(o5z56vt6AXYSYCVY2 instanceof NUIvmoc)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        NUIvmoc nUIvmoc = (NUIvmoc) o5z56vt6AXYSYCVY2;
        if (!nUIvmoc.qLLw0g("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.gmzPK.eLbhX59K(strZDWsfFRp, nUIvmoc.qLLw0g("priority") ? NkLCk.rjljd6i(nUIvmoc.dUI84("priority").eLbhX59K().doubleValue()) : 1000, (AXWzg4r) o5z56vt6AXYSYCVY, nUIvmoc.dUI84("type").zDWsfFRp());
        return O5Z56VT6.mTWLV;
    }
}
