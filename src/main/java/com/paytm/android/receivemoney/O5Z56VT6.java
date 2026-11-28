package com.paytm.android.receivemoney;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 implements NUIvmoc {
    public final KpPYc30.RFQ3AA8 eszJ2B0a;

    public O5Z56VT6(KpPYc30.RFQ3AA8 viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        this.eszJ2B0a = viewModelFactory;
    }

    @Override // com.paytm.android.receivemoney.NUIvmoc
    public VPDReceiveMoney eszJ2B0a(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (VPDReceiveMoney) new KpPYc30(activity.getViewModelStore(), this.eszJ2B0a, null, 4, null).eszJ2B0a(VPDReceiveMoney.class);
    }
}
