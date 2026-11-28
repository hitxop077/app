package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ArqY6z extends Xad7syi.MY3jR {
    public final /* synthetic */ Xad7syi dNE3s;
    public final /* synthetic */ String fdmP9GD;
    public final /* synthetic */ Bundle pz7TsV;
    public final /* synthetic */ Context vskcqLTQ;
    public final /* synthetic */ String xINpNt2d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArqY6z(Xad7syi xad7syi, String str, String str2, Context context, Bundle bundle) {
        super(xad7syi);
        this.xINpNt2d = str;
        this.fdmP9GD = str2;
        this.vskcqLTQ = context;
        this.pz7TsV = bundle;
        this.dNE3s = xad7syi;
    }

    @Override // com.google.android.gms.internal.measurement.Xad7syi.MY3jR
    public final void eszJ2B0a() {
        String str;
        String str2;
        String str3;
        try {
            if (this.dNE3s.fk0tr(this.xINpNt2d, this.fdmP9GD)) {
                str3 = this.fdmP9GD;
                str2 = this.xINpNt2d;
                str = this.dNE3s.eszJ2B0a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            f5zilcb.VVpVRy.uTIfLNK0(this.vskcqLTQ);
            Xad7syi xad7syi = this.dNE3s;
            xad7syi.rjljd6i = xad7syi.eLbhX59K(this.vskcqLTQ, true);
            if (this.dNE3s.rjljd6i == null) {
                String unused = this.dNE3s.eszJ2B0a;
                return;
            }
            int iEszJ2B0a = DynamiteModule.eszJ2B0a(this.vskcqLTQ, ModuleDescriptor.MODULE_ID);
            int iELbhX59K = DynamiteModule.eLbhX59K(this.vskcqLTQ, ModuleDescriptor.MODULE_ID);
            ((CadWAic) f5zilcb.VVpVRy.uTIfLNK0(this.dNE3s.rjljd6i)).initialize(i19vi2zz.RFQ3AA8.ahxwvx7(this.vskcqLTQ), new zzdt(102001L, Math.max(iEszJ2B0a, iELbhX59K), iELbhX59K < iEszJ2B0a, str, str2, str3, this.pz7TsV, bcbyb2.YcfoFJkg.eszJ2B0a(this.vskcqLTQ)), this.njNibPNp);
        } catch (Exception e10) {
            this.dNE3s.jAM6dcNA(e10, true, false);
        }
    }
}
