package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Ncz6mJ extends Xad7syi.MY3jR {
    public final /* synthetic */ boolean dNE3s;
    public final /* synthetic */ String fdmP9GD;
    public final /* synthetic */ boolean i2VlO;
    public final /* synthetic */ Bundle pz7TsV;
    public final /* synthetic */ String vskcqLTQ;
    public final /* synthetic */ Long xINpNt2d;
    public final /* synthetic */ Xad7syi zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ncz6mJ(Xad7syi xad7syi, Long l10, String str, String str2, Bundle bundle, boolean z10, boolean z11) {
        super(xad7syi);
        this.xINpNt2d = l10;
        this.fdmP9GD = str;
        this.vskcqLTQ = str2;
        this.pz7TsV = bundle;
        this.dNE3s = z10;
        this.i2VlO = z11;
        this.zigsCJW = xad7syi;
    }

    @Override // com.google.android.gms.internal.measurement.Xad7syi.MY3jR
    public final void eszJ2B0a() {
        Long l10 = this.xINpNt2d;
        ((CadWAic) f5zilcb.VVpVRy.uTIfLNK0(this.zigsCJW.rjljd6i)).logEvent(this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, this.i2VlO, l10 == null ? this.njNibPNp : l10.longValue());
    }
}
