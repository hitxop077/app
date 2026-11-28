package net.one97.paytm.v2.features.cashbacklanding.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import org.json.JSONObject;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class IMpOqqn extends SFRVHybridAdapter implements net.one97.paytm.referral.utility.AAnYcst {
    public Context bBHqyf;
    public boolean cOkM2;
    public boolean ca3iT;
    public boolean dNE3s;
    public Function1 fdmP9GD;
    public final Lazy gmzPK;
    public boolean i2VlO;
    public TopOfferViewModel kEFka3;
    public VI3TfJlk lw3QOa;
    public VI3TfJlk nhkrxQ;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp;
    public p029aq.GU39Hcg pz7TsV;
    public GameCampainViewModel qLTwSRg;
    public CashbackOfferViewModel sRtu3PUY;
    public final Fragment vo5p9AUA;
    public ScratchCardViewModel vskcqLTQ;
    public Function1 xINpNt2d;
    public CustomAction xnFvJEz;
    public DealOfferViewModel ytgMq;
    public boolean zYD7SXW6;
    public boolean zigsCJW;
    public static final MY3jR gzG2nSGx = new MY3jR(null);
    public static final int aunfN = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ IMpOqqn njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(IMpOqqn iMpOqqn, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.njNibPNp = iMpOqqn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public p029aq.GU39Hcg fdmP9GD;
        public final TextView gmzPK;
        public final Fragment njNibPNp;
        public final RecyclerView vo5p9AUA;
        public final /* synthetic */ IMpOqqn vskcqLTQ;
        public final ConstraintLayout xINpNt2d;
        public final LinearLayout zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements RNKsLmd {
            public final /* synthetic */ DealOfferViewModel gmzPK;
            public final /* synthetic */ ScratchCardViewModel vo5p9AUA;

            public MY3jR(ScratchCardViewModel scratchCardViewModel, DealOfferViewModel dealOfferViewModel) {
                this.vo5p9AUA = scratchCardViewModel;
                this.gmzPK = dealOfferViewModel;
            }

            @Override // androidx.lifecycle.RNKsLmd
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b resource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (resource instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) {
                    LNd998w.this.itemView.setVisibility(0);
                    LNd998w.this.z3luKc();
                    LNd998w.this.fIz14cTt(true);
                    return;
                }
                if (resource instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                    if (LNd998w.this.ceTXybVl(this.vo5p9AUA)) {
                        LNd998w.this.fIz14cTt(false);
                        return;
                    } else {
                        LNd998w.this.d3penA(this.gmzPK, this.vo5p9AUA);
                        return;
                    }
                }
                if (resource instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w) {
                    if (LNd998w.this.ceTXybVl(this.vo5p9AUA)) {
                        LNd998w.this.fIz14cTt(false);
                        return;
                    } else if (this.gmzPK.getData().isEmpty()) {
                        LNd998w.this.egsKh();
                        return;
                    } else {
                        LNd998w.this.d3penA(this.gmzPK, this.vo5p9AUA);
                        return;
                    }
                }
                if (resource instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                    LNd998w.this.egsKh();
                    return;
                }
                if (resource instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                    LNd998w.this.fIz14cTt(false);
                    if (LNd998w.this.fk0tr().getContext() != null) {
                        Fragment fragmentFk0tr = LNd998w.this.fk0tr();
                        Intrinsics.checkNotNull(fragmentFk0tr, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment");
                        ((SFMiYa) fragmentFk0tr).eeNMl(true);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(IMpOqqn iMpOqqn, View itemView, Fragment fragment) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.vskcqLTQ = iMpOqqn;
            this.njNibPNp = fragment;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.scratchCardRV);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.vo5p9AUA = recyclerView;
            View viewFindViewById2 = itemView.findViewById(Mp.W7Cnq5.scratchcardTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(Mp.W7Cnq5.v2ScratchCardTitlePlaceHolder);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.zYD7SXW6 = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(Mp.W7Cnq5.scratchCardLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.xINpNt2d = (ConstraintLayout) viewFindViewById4;
            recyclerView.setLayoutManager(new LinearLayoutManager(fragment.getContext(), 0, false));
            nyeBEo();
            wtGiK9b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fIz14cTt(boolean z10) {
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.itemView.findViewById(Mp.W7Cnq5.scratchcardShimmerLayout);
            if (!z10) {
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.mTWLV();
                }
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.setVisibility(8);
                    return;
                }
                return;
            }
            H8UuVVi.aXYSYCVY(H8UuVVi.eszJ2B0a, this.xINpNt2d, shimmerFrameLayout, false, 4, null);
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.yxejkub();
            }
        }

        public static final Unit sgXstV(IMpOqqn iMpOqqn, int i10, int i11, ViewGroup viewGroup, ScratchCardData scratchCardData) {
            Function1 function1;
            if (i10 == 5 && (function1 = iMpOqqn.fdmP9GD) != null) {
                function1.invoke(Integer.valueOf(i11));
            }
            return Unit.INSTANCE;
        }

        public static final Unit ydGaB1bU(LNd998w lNd998w, net.one97.storefront.modal.sfcommon.View view, Function4 function4, IMpOqqn iMpOqqn, ArrayList arrayList) {
            if (arrayList == null || arrayList.isEmpty()) {
                lNd998w.egsKh();
                return Unit.INSTANCE;
            }
            lNd998w.fIz14cTt(false);
            lNd998w.itemView.setVisibility(0);
            lNd998w.sVizei(view);
            lNd998w.vo5p9AUA.setVisibility(0);
            lNd998w.nyeBEo();
            Context context = lNd998w.njNibPNp.getContext();
            if (context == null) {
                return Unit.INSTANCE;
            }
            p029aq.GU39Hcg gU39Hcg = lNd998w.fdmP9GD;
            if (gU39Hcg == null) {
                p029aq.GU39Hcg gU39Hcg2 = new p029aq.GU39Hcg(new ArrayList(arrayList), function4, context);
                iMpOqqn.pz7TsV = gU39Hcg2;
                lNd998w.fdmP9GD = gU39Hcg2;
                lNd998w.vo5p9AUA.setAdapter(gU39Hcg2);
            } else {
                iMpOqqn.pz7TsV = gU39Hcg;
                p029aq.GU39Hcg gU39Hcg3 = lNd998w.fdmP9GD;
                if (gU39Hcg3 != null) {
                    gU39Hcg3.sMxPLer(new ArrayList(arrayList));
                }
                p029aq.GU39Hcg gU39Hcg4 = lNd998w.fdmP9GD;
                if (gU39Hcg4 != null) {
                    gU39Hcg4.notifyDataSetChanged();
                }
            }
            lNd998w.f4bPf(arrayList.size());
            return Unit.INSTANCE;
        }

        public final void aNB31q(net.one97.storefront.modal.sfcommon.View view) {
            if (!Intrinsics.areEqual(view.getStorefrontUiType(), "v2")) {
                this.zYD7SXW6.setVisibility(8);
                this.gmzPK.setVisibility(0);
                return;
            }
            this.gmzPK.setVisibility(4);
            this.gmzPK.setImportantForAccessibility(2);
            this.zYD7SXW6.setVisibility(0);
            if (this.zYD7SXW6.getChildCount() == 0) {
                View viewInflate = LayoutInflater.from(this.njNibPNp.getContext()).inflate(Mp.GU39Hcg.item_pill_cashback, (ViewGroup) this.zYD7SXW6, false);
                IMpOqqn iMpOqqn = this.vskcqLTQ;
                Intrinsics.checkNotNull(viewInflate);
                iMpOqqn.oqgjooY(viewInflate, view, this.vskcqLTQ.m7KrVcu());
                this.zYD7SXW6.addView(viewInflate);
            }
        }

        public final boolean ceTXybVl(ScratchCardViewModel scratchCardViewModel) {
            return this.vskcqLTQ.hOK23P5() && !scratchCardViewModel.nuVNgEgU().isEmpty();
        }

        public final void d3penA(DealOfferViewModel dealOfferViewModel, ScratchCardViewModel scratchCardViewModel) {
            dealOfferViewModel.kwniG();
            scratchCardViewModel.aVvcBYIN(null, dealOfferViewModel.getData(), CommonMethods.eszJ2B0a.oFBLnx7());
        }

        public final void egsKh() {
            this.zYD7SXW6.setVisibility(8);
            this.gmzPK.setVisibility(8);
            this.vo5p9AUA.setVisibility(8);
            this.itemView.setVisibility(8);
            fIz14cTt(false);
        }

        public final void f4bPf(int i10) {
            if (this.vskcqLTQ.ca3iT) {
                Context context = this.vskcqLTQ.bBHqyf;
                if (context != null) {
                    this.vskcqLTQ.mnnFu(context, "cashback_offers", "SC_widget_viewed", CollectionsKt.arrayListOf("", "", "", "", "", String.valueOf(i10)), "/cashback-landing", "cashback");
                }
                this.vskcqLTQ.ca3iT = false;
            }
        }

        public final Fragment fk0tr() {
            return this.njNibPNp;
        }

        public final void jdF33N() {
            ViewGroup.LayoutParams layoutParams;
            ViewGroup.LayoutParams layoutParams2 = this.gmzPK.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                this.gmzPK.setLayoutParams(marginLayoutParams);
            }
            ViewGroup.LayoutParams layoutParams3 = this.zYD7SXW6.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(0);
                this.zYD7SXW6.setLayoutParams(marginLayoutParams2);
            }
            LinearLayout linearLayout = this.zYD7SXW6;
            int i10 = Mp.W7Cnq5.title;
            TextView textView = (TextView) linearLayout.findViewById(i10);
            if (textView == null || (layoutParams = textView.getLayoutParams()) == null) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(0);
                TextView textView2 = (TextView) this.zYD7SXW6.findViewById(i10);
                if (textView2 != null) {
                    textView2.setLayoutParams(marginLayoutParams3);
                }
            }
        }

        public final void myMyVU(DealOfferViewModel dealOfferViewModel, final net.one97.storefront.modal.sfcommon.View cbView) {
            Resources resources;
            Resources resources2;
            Resources resources3;
            Intrinsics.checkNotNullParameter(dealOfferViewModel, "dealOfferViewModel");
            Intrinsics.checkNotNullParameter(cbView, "cbView");
            Context context = this.njNibPNp.getContext();
            int dimensionPixelSize = (context == null || (resources3 = context.getResources()) == null) ? 0 : resources3.getDimensionPixelSize(Kc.LNd998w.dimen_12dp);
            if (this.vo5p9AUA.getItemDecorationCount() < 1) {
                this.vo5p9AUA.addItemDecoration(new p241hq.RFQ3AA8(0, 0, dimensionPixelSize, 0, false, true));
            }
            RecyclerView recyclerView = this.vo5p9AUA;
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context2 = this.njNibPNp.getContext();
            marginLayoutParams.setMargins(0, dimensionPixelSize, 0, (context2 == null || (resources2 = context2.getResources()) == null) ? 0 : resources2.getDimensionPixelSize(Kc.LNd998w.dimen_16dp));
            recyclerView.setLayoutParams(marginLayoutParams);
            ConstraintLayout constraintLayout = this.xINpNt2d;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            Context context3 = this.njNibPNp.getContext();
            marginLayoutParams2.setMargins(0, (context3 == null || (resources = context3.getResources()) == null) ? 0 : resources.getDimensionPixelSize(Kc.LNd998w.dimen_6dp), 0, 0);
            constraintLayout.setLayoutParams(marginLayoutParams2);
            z3luKc();
            ScratchCardViewModel scratchCardViewModel = this.vskcqLTQ.vskcqLTQ;
            if (scratchCardViewModel == null) {
                return;
            }
            final IMpOqqn iMpOqqn = this.vskcqLTQ;
            final Function4 function4 = new Function4() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.ItX6BnZf
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return IMpOqqn.LNd998w.sgXstV(iMpOqqn, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (ViewGroup) obj3, (ScratchCardData) obj4);
                }
            };
            dealOfferViewModel.pCNha().removeObservers(this.njNibPNp);
            dealOfferViewModel.pCNha().observe(this.njNibPNp, new MY3jR(scratchCardViewModel, dealOfferViewModel));
            scratchCardViewModel.rFPiQv6().removeObservers(this.njNibPNp);
            androidx.lifecycle.ZKBAd zKBAdRFPiQv6 = scratchCardViewModel.rFPiQv6();
            Fragment fragment = this.njNibPNp;
            final IMpOqqn iMpOqqn2 = this.vskcqLTQ;
            zKBAdRFPiQv6.observe(fragment, new N1vNRFSd(new Function1() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.GMtmhHQ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IMpOqqn.LNd998w.ydGaB1bU(this.njNibPNp, cbView, function4, iMpOqqn2, (ArrayList) obj);
                }
            }));
        }

        public final void nyeBEo() {
            Resources resources;
            Context context = this.njNibPNp.getContext();
            int dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(Kc.LNd998w.dimen_20dp);
            ConstraintLayout constraintLayout = this.xINpNt2d;
            constraintLayout.setPadding(dimensionPixelSize, constraintLayout.getPaddingTop(), this.xINpNt2d.getPaddingEnd(), this.xINpNt2d.getPaddingBottom());
            this.xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.njNibPNp.requireContext(), Mp.LNd998w.color_191e33));
        }

        public final void sVizei(net.one97.storefront.modal.sfcommon.View view) {
            net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(this.gmzPK, view.getTitle());
            aNB31q(view);
            jdF33N();
        }

        public final void wtGiK9b() {
            Resources resources;
            ImageView imageView;
            Context context = this.njNibPNp.getContext();
            if (context == null || (resources = context.getResources()) == null) {
                return;
            }
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            int iELbhX59K = afGFIA.eLbhX59K(resources);
            int iAXYSYCVY = afGFIA.aXYSYCVY(resources);
            int iEszJ2B0a = afGFIA.eszJ2B0a(resources);
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.itemView.findViewById(Mp.W7Cnq5.scratchcardShimmerLayout);
            if (shimmerFrameLayout == null) {
                return;
            }
            Iterator it2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Mp.W7Cnq5.dummy1), Integer.valueOf(Mp.W7Cnq5.dummy2), Integer.valueOf(Mp.W7Cnq5.dummy5)}).iterator();
            while (it2.hasNext()) {
                View viewFindViewById = shimmerFrameLayout.findViewById(((Number) it2.next()).intValue());
                if (viewFindViewById != null && (imageView = (ImageView) viewFindViewById.findViewById(Mp.W7Cnq5.backGroundS)) != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = iELbhX59K;
                    marginLayoutParams.height = iAXYSYCVY;
                    marginLayoutParams.setMarginEnd(iEszJ2B0a);
                    imageView.setLayoutParams(marginLayoutParams);
                }
            }
        }

        public final void z3luKc() {
            this.gmzPK.setVisibility(8);
            this.zYD7SXW6.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ IMpOqqn dNE3s;
        public final TextView fdmP9GD;
        public TextView gmzPK;
        public final Fragment njNibPNp;
        public final ConstraintLayout pz7TsV;
        public final VI3TfJlk vo5p9AUA;
        public final LinearLayout vskcqLTQ;
        public final RecyclerView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ IMpOqqn this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(IMpOqqn iMpOqqn, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = iMpOqqn;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.zYD7SXW6 = false;
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements RNKsLmd {
            public final /* synthetic */ IMpOqqn fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ View njNibPNp;
            public final /* synthetic */ TextView pz7TsV;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ VI3TfJlk vskcqLTQ;
            public final /* synthetic */ net.one97.storefront.modal.sfcommon.View xINpNt2d;
            public final /* synthetic */ RFQ3AA8 zYD7SXW6;

            public MY3jR(View view, boolean z10, boolean z11, RFQ3AA8 rfq3aa8, net.one97.storefront.modal.sfcommon.View view2, IMpOqqn iMpOqqn, VI3TfJlk vI3TfJlk, TextView textView) {
                this.njNibPNp = view;
                this.vo5p9AUA = z10;
                this.gmzPK = z11;
                this.zYD7SXW6 = rfq3aa8;
                this.xINpNt2d = view2;
                this.fdmP9GD = iMpOqqn;
                this.vskcqLTQ = vI3TfJlk;
                this.pz7TsV = textView;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.RNKsLmd
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b it2) {
                String seourl;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) {
                    this.njNibPNp.setVisibility(0);
                    return;
                }
                if (!(it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
                    if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                        this.zYD7SXW6.vskcqLTQ.setVisibility(8);
                        TextView textView = this.zYD7SXW6.fdmP9GD;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        RecyclerView recyclerView = this.zYD7SXW6.xINpNt2d;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                        }
                        this.zYD7SXW6.f4bPf(false, this.njNibPNp);
                        View view = this.njNibPNp;
                        if (view != null) {
                            view.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                        this.zYD7SXW6.f4bPf(false, this.njNibPNp);
                        if (this.zYD7SXW6.wtGiK9b().getContext() != null) {
                            Fragment fragmentWtGiK9b = this.zYD7SXW6.wtGiK9b();
                            Intrinsics.checkNotNull(fragmentWtGiK9b, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment");
                            ((SFMiYa) fragmentWtGiK9b).eeNMl(true);
                            return;
                        }
                        return;
                    }
                    if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w) {
                        this.vskcqLTQ.rjljd6i(new ArrayList());
                        this.zYD7SXW6.vskcqLTQ.setVisibility(8);
                        TextView textView2 = this.zYD7SXW6.fdmP9GD;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                        RecyclerView recyclerView2 = this.zYD7SXW6.xINpNt2d;
                        if (recyclerView2 != null) {
                            recyclerView2.setVisibility(8);
                        }
                        this.zYD7SXW6.f4bPf(false, this.njNibPNp);
                        View view2 = this.njNibPNp;
                        if (view2 != null) {
                            view2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 rfq3aa8 = (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) it2;
                if (rfq3aa8.eszJ2B0a() != null) {
                    Object objEszJ2B0a = rfq3aa8.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.CashbackOffer>");
                    if (((ArrayList) objEszJ2B0a).size() > 0) {
                        if (!this.vo5p9AUA && !this.gmzPK) {
                            this.zYD7SXW6.pz7TsV.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.zYD7SXW6.wtGiK9b().requireContext(), Mp.LNd998w.color_191e33));
                        }
                        this.zYD7SXW6.f4bPf(false, this.njNibPNp);
                        TextView textView3 = this.zYD7SXW6.fdmP9GD;
                        if (textView3 != null) {
                            textView3.setVisibility(0);
                        }
                        RecyclerView recyclerView3 = this.zYD7SXW6.xINpNt2d;
                        if (recyclerView3 != null) {
                            recyclerView3.setVisibility(0);
                        }
                        View view3 = this.njNibPNp;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        if (Intrinsics.areEqual(this.xINpNt2d.getStorefrontUiType(), "v2")) {
                            this.zYD7SXW6.fdmP9GD.setVisibility(4);
                            this.zYD7SXW6.fdmP9GD.setImportantForAccessibility(2);
                            if (this.zYD7SXW6.vskcqLTQ.getChildCount() == 0) {
                                View viewInflate = LayoutInflater.from(this.zYD7SXW6.wtGiK9b().getContext()).inflate(Mp.GU39Hcg.item_pill_cashback, (ViewGroup) this.zYD7SXW6.vskcqLTQ, false);
                                IMpOqqn iMpOqqn = this.fdmP9GD;
                                Intrinsics.checkNotNull(viewInflate);
                                iMpOqqn.oqgjooY(viewInflate, this.xINpNt2d, this.vskcqLTQ);
                                this.zYD7SXW6.vskcqLTQ.addView(viewInflate);
                            }
                            if (Intrinsics.areEqual(this.vskcqLTQ, this.fdmP9GD.gOqrBax())) {
                                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                                Qq2TyU2J.dUI84(qq2TyU2J, this.zYD7SXW6.pz7TsV, this.zYD7SXW6.fdmP9GD, false, 4, null);
                                if (this.zYD7SXW6.vskcqLTQ.getChildCount() > 0) {
                                    View childAt = this.zYD7SXW6.vskcqLTQ.getChildAt(0);
                                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                                    Qq2TyU2J.ivfTYNl(qq2TyU2J, childAt, false, 2, null);
                                }
                            }
                        }
                        if (Intrinsics.areEqual(this.vskcqLTQ, this.fdmP9GD.gOqrBax())) {
                            Qq2TyU2J.dUI84(Qq2TyU2J.eszJ2B0a, this.zYD7SXW6.pz7TsV, this.zYD7SXW6.fdmP9GD, false, 4, null);
                            ArrayList arrayList = new ArrayList();
                            if (((ArrayList) rfq3aa8.eszJ2B0a()).size() > 7) {
                                arrayList.addAll(CollectionsKt.take((Iterable) rfq3aa8.eszJ2B0a(), 7));
                            } else {
                                arrayList.addAll((Collection) rfq3aa8.eszJ2B0a());
                            }
                            this.vskcqLTQ.rjljd6i(arrayList);
                            if (this.fdmP9GD.cOkM2) {
                                IMpOqqn iMpOqqn2 = this.fdmP9GD;
                                net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(iMpOqqn2, iMpOqqn2.bBHqyf, "cashback_offers", "top_offer_widget_viewed", null, "/cashback-landing", "cashback", 8, null);
                                this.fdmP9GD.cOkM2 = false;
                            }
                        } else {
                            this.zYD7SXW6.vskcqLTQ.setVisibility(8);
                            VI3TfJlk vI3TfJlk = this.vskcqLTQ;
                            if (vI3TfJlk != null) {
                                vI3TfJlk.fk0tr(false);
                            }
                            VI3TfJlk vI3TfJlk2 = this.vskcqLTQ;
                            Object objEszJ2B0a2 = rfq3aa8.eszJ2B0a();
                            Intrinsics.checkNotNull(objEszJ2B0a2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.CashbackOffer>");
                            vI3TfJlk2.rjljd6i((ArrayList) objEszJ2B0a2);
                            if (this.fdmP9GD.ca3iT) {
                                Context context = this.fdmP9GD.bBHqyf;
                                if (context != null) {
                                    IMpOqqn iMpOqqn3 = this.fdmP9GD;
                                    Pair pairT6NhO2 = iMpOqqn3.rrOpSI().t6NhO2((ArrayList) rfq3aa8.eszJ2B0a());
                                    iMpOqqn3.mnnFu(context, "cashback_offers", "SC_widget_viewed", CollectionsKt.arrayListOf("", "", "", pairT6NhO2.getFirst(), "", String.valueOf(((Number) pairT6NhO2.getSecond()).intValue())), "/cashback-landing", "cashback");
                                }
                                this.fdmP9GD.ca3iT = false;
                            }
                        }
                        if (this.vo5p9AUA || this.zYD7SXW6.getAdapterPosition() <= 0) {
                            return;
                        }
                        TextView textView4 = this.pz7TsV;
                        if (textView4 != null) {
                            net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView4, this.xINpNt2d.getTitle());
                        }
                        net.one97.storefront.modal.sfcommon.View view4 = this.xINpNt2d;
                        if (view4 == null || (seourl = view4.getSeourl()) == null) {
                            TextView textView5 = this.zYD7SXW6.zYD7SXW6;
                            if (textView5 != null) {
                                textView5.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        TextView textView6 = this.zYD7SXW6.zYD7SXW6;
                        if (textView6 != null) {
                            textView6.setVisibility(seourl.length() == 0 ? 8 : 0);
                            return;
                        }
                        return;
                    }
                }
                this.zYD7SXW6.vskcqLTQ.setVisibility(8);
                TextView textView7 = this.zYD7SXW6.fdmP9GD;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                RecyclerView recyclerView4 = this.zYD7SXW6.xINpNt2d;
                if (recyclerView4 != null) {
                    recyclerView4.setVisibility(8);
                }
                View view5 = this.njNibPNp;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                this.zYD7SXW6.f4bPf(false, this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbacklanding.ui.IMpOqqn$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2077RFQ3AA8 implements RNKsLmd {
            public final /* synthetic */ IMpOqqn njNibPNp;
            public final /* synthetic */ androidx.lifecycle.ZKBAd vo5p9AUA;

            public C2077RFQ3AA8(IMpOqqn iMpOqqn, androidx.lifecycle.ZKBAd zKBAd) {
                this.njNibPNp = iMpOqqn;
                this.vo5p9AUA = zKBAd;
            }

            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Object obj) {
                if (obj != null) {
                    IMpOqqn iMpOqqn = this.njNibPNp;
                    androidx.lifecycle.ZKBAd zKBAd = this.vo5p9AUA;
                    if (obj instanceof ScratchCard) {
                        Function1 function1 = iMpOqqn.xINpNt2d;
                        if (function1 != null) {
                            function1.invoke(obj);
                        }
                        if (zKBAd != null) {
                            zKBAd.removeObserver(this);
                        }
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(IMpOqqn iMpOqqn, View itemView, Fragment fragment, VI3TfJlk vI3TfJlk) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.dNE3s = iMpOqqn;
            this.njNibPNp = fragment;
            this.vo5p9AUA = vI3TfJlk;
            int i10 = Mp.W7Cnq5.scratchcardTitle;
            this.gmzPK = (TextView) itemView.findViewById(i10);
            this.zYD7SXW6 = (TextView) itemView.findViewById(Mp.W7Cnq5.scratchcard_tv_view_all);
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.scratchCardRV);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.xINpNt2d = recyclerView;
            View viewFindViewById2 = itemView.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.fdmP9GD = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(Mp.W7Cnq5.v2ScratchCardTitlePlaceHolder);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.vskcqLTQ = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(Mp.W7Cnq5.scratchCardLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.pz7TsV = (ConstraintLayout) viewFindViewById4;
            recyclerView.setLayoutManager(new LinearLayoutManager(fragment.getContext(), 0, false));
            recyclerView.setAdapter(vI3TfJlk);
        }

        public static final Unit egsKh(RFQ3AA8 rfq3aa8, IMpOqqn iMpOqqn, int i10, String str) {
            Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
            if (Intrinsics.areEqual(str, mY3jR.oZ7qYn())) {
                Context context = rfq3aa8.itemView.getContext();
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(iMpOqqn.yiLiUsMh().getPreviousList(), i10);
                iMpOqqn.mnnFu(context, "cashback_offers", "top_offer_activate_success", CollectionsKt.arrayListOf(String.valueOf(rfq3aa9 != null ? rfq3aa9.rjljd6i() : null), SDKConstants.FALSE), "/cashback-landing", "cashback");
                iMpOqqn.yiLiUsMh().getPreviousList().remove(i10);
                iMpOqqn.yiLiUsMh().getBasicObservable().ivfTYNl().setValue(new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(iMpOqqn.yiLiUsMh().getPreviousList()));
                iMpOqqn.aNB31q().xaBTL6e(new androidx.lifecycle.AfGFIA());
                new net.one97.paytm.vipcashback.helper.H8UuVVi().rtsRj(null, CommonUtility.eszJ2B0a.rrOpSI(), null, iMpOqqn.bBHqyf);
            } else if (Intrinsics.areEqual(str, mY3jR.rjljd6i())) {
                Context context2 = rfq3aa8.itemView.getContext();
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa10 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(iMpOqqn.yiLiUsMh().getPreviousList(), i10);
                iMpOqqn.mnnFu(context2, "cashback_offers", "top_offer_activate_failed", CollectionsKt.arrayListOf(String.valueOf(rfq3aa10 != null ? rfq3aa10.rjljd6i() : null), SDKConstants.FALSE), "/cashback-landing", "cashback");
                ((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) iMpOqqn.yiLiUsMh().getPreviousList().get(i10)).yiLiUsMh(true);
                iMpOqqn.gOqrBax().notifyItemChanged(i10);
                iMpOqqn.aNB31q().xaBTL6e(new androidx.lifecycle.AfGFIA());
            }
            return Unit.INSTANCE;
        }

        public static final Unit z3luKc(VI3TfJlk vI3TfJlk, final IMpOqqn iMpOqqn, final RFQ3AA8 rfq3aa8, p781zp.MY3jR mY3jR, final int i10, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            if (!Intrinsics.areEqual(vI3TfJlk, iMpOqqn.gOqrBax())) {
                if (iMpOqqn.zYD7SXW6) {
                    return Unit.INSTANCE;
                }
                iMpOqqn.zYD7SXW6 = true;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(iMpOqqn, null), 3, null);
            }
            if (Intrinsics.areEqual(vI3TfJlk, iMpOqqn.gOqrBax())) {
                iMpOqqn.aNB31q().getActivateOfferDetailModel().observe(rfq3aa8.njNibPNp, new N1vNRFSd(new Function1() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.AliKj1I
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IMpOqqn.RFQ3AA8.egsKh(this.njNibPNp, iMpOqqn, i10, (String) obj);
                    }
                }));
                iMpOqqn.aNB31q().mdZSo(true, String.valueOf(((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) iMpOqqn.yiLiUsMh().getPreviousList().get(i10)).rjljd6i()));
                return Unit.INSTANCE;
            }
            androidx.lifecycle.ZKBAd zKBAdZDWsfFRp = mY3jR != null ? mY3jR.zDWsfFRp(i10) : null;
            if (zKBAdZDWsfFRp != null) {
                Fragment fragment = rfq3aa8.njNibPNp;
                Intrinsics.checkNotNull(fragment);
                zKBAdZDWsfFRp.observe(fragment, new C2077RFQ3AA8(iMpOqqn, zKBAdZDWsfFRp));
            }
            return Unit.INSTANCE;
        }

        public final void ceTXybVl(p781zp.MY3jR viewModel, boolean z10, net.one97.storefront.modal.sfcommon.View cbView) {
            Resources resources;
            Resources resources2;
            Resources resources3;
            Resources resources4;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(cbView, "cbView");
            VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            if (vI3TfJlk != null) {
                IMpOqqn iMpOqqn = this.dNE3s;
                if (z10) {
                    Context context = this.njNibPNp.getContext();
                    int dimensionPixelSize = (context == null || (resources4 = context.getResources()) == null) ? 0 : resources4.getDimensionPixelSize(Kc.LNd998w.dimen_6dp);
                    if (this.xINpNt2d.getItemDecorationCount() < 1) {
                        this.xINpNt2d.addItemDecoration(new p241hq.RFQ3AA8(dimensionPixelSize, 0, dimensionPixelSize, 0, true));
                    }
                    TextView textView = this.gmzPK;
                    if (textView != null) {
                        net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView, cbView.getTitle());
                    }
                    String seourl = cbView.getSeourl();
                    if (seourl != null) {
                        TextView textView2 = this.zYD7SXW6;
                        if (textView2 != null) {
                            textView2.setVisibility(seourl.length() == 0 ? 8 : 0);
                        }
                    } else {
                        TextView textView3 = this.zYD7SXW6;
                        if (textView3 != null) {
                            textView3.setVisibility(8);
                        }
                    }
                } else {
                    Context context2 = this.njNibPNp.getContext();
                    int dimensionPixelSize2 = (context2 == null || (resources3 = context2.getResources()) == null) ? 0 : resources3.getDimensionPixelSize(Kc.LNd998w.dimen_12dp);
                    if (this.xINpNt2d.getItemDecorationCount() < 1) {
                        this.xINpNt2d.addItemDecoration(new p241hq.RFQ3AA8(0, 0, dimensionPixelSize2, 0, false, true));
                    }
                    iMpOqqn.m7KrVcu().gA0EO(cbView.getTitle());
                    TextView textView4 = this.gmzPK;
                    if (textView4 != null) {
                        textView4.setAllCaps(true);
                        textView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp.requireContext(), Mp.LNd998w.white));
                        textView4.setTextSize(TypedValue.applyDimension(0, 12.0f, Resources.getSystem().getDisplayMetrics()));
                        ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        Context context3 = this.njNibPNp.getContext();
                        int dimensionPixelSize3 = (context3 == null || (resources2 = context3.getResources()) == null) ? 20 : resources2.getDimensionPixelSize(Kc.LNd998w.dimen_12dp);
                        Context context4 = this.njNibPNp.getContext();
                        layoutParams2.setMarginStart((context4 == null || (resources = context4.getResources()) == null) ? 24 : resources.getDimensionPixelSize(Kc.LNd998w.dimen_24dp));
                        layoutParams2.setMargins(0, dimensionPixelSize3, 0, 0);
                        textView4.setLayoutParams(layoutParams2);
                    }
                }
                fk0tr(vI3TfJlk, viewModel);
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                jdF33N(viewModel, vI3TfJlk, itemView, z10, this.gmzPK, cbView, false);
            }
        }

        public final void d3penA(p781zp.MY3jR viewModel, net.one97.storefront.modal.sfcommon.View cbView) {
            Resources resources;
            Resources resources2;
            Resources resources3;
            Resources resources4;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(cbView, "cbView");
            if (this.xINpNt2d.getItemDecorationCount() < 1) {
                RecyclerView recyclerView = this.xINpNt2d;
                Context context = this.njNibPNp.getContext();
                recyclerView.addItemDecoration(new p241hq.RFQ3AA8(0, 0, (context == null || (resources4 = context.getResources()) == null) ? 0 : resources4.getDimensionPixelSize(Kc.LNd998w.dimen_12dp), 0, false, true));
            }
            RecyclerView recyclerView2 = this.xINpNt2d;
            ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context2 = this.njNibPNp.getContext();
            int dimensionPixelSize = (context2 == null || (resources3 = context2.getResources()) == null) ? 0 : resources3.getDimensionPixelSize(Kc.LNd998w.dimen_12dp);
            Context context3 = this.njNibPNp.getContext();
            marginLayoutParams.setMargins(0, dimensionPixelSize, 0, (context3 == null || (resources2 = context3.getResources()) == null) ? 0 : resources2.getDimensionPixelSize(Kc.LNd998w.dimen_16dp));
            recyclerView2.setLayoutParams(marginLayoutParams);
            ConstraintLayout constraintLayout = this.pz7TsV;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            Context context4 = this.njNibPNp.getContext();
            marginLayoutParams2.setMargins(0, (context4 == null || (resources = context4.getResources()) == null) ? 0 : resources.getDimensionPixelSize(Kc.LNd998w.dimen_6dp), 0, 0);
            constraintLayout.setLayoutParams(marginLayoutParams2);
            this.dNE3s.gOqrBax().gA0EO(cbView.getTitle());
            Qq2TyU2J.dUI84(Qq2TyU2J.eszJ2B0a, this.pz7TsV, this.fdmP9GD, false, 4, null);
            VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            if (vI3TfJlk != null) {
                fk0tr(vI3TfJlk, viewModel);
                VI3TfJlk vI3TfJlk2 = this.vo5p9AUA;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                jdF33N(viewModel, vI3TfJlk2, itemView, false, this.gmzPK, cbView, true);
            }
        }

        public final void f4bPf(boolean z10, View view) {
            ShimmerFrameLayout shimmerFrameLayout = view != null ? (ShimmerFrameLayout) view.findViewById(Mp.W7Cnq5.scratchcardShimmerLayout) : null;
            if (!z10) {
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.mTWLV();
                }
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.setVisibility(8);
                    return;
                }
                return;
            }
            H8UuVVi.aXYSYCVY(H8UuVVi.eszJ2B0a, this.pz7TsV, shimmerFrameLayout, false, 4, null);
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.yxejkub();
            }
        }

        public final void fk0tr(final VI3TfJlk vI3TfJlk, final p781zp.MY3jR mY3jR) {
            if (vI3TfJlk != null) {
                final IMpOqqn iMpOqqn = this.dNE3s;
                vI3TfJlk.q1ORKN(new Function2() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.PGzD6265
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IMpOqqn.RFQ3AA8.z3luKc(vI3TfJlk, iMpOqqn, this, mY3jR, ((Integer) obj).intValue(), (String) obj2);
                    }
                });
            }
        }

        public final void jdF33N(p781zp.MY3jR mY3jR, VI3TfJlk vI3TfJlk, View view, boolean z10, TextView textView, net.one97.storefront.modal.sfcommon.View view2, boolean z11) {
            androidx.lifecycle.ZKBAd zKBAdPCNha;
            androidx.lifecycle.ZKBAd zKBAdPCNha2;
            if (!this.dNE3s.zigsCJW) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                f4bPf(true, itemView);
                this.dNE3s.zigsCJW = false;
            }
            if (mY3jR != null && (zKBAdPCNha2 = mY3jR.pCNha()) != null) {
                zKBAdPCNha2.removeObservers(this.njNibPNp);
            }
            if (mY3jR == null || (zKBAdPCNha = mY3jR.pCNha()) == null) {
                return;
            }
            zKBAdPCNha.observe(this.njNibPNp, new MY3jR(view, z10, z11, this, view2, this.dNE3s, vI3TfJlk, textView));
        }

        public final Fragment wtGiK9b() {
            return this.njNibPNp;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(Fragment fragment) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.vo5p9AUA = fragment;
        this.gmzPK = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IMpOqqn.kOOHmYh(this.njNibPNp);
            }
        });
        this.i2VlO = true;
        this.ca3iT = true;
        this.cOkM2 = true;
    }

    public static final void gbFHS2(TextView textView, net.one97.storefront.modal.sfcommon.View view, VI3TfJlk vI3TfJlk, IMpOqqn iMpOqqn, View view2) {
        String url;
        ViewTab viewTab;
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Context context = textView.getContext();
        if (view == null || (viewTab = view.getViewTab()) == null || (url = viewTab.getUrl()) == null) {
            url = "";
        }
        hicDZWELbhX59K.checkDeepLinking(context, url);
        if (Intrinsics.areEqual(vI3TfJlk, iMpOqqn.gOqrBax())) {
            net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(iMpOqqn, textView.getContext(), "cashback_offers", "top_offer_view_all_clicked", null, "/cashback-landing", "cashback", 8, null);
        }
    }

    public static final LayoutInflater kOOHmYh(IMpOqqn iMpOqqn) {
        return LayoutInflater.from(iMpOqqn.vo5p9AUA.getContext());
    }

    public final GameCampainViewModel aNB31q() {
        GameCampainViewModel gameCampainViewModel = this.qLTwSRg;
        if (gameCampainViewModel != null) {
            return gameCampainViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gameCampaignViewModel");
        return null;
    }

    public final void akPTh9t(String dealIds) {
        Intrinsics.checkNotNullParameter(dealIds, "dealIds");
        if (this.ytgMq != null) {
            rrOpSI().zqwV0(dealIds);
        }
    }

    public final void baBvqf(boolean z10) {
        this.dNE3s = z10;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LNd998w) {
            List<Object> currentList = getCurrentList();
            Object orNull = currentList != null ? CollectionsKt.getOrNull(currentList, ((LNd998w) holder).getAbsoluteAdapterPosition()) : null;
            SFMiYa.AAnYcst aAnYcst = orNull instanceof SFMiYa.AAnYcst ? (SFMiYa.AAnYcst) orNull : null;
            if (aAnYcst == null) {
                return;
            }
            ((LNd998w) holder).myMyVU(rrOpSI(), aAnYcst.eszJ2B0a());
            return;
        }
        if (holder instanceof RFQ3AA8) {
            List<Object> currentList2 = getCurrentList();
            if ((currentList2 != null ? CollectionsKt.getOrNull(currentList2, ((RFQ3AA8) holder).getAbsoluteAdapterPosition()) : null) instanceof SFMiYa.AAnYcst) {
                List<Object> currentList3 = getCurrentList();
                Object obj = currentList3 != null ? currentList3.get(((RFQ3AA8) holder).getAbsoluteAdapterPosition()) : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment.ScratchCardViewObj");
                ((RFQ3AA8) holder).ceTXybVl(rrOpSI(), false, ((SFMiYa.AAnYcst) obj).eszJ2B0a());
                return;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) holder;
            if (CollectionsKt.getOrNull(getCurrentList(), rfq3aa8.getAbsoluteAdapterPosition()) instanceof SFMiYa.RFQ3AA8) {
                Object obj2 = getCurrentList().get(rfq3aa8.getAbsoluteAdapterPosition());
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment.TopOfferForYouViewObj");
                rfq3aa8.d3penA(yiLiUsMh(), ((SFMiYa.RFQ3AA8) obj2).eszJ2B0a());
            }
        }
    }

    public final void bzHsCEa(CustomAction customAction) {
        this.xnFvJEz = customAction;
    }

    public final void cn2fu(ScratchCardViewModel scratchCardViewModel) {
        p029aq.GU39Hcg gU39Hcg;
        if (scratchCardViewModel == null && (scratchCardViewModel = this.vskcqLTQ) == null) {
            return;
        }
        ArrayList arrayListNuVNgEgU = scratchCardViewModel.nuVNgEgU();
        if (arrayListNuVNgEgU.isEmpty() || (gU39Hcg = this.pz7TsV) == null) {
            return;
        }
        gU39Hcg.sMxPLer(new ArrayList(arrayListNuVNgEgU));
        Iterator it2 = arrayListNuVNgEgU.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (((ScratchCardData) it2.next()).isCardScratched) {
                gU39Hcg.notifyItemChanged(i10);
            }
            i10++;
        }
    }

    public final void dhljW(Function1 openScratchCard) {
        Intrinsics.checkNotNullParameter(openScratchCard, "openScratchCard");
        this.xINpNt2d = openScratchCard;
    }

    public final void fIz14cTt(net.one97.storefront.modal.sfcommon.View view) {
        Context context = this.bBHqyf;
        C6.AAnYcst pref = context != null ? CashbackPreferenceUtility.INSTANCE.getPref(context) : null;
        List<Item> items = view != null ? view.getItems() : null;
        if (items == null || items.isEmpty()) {
            if (pref != null) {
                pref.wtGiK9b("spin_wheel_caching_key", "", false);
            }
            DealOfferViewModel.mnnFu(rrOpSI(), null, false, 2, null);
            return;
        }
        List<Item> items2 = view != null ? view.getItems() : null;
        DealOfferViewModel.mnnFu(rrOpSI(), items2, false, 2, null);
        myMyVU(items2, pref);
        Context context2 = this.bBHqyf;
        if (context2 != null) {
            CommonMethods.eszJ2B0a.pv6OM(context2, "cashback_offers", "/cashback-landing", "spin_banner_available", CollectionsKt.arrayListOf(String.valueOf(items2 != null ? Integer.valueOf(items2.size()) : null)));
        }
    }

    public final VI3TfJlk gOqrBax() {
        VI3TfJlk vI3TfJlk = this.lw3QOa;
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topOffersAdapter");
        return null;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        if ((model instanceof String) && Intrinsics.areEqual(model, "footer")) {
            return 1002;
        }
        if (model instanceof SFMiYa.AAnYcst) {
            return 1000;
        }
        if (model instanceof SFMiYa.RFQ3AA8) {
            return 1005;
        }
        return super.getItemViewTypeFromVertical(model, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1000) {
            View viewInflate = sVizei().inflate(Mp.GU39Hcg.scratchcard_layout, parent, false);
            if (Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh()) {
                Intrinsics.checkNotNull(viewInflate);
                return new LNd998w(this, viewInflate, this.vo5p9AUA);
            }
            Intrinsics.checkNotNull(viewInflate);
            return new RFQ3AA8(this, viewInflate, this.vo5p9AUA, m7KrVcu());
        }
        if (i10 == 1002) {
            View viewInflate2 = sVizei().inflate(Mp.GU39Hcg.cashback_bottom_bar_layout, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new AAnYcst(this, viewInflate2);
        }
        if (i10 != 1005) {
            SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), this.vo5p9AUA.getChildFragmentManager());
            Intrinsics.checkNotNullExpressionValue(viewHolder, "getViewHolder(...)");
            return viewHolder;
        }
        View viewInflate3 = sVizei().inflate(Mp.GU39Hcg.scratchcard_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        return new RFQ3AA8(this, viewInflate3, this.vo5p9AUA, gOqrBax());
    }

    public final boolean hOK23P5() {
        return this.dNE3s;
    }

    public final void htsFy(ScratchCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.vskcqLTQ = viewModel;
    }

    public final void jNLC3lHE(boolean z10) {
        this.zigsCJW = z10;
    }

    public final VI3TfJlk m7KrVcu() {
        VI3TfJlk vI3TfJlk = this.nhkrxQ;
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scratchCardOffersAdapter");
        return null;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void myMyVU(List list, C6.AAnYcst aAnYcst) {
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                arrayList.addAll(list);
                String strBsO5Vo = aAnYcst != null ? aAnYcst.bsO5Vo("spin_wheel_caching_key", "", false) : null;
                if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
                    JSONObject jSONObject = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : null;
                    Iterator it2 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Item item = (Item) next;
                        if (jSONObject != null && jSONObject.has(item.getUniqueId()) && ZQB7k.eszJ2B0a.ivfTYNl() - jSONObject.getLong(item.getUniqueId()) <= sgXstV()) {
                            List luckyWheelList = rrOpSI().getLuckyWheelList();
                            if (luckyWheelList != null) {
                                luckyWheelList.remove(item);
                            }
                        } else if (jSONObject != null) {
                            jSONObject.remove(item.getUniqueId());
                        }
                    }
                    if (aAnYcst != null) {
                        aAnYcst.wtGiK9b("spin_wheel_caching_key", String.valueOf(jSONObject), false);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void oFBLnx7(View view, final net.one97.storefront.modal.sfcommon.View view2, final VI3TfJlk vI3TfJlk) {
        String imageUrl;
        ViewTab viewTab;
        ViewTab viewTab2;
        ViewTab viewTab3;
        final TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.viewAll);
        ImageView imageView = (ImageView) view.findViewById(Mp.W7Cnq5.viewAllPillImage);
        if (view2 != null) {
            ViewTab viewTab4 = view2.getViewTab();
            String imageUrl2 = null;
            String url = viewTab4 != null ? viewTab4.getUrl() : null;
            if (url == null || url.length() == 0) {
                return;
            }
            ViewTab viewTab5 = view2.getViewTab();
            String label = viewTab5 != null ? viewTab5.getLabel() : null;
            if (label == null || label.length() == 0) {
                return;
            }
            textView.setVisibility(0);
            textView.setText((view2 == null || (viewTab3 = view2.getViewTab()) == null) ? null : viewTab3.getLabel());
            if (view2 != null && (viewTab2 = view2.getViewTab()) != null) {
                imageUrl2 = viewTab2.getImageUrl();
            }
            if (imageUrl2 == null || imageUrl2.length() == 0) {
                imageView.setVisibility(8);
            } else {
                Intrinsics.checkNotNull(imageView);
                if (view2 == null || (viewTab = view2.getViewTab()) == null || (imageUrl = viewTab.getImageUrl()) == null) {
                    imageUrl = "";
                }
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                net.one97.paytm.referral.utility.RFQ3AA8.aXYSYCVY(imageView, imageUrl, context);
            }
            CommonTextBindings.setViewTabTextColor(textView, view2, this.xnFvJEz);
            CommonTextBindings.setViewTabTextSize(textView, view2);
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.RkdvoZ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    IMpOqqn.gbFHS2(textView, view2, vI3TfJlk, this, view3);
                }
            });
        }
    }

    public final void oqgjooY(View headerLayout, net.one97.storefront.modal.sfcommon.View view, VI3TfJlk adapter) {
        String title;
        String subtitle;
        SFJsonObject propertiesMap;
        Intrinsics.checkNotNullParameter(headerLayout, "headerLayout");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View viewFindViewById = headerLayout.findViewById(Mp.W7Cnq5.background);
        String headerBgColor = (view == null || view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getHeaderBgColor())) ? null : view.getmMetaLayout().getHeaderBgColor();
        Drawable background = viewFindViewById.getBackground();
        if (background != null) {
            Drawable drawableMutate = background.mutate();
            Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawableMutate).setColor(SFSColorUtils.getParsedColor(headerBgColor, viewFindViewById.getContext(), Mp.LNd998w.color_E0F5FD));
        }
        int i10 = Mp.W7Cnq5.title;
        ((TextView) headerLayout.findViewById(i10)).setTextColor(SFSColorUtils.getParsedColor(String.valueOf((view == null || (propertiesMap = view.getPropertiesMap()) == null) ? null : propertiesMap.get("title_text_colour")), headerLayout.getContext(), Mp.LNd998w.color_101010));
        if (Intrinsics.areEqual(adapter, gOqrBax())) {
            Qq2TyU2J.ivfTYNl(Qq2TyU2J.eszJ2B0a, headerLayout, false, 2, null);
        }
        String str = "";
        if (view == null || (title = view.getTitle()) == null) {
            title = "";
        }
        if (view != null && (subtitle = view.getSubtitle()) != null) {
            str = subtitle;
        }
        TextView textView = (TextView) headerLayout.findViewById(i10);
        textView.setText(title);
        textView.setContentDescription(str.length() > 0 ? headerLayout.getContext().getString(Mp.HicDZW.accessibility_storefront_header, title, str) : null);
        oFBLnx7(headerLayout, view, adapter);
    }

    public final void pXVfQS(String scratchCardIds) {
        Intrinsics.checkNotNullParameter(scratchCardIds, "scratchCardIds");
        if (this.ytgMq != null) {
            rrOpSI().mbqfW(scratchCardIds);
        }
    }

    public final DealOfferViewModel rrOpSI() {
        DealOfferViewModel dealOfferViewModel = this.ytgMq;
        if (dealOfferViewModel != null) {
            return dealOfferViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scratchCardViewModel");
        return null;
    }

    public final LayoutInflater sVizei() {
        Object value = this.gmzPK.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LayoutInflater) value;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.bBHqyf = context;
    }

    public final long sgXstV() {
        return Tp.N1vNRFSd.eszJ2B0a.nZaGFW() * 3600000;
    }

    public final void supclA(List hybridList, boolean z10) {
        Object obj;
        Intrinsics.checkNotNullParameter(hybridList, "hybridList");
        int size = hybridList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if ((hybridList != null ? hybridList.get(i10) : null) instanceof SFMiYa.AAnYcst) {
                obj = hybridList != null ? hybridList.get(i10) : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment.ScratchCardViewObj");
                net.one97.storefront.modal.sfcommon.View viewEszJ2B0a = ((SFMiYa.AAnYcst) obj).eszJ2B0a();
                if (Intrinsics.areEqual(viewEszJ2B0a.getType(), ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD)) {
                    if (!this.dNE3s) {
                        DealOfferViewModel dealOfferViewModelRrOpSI = rrOpSI();
                        int iRjljd6i = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(iRjljd6i);
                        dealOfferViewModelRrOpSI.ajI4U(sb2.toString());
                    }
                    if (Tp.N1vNRFSd.eszJ2B0a.sgCXktTD()) {
                        fIz14cTt(viewEszJ2B0a);
                    }
                }
            } else if (((hybridList != null ? hybridList.get(i10) : null) instanceof SFMiYa.RFQ3AA8) && !z10) {
                obj = hybridList != null ? hybridList.get(i10) : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.ui.ScratchCardHomeFragment.TopOfferForYouViewObj");
                net.one97.storefront.modal.sfcommon.View viewEszJ2B0a2 = ((SFMiYa.RFQ3AA8) obj).eszJ2B0a();
                if (viewEszJ2B0a2.getType().equals("custom") && Intrinsics.areEqual(viewEszJ2B0a2.getPropertiesMap().get((Object) "custom_type"), "cb-top-offers")) {
                    TopOfferViewModel topOfferViewModelYiLiUsMh = yiLiUsMh();
                    String string = viewEszJ2B0a2.getPropertiesMap().getString("offer_tag");
                    if (string == null) {
                        string = "";
                    }
                    topOfferViewModelYiLiUsMh.ajI4U(string);
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    String string2 = viewEszJ2B0a2.getPropertiesMap().getString("refresh_tag");
                    commonUtility.gGesuy64(string2 != null ? string2 : "");
                }
            }
        }
        wZvYQ(hybridList);
    }

    public final void wZvYQ(List hybridList) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Intrinsics.checkNotNullParameter(hybridList, "hybridList");
        for (Object obj : hybridList) {
            if (obj instanceof net.one97.storefront.modal.sfcommon.View) {
                net.one97.storefront.modal.sfcommon.View view = (net.one97.storefront.modal.sfcommon.View) obj;
                if (ViewHolderFactory.LAYOUT_2X2.equals(view.getType()) || ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_V2.equals(view.getType())) {
                    List<Item> list = view.mItems;
                    if (list != null) {
                        Iterator<Item> it2 = list.iterator();
                        while (it2.hasNext()) {
                            Item next = it2.next();
                            String str13 = "";
                            if (next == null || (str = next.getmGaCategory()) == null) {
                                str = "";
                            }
                            if ("CASHBACK".equals(str)) {
                                Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "CASHBACK", (next == null || (str3 = next.getmTitle()) == null) ? "-1" : str3, false, 4, null);
                                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                                if (next != null && (str2 = next.getmTitle()) != null) {
                                    str13 = str2;
                                }
                                String url = next.getUrl();
                                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                                commonUtility.rCZ0V(str13, url);
                            } else {
                                if (next == null || (str4 = next.getmGaCategory()) == null) {
                                    str4 = "";
                                }
                                if ("PAYTM_FIRST_COINS".equals(str4)) {
                                    Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_FIRST_COINS", (next == null || (str6 = next.getmTitle()) == null) ? "-1" : str6, false, 4, null);
                                    CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                                    if (next != null && (str5 = next.getmTitle()) != null) {
                                        str13 = str5;
                                    }
                                    String url2 = next.getUrl();
                                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                                    commonUtility2.iQPti(str13, url2);
                                } else {
                                    if (next == null || (str7 = next.getmGaCategory()) == null) {
                                        str7 = "";
                                    }
                                    if ("MY_VOUCHER".equals(str7)) {
                                        Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "MY_VOUCHER", (next == null || (str9 = next.getmTitle()) == null) ? "-1" : str9, false, 4, null);
                                        CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
                                        if (next != null && (str8 = next.getmTitle()) != null) {
                                            str13 = str8;
                                        }
                                        String url3 = next.getUrl();
                                        Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                                        commonUtility3.sgCXktTD(str13, url3);
                                    } else {
                                        if (next == null || (str10 = next.getmGaCategory()) == null) {
                                            str10 = "";
                                        }
                                        if ("PAYTM_GOLD_COINS".equals(str10)) {
                                            CommonUtility commonUtility4 = CommonUtility.eszJ2B0a;
                                            commonUtility4.ax4dV(true);
                                            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_GOLD_COINS", (next == null || (str12 = next.getmTitle()) == null) ? "-1" : str12, false, 4, null);
                                            if (next != null && (str11 = next.getmTitle()) != null) {
                                                str13 = str11;
                                            }
                                            String url4 = next.getUrl();
                                            Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                                            commonUtility4.k1RnCK1W(str13, url4);
                                        }
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final CashbackOfferViewModel ydGaB1bU() {
        CashbackOfferViewModel cashbackOfferViewModel = this.sRtu3PUY;
        if (cashbackOfferViewModel != null) {
            return cashbackOfferViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cashBackofferViewModel");
        return null;
    }

    public final TopOfferViewModel yiLiUsMh() {
        TopOfferViewModel topOfferViewModel = this.kEFka3;
        if (topOfferViewModel != null) {
            return topOfferViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topOfferViewModel");
        return null;
    }

    public final void zlPyDfl(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fdmP9GD = listener;
    }
}
