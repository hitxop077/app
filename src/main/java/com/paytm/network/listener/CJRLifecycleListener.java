package com.paytm.network.listener;

import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.network.utils.CorrelationIdUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CJRLifecycleListener implements LksRT6 {
    @I1KGSb0S(VI3TfJlk.MY3jR.ON_START)
    private void onAppForegrounded() {
        CorrelationIdUtils.incrementSessionValue();
    }
}
