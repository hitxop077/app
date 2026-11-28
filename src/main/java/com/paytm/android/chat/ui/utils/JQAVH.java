package com.paytm.android.chat.ui.utils;

import androidx.compose.material.HUwff;
import androidx.compose.material.OhhnIqrf;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import com.paytm.android.chat.utils.UjGBKKw;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH {
    public QLaNltKD aXYSYCVY;
    public final FjjWA4N eLbhX59K = AWBQ0Hz.ivfTYNl(UjGBKKw.INFO, null, 2, null);
    public HUwff eszJ2B0a;

    public JQAVH(HUwff hUwff, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = hUwff;
        this.aXYSYCVY = qLaNltKD;
    }

    public static /* synthetic */ Object zDWsfFRp(JQAVH jqavh, UjGBKKw ujGBKKw, String str, String str2, OhhnIqrf ohhnIqrf, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i10 & 8) != 0) {
            ohhnIqrf = OhhnIqrf.Short;
        }
        return jqavh.eLbhX59K(ujGBKKw, str, str3, ohhnIqrf, continuation);
    }

    public final void aXYSYCVY(UjGBKKw ujGBKKw) {
        this.eLbhX59K.setValue(ujGBKKw);
    }

    public final Object eLbhX59K(UjGBKKw ujGBKKw, String str, String str2, OhhnIqrf ohhnIqrf, Continuation continuation) {
        aXYSYCVY(ujGBKKw);
        HUwff hUwff = this.eszJ2B0a;
        if (hUwff == null) {
            return Unit.INSTANCE;
        }
        Object objZDWsfFRp = hUwff.zDWsfFRp(str, str2, ohhnIqrf, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final UjGBKKw eszJ2B0a() {
        return (UjGBKKw) this.eLbhX59K.getValue();
    }
}
