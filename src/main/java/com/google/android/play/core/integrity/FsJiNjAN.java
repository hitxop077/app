package com.google.android.play.core.integrity;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class FsJiNjAN extends com.google.android.play.integrity.internal.Kuh1mAB7 {
    public final /* synthetic */ Kuh1mAB7 vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FsJiNjAN(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW) {
        super(hicDZW);
        Objects.requireNonNull(kuh1mAB7);
        this.vo5p9AUA = kuh1mAB7;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void eszJ2B0a(Exception exc) {
        if (!(exc instanceof com.google.android.play.integrity.internal.W7Cnq5)) {
            super.eszJ2B0a(exc);
        } else if (Kuh1mAB7.uTIfLNK0(this.vo5p9AUA)) {
            super.eszJ2B0a(new AAnYcst(-2, false, exc));
        } else {
            super.eszJ2B0a(new AAnYcst(-9, false, exc));
        }
    }
}
