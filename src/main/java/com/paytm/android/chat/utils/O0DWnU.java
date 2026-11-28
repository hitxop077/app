package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O0DWnU extends q2br1ibc.W7Cnq5 {
    public final float gmzPK;
    public final float njNibPNp;
    public final float vo5p9AUA;

    public O0DWnU(float f10, float f11, float f12) {
        this.njNibPNp = f10;
        this.vo5p9AUA = f11;
        this.gmzPK = f12;
    }

    @Override // q2br1ibc.W7Cnq5
    public void aXYSYCVY(float f10, float f11, float f12, q2br1ibc.VI3TfJlk shapePath) {
        Intrinsics.checkNotNullParameter(shapePath, "shapePath");
        shapePath.uTIfLNK0(f10 - this.gmzPK, 0.0f);
        shapePath.uTIfLNK0(f10 - (this.gmzPK - (this.vo5p9AUA / 2)), -this.njNibPNp);
        shapePath.uTIfLNK0(f10 - (this.gmzPK - this.vo5p9AUA), 0.0f);
    }
}
