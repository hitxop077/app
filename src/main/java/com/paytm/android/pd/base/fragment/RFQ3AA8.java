package com.paytm.android.pd.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/paytm/android/pd/base/fragment/RFQ3AA8;", "Lsd/HicDZW;", "<init>", "()V", "", "inject", "ekiPo", "Landroid/content/Context;", "baseContext", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LO3/RFQ3AA8;", "njNibPNp", "LO3/RFQ3AA8;", "fNlKEW8", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "vo5p9AUA", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "getViewModelFactory", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LR3/AAnYcst;", "gmzPK", "LR3/AAnYcst;", "catQJwg", "()LR3/AAnYcst;", "setAssistedVMFactoryProvider", "(LR3/AAnYcst;)V", "assistedVMFactoryProvider", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RFQ3AA8 extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public R3.AAnYcst assistedVMFactoryProvider;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public KpPYc30.RFQ3AA8 viewModelFactory;

    public final R3.AAnYcst catQJwg() {
        R3.AAnYcst aAnYcst = this.assistedVMFactoryProvider;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assistedVMFactoryProvider");
        return null;
    }

    public abstract void ekiPo();

    public final O3.RFQ3AA8 fNlKEW8() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public abstract void inject();

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        super.onAttach(baseContext);
        inject();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ekiPo();
    }
}
