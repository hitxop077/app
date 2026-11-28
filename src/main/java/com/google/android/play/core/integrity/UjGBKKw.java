package com.google.android.play.core.integrity;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UjGBKKw extends com.google.android.play.integrity.internal.Kuh1mAB7 {
    public final /* synthetic */ Kuh1mAB7 gmzPK;
    public final /* synthetic */ Context vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW, Context context) {
        super(hicDZW);
        this.vo5p9AUA = context;
        Objects.requireNonNull(kuh1mAB7);
        this.gmzPK = kuh1mAB7;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        this.gmzPK.eLbhX59K.ivfTYNl(Integer.valueOf(com.google.android.play.integrity.internal.JQAVH.eszJ2B0a(this.vo5p9AUA)));
    }
}
