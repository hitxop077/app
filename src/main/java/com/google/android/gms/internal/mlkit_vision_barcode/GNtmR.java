package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GNtmR implements AWBQ0Hz {
    public final /* synthetic */ float aXYSYCVY;
    public final /* synthetic */ Mjg9EEu eLbhX59K;
    public final /* synthetic */ SBUCIPYw eszJ2B0a;
    public final /* synthetic */ Vq9PQRN ivfTYNl;
    public final /* synthetic */ float zDWsfFRp;

    public GNtmR(Vq9PQRN vq9PQRN, SBUCIPYw sBUCIPYw, float f10, Mjg9EEu mjg9EEu, float f11) {
        this.eszJ2B0a = sBUCIPYw;
        this.aXYSYCVY = f10;
        this.eLbhX59K = mjg9EEu;
        this.zDWsfFRp = f11;
        this.ivfTYNl = vq9PQRN;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.AWBQ0Hz
    public final void aXYSYCVY(Throwable th2) {
        Vq9PQRN.rtsRj.oZ7qYn("AutoZoom", "Unable to set zoom to " + this.zDWsfFRp, th2);
        this.ivfTYNl.aXYSYCVY.set(false);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.AWBQ0Hz
    public final /* bridge */ /* synthetic */ void eszJ2B0a(Object obj) {
        Float f10 = (Float) obj;
        if (f10.floatValue() >= 1.0f) {
            Vq9PQRN.dUI84(this.ivfTYNl, f10.floatValue());
            this.ivfTYNl.rJCQt16(this.eszJ2B0a, this.aXYSYCVY, f10.floatValue(), this.eLbhX59K);
        }
        this.ivfTYNl.aXYSYCVY.set(false);
    }
}
