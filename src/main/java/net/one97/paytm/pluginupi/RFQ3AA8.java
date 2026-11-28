package net.one97.paytm.pluginupi;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface RFQ3AA8 {
    static /* synthetic */ void eLbhX59K(RFQ3AA8 rfq3aa8, Context context, AAnYcst aAnYcst, boolean z10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCurrentStatus");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        rfq3aa8.eszJ2B0a(context, aAnYcst, z10, function1);
    }

    void aXYSYCVY(String str, Function1 function1);

    void eszJ2B0a(Context context, AAnYcst aAnYcst, boolean z10, Function1 function1);
}
