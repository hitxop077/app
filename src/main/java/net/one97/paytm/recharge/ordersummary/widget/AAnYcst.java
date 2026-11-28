package net.one97.paytm.recharge.ordersummary.widget;

import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements Ml.JQAVH {
    public final CJROrderedCart fdmP9GD;
    public final MY3jR gmzPK;
    public final FragmentActivity njNibPNp;
    public String pz7TsV;
    public final ViewGroup vo5p9AUA;
    public SFWidget vskcqLTQ;
    public final CJROrderSummaryViewModel xINpNt2d;
    public final p175fm.AAnYcst zYD7SXW6;

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1961AAnYcst implements SFCallbackListener {
        public C1961AAnYcst() {
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onFailure(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            MY3jR mY3jRELbhX59K = AAnYcst.this.eLbhX59K();
            if (mY3jRELbhX59K != null) {
                mY3jRELbhX59K.vX83xAS8();
            }
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onSuccess(SanitizedResponseModel sanitizedResponseModel) {
            if (sanitizedResponseModel != null) {
                AAnYcst.this.osx7Pl0E(sanitizedResponseModel.getSfWidgets(), sanitizedResponseModel.getGaListener());
            }
            MY3jR mY3jRELbhX59K = AAnYcst.this.eLbhX59K();
            if (mY3jRELbhX59K != null) {
                mY3jRELbhX59K.vX83xAS8();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void vX83xAS8();
    }

    public AAnYcst(FragmentActivity context, ViewGroup floatingBarViewGroup, MY3jR mY3jR, p175fm.AAnYcst repository, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(floatingBarViewGroup, "floatingBarViewGroup");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        this.njNibPNp = context;
        this.vo5p9AUA = floatingBarViewGroup;
        this.gmzPK = mY3jR;
        this.zYD7SXW6 = repository;
        this.xINpNt2d = viewModel;
        this.fdmP9GD = orderedItem;
        if (!p497q7.Lx1jI.eGN7m5(context)) {
            if (mY3jR != null) {
                mY3jR.vX83xAS8();
                return;
            }
            return;
        }
        String strEeGvX4e = viewModel.eeGvX4e(context, orderedItem);
        if (TextUtils.isEmpty(strEeGvX4e)) {
            aXYSYCVY();
            return;
        }
        this.pz7TsV = viewModel.vY04b(orderedItem, true, false, true);
        Intrinsics.checkNotNull(strEeGvX4e);
        repository.jAM6dcNA("fetch_sf_nav_items", strEeGvX4e, this, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.OS_SF_NAV, p451om.N1vNRFSd.UNDEFINED));
    }

    public final void aXYSYCVY() {
        SFInterface.INSTANCE.getStoreFrontReponse(p497q7.Lx1jI.eLbhX59K(this.njNibPNp, GTMLoader.eszJ2B0a.bsO5Vo()), new HashMap<>(), CJRCommonNetworkCall.VerticalId.RECHARGES, new C1961AAnYcst());
    }

    public final void dUI84() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.vo5p9AUA.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(this.vo5p9AUA.getHeight() + 100)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateInterpolator(2.0f))) == null) {
            return;
        }
        interpolator.start();
    }

    public final MY3jR eLbhX59K() {
        return this.gmzPK;
    }

    public final HomeResponse ivfTYNl(StringResponseModel data) {
        View view;
        List<Item> items;
        Intrinsics.checkNotNullParameter(data, "data");
        HomeResponse homeResponse = (HomeResponse) new Gson().fromJson(data.getRawResponse(), HomeResponse.class);
        List<Page> page = homeResponse.getPage();
        if (page == null) {
            view = null;
            break;
        }
        Iterator<T> it2 = page.iterator();
        loop0: while (true) {
            if (!it2.hasNext()) {
                view = null;
                break;
            }
            List<View> views = ((Page) it2.next()).getViews();
            if (views != null) {
                int i10 = 0;
                for (Object obj : views) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    view = (View) obj;
                    if (StringsKt.equals("floating-nav", view.getType(), true)) {
                        break loop0;
                    }
                    i10 = i11;
                }
            }
        }
        if (view != null && (items = view.getItems()) != null) {
            for (Item item : items) {
                String url = item.getUrl();
                if (url != null && StringsKt.contains((CharSequence) url, (CharSequence) "pos_to_chat", true)) {
                    String strVY04b = this.xINpNt2d.vY04b(this.fdmP9GD, true, false, true);
                    if (!TextUtils.isEmpty(strVY04b)) {
                        item.setUrl(strVY04b);
                        item.setSeourl(strVY04b);
                        item.setmSeourl(strVY04b);
                        item.setUrlType(Uri.parse(strVY04b).getHost());
                        break;
                    }
                    break;
                }
            }
        }
        Intrinsics.checkNotNull(homeResponse);
        return homeResponse;
    }

    public final void oZ7qYn() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.vo5p9AUA.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new DecelerateInterpolator(2.0f))) == null) {
            return;
        }
        interpolator.start();
    }

    public final void osx7Pl0E(LinkedHashMap linkedHashMap, StoreFrontGAHandler storeFrontGAHandler) {
        IWidgetProvider iWidgetProvider = (IWidgetProvider) linkedHashMap.get(104);
        SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget(this.njNibPNp, storeFrontGAHandler) : null;
        this.vskcqLTQ = widget;
        if (widget instanceof IStaticWidget) {
            ViewGroup viewGroup = this.vo5p9AUA;
            Intrinsics.checkNotNull(widget, "null cannot be cast to non-null type net.one97.storefront.widgets.blueprints.IStaticWidget");
            viewGroup.addView(((IStaticWidget) widget).getView());
        }
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        if (Intrinsics.areEqual(str, "fetch_sf_nav_items")) {
            aXYSYCVY();
        }
    }

    @Override // Ml.JQAVH
    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        if (Intrinsics.areEqual(str, "fetch_sf_nav_items") && (iJRPaytmDataModel instanceof StringResponseModel)) {
            try {
                SanitizedResponseModel sanitizedResponse = SFInterface.INSTANCE.getSanitizedResponse(ivfTYNl((StringResponseModel) iJRPaytmDataModel), false);
                osx7Pl0E(sanitizedResponse.getSfWidgets(), sanitizedResponse.getGaListener());
            } catch (Exception unused) {
            }
            MY3jR mY3jR = this.gmzPK;
            if (mY3jR != null) {
                mY3jR.vX83xAS8();
            }
        }
    }

    public final SFWidget zDWsfFRp() {
        return this.vskcqLTQ;
    }

    public /* synthetic */ AAnYcst(FragmentActivity fragmentActivity, ViewGroup viewGroup, MY3jR mY3jR, p175fm.AAnYcst aAnYcst, CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, viewGroup, (i10 & 4) != 0 ? null : mY3jR, aAnYcst, cJROrderSummaryViewModel, cJROrderedCart);
    }
}
