package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FEpoa5w extends SFMiYa {
    public final Callable gmzPK;

    public FEpoa5w(String str, Callable callable) {
        super(str);
        this.gmzPK = callable;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        try {
            return GSI43m.aXYSYCVY(this.gmzPK.call());
        } catch (Exception unused) {
            return O5Z56VT6.mTWLV;
        }
    }
}
