package com.paytm.scanosaur.camera.core;

import android.hardware.Camera;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class MY3jR implements Camera.PreviewCallback {
    public final /* synthetic */ com.paytm.scanosaur.camera.analyzer.internal.MY3jR eszJ2B0a;

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        this.eszJ2B0a.dUI84(bArr, camera);
    }
}
