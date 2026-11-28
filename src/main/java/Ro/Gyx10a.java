package Ro;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J'\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"LRo/Gyx10a;", "LSj/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "wPmIc", "()I", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "yhZm6", "LQo/XbU7b;", "paymentSource", "Ljava/util/ArrayList;", "LSo/XbU7b;", "Lkotlin/collections/ArrayList;", "ncaY0ovd", "(LQo/XbU7b;)Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/databinding/PGzD6265;", "gmzPK", "Lnet/one97/paytm/upi/databinding/PGzD6265;", "mFragmentMandateKnowMoreBinding", "zYD7SXW6", "LQo/XbU7b;", "LPo/JQAVH;", "xINpNt2d", "Lkotlin/Lazy;", "zECWbFJ", "()LPo/JQAVH;", "knowMoreSheetAdapter", "fdmP9GD", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Gyx10a extends Sj.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.PGzD6265 mFragmentMandateKnowMoreBinding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy knowMoreSheetAdapter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Qo.XbU7b paymentSource;

    /* JADX INFO: renamed from: Ro.Gyx10a$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a aXYSYCVY() {
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putSerializable(Reflection.getOrCreateKotlinClass(Qo.XbU7b.class).getSimpleName(), Qo.XbU7b.AAnYcst.INSTANCE);
            gyx10a.setArguments(bundle);
            return gyx10a;
        }

        public final Gyx10a eszJ2B0a() {
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putSerializable(Reflection.getOrCreateKotlinClass(Qo.XbU7b.class).getSimpleName(), Qo.XbU7b.MY3jR.INSTANCE);
            gyx10a.setArguments(bundle);
            return gyx10a;
        }

        public Companion() {
        }
    }

    public Gyx10a() {
        super(true, false);
        this.knowMoreSheetAdapter = LazyKt.lazy(new Function0() { // from class: Ro.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.tGEOvI2();
            }
        });
    }

    public static final Po.JQAVH tGEOvI2() {
        return new Po.JQAVH(null, 1, null);
    }

    public static final void zQo6G(Gyx10a gyx10a, View view) {
        gyx10a.dismissAllowingStateLoss();
    }

    public final ArrayList ncaY0ovd(Qo.XbU7b paymentSource) {
        Drawable drawableOsx7Pl0E;
        ArrayList arrayList = new ArrayList();
        if (paymentSource instanceof Qo.XbU7b.AAnYcst) {
            net.one97.paytm.upi.databinding.PGzD6265 pGzD6265 = this.mFragmentMandateKnowMoreBinding;
            if (pGzD6265 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentMandateKnowMoreBinding");
                pGzD6265 = null;
            }
            pGzD6265.zYD7SXW6.setText(getString(net.one97.paytm.upi.Gyx10a.how_ipo_payment_work_ipo_title));
            Context context = getContext();
            Drawable drawableOsx7Pl0E2 = context != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, net.one97.paytm.upi.Lx1jI.ic_know_more_one) : null;
            String string = getString(net.one97.paytm.upi.Gyx10a.ipo_know_more_line_one_txt);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E2, string));
            Context context2 = getContext();
            Drawable drawableOsx7Pl0E3 = context2 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context2, net.one97.paytm.upi.Lx1jI.ic_know_more_two) : null;
            String string2 = getString(net.one97.paytm.upi.Gyx10a.ipo_know_more_line_two_txt);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E3, string2));
            Context context3 = getContext();
            Drawable drawableOsx7Pl0E4 = context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, net.one97.paytm.upi.Lx1jI.ic_know_more_three) : null;
            String string3 = getString(net.one97.paytm.upi.Gyx10a.ipo_know_more_line_three_txt);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E4, string3));
            Context context4 = getContext();
            drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, net.one97.paytm.upi.Lx1jI.ic_know_more_four) : null;
            String string4 = getString(net.one97.paytm.upi.Gyx10a.ipo_know_more_line_four_txt);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E, string4));
            return arrayList;
        }
        if (paymentSource instanceof Qo.XbU7b.MY3jR) {
            net.one97.paytm.upi.databinding.PGzD6265 pGzD6266 = this.mFragmentMandateKnowMoreBinding;
            if (pGzD6266 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentMandateKnowMoreBinding");
                pGzD6266 = null;
            }
            pGzD6266.zYD7SXW6.setText(getString(net.one97.paytm.upi.Gyx10a.how_automatic_payment_work_ipo_title));
            Context context5 = getContext();
            Drawable drawableOsx7Pl0E5 = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, net.one97.paytm.upi.Lx1jI.ic_know_more_mandate_one) : null;
            String string5 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_one_txt);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E5, string5));
            Context context6 = getContext();
            Drawable drawableOsx7Pl0E6 = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, net.one97.paytm.upi.Lx1jI.ic_know_more_mandate_two) : null;
            String string6 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_two_txt);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E6, string6));
            Context context7 = getContext();
            Drawable drawableOsx7Pl0E7 = context7 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context7, net.one97.paytm.upi.Lx1jI.ic_know_more_two) : null;
            String string7 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_three_txt, UpiGTMLoader.pv6OM().rxiMtKDl());
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E7, string7));
            Context context8 = getContext();
            Drawable drawableOsx7Pl0E8 = context8 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context8, net.one97.paytm.upi.Lx1jI.ic_know_more_mandate_four) : null;
            String string8 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_four_txt);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E8, string8));
            Context context9 = getContext();
            Drawable drawableOsx7Pl0E9 = context9 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context9, net.one97.paytm.upi.Lx1jI.ic_know_more_mandate_five) : null;
            String string9 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_five_txt);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E9, string9));
            Context context10 = getContext();
            drawableOsx7Pl0E = context10 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context10, net.one97.paytm.upi.Lx1jI.ic_know_more_mandate_six) : null;
            String string10 = getString(net.one97.paytm.upi.Gyx10a.mandate_know_more_line_six_txt);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            arrayList.add(new So.XbU7b(drawableOsx7Pl0E, string10));
        }
        return arrayList;
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.upi.databinding.PGzD6265 pGzD6265ELbhX59K = net.one97.paytm.upi.databinding.PGzD6265.eLbhX59K(inflater);
        this.mFragmentMandateKnowMoreBinding = pGzD6265ELbhX59K;
        if (pGzD6265ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentMandateKnowMoreBinding");
            pGzD6265ELbhX59K = null;
        }
        ConstraintLayout root = pGzD6265ELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.mFragmentMandateKnowMoreBinding != null) {
            yhZm6();
            net.one97.paytm.upi.databinding.PGzD6265 pGzD6265 = this.mFragmentMandateKnowMoreBinding;
            Qo.XbU7b xbU7b = null;
            if (pGzD6265 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragmentMandateKnowMoreBinding");
                pGzD6265 = null;
            }
            pGzD6265.gmzPK.setAdapter(zECWbFJ());
            Qo.XbU7b xbU7b2 = this.paymentSource;
            if (xbU7b2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentSource");
            } else {
                xbU7b = xbU7b2;
            }
            zECWbFJ().rjljd6i(ncaY0ovd(xbU7b));
            pGzD6265.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Ro.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Gyx10a.zQo6G(this.njNibPNp, view2);
                }
            });
        }
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.fragment_mandate_know_more;
    }

    public final void yhZm6() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(Qo.XbU7b.class.getSimpleName())) {
            return;
        }
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(Reflection.getOrCreateKotlinClass(Qo.XbU7b.class).getSimpleName()) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.ipo.common.PaymentSource");
        this.paymentSource = (Qo.XbU7b) serializable;
    }

    public final Po.JQAVH zECWbFJ() {
        return (Po.JQAVH) this.knowMoreSheetAdapter.getValue();
    }
}
