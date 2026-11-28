package com.appsflyer;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MY3jR implements Runnable {
    public final /* synthetic */ Function1 njNibPNp;

    public /* synthetic */ MY3jR(Function1 function1) {
        this.njNibPNp = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFLogger.getMediationNetwork(this.njNibPNp);
    }
}
