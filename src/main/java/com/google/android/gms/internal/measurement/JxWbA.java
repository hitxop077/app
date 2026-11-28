package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JxWbA extends SFMiYa {
    public final /* synthetic */ YHkH3a gmzPK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JxWbA(PH21eun pH21eun, String str, YHkH3a yHkH3a) {
        super(str);
        this.gmzPK = yHkH3a;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        NkLCk.dUI84("getValue", 2, list);
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
        O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
        String strDUI84 = this.gmzPK.dUI84(o5z56vt6AXYSYCVY.zDWsfFRp());
        return strDUI84 != null ? new JmXmcSi(strDUI84) : o5z56vt6AXYSYCVY2;
    }
}
