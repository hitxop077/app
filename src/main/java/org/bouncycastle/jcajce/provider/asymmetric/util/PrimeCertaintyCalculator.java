package org.bouncycastle.jcajce.provider.asymmetric.util;

import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: loaded from: classes5.dex */
public class PrimeCertaintyCalculator {
    private PrimeCertaintyCalculator() {
    }

    public static int getDefaultCertainty(int i10) {
        if (i10 <= 1024) {
            return 80;
        }
        return (((i10 - 1) / RedirectTrail.MAX_SERIALIZED_LEN) * 16) + 96;
    }
}
