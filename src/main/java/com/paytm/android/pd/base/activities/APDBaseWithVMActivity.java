package com.paytm.android.pd.base.activities;

import G3.MY3jR;
import O3.RFQ3AA8;
import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import com.paytm.android.pd.base.viewmodel.VPDBaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H$¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/paytm/android/pd/base/activities/APDBaseWithVMActivity;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseViewModel;", "VM", "Lcom/paytm/android/pd/base/activities/APDBase;", "<init>", "()V", "", "inject", "vo5p9AUA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "njNibPNp", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LO3/RFQ3AA8;", "LO3/RFQ3AA8;", "ldrPnFf5", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "LG3/MY3jR;", "gmzPK", "LG3/MY3jR;", "nimiGA", "()LG3/MY3jR;", "setAnalyticsManager", "(LG3/MY3jR;)V", "analyticsManager", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class APDBaseWithVMActivity<VM extends VPDBaseViewModel> extends APDBase {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public MY3jR analyticsManager;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 communicator;

    public abstract void inject();

    public final RFQ3AA8 ldrPnFf5() {
        RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public final MY3jR nimiGA() {
        MY3jR mY3jR = this.analyticsManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final KpPYc30.RFQ3AA8 njNibPNp() {
        KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        inject();
        vo5p9AUA();
    }

    public abstract void vo5p9AUA();
}
