package com.paytm.android.chat.managers.connectivity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements JQAVH {
    public final VVpVRy eszJ2B0a;

    public Lx1jI(VVpVRy processLifecycleEventFlowProvider) {
        Intrinsics.checkNotNullParameter(processLifecycleEventFlowProvider, "processLifecycleEventFlowProvider");
        this.eszJ2B0a = processLifecycleEventFlowProvider;
    }

    @Override // com.paytm.android.chat.managers.connectivity.JQAVH
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // com.paytm.android.chat.managers.connectivity.JQAVH
    public boolean eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
