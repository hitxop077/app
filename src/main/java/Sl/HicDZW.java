package Sl;

import Ml.JQAVH;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.CJRCustomRecyclerView;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Needs to be merged with FJRSuccessRechargeStorefrontV8")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010\u0004J\u0019\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b,\u0010#R$\u00104\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00108\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\u0018\u0010;\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"LSl/HicDZW;", "LSl/GU39Hcg;", "Ljm/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "nXpFZpm", "(Landroid/view/View;Landroid/os/Bundle;)V", "lJbmTkk", "(Landroid/os/Bundle;)V", "", "qxaeMne0", "(I)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "aI4k8", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "", Item.KEY_TAG, "", "hawkEyeModel", "ot8ywK", "(Ljava/lang/String;ILjava/lang/Object;)V", "rootView", "hTBFqFPh", "(Landroid/view/View;)V", "Landroid/widget/LinearLayout$LayoutParams;", "oUtADv", "()Landroid/widget/LinearLayout$LayoutParams;", "Landroid/text/SpannableString;", "bbm3Ae8Q", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Landroid/text/SpannableString;", "onDestroyView", "v", "onClick", "Landroid/widget/LinearLayout;", "unpHX", "Landroid/widget/LinearLayout;", "pI1P8L2", "()Landroid/widget/LinearLayout;", "setContainerDetaildata", "(Landroid/widget/LinearLayout;)V", "containerDetaildata", "jac3rpKK", "getContainerMain", "setContainerMain", "containerMain", "egwiL", "Ljava/lang/String;", "mPostPaymentStoreFrontUrl", "Landroid/widget/ProgressBar;", "hPPIn", "Landroid/widget/ProgressBar;", "mStatusProgressBar", "Landroid/widget/ImageView;", "tEbMphw", "Landroid/widget/ImageView;", "mStatusImageView", "vzUOf", "requestId", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "tsE7SX", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "k3ZBqHt3", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "setGaListener", "(Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "gaListener", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class HicDZW extends GU39Hcg implements p298jm.AAnYcst {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String mPostPaymentStoreFrontUrl;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public ProgressBar mStatusProgressBar;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public LinearLayout containerMain;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ImageView mStatusImageView;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public LinearLayout containerDetaildata;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String requestId = "";

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public StoreFrontGAHandler gaListener = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p298jm.N1vNRFSd {
            public final /* synthetic */ HicDZW aXYSYCVY;
            public final /* synthetic */ View eLbhX59K;
            public final /* synthetic */ CJRCustomRecyclerView eszJ2B0a;

            public MY3jR(CJRCustomRecyclerView cJRCustomRecyclerView, HicDZW hicDZW, View view) {
                this.eszJ2B0a = cJRCustomRecyclerView;
                this.aXYSYCVY = hicDZW;
                this.eLbhX59K = view;
            }

            @Override // p298jm.N1vNRFSd
            public void eszJ2B0a(RecyclerView.GU39Hcg gU39Hcg, List viewList) {
                Intrinsics.checkNotNullParameter(viewList, "viewList");
                if (gU39Hcg != null) {
                    this.eszJ2B0a.setNestedScrollingEnabled(false);
                    this.eszJ2B0a.setAdapter(gU39Hcg);
                    LinearLayout containerDetaildata = this.aXYSYCVY.getContainerDetaildata();
                    if (containerDetaildata != null) {
                        containerDetaildata.addView(this.eLbhX59K);
                    }
                    LinearLayout containerDetaildata2 = this.aXYSYCVY.getContainerDetaildata();
                    if (containerDetaildata2 != null) {
                        containerDetaildata2.setVisibility(0);
                    }
                }
            }
        }

        public AAnYcst() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel != null) {
                try {
                    if (iJRPaytmDataModel instanceof CJRHomePageV2) {
                        View viewInflate = LayoutInflater.from(HicDZW.this.getContext()).inflate(SFMiYa.banner_custom_widget, (ViewGroup) null);
                        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(VVpVRy.dummy_sticky_header);
                        View viewFindViewById = viewInflate.findViewById(VVpVRy.infinite_border);
                        CJRCustomRecyclerView cJRCustomRecyclerView = (CJRCustomRecyclerView) viewInflate.findViewById(VVpVRy.home_list);
                        FragmentActivity activity = HicDZW.this.getActivity();
                        cJRCustomRecyclerView.setLayoutManager(new LinearLayoutManager(activity != null ? activity.getBaseContext() : null));
                        if (HicDZW.this.getActivity() != null) {
                            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                            HicDZW hicDZW = HicDZW.this;
                            FragmentActivity activity2 = hicDZW.getActivity();
                            Intrinsics.checkNotNull(activity2);
                            Intrinsics.checkNotNull(recyclerView);
                            Intrinsics.checkNotNull(viewFindViewById);
                            cJRRechargeUtilities.getHomeFragmentWidgetAdapter(hicDZW, activity2, (CJRHomePageV2) iJRPaytmDataModel, "scds", recyclerView, null, viewFindViewById, new MY3jR(cJRCustomRecyclerView, HicDZW.this, viewInflate), HicDZW.this.getGaListener(), false);
                        }
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends StoreFrontGAHandler {
        public MY3jR() {
        }

        @Override // net.one97.storefront.listeners.IClientListener
        public int getClient() {
            return 1004;
        }

        @Override // net.one97.storefront.listeners.IAdListener
        public String getClientRequestID() {
            return HicDZW.this.requestId;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return HicDZW.this.gPR8wSDL().getScreenName();
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            CJROrderSummaryProductDetail productDetail;
            String string;
            CJROrderedCart cJROrderedCartZnIff = HicDZW.this.gPR8wSDL().znIff();
            return (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (string = Long.valueOf(productDetail.getVerticalId()).toString()) == null) ? "" : string;
        }
    }

    public final void aI4k8(CJROrderedCart orderedCart) {
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        if ("7".equals(orderedCart.getItemStatus())) {
            ImageView imageView = this.mStatusImageView;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ProgressBar progressBar = this.mStatusProgressBar;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        if (!"6".equals(orderedCart.getItemStatus()) && !"34".equals(orderedCart.getItemStatus())) {
            ImageView imageView2 = this.mStatusImageView;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ProgressBar progressBar2 = this.mStatusProgressBar;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView3 = this.mStatusImageView;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.mStatusImageView;
        if (imageView4 != null) {
            androidx.appcompat.widget.W7Cnq5 w7Cnq5AXYSYCVY = androidx.appcompat.widget.W7Cnq5.aXYSYCVY();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            imageView4.setImageDrawable(w7Cnq5AXYSYCVY.eLbhX59K(context, Bv3FS.ic_recharge_order_summary_failed));
        }
        ProgressBar progressBar3 = this.mStatusProgressBar;
        if (progressBar3 != null) {
            progressBar3.setVisibility(8);
        }
    }

    @Override // Sl.GU39Hcg
    public SpannableString bbm3Ae8Q(CJROrderedCart orderedCart) {
        String operatorDisplayLabel;
        String rechargeNumber;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        if (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) {
            operatorDisplayLabel = "";
        }
        String str = (orderedCart == null || (rechargeNumber = orderedCart.getRechargeNumber()) == null) ? "" : rechargeNumber;
        int i10 = Gyx10a.store_front_os_recharge_number;
        StringBuilder sb2 = new StringBuilder(operatorDisplayLabel);
        sb2.append(TextUtils.isEmpty(operatorDisplayLabel) ? "" : " ");
        sb2.append(str);
        String string = getString(i10, sb2.toString());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null);
        if (!TextUtils.isEmpty(str) && iIndexOf$default != -1) {
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default, string.length(), 33);
        }
        return spannableString;
    }

    @Override // Sl.GU39Hcg
    public void hTBFqFPh(View rootView) {
        String aggregateItemPrice;
        CJROrderedCart cJROrderedCart;
        ArrayList<CJROrderedCart> orderedCartList;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(VVpVRy.container_main);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.containerMain = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(VVpVRy.container_recharge);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById3 = rootView.findViewById(VVpVRy.footer_strip);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.view.View");
        View viewFindViewById4 = rootView.findViewById(VVpVRy.txt_recharge_status);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(VVpVRy.txt_recharge_amount);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(VVpVRy.txt_recharge_number);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(VVpVRy.view_detail);
        Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById7).setOnClickListener(this);
        CJROrderSummary mOrderSummary = getMOrderSummary();
        CJROrderedCart cJROrderedCart2 = (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
        textView.setText(nixfT0(cJROrderedCart2 != null ? cJROrderedCart2.getProductDetail() : null));
        int i10 = Gyx10a.rupee_re;
        ArrayList<CJROrderedCart> orderedCartList2 = pLwVUFgf().getOrderedCartList();
        if (orderedCartList2 == null || (cJROrderedCart = orderedCartList2.get(0)) == null || (aggregateItemPrice = cJROrderedCart.getAggregateItemPrice()) == null) {
            aggregateItemPrice = "";
        }
        textView2.setText(getString(i10, Lx1jI.gA0EO(aggregateItemPrice)));
        textView3.setText(bbm3Ae8Q(cJROrderedCart2));
        LinearLayout linearLayout = this.containerMain;
        Intrinsics.checkNotNull(linearLayout);
        int iIndexOfChild = linearLayout.indexOfChild(viewFindViewById3);
        LinearLayout linearLayout2 = this.containerMain;
        Intrinsics.checkNotNull(linearLayout2);
        jMuFaJ(cJROrderedCart2, iIndexOfChild, linearLayout2, oUtADv(), null);
    }

    /* JADX INFO: renamed from: k3ZBqHt3, reason: from getter */
    public final StoreFrontGAHandler getGaListener() {
        return this.gaListener;
    }

    @Override // Sl.GU39Hcg
    public void lJbmTkk(Bundle savedInstanceState) {
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context).jbJcSKo(0);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context2).pnM8H(0);
        }
    }

    @Override // Sl.GU39Hcg
    public void nXpFZpm(View view, Bundle savedInstanceState) {
        ArrayList<CJROrderedCart> orderedCartList;
        Intrinsics.checkNotNullParameter(view, "view");
        if (savedInstanceState != null) {
            CJRRechargeUtilities.INSTANCE.debugLog("storefront : screen re-created");
        }
        if (getArguments() == null) {
            CJRRechargeUtilities.INSTANCE.debugLog("storefront : argument is null");
            return;
        }
        gPR8wSDL().myMyVU(gPR8wSDL().getOrderSummary());
        CJROrderSummary mOrderSummary = getMOrderSummary();
        CJROrderedCart cJROrderedCart = (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
        if (cJROrderedCart != null) {
            CJROrderSummary mOrderSummary2 = getMOrderSummary();
            cJROrderedCart.setOrderId(mOrderSummary2 != null ? mOrderSummary2.getId() : null);
        }
        int i10 = VVpVRy.container_details_data;
        View viewFindViewById = view.findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.containerDetaildata = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(VVpVRy.status_progress_bar);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ProgressBar");
        this.mStatusProgressBar = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(VVpVRy.img_success);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        this.mStatusImageView = (ImageView) viewFindViewById3;
        qxaeMne0(i10);
        hTBFqFPh(view);
        Intrinsics.checkNotNull(cJROrderedCart);
        aI4k8(cJROrderedCart);
    }

    public LinearLayout.LayoutParams oUtADv() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        return layoutParams;
    }

    @Override // Sl.GU39Hcg, android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.view_detail;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            super.onClick(v10);
        } else if (getActivity() instanceof AJRechargeOrderSummaryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            AJRechargeOrderSummaryActivity.jMJwZ((AJRechargeOrderSummaryActivity) activity, getMOrderSummary(), false, null, 4, null);
        }
    }

    @Override // Sl.GU39Hcg, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.content_success_recharge_store_front, container, false);
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context).jbJcSKo(0);
        }
    }

    public void ot8ywK(String tag, int container, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.mPostPaymentStoreFrontUrl = this.mPostPaymentStoreFrontUrl + p497q7.Bv3FS.eLbhX59K(getContext(), false);
        String strPostRequestBodyForV2 = CJRRechargeUtilities.INSTANCE.postRequestBodyForV2(getContext(), "PG page", "Summary Page");
        HashMap mapC8t6q = Lx1jI.c8t6q();
        Intrinsics.checkNotNull(mapC8t6q);
        mapC8t6q.put("sso_token", p497q7.VVpVRy.zDWsfFRp(getContext()));
        if (Lx1jI.eGN7m5(getContext())) {
            new Nl.RFQ3AA8(tag, this.mPostPaymentStoreFrontUrl, new AAnYcst(), new CJRHomePageV2(), null, mapC8t6q, strPostRequestBodyForV2, hawkEyeModel).osx7Pl0E();
        }
    }

    /* JADX INFO: renamed from: pI1P8L2, reason: from getter */
    public final LinearLayout getContainerDetaildata() {
        return this.containerDetaildata;
    }

    public final void qxaeMne0(int container) {
        if (getArguments() == null) {
            return;
        }
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        if (arguments.containsKey(p497q7.SFMiYa.KEY_STORE_FRONT_URL)) {
            Bundle arguments2 = getArguments();
            this.mPostPaymentStoreFrontUrl = arguments2 != null ? arguments2.getString(p497q7.SFMiYa.KEY_STORE_FRONT_URL) : null;
        }
        if (TextUtils.isEmpty(this.mPostPaymentStoreFrontUrl)) {
            return;
        }
        ot8ywK("update_store_front_weex_page", container, p481pm.AAnYcst.eszJ2B0a.rtsRj());
    }
}
