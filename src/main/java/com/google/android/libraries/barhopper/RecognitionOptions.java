package com.google.android.libraries.barhopper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RecognitionOptions {
    private int barcodeFormats = 0;
    private boolean outputUnrecognizedBarcodes = false;
    private boolean useQrMobilenetV3 = false;
    private boolean enableQrAlignmentGrid = true;
    private boolean enableUseKeypointAsFinderPattern = true;
    private boolean useHalideAffineCrop = false;
    private MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
    private MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
    private OnedRecognitionOptions onedRecognitionOptions = new OnedRecognitionOptions();
    private boolean qrEnableFourthCornerApproximation = false;

    public void aXYSYCVY(boolean z10) {
        this.enableQrAlignmentGrid = z10;
    }

    public void dUI84(boolean z10) {
        this.qrEnableFourthCornerApproximation = z10;
    }

    public void eLbhX59K(boolean z10) {
        this.enableUseKeypointAsFinderPattern = z10;
    }

    public void eszJ2B0a(int i10) {
        this.barcodeFormats = i10;
    }

    public void ivfTYNl(MultiScaleDetectionOptions multiScaleDetectionOptions) {
        this.multiScaleDetectionOptions = multiScaleDetectionOptions;
    }

    public void osx7Pl0E(boolean z10) {
        this.outputUnrecognizedBarcodes = z10;
    }

    public void zDWsfFRp(MultiScaleDecodingOptions multiScaleDecodingOptions) {
        this.multiScaleDecodingOptions = multiScaleDecodingOptions;
    }
}
