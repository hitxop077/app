package com.google.android.libraries.barhopper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MultiScaleDecodingOptions {
    private float[] extraScales = new float[0];
    private int minimumDetectedDimension = 10;
    private boolean skipProcessingIfBarcodeFound = true;

    public void aXYSYCVY(int i10) {
        this.minimumDetectedDimension = i10;
    }

    public void eLbhX59K(boolean z10) {
        this.skipProcessingIfBarcodeFound = z10;
    }

    public void eszJ2B0a(float[] fArr) {
        this.extraScales = fArr;
    }
}
