package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XHtY1tQ extends O4Wup9pT implements RunnableFuture {
    public volatile Pjwub pz7TsV;

    public XHtY1tQ(S8cdo s8cdo) {
        this.pz7TsV = new JmDWKvbs(this, s8cdo);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.GAJbYy
    public final String n84TFkA9() {
        Pjwub pjwub = this.pz7TsV;
        if (pjwub == null) {
            return super.n84TFkA9();
        }
        return "task=[" + pjwub.toString() + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        Pjwub pjwub = this.pz7TsV;
        if (pjwub != null) {
            pjwub.run();
        }
        this.pz7TsV = null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.GAJbYy
    public final void wtGiK9b() {
        Pjwub pjwub;
        if (fk0tr() && (pjwub = this.pz7TsV) != null) {
            pjwub.zze();
        }
        this.pz7TsV = null;
    }
}
