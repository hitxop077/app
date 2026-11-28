package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements IntegrityManager {
    public final AXWzg4r eszJ2B0a;

    public Bv3FS(AXWzg4r aXWzg4r) {
        this.eszJ2B0a = aXWzg4r;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.eszJ2B0a.aXYSYCVY(integrityTokenRequest);
    }
}
