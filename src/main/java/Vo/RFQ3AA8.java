package Vo;

import Io.MandateItem;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.databinding.VI3TfJlk;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.timeline.MandatePaymentDetailsViewModel;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00062\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"LVo/RFQ3AA8;", "LDo/AAnYcst;", "<init>", "()V", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", "uiError", "", "tGEOvI2", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "wPmIc", "()I", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/upi/databinding/VI3TfJlk;", "binding", "awwDYus", "(Lnet/one97/paytm/upi/databinding/VI3TfJlk;)V", "yhZm6", "kizXFy", "ncaY0ovd", "eKMa02P", "", "show", "eYV4OT", "(ZLnet/one97/paytm/upi/databinding/VI3TfJlk;)V", "", "LIo/VVpVRy;", "data", "zQo6G", "(Ljava/util/List;Lnet/one97/paytm/upi/databinding/VI3TfJlk;)V", "Lnet/one97/paytm/upi/transaction/mandate/timeline/MandatePaymentDetailsViewModel;", "njNibPNp", "Lnet/one97/paytm/upi/transaction/mandate/timeline/MandatePaymentDetailsViewModel;", "viewModel", "LIo/HicDZW;", "vo5p9AUA", "LIo/HicDZW;", "mandateItem", "LVo/W7Cnq5;", "gmzPK", "LVo/W7Cnq5;", "adapter", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends Do.AAnYcst {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public W7Cnq5 adapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MandatePaymentDetailsViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MandateItem mandateItem;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            try {
                iArr[Bv3FS.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bv3FS.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ VI3TfJlk eszJ2B0a;

        public LNd998w(VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = vI3TfJlk;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.pz7TsV.setText("");
            TextView tvInitials = this.eszJ2B0a.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
            ZKBAd.eszJ2B0a(tvInitials);
            UpiCircularImageView payeeLogo = this.eszJ2B0a.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(payeeLogo, "payeeLogo");
            ZKBAd.osx7Pl0E(payeeLogo);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.zYD7SXW6.setImageResource(HicDZW.paytm_blue);
            TextView tvInitials = this.eszJ2B0a.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
            ZKBAd.osx7Pl0E(tvInitials);
            TextView textView = this.eszJ2B0a.pz7TsV;
            MandateItem mandateItem = this.aXYSYCVY.mandateItem;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem.getPayee().getUserName())));
        }
    }

    /* JADX INFO: renamed from: Vo.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(MandateItem mandateItem, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putSerializable("mandate_item", mandateItem);
            rfq3aa8.setArguments(bundle);
            rfq3aa8.show(fragmentManager, "");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Vo.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0213RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ VI3TfJlk eszJ2B0a;

        public C0213RFQ3AA8(VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = vI3TfJlk;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.pz7TsV.setText("");
            TextView tvInitials = this.eszJ2B0a.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
            ZKBAd.eszJ2B0a(tvInitials);
            UpiCircularImageView payeeLogo = this.eszJ2B0a.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(payeeLogo, "payeeLogo");
            ZKBAd.osx7Pl0E(payeeLogo);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.zYD7SXW6.setImageResource(HicDZW.paytm_blue);
            TextView tvInitials = this.eszJ2B0a.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
            ZKBAd.osx7Pl0E(tvInitials);
            TextView textView = this.eszJ2B0a.pz7TsV;
            MandateItem mandateItem = this.aXYSYCVY.mandateItem;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem.getPayee().getUserName())));
        }
    }

    public static final void nZA6mbkU(RFQ3AA8 rfq3aa8, VI3TfJlk vI3TfJlk, GU39Hcg gU39Hcg) {
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.eLbhX59K().ordinal()];
        if (i10 == 1) {
            rfq3aa8.eYV4OT(true, vI3TfJlk);
            return;
        }
        if (i10 == 2) {
            rfq3aa8.eYV4OT(false, vI3TfJlk);
            rfq3aa8.zQo6G((List) gU39Hcg.eszJ2B0a(), vI3TfJlk);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            rfq3aa8.eYV4OT(false, vI3TfJlk);
            rfq3aa8.tGEOvI2(gU39Hcg.aXYSYCVY());
        }
    }

    public static final void sxFvHXY(RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    private final void tGEOvI2(Lx1jI uiError) {
        Context context;
        if (uiError instanceof Lx1jI.MY3jR) {
            String strEszJ2B0a = ((Lx1jI.MY3jR) uiError).eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getString(Gyx10a.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
            }
            Context context2 = getContext();
            if (context2 != null) {
                ExtensionsKt.nyeBEo(context2, strEszJ2B0a, 1);
                return;
            }
            return;
        }
        if ((uiError instanceof Lx1jI.C2066Lx1jI) || Intrinsics.areEqual(uiError, Lx1jI.GU39Hcg.eszJ2B0a)) {
            Context context3 = getContext();
            if (context3 != null) {
                ExtensionsKt.eTQUrp(context3, Gyx10a.error_fetching_profile_details, 1);
                return;
            }
            return;
        }
        if (uiError instanceof Lx1jI.HicDZW) {
            IMpOqqn.rjljd6i(getActivity(), getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
            return;
        }
        if (!(uiError instanceof Lx1jI.XbU7b)) {
            if (uiError instanceof Lx1jI.JQAVH) {
                QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), MandateConfirmationDetailActivity.class.getName(), null, "");
                return;
            } else {
                if (!(uiError instanceof Lx1jI.W7Cnq5) || (context = getContext()) == null) {
                    return;
                }
                ExtensionsKt.eTQUrp(context, Gyx10a.something_went_wrong, 1);
                return;
            }
        }
        Context context4 = getContext();
        if (context4 != null) {
            String strEszJ2B0a2 = ((Lx1jI.XbU7b) uiError).eszJ2B0a();
            if (strEszJ2B0a2 == null) {
                strEszJ2B0a2 = getString(Gyx10a.something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a2, "getString(...)");
            }
            ExtensionsKt.nyeBEo(context4, strEszJ2B0a2, 1);
        }
    }

    public final void awwDYus(VI3TfJlk binding) {
        TextView textView = binding.xINpNt2d;
        MandateItem mandateItem = this.mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        textView.setText(ZKBAd.dUI84(mandateItem.getPayee().getUserName()));
        TextView textView2 = binding.fdmP9GD;
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem2 = mandateItem3;
        }
        textView2.setText(mandateItem2.getPayee().getVpa());
        yhZm6(binding);
        binding.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Vo.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.sxFvHXY(this.njNibPNp, view);
            }
        });
    }

    public final void eKMa02P(final VI3TfJlk binding) {
        MandatePaymentDetailsViewModel mandatePaymentDetailsViewModel = (MandatePaymentDetailsViewModel) new KpPYc30(this).eszJ2B0a(MandatePaymentDetailsViewModel.class);
        this.viewModel = mandatePaymentDetailsViewModel;
        MandatePaymentDetailsViewModel mandatePaymentDetailsViewModel2 = null;
        if (mandatePaymentDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandatePaymentDetailsViewModel = null;
        }
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        mandatePaymentDetailsViewModel.q621agW(mandateItem.getUmn());
        MandatePaymentDetailsViewModel mandatePaymentDetailsViewModel3 = this.viewModel;
        if (mandatePaymentDetailsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mandatePaymentDetailsViewModel2 = mandatePaymentDetailsViewModel3;
        }
        mandatePaymentDetailsViewModel2.wsnPLH().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: Vo.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                RFQ3AA8.nZA6mbkU(this.njNibPNp, binding, (GU39Hcg) obj);
            }
        });
    }

    public final void eYV4OT(boolean show, VI3TfJlk binding) {
        if (show) {
            SFMiYa.aXYSYCVY(binding.gmzPK);
        } else {
            SFMiYa.eLbhX59K(binding.gmzPK);
        }
    }

    public final void kizXFy(VI3TfJlk binding) {
        binding.dNE3s.setText(getString(Gyx10a.upi_mandate_scheduled_payment_details));
        MandateItem mandateItem = this.mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String imageUrl = mandateItem.getPayee().getImageUrl();
        if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
            binding.zYD7SXW6.setImageResource(HicDZW.paytm_blue);
            TextView textView = binding.pz7TsV;
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem2 = mandateItem3;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem2.getPayee().getUserName())));
            return;
        }
        binding.pz7TsV.setText("");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = binding.zYD7SXW6.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null).aB0u11(Integer.valueOf(HicDZW.paytm_blue)).oZ7qYn();
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem4 = null;
        }
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jROZ7qYn, mandateItem4.getPayee().getImageUrl(), null, 2, null).gbFHS2(binding.zYD7SXW6, new LNd998w(binding, this));
    }

    public final void ncaY0ovd(VI3TfJlk binding) {
        binding.dNE3s.setText(getString(Gyx10a.ipo_scheduled_payment_details));
        MandateItem mandateItem = this.mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String imageUrl = mandateItem.getPayee().getImageUrl();
        if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
            binding.pz7TsV.setText("");
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = binding.zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null).aB0u11(Integer.valueOf(HicDZW.paytm_blue)).oZ7qYn(), imageUrl, null, 2, null).gbFHS2(binding.zYD7SXW6, new C0213RFQ3AA8(binding, this));
            return;
        }
        binding.zYD7SXW6.setImageResource(HicDZW.paytm_blue);
        TextView textView = binding.pz7TsV;
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem2 = mandateItem3;
        }
        textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem2.getPayee().getUserName())));
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Serializable serializable = requireArguments().getSerializable("mandate_item");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        this.mandateItem = (MandateItem) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        VI3TfJlk vI3TfJlkEszJ2B0a = VI3TfJlk.eszJ2B0a(view);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkEszJ2B0a, "bind(...)");
        eKMa02P(vI3TfJlkEszJ2B0a);
        awwDYus(vI3TfJlkEszJ2B0a);
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.bottom_sheet_mandate_detail_timeline;
    }

    public final void yhZm6(VI3TfJlk binding) {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            kizXFy(binding);
            return;
        }
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (mandateItem.checkIsIpoTxn()) {
            ncaY0ovd(binding);
        } else {
            kizXFy(binding);
        }
    }

    public final void zQo6G(List data, VI3TfJlk binding) {
        if (data == null) {
            return;
        }
        this.adapter = new W7Cnq5(data);
        W7Cnq5 w7Cnq5 = null;
        binding.vskcqLTQ.setAdapter(null);
        RecyclerView recyclerView = binding.vskcqLTQ;
        W7Cnq5 w7Cnq6 = this.adapter;
        if (w7Cnq6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            w7Cnq5 = w7Cnq6;
        }
        recyclerView.setAdapter(w7Cnq5);
    }
}
