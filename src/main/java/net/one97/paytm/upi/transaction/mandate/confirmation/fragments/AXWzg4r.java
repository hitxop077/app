package net.one97.paytm.upi.transaction.mandate.confirmation.fragments;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.common.util.UpiWebViewActivity;
import net.one97.paytm.upi.databinding.LayoutViewMendateDetailFragmentBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J!\u0010&\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/confirmation/fragments/AXWzg4r;", "LSj/AAnYcst;", "LFo/MY3jR;", "<init>", "()V", "", "setAdapter", "Ljava/util/ArrayList;", "LGo/N1vNRFSd;", "Lkotlin/collections/ArrayList;", "zECWbFJ", "()Ljava/util/ArrayList;", "LBo/AAnYcst;", "oBgel", "()LBo/AAnYcst;", "LHj/LNd998w;", "oXxpXY", "()LHj/LNd998w;", "yhZm6", "", "wPmIc", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "tGEOvI2", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "vZ7b2", "sgsBv", "Lnet/one97/paytm/upi/databinding/LayoutViewMendateDetailFragmentBinding;", "gmzPK", "Lnet/one97/paytm/upi/databinding/LayoutViewMendateDetailFragmentBinding;", "layoutViewMandateDetailFragmentBinding", "LEo/AAnYcst;", "zYD7SXW6", "LEo/AAnYcst;", "viewMandateDetailAdapter", "xINpNt2d", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r extends Sj.AAnYcst implements Fo.MY3jR {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LayoutViewMendateDetailFragmentBinding layoutViewMandateDetailFragmentBinding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Eo.AAnYcst viewMandateDetailAdapter;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.AXWzg4r$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a(Bo.AAnYcst mandateConfirmationUiModel, Hj.LNd998w mandateSource) {
            Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
            Intrinsics.checkNotNullParameter(mandateSource, "mandateSource");
            AXWzg4r aXWzg4r = new AXWzg4r();
            Bundle bundle = new Bundle();
            bundle.putSerializable(Bo.AAnYcst.class.getSimpleName(), mandateConfirmationUiModel);
            bundle.putSerializable(Hj.LNd998w.class.getSimpleName(), mandateSource);
            aXWzg4r.setArguments(bundle);
            return aXWzg4r;
        }

        public Companion() {
        }
    }

    public AXWzg4r() {
        super(true, false);
    }

    private final Bo.AAnYcst oBgel() {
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

    private final void setAdapter() {
        if (this.viewMandateDetailAdapter == null) {
            this.viewMandateDetailAdapter = new Eo.AAnYcst(new ArrayList());
        }
        LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding = this.layoutViewMandateDetailFragmentBinding;
        Eo.AAnYcst aAnYcst = null;
        if (layoutViewMendateDetailFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
            layoutViewMendateDetailFragmentBinding = null;
        }
        RecyclerView recyclerView = layoutViewMendateDetailFragmentBinding.rvMandateDetail;
        Eo.AAnYcst aAnYcst2 = this.viewMandateDetailAdapter;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
            aAnYcst2 = null;
        }
        recyclerView.setAdapter(aAnYcst2);
        Eo.AAnYcst aAnYcst3 = this.viewMandateDetailAdapter;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
        } else {
            aAnYcst = aAnYcst3;
        }
        aAnYcst.qLLw0g(zECWbFJ());
    }

    private final void yhZm6() {
        Bo.AAnYcst aAnYcstOBgel = oBgel();
        if (aAnYcstOBgel != null) {
            Context context = getContext();
            String payeeVpa = aAnYcstOBgel.getPayeeVpa();
            if (payeeVpa == null) {
                payeeVpa = "";
            }
            Qq2TyU2J.zDWsfFRp(context, "/Automatic_Payment_create_cashier_screen", "View_invoice_label_clicked", "", "", "", payeeVpa, "", "/Automatic_Payment_create_cashier_screen", "TPAP_UPI");
        }
    }

    private final ArrayList zECWbFJ() {
        Bo.AAnYcst aAnYcstOBgel;
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null && (aAnYcstOBgel = oBgel()) != null) {
            if (aAnYcstOBgel.isDeferredTransaction()) {
                String strEgsKh = net.one97.paytm.pluginupi.common.utils.VVpVRy.egsKh(Double.valueOf(UpiGTMLoader.pv6OM().jQ1un5PA()));
                Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point);
                String string = getString(net.one97.paytm.upi.Gyx10a.label_view_deffered_detail_point1, strEgsKh, strEgsKh);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY, ExtensionsKt.f4bPf(string)));
                Drawable drawableAXYSYCVY2 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point3);
                String string2 = getString(net.one97.paytm.upi.Gyx10a.label_view_deffered_detail_point2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY2, ExtensionsKt.f4bPf(string2)));
                Drawable drawableAXYSYCVY3 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point4);
                String string3 = getString(net.one97.paytm.upi.Gyx10a.label_view_deffered_detail_point3);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY3, ExtensionsKt.f4bPf(string3)));
                return arrayList;
            }
            if (UpiUtilsKT.eszJ2B0a.zlPyDfl(aAnYcstOBgel.getFirstDebitAmount()) > 0.0d) {
                Drawable drawableAXYSYCVY4 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point);
                String string4 = getString(net.one97.paytm.upi.Gyx10a.label_view_detail_point1, aAnYcstOBgel.getDisplayAmount());
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY4, string4));
            }
            Drawable drawableAXYSYCVY5 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point2);
            String string5 = getString(net.one97.paytm.upi.Gyx10a.label_view_detail_point2);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY5, string5));
            Drawable drawableAXYSYCVY6 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point3);
            String string6 = getString(net.one97.paytm.upi.Gyx10a.label_view_detail_point3);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY6, string6));
            Drawable drawableAXYSYCVY7 = epklhjf.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.Lx1jI.ic_component_point4);
            String string7 = getString(net.one97.paytm.upi.Gyx10a.label_view_detail_point4);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            arrayList.add(new Go.N1vNRFSd(drawableAXYSYCVY7, string7));
        }
        return arrayList;
    }

    public static /* synthetic */ void zQo6G(AXWzg4r aXWzg4r, FragmentManager fragmentManager, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = AXWzg4r.class.getSimpleName();
        }
        aXWzg4r.tGEOvI2(fragmentManager, str);
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBindingInflate = LayoutViewMendateDetailFragmentBinding.inflate(getLayoutInflater());
        this.layoutViewMandateDetailFragmentBinding = layoutViewMendateDetailFragmentBindingInflate;
        if (layoutViewMendateDetailFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
            layoutViewMendateDetailFragmentBindingInflate = null;
        }
        View root = layoutViewMendateDetailFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bo.AAnYcst aAnYcstOBgel = oBgel();
        if (aAnYcstOBgel != null) {
            LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding = this.layoutViewMandateDetailFragmentBinding;
            LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding2 = null;
            if (layoutViewMendateDetailFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                layoutViewMendateDetailFragmentBinding = null;
            }
            layoutViewMendateDetailFragmentBinding.setUiData(aAnYcstOBgel);
            LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding3 = this.layoutViewMandateDetailFragmentBinding;
            if (layoutViewMendateDetailFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                layoutViewMendateDetailFragmentBinding3 = null;
            }
            layoutViewMendateDetailFragmentBinding3.setCallback(this);
            Hj.LNd998w lNd998wOXxpXY = oXxpXY();
            if (lNd998wOXxpXY != null) {
                LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding4 = this.layoutViewMandateDetailFragmentBinding;
                if (layoutViewMendateDetailFragmentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                    layoutViewMendateDetailFragmentBinding4 = null;
                }
                layoutViewMendateDetailFragmentBinding4.setMandateSource(lNd998wOXxpXY);
            } else {
                LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding5 = this.layoutViewMandateDetailFragmentBinding;
                if (layoutViewMendateDetailFragmentBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
                    layoutViewMendateDetailFragmentBinding5 = null;
                }
                layoutViewMendateDetailFragmentBinding5.setMandateSource(Hj.LNd998w.INTENT);
            }
            LayoutViewMendateDetailFragmentBinding layoutViewMendateDetailFragmentBinding6 = this.layoutViewMandateDetailFragmentBinding;
            if (layoutViewMendateDetailFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutViewMandateDetailFragmentBinding");
            } else {
                layoutViewMendateDetailFragmentBinding2 = layoutViewMendateDetailFragmentBinding6;
            }
            layoutViewMendateDetailFragmentBinding2.executePendingBindings();
        }
        setAdapter();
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
        yhZm6();
        vZ7b2();
    }

    public final void tGEOvI2(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (manager != null) {
            show(manager, tag);
        }
    }

    @Override // Fo.MY3jR
    public void vZ7b2() {
        dismissAllowingStateLoss();
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.layout_view_mendate_detail_fragment;
    }
}
