package com.paytm.baazoculus.camera.core.internal;

import android.content.Context;
import androidx.camera.view.SFMiYa;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements RFQ3AA8 {
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // com.paytm.baazoculus.camera.core.internal.RFQ3AA8
    public SFMiYa get() {
        return new SFMiYa(this.eszJ2B0a);
    }
}
