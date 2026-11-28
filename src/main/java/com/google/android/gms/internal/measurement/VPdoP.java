package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VPdoP extends SFMiYa {
    public final IgMXFwQt gmzPK;

    public VPdoP(IgMXFwQt igMXFwQt) {
        super("internal.logger");
        this.gmzPK = igMXFwQt;
        this.vo5p9AUA.put("log", new Dr1V6Z2y(this, false, true));
        this.vo5p9AUA.put("silent", new LvJBllW(this, "silent"));
        ((SFMiYa) this.vo5p9AUA.get("silent")).q1ORKN("log", new Dr1V6Z2y(this, true, true));
        this.vo5p9AUA.put("unmonitored", new QmCPgh5(this, "unmonitored"));
        ((SFMiYa) this.vo5p9AUA.get("unmonitored")).q1ORKN("log", new Dr1V6Z2y(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        return O5Z56VT6.mTWLV;
    }
}
