package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MCUSO implements Runnable {
    public final Wg91SLQ njNibPNp;

    public MCUSO(Wg91SLQ wg91SLQ) {
        this.njNibPNp = wg91SLQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PBNetworkCommonApiListener pBNetworkCommonApiListener;
        Wg91SLQ wg91SLQ = this.njNibPNp;
        if (wg91SLQ == null || (pBNetworkCommonApiListener = wg91SLQ.eszJ2B0a) == null) {
            return;
        }
        pBNetworkCommonApiListener.onApiSuccess(wg91SLQ.aXYSYCVY);
    }
}
