package net.one97.paytm.v2.features.cashbackoffers.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.VoucherViewModel;
import net.one97.paytm.vipcashback.utils.RNKsLmd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJS\u0010\u0013\u001a\u00020\b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2,\u0010\u0012\u001a(\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\u00020\b2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\r2\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010#\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u001dR$\u0010*\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)RJ\u00101\u001a*\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lnet/one97/paytm/v2/features/cashbackoffers/ui/Qq2TyU2J;", "Lnet/one97/paytm/v2/features/cashbackoffers/ui/ZKBAd;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/Facets;", "Lkotlin/collections/ArrayList;", "data", "Lkotlin/Function2;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "", "mVoucherFilterListener", "gQPRgpV", "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function2;)V", "category", "status", "aDOYv", "(Ljava/util/ArrayList;I)V", "uwVTjyq", "(Ljava/util/ArrayList;)V", "isVisible", "xpUQKT", "(I)V", "v89owQ", "I", "getMStatus", "()I", "setMStatus", "mStatus", "pJRO5", "Ljava/lang/Integer;", "getMOfferType", "()Ljava/lang/Integer;", "setMOfferType", "(Ljava/lang/Integer;)V", "mOfferType", "t6vEnjR", "Lkotlin/jvm/functions/Function2;", "getFilterChangeLister", "()Lkotlin/jvm/functions/Function2;", "setFilterChangeLister", "(Lkotlin/jvm/functions/Function2;)V", "filterChangeLister", "Landroidx/constraintlayout/widget/ConstraintLayout;", "gCEutX", "Landroidx/constraintlayout/widget/ConstraintLayout;", "noNetwork", "fuOP47Cb", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Qq2TyU2J extends ZKBAd {

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int rpQQ1bZ = 8;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public ConstraintLayout noNetwork;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public Function2 filterChangeLister;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public int mStatus = 1;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public Integer mOfferType = -1;

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Qq2TyU2J eszJ2B0a(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle bundle = new Bundle();
            bundle.putInt("offer_type_card", intent.getIntExtra("offer_type_card", 2));
            bundle.putInt("status_type", intent.getIntExtra("status_type", 0));
            bundle.putString(p497q7.SFMiYa.CASHBACK_OFFER_TAG, intent.getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG));
            Qq2TyU2J qq2TyU2J = new Qq2TyU2J();
            qq2TyU2J.setArguments(bundle);
            return qq2TyU2J;
        }

        public Companion() {
        }
    }

    public final void aDOYv(ArrayList category, int status) {
        p781zp.MY3jR viewModel = getViewModel();
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.VoucherViewModel");
        ((VoucherViewModel) viewModel).ueK9oLv(status, category);
    }

    public final void gQPRgpV(ArrayList data, Function2 mVoucherFilterListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mVoucherFilterListener, "mVoucherFilterListener");
        this.filterChangeLister = mVoucherFilterListener;
        uwVTjyq(data);
    }

    @Override // net.one97.paytm.v2.features.cashbackoffers.ui.ZKBAd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.mOfferType = arguments != null ? Integer.valueOf(arguments.getInt("offer_type_card")) : null;
        Bundle arguments2 = getArguments();
        Integer numValueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt("status_type")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.mStatus = numValueOf.intValue();
        p781zp.MY3jR viewModel = getViewModel();
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.VoucherViewModel");
        ((VoucherViewModel) viewModel).vY04b(this.mStatus);
        ImageView imageView = (ImageView) view.findViewById(Mp.W7Cnq5.backArrowOffer);
        if (imageView != null) {
            RNKsLmd.eLbhX59K(RNKsLmd.eszJ2B0a, imageView, 0, 2, null);
        }
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.white));
        this.noNetwork = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.no_network);
    }

    public final void uwVTjyq(ArrayList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (getUserVisibleHint()) {
            net.one97.paytm.vipcashback.fragment.Bv3FS bv3FS = new net.one97.paytm.vipcashback.fragment.Bv3FS();
            bv3FS.kizXFy(data);
            Function2 function2 = this.filterChangeLister;
            Intrinsics.checkNotNull(function2);
            bv3FS.eKMa02P(function2);
            bv3FS.nZA6mbkU(this.mOfferType);
            bv3FS.awwDYus(this.mStatus);
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
                FragmentActivity activity = getActivity();
                lNd998w.osx7Pl0E(activity != null ? activity.getCurrentFocus() : null);
                bv3FS.show(fragmentManager, (String) null);
            }
        }
    }

    @Override // net.one97.paytm.v2.features.cashbackoffers.ui.ZKBAd
    public void xpUQKT(int isVisible) {
        Integer num = this.mOfferType;
        int iZDWsfFRp = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.zDWsfFRp();
        if (num != null && num.intValue() == iZDWsfFRp) {
            super.xpUQKT(isVisible);
            return;
        }
        ConstraintLayout constraintLayout = this.noNetwork;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noNetwork");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
    }
}
