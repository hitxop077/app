package com.google.android.gms.maps.model;

import f5zilcb.VVpVRy;
import ngz1rm.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CustomCap extends Cap {
    public final float xINpNt2d;
    public final MY3jR zYD7SXW6;

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomCap(MY3jR mY3jR, float f10) {
        MY3jR mY3jR2 = (MY3jR) VVpVRy.uYRSwDm(mY3jR, "bitmapDescriptor must not be null");
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        super(mY3jR2, f10);
        this.zYD7SXW6 = mY3jR;
        this.xINpNt2d = f10;
    }

    @Override // com.google.android.gms.maps.model.Cap
    public String toString() {
        return "[CustomCap: bitmapDescriptor=" + String.valueOf(this.zYD7SXW6) + " refWidth=" + this.xINpNt2d + "]";
    }
}
