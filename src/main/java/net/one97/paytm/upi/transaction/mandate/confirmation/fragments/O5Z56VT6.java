package net.one97.paytm.upi.transaction.mandate.confirmation.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.common.util.UpiWebViewActivity;
import net.one97.paytm.upi.databinding.LayoutViewIpoDetailFragmentBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u0004R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/confirmation/fragments/O5Z56VT6;", "LSj/AAnYcst;", "LFo/MY3jR;", "<init>", "()V", "LHj/LNd998w;", "oXxpXY", "()LHj/LNd998w;", "", "wPmIc", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "zECWbFJ", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "vZ7b2", "sgsBv", "LBo/AAnYcst;", "oBgel", "()LBo/AAnYcst;", "zQo6G", "Lnet/one97/paytm/upi/databinding/LayoutViewIpoDetailFragmentBinding;", "gmzPK", "Lnet/one97/paytm/upi/databinding/LayoutViewIpoDetailFragmentBinding;", "layoutViewMandateDetailFragmentBinding", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O5Z56VT6 extends Sj.AAnYcst implements Fo.MY3jR {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LayoutViewIpoDetailFragmentBinding layoutViewMandateDetailFragmentBinding;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.O5Z56VT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a(Bo.AAnYcst mandateConfirmationUiModel, Hj.LNd998w mandateSource) {
            Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
            Intrinsics.checkNotNullParameter(mandateSource, "mandateSource");
            O5Z56VT6 o5z56vt6 = new O5Z56VT6();
            Bundle bundle = new Bundle();
            bundle.putSerializable(Bo.AAnYcst.class.getSimpleName(), mandateConfirmationUiModel);
            bundle.putSerializable(Hj.LNd998w.class.getSimpleName(), mandateSource);
            o5z56vt6.setArguments(bundle);
            return o5z56vt6;
        }

        public Companion() {
        }
    }

    public O5Z56VT6() {
        super(true, false);
    }

    private final Hj.LNd998w oXxpXY() {
        Bundle arguments;
        if (getArguments() != null && (arguments = getArguments()) != null && arguments.containsKey(Hj.LNd998w.class.getSimpleName())) {
            Bundle arguments2 = getArguments();
            if ((arguments2 != null ? arguments2.getSerializable(Hj.LNd998w.class.getSimpleName()) : null) instanceof Hj.LNd998w) {
                Bundle arguments3 = getArguments();
                Serializable serializable = arguments3 != null ? arguments3.getSerializable(Hj.LNd998w.class.getSimpleName()) : null;
                if (serializable instanceof Hj.LNd998w) {
                    return (Hj.LNd998w) serializable;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void tGEOvI2(O5Z56VT6 o5z56vt6, FragmentManager fragmentManager, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = O5Z56VT6.class.getSimpleName();
        }
        o5z56vt6.zECWbFJ(fragmentManager, str);
    }

    public final Bo.AAnYcst oBgel() {
        Bundle arguments;
        if (getArguments() == null || (arguments = getArguments()) == null || !arguments.containsKey(Bo.AAnYcst.class.getSimpleName())) {
            return null;
        }
        Bundle arguments2 = getArguments();
        if (!((arguments2 != null ? arguments2.getSerializable(Bo.AAnYcst.class.getSimpleName()) : null) instanceof Bo.AAnYcst)) {
            return null;
        }
        Bundle arguments3 = getArguments();
        Serializable serializable = arguments3 != null ? arguments3.getSerializable(Bo.AAnYcst.class.getSimpleName()) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.deeplink.model.MandateConfirmationUiModelPlugin");
        return (Bo.AAnYcst) serializable;
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBindingInflate = LayoutViewIpoDetailFragmentBinding.inflate(getLayoutInflater());
        this.layoutViewMandateDetailFragmentBinding = layoutViewIpoDetailFragmentBindingInflate;
        if (layoutViewIpoDetailFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
            layoutViewIpoDetailFragmentBindingInflate = null;
        }
        View root = layoutViewIpoDetailFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Fo.MY3jR
    public void sgsBv() {
        String refUrl;
        Bo.AAnYcst aAnYcstOBgel = oBgel();
        if (aAnYcstOBgel == null || (refUrl = aAnYcstOBgel.getRefUrl()) == null || StringsKt.isBlank(refUrl)) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UpiWebViewActivity.Companion companion = UpiWebViewActivity.INSTANCE;
            String refUrl2 = aAnYcstOBgel.getRefUrl();
            Intrinsics.checkNotNull(refUrl2);
            companion.eszJ2B0a(activity, refUrl2, Boolean.TRUE);
        }
        zQo6G();
        vZ7b2();
    }

    @Override // Fo.MY3jR
    public void vZ7b2() {
        dismissAllowingStateLoss();
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.layout_view_ipo_detail_fragment;
    }

    public final void zECWbFJ(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (manager != null) {
            show(manager, tag);
        }
    }

    public final void zQo6G() {
        Bo.AAnYcst aAnYcstOBgel = oBgel();
        if (aAnYcstOBgel != null) {
            Context context = getContext();
            String payeeVpa = aAnYcstOBgel.getPayeeVpa();
            if (payeeVpa == null) {
                payeeVpa = "";
            }
            Qq2TyU2J.zDWsfFRp(context, "/IPO_Payment_create_cashier_screen", "View_invoice_label_clicked", "", "", "", payeeVpa, "", "/IPO_Payment_create_cashier_screen", "TPAP_UPI");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, HKdYpEQOaC.tXHcipNNil);
        super.onViewCreated(view, savedInstanceState);
        Bo.AAnYcst aAnYcstOBgel = oBgel();
        if (aAnYcstOBgel != null) {
            LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding = this.layoutViewMandateDetailFragmentBinding;
            LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding2 = null;
            if (layoutViewIpoDetailFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                layoutViewIpoDetailFragmentBinding = null;
            }
            layoutViewIpoDetailFragmentBinding.setUiData(aAnYcstOBgel);
            LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding3 = this.layoutViewMandateDetailFragmentBinding;
            if (layoutViewIpoDetailFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                layoutViewIpoDetailFragmentBinding3 = null;
            }
            layoutViewIpoDetailFragmentBinding3.setCallback(this);
            Hj.LNd998w lNd998wOXxpXY = oXxpXY();
            if (lNd998wOXxpXY != null) {
                LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding4 = this.layoutViewMandateDetailFragmentBinding;
                if (layoutViewIpoDetailFragmentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                    layoutViewIpoDetailFragmentBinding4 = null;
                }
                layoutViewIpoDetailFragmentBinding4.setMandateSource(lNd998wOXxpXY);
            } else {
                LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding5 = this.layoutViewMandateDetailFragmentBinding;
                if (layoutViewIpoDetailFragmentBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                    layoutViewIpoDetailFragmentBinding5 = null;
                }
                layoutViewIpoDetailFragmentBinding5.setMandateSource(Hj.LNd998w.INTENT);
            }
            LayoutViewIpoDetailFragmentBinding layoutViewIpoDetailFragmentBinding6 = this.layoutViewMandateDetailFragmentBinding;
            if (layoutViewIpoDetailFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
            } else {
                layoutViewIpoDetailFragmentBinding2 = layoutViewIpoDetailFragmentBinding6;
            }
            layoutViewIpoDetailFragmentBinding2.executePendingBindings();
        }
    }
}
