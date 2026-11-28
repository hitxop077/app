package net.one97.paytm.recharge.ordersummary.widget;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CuakH3s9;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.LayoutType;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.CJRCustomRecyclerView;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BE\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J\u001c\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001d\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u00105R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010;R\u0018\u0010G\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010;R\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010;R\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerView;", "Landroid/widget/ScrollView;", "", "Ljm/AAnYcst;", "Landroidx/fragment/app/FragmentActivity;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "", "showWithMallPromotions", "Ljm/XbU7b;", "bindListener", "", "promotionalUrl", "enableAppRating", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ZLjm/XbU7b;Ljava/lang/String;Z)V", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljm/XbU7b;)V", "LNl/MY3jR;", "request", "", "q1ORKN", "(LNl/MY3jR;)V", "dUI84", "()V", "oZ7qYn", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "response", "rjljd6i", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;)Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "zPJpxWz", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "qLLw0g", "(Lcom/paytm/network/model/IJRPaytmDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "njNibPNp", "Landroidx/fragment/app/FragmentActivity;", "getContext", "()Landroidx/fragment/app/FragmentActivity;", "vo5p9AUA", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "gmzPK", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedCart", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "zYD7SXW6", "Z", "getShowWithMallPromotions", "()Z", "xINpNt2d", "Ljm/XbU7b;", "getBindListener", "()Ljm/XbU7b;", "fdmP9GD", "Ljava/lang/String;", "getPromotionalUrl", "()Ljava/lang/String;", "vskcqLTQ", "getEnableAppRating", "Landroid/widget/LinearLayout;", "pz7TsV", "Landroid/widget/LinearLayout;", "containerLayout", "dNE3s", "promotionalBannerGaKey", "i2VlO", "mPostPaymentStoreFrontUrl", "zigsCJW", "requestId", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "ca3iT", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "getGaListener", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "setGaListener", "(Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "gaListener", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRBaseRechargePromotionalBannerView extends ScrollView implements p298jm.AAnYcst {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public StoreFrontGAHandler gaListener;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String promotionalBannerGaKey;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String promotionalUrl;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final CJROrderedCart orderedCart;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mPostPaymentStoreFrontUrl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final FragmentActivity context;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LinearLayout containerLayout;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final boolean enableAppRating;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p298jm.XbU7b bindListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final boolean showWithMallPromotions;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String requestId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ RecyclerView gmzPK;
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ CJRBaseRechargePromotionalBannerView vo5p9AUA;
        public final /* synthetic */ CJRCustomRecyclerView xINpNt2d;
        public final /* synthetic */ View zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p298jm.N1vNRFSd {
            public final /* synthetic */ CJRCustomRecyclerView aXYSYCVY;
            public final /* synthetic */ View eLbhX59K;
            public final /* synthetic */ CJRBaseRechargePromotionalBannerView eszJ2B0a;

            public MY3jR(CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView, CJRCustomRecyclerView cJRCustomRecyclerView, View view) {
                this.eszJ2B0a = cJRBaseRechargePromotionalBannerView;
                this.aXYSYCVY = cJRCustomRecyclerView;
                this.eLbhX59K = view;
            }

            @Override // p298jm.N1vNRFSd
            public void eszJ2B0a(RecyclerView.GU39Hcg gU39Hcg, List viewList) {
                Intrinsics.checkNotNullParameter(viewList, "viewList");
                if (gU39Hcg != null) {
                    p115dm.RFQ3AA8 rfq3aa8 = new p115dm.RFQ3AA8(this.eszJ2B0a.getContext(), gU39Hcg, viewList);
                    this.aXYSYCVY.setNestedScrollingEnabled(false);
                    this.aXYSYCVY.setAdapter(rfq3aa8);
                    View view = this.eLbhX59K;
                    Intrinsics.checkNotNull(view);
                    ExtensionsKt.qLLw0g(view);
                }
            }
        }

        public AAnYcst(View view, CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView, RecyclerView recyclerView, View view2, CJRCustomRecyclerView cJRCustomRecyclerView) {
            this.njNibPNp = view;
            this.vo5p9AUA = cJRBaseRechargePromotionalBannerView;
            this.gmzPK = recyclerView;
            this.zYD7SXW6 = view2;
            this.xINpNt2d = cJRCustomRecyclerView;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            View view = this.njNibPNp;
            Intrinsics.checkNotNull(view);
            ExtensionsKt.eszJ2B0a(view);
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(tag + " api error");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            try {
                if (this.vo5p9AUA.getEnableAppRating()) {
                    this.vo5p9AUA.zPJpxWz(iJRPaytmDataModel);
                }
                if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRHomePageV2)) {
                    return;
                }
                this.vo5p9AUA.promotionalBannerGaKey = ((CJRHomePageV2) iJRPaytmDataModel).getGAKey();
                this.vo5p9AUA.requestId = ((CJRHomePageV2) iJRPaytmDataModel).cjrContext.mrequestid;
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView = this.vo5p9AUA;
                FragmentActivity context = cJRBaseRechargePromotionalBannerView.getContext();
                CJRHomePageV2 cJRHomePageV2Rjljd6i = this.vo5p9AUA.rjljd6i((CJRHomePageV2) iJRPaytmDataModel);
                RecyclerView recyclerView = this.gmzPK;
                Intrinsics.checkNotNull(recyclerView);
                View view = this.zYD7SXW6;
                Intrinsics.checkNotNull(view);
                cJRRechargeUtilities.getHomeFragmentWidgetAdapter(cJRBaseRechargePromotionalBannerView, context, cJRHomePageV2Rjljd6i, "scds", recyclerView, null, view, new MY3jR(this.vo5p9AUA, this.xINpNt2d, this.njNibPNp), this.vo5p9AUA.getGaListener(), false);
            } catch (Exception e10) {
                e10.getMessage();
                View view2 = this.njNibPNp;
                Intrinsics.checkNotNull(view2);
                ExtensionsKt.eszJ2B0a(view2);
                if (obj instanceof p451om.AAnYcst) {
                    p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                    String strDUI84 = aAnYcst.dUI84();
                    if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                        aAnYcst.jAM6dcNA(e10.getMessage());
                    }
                    ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ IJRPaytmDataModel $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$response = iJRPaytmDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRBaseRechargePromotionalBannerView.this.new LNd998w(this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView = CJRBaseRechargePromotionalBannerView.this;
                    IJRPaytmDataModel iJRPaytmDataModel = this.$response;
                    this.label = 1;
                    obj = cJRBaseRechargePromotionalBannerView.qLLw0g(iJRPaytmDataModel, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SFWidget sFWidget = (SFWidget) obj;
                if (sFWidget != null && CJRBaseRechargePromotionalBannerView.this.getOrderedCart() != null) {
                    CJRBaseRechargePromotionalBannerView.this.getBindListener().hk3cm(sFWidget, CJRBaseRechargePromotionalBannerView.this.getOrderedCart());
                }
            } catch (Exception e10) {
                p481pm.AAnYcst.eszJ2B0a.oZ7qYn(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ml.JQAVH {
        public final /* synthetic */ RecyclerView gmzPK;
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ CJRBaseRechargePromotionalBannerView vo5p9AUA;
        public final /* synthetic */ CJRCustomRecyclerView xINpNt2d;
        public final /* synthetic */ View zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1962MY3jR implements p298jm.N1vNRFSd {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ CJRCustomRecyclerView eszJ2B0a;

            public C1962MY3jR(CJRCustomRecyclerView cJRCustomRecyclerView, View view) {
                this.eszJ2B0a = cJRCustomRecyclerView;
                this.aXYSYCVY = view;
            }

            @Override // p298jm.N1vNRFSd
            public void eszJ2B0a(RecyclerView.GU39Hcg gU39Hcg, List viewList) {
                Intrinsics.checkNotNullParameter(viewList, "viewList");
                if (gU39Hcg != null) {
                    this.eszJ2B0a.setNestedScrollingEnabled(false);
                    this.eszJ2B0a.setAdapter(gU39Hcg);
                    View view = this.aXYSYCVY;
                    Intrinsics.checkNotNull(view);
                    ExtensionsKt.qLLw0g(view);
                }
            }
        }

        public MY3jR(View view, CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView, RecyclerView recyclerView, View view2, CJRCustomRecyclerView cJRCustomRecyclerView) {
            this.njNibPNp = view;
            this.vo5p9AUA = cJRBaseRechargePromotionalBannerView;
            this.gmzPK = recyclerView;
            this.zYD7SXW6 = view2;
            this.xINpNt2d = cJRCustomRecyclerView;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            View view = this.njNibPNp;
            Intrinsics.checkNotNull(view);
            ExtensionsKt.eszJ2B0a(view);
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(tag + " api error");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel != null) {
                try {
                    if (iJRPaytmDataModel instanceof CJRHomePageV2) {
                        this.vo5p9AUA.requestId = ((CJRHomePageV2) iJRPaytmDataModel).cjrContext.mrequestid;
                        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                        CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView = this.vo5p9AUA;
                        RecyclerView recyclerView = this.gmzPK;
                        Intrinsics.checkNotNull(recyclerView);
                        View view = this.zYD7SXW6;
                        Intrinsics.checkNotNull(view);
                        cJRRechargeUtilities.getHomeFragmentWidgetAdapter(cJRBaseRechargePromotionalBannerView, cJRBaseRechargePromotionalBannerView.getContext(), (CJRHomePageV2) iJRPaytmDataModel, "scds", recyclerView, null, view, new C1962MY3jR(this.xINpNt2d, this.njNibPNp), this.vo5p9AUA.getGaListener(), false);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    View view2 = this.njNibPNp;
                    Intrinsics.checkNotNull(view2);
                    ExtensionsKt.eszJ2B0a(view2);
                    if (obj instanceof p451om.AAnYcst) {
                        p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                        String strDUI84 = aAnYcst.dUI84();
                        if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                            aAnYcst.jAM6dcNA(e10.getMessage());
                        }
                        ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ IJRPaytmDataModel $response;
        int label;
        final /* synthetic */ CJRBaseRechargePromotionalBannerView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(IJRPaytmDataModel iJRPaytmDataModel, CJRBaseRechargePromotionalBannerView cJRBaseRechargePromotionalBannerView, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$response = iJRPaytmDataModel;
            this.this$0 = cJRBaseRechargePromotionalBannerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super SFWidget> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeResponse homeResponse = (HomeResponse) new Gson().fromJson(new Gson().toJson(this.$response), HomeResponse.class);
                SFInterface sFInterface = SFInterface.INSTANCE;
                Intrinsics.checkNotNull(homeResponse);
                IWidgetProvider iWidgetProvider = sFInterface.getSanitizedResponse(homeResponse, false).getSfWidgets().get(Boxing.boxInt(106));
                if (iWidgetProvider == null) {
                    return null;
                }
                return iWidgetProvider.getWidget(this.this$0.getContext(), null);
            }
            throw new IllegalStateException(fsCaRAQgJwKsm.PtJ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends StoreFrontGAHandler {
        public RFQ3AA8() {
        }

        @Override // net.one97.storefront.listeners.IClientListener
        public int getClient() {
            return 1004;
        }

        @Override // net.one97.storefront.listeners.IAdListener
        public String getClientRequestID() {
            return CJRBaseRechargePromotionalBannerView.this.requestId;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return CJRBaseRechargePromotionalBannerView.this.getViewModel().getScreenName();
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String string;
            CJROrderedCart cJROrderedCartZnIff = CJRBaseRechargePromotionalBannerView.this.getViewModel().znIff();
            return (cJROrderedCartZnIff == null || (string = Long.valueOf(cJROrderedCartZnIff.getVerticalId()).toString()) == null) ? "" : string;
        }
    }

    public /* synthetic */ CJRBaseRechargePromotionalBannerView(FragmentActivity fragmentActivity, CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart, boolean z10, p298jm.XbU7b xbU7b, String str, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, cJROrderSummaryViewModel, cJROrderedCart, z10, xbU7b, str, (i10 & 64) != 0 ? false : z11);
    }

    private final void q1ORKN(Nl.MY3jR request) {
        if (p497q7.Lx1jI.eGN7m5(this.context)) {
            Nl.LNd998w.zDWsfFRp(this.context).eszJ2B0a(request);
        } else {
            setVisibility(8);
        }
    }

    public final void dUI84() {
        String strCn2fu = GTMLoader.eszJ2B0a.cn2fu();
        this.mPostPaymentStoreFrontUrl = strCn2fu;
        this.mPostPaymentStoreFrontUrl = strCn2fu + p497q7.Bv3FS.eLbhX59K(this.context, false);
        String strPostRequestBodyForV2 = CJRRechargeUtilities.INSTANCE.postRequestBodyForV2(this.context, "PG page", "Summary Page");
        HashMap mapC8t6q = p497q7.Lx1jI.c8t6q();
        Intrinsics.checkNotNull(mapC8t6q);
        mapC8t6q.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.context));
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.banner_custom_widget, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.dummy_sticky_header);
        View viewFindViewById = viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.infinite_border);
        CJRCustomRecyclerView cJRCustomRecyclerView = (CJRCustomRecyclerView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.home_list);
        cJRCustomRecyclerView.setLayoutManager(new LinearLayoutManager(this.context.getBaseContext()));
        Intrinsics.checkNotNull(viewInflate);
        ExtensionsKt.eszJ2B0a(viewInflate);
        this.containerLayout.addView(viewInflate);
        if (p497q7.Lx1jI.eGN7m5(this.context)) {
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.mTWLV(strPostRequestBodyForV2);
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.zPJpxWz("OS_FETCH_PROMOTIONAL_BANNER_DATA");
            }
            new Nl.RFQ3AA8("fetch_mall_thank_you_data", this.mPostPaymentStoreFrontUrl, new MY3jR(viewInflate, this, recyclerView, viewFindViewById, cJRCustomRecyclerView), new CJRHomePageV2(), null, mapC8t6q, strPostRequestBodyForV2, aAnYcstRtsRj).osx7Pl0E();
        }
    }

    public final p298jm.XbU7b getBindListener() {
        return this.bindListener;
    }

    @Override // android.view.View
    public final FragmentActivity getContext() {
        return this.context;
    }

    public final boolean getEnableAppRating() {
        return this.enableAppRating;
    }

    public final StoreFrontGAHandler getGaListener() {
        return this.gaListener;
    }

    public final CJROrderedCart getOrderedCart() {
        return this.orderedCart;
    }

    public final String getPromotionalUrl() {
        return this.promotionalUrl;
    }

    public final boolean getShowWithMallPromotions() {
        return this.showWithMallPromotions;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    public final void oZ7qYn() {
        String str = this.promotionalUrl;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = str + p497q7.Bv3FS.eLbhX59K(this.context, false);
        String strPostRequestBodyForV2 = CJRRechargeUtilities.INSTANCE.postRequestBodyForV2(this.context, "PG page", "Summary Page");
        HashMap mapC8t6q = p497q7.Lx1jI.c8t6q();
        Intrinsics.checkNotNull(mapC8t6q);
        mapC8t6q.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.context));
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.banner_custom_widget, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.dummy_sticky_header);
        View viewFindViewById = viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.infinite_border);
        CJRCustomRecyclerView cJRCustomRecyclerView = (CJRCustomRecyclerView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.home_list);
        cJRCustomRecyclerView.setLayoutManager(new LinearLayoutManager(this.context.getBaseContext()));
        Intrinsics.checkNotNull(viewInflate);
        ExtensionsKt.eszJ2B0a(viewInflate);
        this.containerLayout.addView(viewInflate);
        if (p497q7.Lx1jI.eGN7m5(this.context)) {
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.mTWLV(strPostRequestBodyForV2);
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.zPJpxWz("OS_FETCH_PROMOTIONAL_BANNER_DATA");
            }
            q1ORKN(new Nl.RFQ3AA8("fetch_promotional_banner_data", str2, new AAnYcst(viewInflate, this, recyclerView, viewFindViewById, cJRCustomRecyclerView), new CJRHomePageV2(), null, mapC8t6q, strPostRequestBodyForV2, aAnYcstRtsRj));
        }
    }

    public final Object qLLw0g(IJRPaytmDataModel iJRPaytmDataModel, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new N1vNRFSd(iJRPaytmDataModel, this, null), continuation);
    }

    public final CJRHomePageV2 rjljd6i(CJRHomePageV2 response) {
        ArrayList<CJRHomePageDetailV2> arrayList = response.getmPage();
        int i10 = 0;
        CJRHomePageLayoutV2 cJRHomePageLayoutV2 = null;
        if (arrayList != null) {
            Iterator<T> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<CJRHomePageLayoutV2> homePageLayoutList = ((CJRHomePageDetailV2) it2.next()).getHomePageLayoutList();
                if (homePageLayoutList != null) {
                    int i11 = 0;
                    for (Object obj : homePageLayoutList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        CJRHomePageLayoutV2 cJRHomePageLayoutV3 = (CJRHomePageLayoutV2) obj;
                        if (StringsKt.equals(LayoutType.LAYOUT_SMART_ICON_GRID.getName(), cJRHomePageLayoutV3.getLayout(), true)) {
                            cJRHomePageLayoutV2 = cJRHomePageLayoutV3;
                            break;
                        }
                        i11 = i12;
                    }
                }
            }
        }
        if (cJRHomePageLayoutV2 != null) {
            String strValueOf = String.valueOf(this.viewModel.getMOrderCategoryId());
            ArrayList<CJRHomePageItem> arrayList2 = new ArrayList<>(8);
            ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
            if (homePageItemList != null) {
                for (CJRHomePageItem cJRHomePageItem : homePageItemList) {
                    String strMTWLV = AL02fFI.mTWLV(cJRHomePageItem.getURL());
                    EY5bX.dUI84(strMTWLV, cJRHomePageItem.getURL(), cJRHomePageItem.getURLType());
                    if (!Intrinsics.areEqual(strMTWLV, strValueOf) && i10 < 8) {
                        arrayList2.add(cJRHomePageItem);
                        i10++;
                    }
                }
            }
            cJRHomePageLayoutV2.setmHomePageItemList(arrayList2);
        }
        return response;
    }

    public final void setGaListener(StoreFrontGAHandler storeFrontGAHandler) {
        Intrinsics.checkNotNullParameter(storeFrontGAHandler, "<set-?>");
        this.gaListener = storeFrontGAHandler;
    }

    public final void zPJpxWz(IJRPaytmDataModel response) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.viewModel), null, null, new LNd998w(response, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargePromotionalBannerView(FragmentActivity context, CJROrderSummaryViewModel viewModel, CJROrderedCart cJROrderedCart, boolean z10, p298jm.XbU7b bindListener, String str, boolean z11) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bindListener, "bindListener");
        this.context = context;
        this.viewModel = viewModel;
        this.orderedCart = cJROrderedCart;
        this.showWithMallPromotions = z10;
        this.bindListener = bindListener;
        this.promotionalUrl = str;
        this.enableAppRating = z11;
        this.requestId = "";
        setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = p497q7.Lx1jI.bsO5Vo(5);
        setLayoutParams(layoutParams);
        this.containerLayout = new LinearLayout(context);
        this.containerLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.containerLayout.setOrientation(1);
        this.containerLayout.setDescendantFocusability(393216);
        View view = new View(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, p497q7.Lx1jI.bsO5Vo(8));
        view.setBackgroundColor(context.getResources().getColor(net.one97.paytm.recharge.JQAVH.recharge_divider_widgets));
        view.setLayoutParams(layoutParams2);
        this.containerLayout.addView(view);
        addView(this.containerLayout);
        if (z10) {
            dUI84();
        }
        if (Intrinsics.areEqual(str, GTMLoader.eszJ2B0a.jwHWK())) {
            ExtensionsKt.eszJ2B0a(view);
        }
        oZ7qYn();
        this.gaListener = new RFQ3AA8();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargePromotionalBannerView(FragmentActivity context, CJROrderSummaryViewModel viewModel, CJROrderedCart cJROrderedCart, p298jm.XbU7b bindListener) {
        this(context, viewModel, cJROrderedCart, true, bindListener, GTMLoader.eszJ2B0a.jwHWK(), false, 64, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bindListener, "bindListener");
    }
}
