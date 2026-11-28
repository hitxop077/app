package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kb9URZ extends Xad7syi.MY3jR {
    public final /* synthetic */ Activity fdmP9GD;
    public final /* synthetic */ Xad7syi.AAnYcst vskcqLTQ;
    public final /* synthetic */ Bundle xINpNt2d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kb9URZ(Xad7syi.AAnYcst aAnYcst, Bundle bundle, Activity activity) {
        super(Xad7syi.this);
        this.xINpNt2d = bundle;
        this.fdmP9GD = activity;
        this.vskcqLTQ = aAnYcst;
    }

    @Override // com.google.android.gms.internal.measurement.Xad7syi.MY3jR
    public final void eszJ2B0a() {
        Bundle bundle;
        if (this.xINpNt2d != null) {
            bundle = new Bundle();
            if (this.xINpNt2d.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.xINpNt2d.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((CadWAic) f5zilcb.VVpVRy.uTIfLNK0(Xad7syi.this.rjljd6i)).onActivityCreated(i19vi2zz.RFQ3AA8.ahxwvx7(this.fdmP9GD), bundle, this.vo5p9AUA);
    }
}
