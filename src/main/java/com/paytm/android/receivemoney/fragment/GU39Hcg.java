package com.paytm.android.receivemoney.fragment;

import android.content.Context;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.fragment.SFMenuItemFragment;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/paytm/android/receivemoney/fragment/GU39Hcg;", "Lnet/one97/storefront/view/fragment/SFMenuItemFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "baseContext", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "getCustomClickListener", "()Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "LO3/RFQ3AA8;", "njNibPNp", "LO3/RFQ3AA8;", "wPmIc", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "vo5p9AUA", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends SFMenuItemFragment {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VerticalVHClickListener {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onItemClick(Item item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onLocalVerticalViewAllClick(View view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            return false;
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onToggleClick(Item item, int i10, boolean z10) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!Intrinsics.areEqual(item.getTag(), "discovery_actionsheet_toggle_notificationsound")) {
                return false;
            }
            GU39Hcg.this.wPmIc().jdF33N(z10);
            return false;
        }
    }

    @Override // net.one97.storefront.view.fragment.SFMenuItemFragment
    public VerticalVHClickListener getCustomClickListener() {
        return new AAnYcst();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        try {
            baseContext = p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().zPJpxWz(baseContext);
        } catch (Exception unused) {
        }
        super.onAttach(baseContext);
        p760z3.AAnYcst.zDWsfFRp.eLbhX59K(baseContext);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().mK94T(this);
    }

    public final O3.RFQ3AA8 wPmIc() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }
}
