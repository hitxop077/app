package com.paytmbank.contactDiscovery;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F {
    public HicDZW.AAnYcst aXYSYCVY;
    public int eLbhX59K;
    public Context eszJ2B0a;
    public int ivfTYNl;
    public boolean zDWsfFRp;

    public U080F(Context context, HicDZW.AAnYcst listener, int i10, boolean z10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = listener;
        this.eLbhX59K = i10;
        this.zDWsfFRp = z10;
        this.ivfTYNl = i11;
    }

    public final void aXYSYCVY() {
        if (this.zDWsfFRp) {
            this.aXYSYCVY.eszJ2B0a(O5Z56VT6.HicDZW.NONE, this.eszJ2B0a, this.eLbhX59K, false);
        } else {
            this.aXYSYCVY.zDWsfFRp(O5Z56VT6.HicDZW.NONE, this.eszJ2B0a, this.eLbhX59K);
        }
    }

    public final void eszJ2B0a() {
        aXYSYCVY();
    }
}
