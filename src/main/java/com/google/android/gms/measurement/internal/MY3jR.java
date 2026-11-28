package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Runnable {
    public final /* synthetic */ AppMeasurementDynamiteService.AAnYcst njNibPNp;
    public final /* synthetic */ AppMeasurementDynamiteService vo5p9AUA;

    public MY3jR(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.njNibPNp.fk0tr().sVizei(this.njNibPNp);
    }
}
