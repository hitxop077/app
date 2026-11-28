package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FtzTzIH2 implements I.GU39Hcg {
    public I.LNd998w eLbhX59K;
    public final IvVqPzQ zDWsfFRp;
    public boolean eszJ2B0a = false;
    public boolean aXYSYCVY = false;

    public FtzTzIH2(IvVqPzQ ivVqPzQ) {
        this.zDWsfFRp = ivVqPzQ;
    }

    private final void aXYSYCVY() {
        if (this.eszJ2B0a) {
            throw new I.RFQ3AA8("Cannot encode a second value in the ValueEncoderContext");
        }
        this.eszJ2B0a = true;
    }

    @Override // I.GU39Hcg
    public final I.GU39Hcg add(String str) throws IOException {
        aXYSYCVY();
        this.zDWsfFRp.oZ7qYn(this.eLbhX59K, str, this.aXYSYCVY);
        return this;
    }

    public final void eszJ2B0a(I.LNd998w lNd998w, boolean z10) {
        this.eszJ2B0a = false;
        this.eLbhX59K = lNd998w;
        this.aXYSYCVY = z10;
    }

    @Override // I.GU39Hcg
    public final I.GU39Hcg osx7Pl0E(boolean z10) throws IOException {
        aXYSYCVY();
        this.zDWsfFRp.rjljd6i(this.eLbhX59K, z10 ? 1 : 0, this.aXYSYCVY);
        return this;
    }
}
