package net.one97.storefront.view.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CJRAppUtility;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.storefront.R;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.FragmentSfbrowseCategoryBinding;
import net.one97.storefront.ga.ShowMoreGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewDataSource;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.repositories.showmore.ShowMoreCacheDataSource;
import net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource;
import net.one97.storefront.repositories.showmore.ShowMoreRepository;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.RecentsManager;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.actions.ICategoryClickListener;
import net.one97.storefront.view.actions.ICategoryGaListener;
import net.one97.storefront.view.adapter.SFCategoryAdapter;
import net.one97.storefront.view.adapter.SFCategoryItemAdapter;
import net.one97.storefront.view.viewmodel.SFBrowseCategoryVM;
import net.one97.storefront.view.viewmodelfactory.SFBrowseCategoryVMFactory;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment;
import net.one97.storefront.widgets.component.smarticongrid.view.ScrollIndicatorView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J$\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020?H\u0002J\n\u0010A\u001a\u0004\u0018\u000101H\u0002J\b\u0010B\u001a\u00020CH\u0002J\u0012\u0010D\u001a\u00020?2\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u001a\u0010H\u001a\u00020/2\u0006\u0010I\u001a\u00020J2\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u0012\u0010K\u001a\u00020\u001e2\b\u0010L\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010M\u001a\u00020/2\b\u0010N\u001a\u0004\u0018\u00010\u001eH\u0002J\u0010\u0010O\u001a\u00020?2\u0006\u0010P\u001a\u00020\nH\u0002J\b\u0010Q\u001a\u00020?H\u0002J\n\u0010R\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010S\u001a\u00020?H\u0002J\u001c\u0010T\u001a\u00020?2\u0012\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0W0VH\u0002J\u0010\u0010X\u001a\u00020?2\u0006\u0010Y\u001a\u00020)H\u0002J\u001c\u0010Z\u001a\u00020?2\u0012\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0W0VH\u0002J\b\u0010[\u001a\u00020?H\u0002J\u0010\u0010\\\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\u001eH\u0002J\u0010\u0010^\u001a\u00020?2\u0006\u0010_\u001a\u00020/H\u0002J\b\u0010`\u001a\u00020?H\u0002J\u0010\u0010a\u001a\u00020?2\u0006\u0010b\u001a\u00020/H\u0002J\u0018\u0010c\u001a\u00020?2\u0006\u0010d\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\nH\u0016J\u0018\u0010f\u001a\u00020?2\u0006\u0010d\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\nH\u0002J\u0018\u0010g\u001a\u00020?2\u0006\u0010h\u001a\u00020#2\u0006\u0010e\u001a\u00020\nH\u0016J\b\u0010i\u001a\u00020?H\u0002J\b\u0010j\u001a\u00020/H\u0002J\u0010\u0010k\u001a\u00020?2\u0006\u0010l\u001a\u00020mH\u0016J\b\u0010n\u001a\u00020\u0001H\u0016J\b\u0010o\u001a\u00020\u001eH\u0016J\u0010\u0010p\u001a\u00020?2\u0006\u0010L\u001a\u00020\u001eH\u0016J\u0010\u0010q\u001a\u00020?2\u0006\u0010r\u001a\u00020/H\u0016J\b\u0010s\u001a\u00020?H\u0016J\b\u0010t\u001a\u00020?H\u0016J\b\u0010u\u001a\u00020?H\u0016J\b\u0010v\u001a\u00020?H\u0016J\n\u0010w\u001a\u0004\u0018\u00010xH\u0016J\b\u0010y\u001a\u00020?H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R6\u0010 \u001a*\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!j\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"`$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u001e0&j\b\u0012\u0004\u0012\u00020\u001e`'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0010\u001a\u0004\b3\u00104R\u0010\u0010G\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lnet/one97/storefront/view/fragment/SFBrowseCategoryFragment;", "Landroidx/fragment/app/Fragment;", "Lnet/one97/storefront/view/actions/ICategoryClickListener;", "Lnet/one97/storefront/view/actions/ICategoryGaListener;", "Lnet/one97/paytm/common/entity/home/ITabFragment;", "<init>", "()V", "binding", "Lnet/one97/storefront/databinding/FragmentSfbrowseCategoryBinding;", "INITIAL_POSITION", "", "viewModel", "Lnet/one97/storefront/view/viewmodel/SFBrowseCategoryVM;", "getViewModel", "()Lnet/one97/storefront/view/viewmodel/SFBrowseCategoryVM;", "viewModel$delegate", "Lkotlin/Lazy;", "categoryAdapter", "Lnet/one97/storefront/view/adapter/SFCategoryAdapter;", "getCategoryAdapter", "()Lnet/one97/storefront/view/adapter/SFCategoryAdapter;", "setCategoryAdapter", "(Lnet/one97/storefront/view/adapter/SFCategoryAdapter;)V", "categoryItemAdapter", "Lnet/one97/storefront/view/adapter/SFCategoryItemAdapter;", "getCategoryItemAdapter", "()Lnet/one97/storefront/view/adapter/SFCategoryItemAdapter;", "setCategoryItemAdapter", "(Lnet/one97/storefront/view/adapter/SFCategoryItemAdapter;)V", "KEY_URL", "", "KEY_CATEGORY", "categoriesMap", "Ljava/util/HashMap;", "", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/HashMap;", "categoriesList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "networkRequestType", "Lnet/one97/storefront/network/RequestType;", "gaHandler", "Lnet/one97/storefront/ga/ShowMoreGAHandler;", "mSavedLanguage", "mCurrentLanguage", "isDarkModeEnable", "", "sfManagerService", "Lnet/one97/storefront/client/SFContainer;", "showMoreCallMade", "getShowMoreCallMade", "()Z", "showMoreCallMade$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "taskOfOnCreateView", "", "updateTabbedUI", "getShowMoreSFContainer", "getShowMoreObserver", "Lnet/one97/storefront/client/SFDataObserver;", "showScrollIndicator", "scrollIndicatorView", "Lnet/one97/storefront/widgets/component/smarticongrid/view/ScrollIndicatorView;", "previousScrollIndicatorView", "addOrUpdateIndicatorView", "scrollIndicatorContainer", "Landroid/widget/LinearLayout;", "getShowMoreUrl", "url", "isValidUrl", "str", "setStatusBarColor", "color", "saveLanguageInShowMore", "getSavedLanguageInShowMore", "initUI", "handleResponse", "responseData", "Lnet/one97/storefront/network/Resource;", "", "handleFailureResponse", "requestType", "handleSuccessResponse", "getIntentData", "getSFBrowserUrl", "deeplinkUrl", "showHideNoNetworkLayout", "showNNLayout", "updateUIForNoInternetForDarkType", "showHideProgressBar", "showProgressBar", "onCategoryClick", "category", "position", "sendGAForCategoryClick", "fireImpression", SFConstants.VIEW, "hitShowMoreApi", "isBottomTabFragment", "onAttach", "context", "Landroid/content/Context;", "getFragment", "getStorefrontUIType", "onDeeplink", "onForeGround", "isCurrentFragment", "onHomeSettle", "onTabReSelected", "onTabSelected", "onTabUnselected", "onRVScroll", "Landroidx/recyclerview/widget/RecyclerView;", "setScreenUiAsDarkType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFBrowseCategoryFragment extends Fragment implements ICategoryClickListener, ICategoryGaListener, ITabFragment {
    public static final int $stable = 8;
    private int INITIAL_POSITION;
    private final String KEY_CATEGORY;
    private final String KEY_URL;
    private FragmentSfbrowseCategoryBinding binding;
    private final ArrayList<String> categoriesList;
    private final HashMap<String, List<View>> categoriesMap;
    public SFCategoryAdapter categoryAdapter;
    public SFCategoryItemAdapter categoryItemAdapter;
    private ShowMoreGAHandler gaHandler;
    private boolean isDarkModeEnable;
    private String mCurrentLanguage;
    private String mSavedLanguage;
    private RequestType networkRequestType;
    private ScrollIndicatorView previousScrollIndicatorView;
    private SFContainer sfManagerService;

    /* JADX INFO: renamed from: showMoreCallMade$delegate, reason: from kotlin metadata */
    private final Lazy showMoreCallMade;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public SFBrowseCategoryFragment() {
        Function0 function0 = new Function0() { // from class: net.one97.storefront.view.fragment.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFBrowseCategoryFragment.viewModel_delegate$lambda$0(this.njNibPNp);
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VaiTyLF>() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final VaiTyLF invoke() {
                return (VaiTyLF) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(SFBrowseCategoryVM.class), new Function0<PNhZ1c>() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final PNhZ1c invoke() {
                return BgOcqi.eLbhX59K(lazy).getViewModelStore();
            }
        }, new Function0<giothpj5.MY3jR>() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final giothpj5.MY3jR invoke() {
                giothpj5.MY3jR mY3jR;
                Function0 function3 = function2;
                if (function3 != null && (mY3jR = (giothpj5.MY3jR) function3.invoke()) != null) {
                    return mY3jR;
                }
                VaiTyLF vaiTyLFELbhX59K = BgOcqi.eLbhX59K(lazy);
                androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
                return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
            }
        }, function0);
        this.KEY_URL = "url";
        this.KEY_CATEGORY = "category";
        this.categoriesMap = new HashMap<>();
        this.categoriesList = new ArrayList<>();
        this.gaHandler = new ShowMoreGAHandler();
        this.mCurrentLanguage = "";
        this.showMoreCallMade = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SFBrowseCategoryFragment.showMoreCallMade_delegate$lambda$1(this.njNibPNp));
            }
        });
    }

    private final boolean addOrUpdateIndicatorView(LinearLayout scrollIndicatorContainer, ScrollIndicatorView scrollIndicatorView) {
        if (scrollIndicatorView == null) {
            this.previousScrollIndicatorView = null;
            scrollIndicatorContainer.setVisibility(8);
            return false;
        }
        scrollIndicatorContainer.setVisibility(0);
        if (this.previousScrollIndicatorView == null) {
            this.previousScrollIndicatorView = scrollIndicatorView;
            scrollIndicatorContainer.addView(scrollIndicatorView.getView());
        }
        ScrollIndicatorView scrollIndicatorView2 = this.previousScrollIndicatorView;
        if (scrollIndicatorView2 == null) {
            return true;
        }
        scrollIndicatorView2.updateWidget(scrollIndicatorView);
        return true;
    }

    private final void getIntentData() {
        String string;
        String sFBrowserUrl;
        String stringExtra;
        String sFBrowserUrl2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String gTMUrl = SFArtifact.getInstance().getCommunicationListener().getGTMUrl(SFConstants.KEY_CATEGORY_SHOW_MORE_URL);
            if (activity.getIntent().hasExtra(this.KEY_URL) && (stringExtra = activity.getIntent().getStringExtra(this.KEY_URL)) != null && (sFBrowserUrl2 = getSFBrowserUrl(stringExtra)) != null && sFBrowserUrl2.length() != 0) {
                gTMUrl = sFBrowserUrl2;
            }
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("deeplink")) != null && (sFBrowserUrl = getSFBrowserUrl(string)) != null && sFBrowserUrl.length() != 0) {
                gTMUrl = sFBrowserUrl;
            }
            getViewModel().setShowMoreUrl(getShowMoreUrl(gTMUrl));
        }
    }

    private final String getSavedLanguageInShowMore() {
        FragmentActivity activity = getActivity();
        C6.AAnYcst aAnYcstOsx7Pl0E = activity != null ? C6.AAnYcst.aXYSYCVY.osx7Pl0E(activity, CJRCommonNetworkCall.VerticalId.HOME) : null;
        if (aAnYcstOsx7Pl0E != null) {
            return aAnYcstOsx7Pl0E.bsO5Vo(SFConstants.SHOW_MORE_SAVED_LANGUAGE, "", false);
        }
        return null;
    }

    private final boolean getShowMoreCallMade() {
        return ((Boolean) this.showMoreCallMade.getValue()).booleanValue();
    }

    private final SFDataObserver getShowMoreObserver() {
        return new SFDataObserver() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment.getShowMoreObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public boolean isAutoRenderEnabled() {
                return false;
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                SFBrowseCategoryFragment sFBrowseCategoryFragment = SFBrowseCategoryFragment.this;
                IWidgetProvider iWidgetProvider = data.getSfWidgets().get(113);
                SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget(SFBrowseCategoryFragment.this.getActivity(), SFBrowseCategoryFragment.this.gaHandler) : null;
                sFBrowseCategoryFragment.showScrollIndicator(widget instanceof ScrollIndicatorView ? (ScrollIndicatorView) widget : null);
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationFailure(RequestType requestType, Throwable error) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                super.onSanitizationFailure(requestType, error);
                SFBrowseCategoryFragment.this.handleFailureResponse(requestType);
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationSuccess(final RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                requestType.name();
                super.onSanitizationSuccess(requestType, data);
                SFBrowseCategoryFragment.this.gaHandler.setIgaEnableListener(new IGAEnableListener() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$getShowMoreObserver$1$onSanitizationSuccess$1
                    @Override // net.one97.storefront.listeners.IGAEnableListener
                    public boolean isGAEnabled() {
                        return Intrinsics.areEqual(requestType.name(), "REFRESH");
                    }
                });
                data.setGaListener(SFBrowseCategoryFragment.this.gaHandler);
                SFBrowseCategoryFragment.this.getViewModel().setFromCache(data.getDataSource() != HomeUtils.INSTANCE.getDATA_SOURCE_NETWORK());
                SFBrowseCategoryFragment.this.getViewModel().setPromoNameAndContainerInstanceId(data);
                SFBrowseCategoryFragment.this.getViewModel().postSuccessfulResponse(data, requestType);
            }
        };
    }

    private final SFContainer getShowMoreSFContainer() {
        if (!isAdded() || this.binding == null) {
            return null;
        }
        if (this.categoryItemAdapter == null) {
            return null;
        }
        SFContainer companion = SFManager.INSTANCE.getInstance(this, new SFContainerModel(getViewModel().getShowMoreUrl(), SFConstants.GTM_SCREEN_NAME_SHOW_MORE, CJRCommonNetworkCall.VerticalId.HOME, (SFUtils.BannerOrientation) null, 1008, new VRequestModel(null, false, null), 8, (DefaultConstructorMarker) null));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        RecyclerView rvCategoryItems = fragmentSfbrowseCategoryBinding.rvCategoryItems;
        Intrinsics.checkNotNullExpressionValue(rvCategoryItems, "rvCategoryItems");
        SFContainer sFContainerAttachObserver$default = SFContainer.DefaultImpls.attachObserver$default(companion.setLifecycleComponents(new SFLifeCycleDataModel(this, rvCategoryItems, getCategoryItemAdapter(), this.gaHandler, (CustomAction) null, (IGAEnableListener) null, 48, (DefaultConstructorMarker) null)), getShowMoreObserver(), false, 2, null);
        this.sfManagerService = sFContainerAttachObserver$default;
        if (sFContainerAttachObserver$default != null) {
            return sFContainerAttachObserver$default;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
        return null;
    }

    private final String getShowMoreUrl(String url) {
        if (!isValidUrl(url)) {
            return url == null ? "" : url;
        }
        Intrinsics.checkNotNull(url);
        String str = url + p497q7.Bv3FS.eLbhX59K(requireContext(), false);
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SFBrowseCategoryVM getViewModel() {
        return (SFBrowseCategoryVM) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailureResponse(RequestType requestType) {
        if (this.binding == null) {
            return;
        }
        if (requestType == RequestType.REFRESH || !p497q7.Lx1jI.eGN7m5(getActivity())) {
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
            if (fragmentSfbrowseCategoryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding = null;
            }
            fragmentSfbrowseCategoryBinding.topBar.setVisibility(8);
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
            if (fragmentSfbrowseCategoryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding3 = null;
            }
            fragmentSfbrowseCategoryBinding3.rvCategory.setVisibility(8);
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
            if (fragmentSfbrowseCategoryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding4;
            }
            fragmentSfbrowseCategoryBinding2.rvCategoryItems.setVisibility(8);
            showHideProgressBar(false);
            showHideNoNetworkLayout(true);
        }
    }

    private final void handleResponse(Resource<List<View>> responseData) {
        if (responseData.getStatus() == Status.FAIL) {
            RequestType requestType = responseData.getRequestType();
            Intrinsics.checkNotNullExpressionValue(requestType, "getRequestType(...)");
            handleFailureResponse(requestType);
        } else if (responseData.getStatus() == Status.SUCCESS) {
            handleSuccessResponse(responseData);
        }
    }

    private final void handleSuccessResponse(Resource<List<View>> responseData) {
        List<View> arrayList;
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null || this.categoryAdapter == null || this.categoryItemAdapter == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        fragmentSfbrowseCategoryBinding.topBar.setVisibility(0);
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
        if (fragmentSfbrowseCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding3 = null;
        }
        fragmentSfbrowseCategoryBinding3.rvCategory.setVisibility(0);
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
        if (fragmentSfbrowseCategoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding4;
        }
        fragmentSfbrowseCategoryBinding2.rvCategoryItems.setVisibility(0);
        this.categoriesList.clear();
        this.categoriesMap.clear();
        int size = responseData.getData().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (responseData.getData().get(i10).getmViewTag() != null) {
                HashMap<String, List<View>> map = this.categoriesMap;
                String str = responseData.getData().get(i10).getmViewTag();
                Intrinsics.checkNotNullExpressionValue(str, "getmViewTag(...)");
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (map.get(lowerCase) == null) {
                    arrayList = new ArrayList<>();
                    this.categoriesList.add(responseData.getData().get(i10).getmViewTag());
                } else {
                    HashMap<String, List<View>> map2 = this.categoriesMap;
                    String str2 = responseData.getData().get(i10).getmViewTag();
                    Intrinsics.checkNotNullExpressionValue(str2, "getmViewTag(...)");
                    String lowerCase2 = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    arrayList = map2.get(lowerCase2);
                }
                List<View> list = arrayList;
                if (list != null) {
                    list.add(responseData.getData().get(i10));
                    HashMap<String, List<View>> map3 = this.categoriesMap;
                    String str3 = responseData.getData().get(i10).getmViewTag();
                    Intrinsics.checkNotNullExpressionValue(str3, "getmViewTag(...)");
                    String lowerCase3 = str3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    map3.put(lowerCase3, list);
                }
            }
        }
        getCategoryAdapter().updateList(this.categoriesList);
        showHideProgressBar(false);
        showHideNoNetworkLayout(false);
        if (this.INITIAL_POSITION < 0 || this.categoriesList.size() <= this.INITIAL_POSITION) {
            return;
        }
        getCategoryAdapter().updateSelectedPosition(this.INITIAL_POSITION);
        getCategoryAdapter().updateList(this.categoriesList);
        HashMap<String, List<View>> map4 = this.categoriesMap;
        String str4 = this.categoriesList.get(this.INITIAL_POSITION);
        Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
        Locale locale2 = Locale.ROOT;
        String lowerCase4 = str4.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        if (map4.get(lowerCase4) == null) {
            getCategoryItemAdapter().updateList(new ArrayList<>());
            return;
        }
        SFCategoryItemAdapter categoryItemAdapter = getCategoryItemAdapter();
        HashMap<String, List<View>> map5 = this.categoriesMap;
        String str5 = this.categoriesList.get(this.INITIAL_POSITION);
        Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
        String lowerCase5 = str5.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        List<View> list2 = map5.get(lowerCase5);
        Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
        categoryItemAdapter.updateList((ArrayList) list2);
    }

    private final void hitShowMoreApi() {
        ISFCommunicationListener communicationListener;
        showHideProgressBar(true);
        SFContainer showMoreSFContainer = getShowMoreSFContainer();
        if (showMoreSFContainer != null) {
            getViewModel().setSFContainer(showMoreSFContainer);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getViewModel().getResponseLiveData().observe(activity, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.storefront.view.fragment.PGzD6265
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    SFBrowseCategoryFragment.hitShowMoreApi$lambda$21$lambda$20(this.njNibPNp, (Resource) obj);
                }
            });
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) {
            return;
        }
        communicationListener.sendOpenScreenWithDeviceInfo(SFConstants.GTM_SCREEN_NAME_SHOW_MORE, "", getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hitShowMoreApi$lambda$21$lambda$20(SFBrowseCategoryFragment sFBrowseCategoryFragment, Resource response) {
        Intrinsics.checkNotNullParameter(response, "response");
        sFBrowseCategoryFragment.handleResponse(response);
    }

    private final void initUI() {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        ((TextView) fragmentSfbrowseCategoryBinding.getRoot().findViewById(R.id.retryNetwork)).setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.fragment.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                SFBrowseCategoryFragment.initUI$lambda$5(this.njNibPNp, view);
            }
        });
        setCategoryAdapter(new SFCategoryAdapter(this, this, this.isDarkModeEnable));
        setCategoryItemAdapter(new SFCategoryItemAdapter());
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
        if (fragmentSfbrowseCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding3 = null;
        }
        RecyclerView recyclerView = fragmentSfbrowseCategoryBinding3.rvCategory;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            recyclerView.setAdapter(getCategoryAdapter());
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
        if (fragmentSfbrowseCategoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding4 = null;
        }
        RecyclerView recyclerView2 = fragmentSfbrowseCategoryBinding4.rvCategoryItems;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getCategoryItemAdapter());
            recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding5 = this.binding;
        if (fragmentSfbrowseCategoryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding5 = null;
        }
        ((TextView) fragmentSfbrowseCategoryBinding5.getRoot().findViewById(R.id.txv_search_paytm)).setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.fragment.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                SFBrowseCategoryFragment.initUI$lambda$10(this.njNibPNp, view);
            }
        });
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding6 = this.binding;
        if (fragmentSfbrowseCategoryBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding6;
        }
        ((ImageView) fragmentSfbrowseCategoryBinding2.getRoot().findViewById(R.id.crossBtn)).setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.fragment.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                SFBrowseCategoryFragment.initUI$lambda$11(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$10(SFBrowseCategoryFragment sFBrowseCategoryFragment, android.view.View view) {
        Class<? extends Activity> searchActivity = SFArtifact.getInstance().getCommunicationListener().getSearchActivity();
        if (searchActivity != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(sFBrowseCategoryFragment.getActivity(), "", "search_clicked", SFConstants.PAYTM_MORE, "", "/", SFConstants.VERTICAL_NAME_SMART_CATEGORY);
            Intent intent = new Intent(sFBrowseCategoryFragment.getActivity(), searchActivity);
            intent.putExtra("from", SFConstants.PAYTM_MORE);
            sFBrowseCategoryFragment.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$11(SFBrowseCategoryFragment sFBrowseCategoryFragment, android.view.View view) {
        FragmentActivity activity = sFBrowseCategoryFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$5(SFBrowseCategoryFragment sFBrowseCategoryFragment, android.view.View view) {
        if (CJRAppUtility.isNetworkAvailable(sFBrowseCategoryFragment.getActivity())) {
            sFBrowseCategoryFragment.getViewModel().hitAPI();
        }
    }

    private final boolean isBottomTabFragment() {
        Bundle arguments;
        return getArguments() != null && ((arguments = getArguments()) == null || arguments.getInt(SFConstants.HOME_FRAGMENT_POSITION, -1) != -1);
    }

    private final boolean isValidUrl(String str) {
        return str != null && str.length() > 0 && StringsKt.startsWith$default(str, "https", false, 2, (Object) null);
    }

    private final void saveLanguageInShowMore() {
        FragmentActivity activity = getActivity();
        C6.AAnYcst aAnYcstOsx7Pl0E = activity != null ? C6.AAnYcst.aXYSYCVY.osx7Pl0E(activity, CJRCommonNetworkCall.VerticalId.HOME) : null;
        if (aAnYcstOsx7Pl0E != null) {
            aAnYcstOsx7Pl0E.wtGiK9b(SFConstants.SHOW_MORE_SAVED_LANGUAGE, p497q7.BgOcqi.eLbhX59K(getActivity()), false);
        }
    }

    private final void sendGAForCategoryClick(String category, int position) {
        ISFCommunicationListener communicationListener;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", SFConstants.GTM_KEY_SHOW_MORE_CLICKED);
        map.put("event_action", category);
        map.put("event_label", Integer.valueOf(position));
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) {
            return;
        }
        communicationListener.sendCustomEventWithMap("custom_event", map, requireContext());
    }

    private final void setScreenUiAsDarkType() {
        Context context;
        if (this.binding == null || (context = getContext()) == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        ConstraintLayout constraintLayout = fragmentSfbrowseCategoryBinding.clRoot;
        int i10 = R.color.widget_bg_color_dark;
        constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = this.binding;
        if (fragmentSfbrowseCategoryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding2 = null;
        }
        fragmentSfbrowseCategoryBinding2.rvCategoryItems.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
        if (fragmentSfbrowseCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding3 = null;
        }
        fragmentSfbrowseCategoryBinding3.rvCategory.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.sf_color_dark_background_offset_strong));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
        if (fragmentSfbrowseCategoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding4 = null;
        }
        fragmentSfbrowseCategoryBinding4.topBar.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding5 = this.binding;
        if (fragmentSfbrowseCategoryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding5 = null;
        }
        ImageView imageView = (ImageView) fragmentSfbrowseCategoryBinding5.getRoot().findViewById(R.id.crossBtn);
        int i11 = R.color.subtitle_color_dark;
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11), PorterDuff.Mode.SRC_IN);
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding6 = this.binding;
        if (fragmentSfbrowseCategoryBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding6 = null;
        }
        android.view.View root = fragmentSfbrowseCategoryBinding6.getRoot();
        int i12 = R.id.txv_search_paytm;
        ((TextView) root.findViewById(i12)).setTextColor(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11)));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding7 = this.binding;
        if (fragmentSfbrowseCategoryBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding7 = null;
        }
        fragmentSfbrowseCategoryBinding7.getRoot().findViewById(R.id.view).setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.widget_border_color_dark));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding8 = this.binding;
        if (fragmentSfbrowseCategoryBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding8 = null;
        }
        Drawable background = ((TextView) fragmentSfbrowseCategoryBinding8.getRoot().findViewById(i12)).getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10)));
            gradientDrawable.setStroke(2, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.sf_color_dark_border_neutral_strong));
        }
    }

    private final void setStatusBarColor(int color) {
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            window.setSoftInputMode(16);
            android.view.View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            window.addFlags(Integer.MIN_VALUE);
            decorView.setSystemUiVisibility(8192);
            window.setStatusBarColor(color);
        }
    }

    private final void showHideNoNetworkLayout(boolean showNNLayout) {
        int i10;
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return;
        }
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) fragmentSfbrowseCategoryBinding.getRoot().findViewById(R.id.sfNoNetwork);
        if (showNNLayout) {
            if (this.isDarkModeEnable) {
                updateUIForNoInternetForDarkType();
            }
            i10 = 0;
        } else {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
    }

    private final void showHideProgressBar(boolean showProgressBar) {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding != null) {
            if (fragmentSfbrowseCategoryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding = null;
            }
            fragmentSfbrowseCategoryBinding.progressLottie.setVisibility(showProgressBar ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showMoreCallMade_delegate$lambda$1(SFBrowseCategoryFragment sFBrowseCategoryFragment) {
        sFBrowseCategoryFragment.hitShowMoreApi();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showScrollIndicator(ScrollIndicatorView scrollIndicatorView) {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        final LinearLayout scrollIndicatorContainer = fragmentSfbrowseCategoryBinding.scrollIndicatorContainer;
        Intrinsics.checkNotNullExpressionValue(scrollIndicatorContainer, "scrollIndicatorContainer");
        if (addOrUpdateIndicatorView(scrollIndicatorContainer, scrollIndicatorView)) {
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
            if (fragmentSfbrowseCategoryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding3;
            }
            fragmentSfbrowseCategoryBinding2.rvCategoryItems.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$showScrollIndicator$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    if (dy > 0) {
                        scrollIndicatorContainer.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void taskOfOnCreateView() {
        isBottomTabFragment();
        setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), R.color.sf_new_white));
        this.isDarkModeEnable = false;
        initUI();
        if (isBottomTabFragment()) {
            updateTabbedUI();
        }
        this.mSavedLanguage = getSavedLanguageInShowMore();
        this.mCurrentLanguage = p497q7.BgOcqi.eLbhX59K(requireContext());
        String str = this.mSavedLanguage;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.mSavedLanguage, this.mCurrentLanguage)) {
            RecentsManager.INSTANCE.flushRecentsOnLanguageChange();
            saveLanguageInShowMore();
        }
        String str2 = this.mSavedLanguage;
        if (str2 == null || str2.length() == 0) {
            saveLanguageInShowMore();
        }
        getIntentData();
        if (!isBottomTabFragment()) {
            hitShowMoreApi();
        }
        if (this.isDarkModeEnable) {
            setScreenUiAsDarkType();
        }
    }

    private final void updateTabbedUI() {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        ImageView imageView = (ImageView) fragmentSfbrowseCategoryBinding.getRoot().findViewById(R.id.crossBtn);
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
        if (fragmentSfbrowseCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding3 = null;
        }
        android.view.View viewFindViewById = fragmentSfbrowseCategoryBinding3.getRoot().findViewById(R.id.headerView);
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
        if (fragmentSfbrowseCategoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding4;
        }
        TextView textView = (TextView) fragmentSfbrowseCategoryBinding2.getRoot().findViewById(R.id.txv_search_paytm);
        imageView.setVisibility(8);
        viewFindViewById.setVisibility(0);
        ViewParent parent = textView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(constraintLayout);
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(15);
        int iOsx7Pl0E2 = Build.VERSION.SDK_INT < 35 ? p497q7.LNd998w.osx7Pl0E(47) : p497q7.LNd998w.osx7Pl0E(0);
        rfq3aa8.oyaOvpOs(textView.getId(), 6, 0, 6, iOsx7Pl0E);
        rfq3aa8.oyaOvpOs(textView.getId(), 7, 0, 7, iOsx7Pl0E);
        rfq3aa8.oyaOvpOs(textView.getId(), 3, 0, 3, iOsx7Pl0E2);
        rfq3aa8.rjljd6i(constraintLayout);
    }

    private final void updateUIForNoInternetForDarkType() {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return;
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        TextView textView = (TextView) fragmentSfbrowseCategoryBinding.getRoot().findViewById(R.id.no_network_title);
        Context contextRequireContext = requireContext();
        int i10 = R.color.title_color_dark;
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, i10));
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
        if (fragmentSfbrowseCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding3 = null;
        }
        ((TextView) fragmentSfbrowseCategoryBinding3.getRoot().findViewById(R.id.no_network_msg)).setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
        Context context = getContext();
        if (context != null) {
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
            if (fragmentSfbrowseCategoryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding4 = null;
            }
            ((ImageView) fragmentSfbrowseCategoryBinding4.getRoot().findViewById(R.id.no_network_img)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_no_internet_dark));
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding5 = this.binding;
            if (fragmentSfbrowseCategoryBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding5;
            }
            TextView textView2 = (TextView) fragmentSfbrowseCategoryBinding2.getRoot().findViewById(R.id.retryNetwork);
            int i11 = R.color.cta_color_dark;
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
            Drawable background = textView2.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(R.dimen.dimen_1dp), fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
            textView2.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KpPYc30.RFQ3AA8 viewModel_delegate$lambda$0(SFBrowseCategoryFragment sFBrowseCategoryFragment) {
        RecentsManager recentsManager = RecentsManager.INSTANCE;
        Context contextRequireContext = sFBrowseCategoryFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = sFBrowseCategoryFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        ShowMoreCacheDataSource showMoreCacheDataSource = new ShowMoreCacheDataSource(contextRequireContext2);
        Context contextRequireContext3 = sFBrowseCategoryFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        ShowMoreRepository showMoreRepository = new ShowMoreRepository(contextRequireContext, showMoreCacheDataSource, new ShowMoreNetworkDataSource(contextRequireContext3));
        Context applicationContext = sFBrowseCategoryFragment.requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return new SFBrowseCategoryVMFactory(recentsManager, showMoreRepository, (Application) applicationContext);
    }

    @Override // net.one97.storefront.view.actions.ICategoryGaListener
    public void fireImpression(View view, int position) {
        ViewDataSource viewDataSource;
        Intrinsics.checkNotNullParameter(view, "view");
        if (getViewModel().getIsFromCache()) {
            return;
        }
        SFSmartIconFragment.Companion companion = SFSmartIconFragment.INSTANCE;
        ArrayList arrayList = (ArrayList) view.getItems();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        List<ViewDataSource> dataSources = view.getDataSources();
        SFSmartIconFragment.Companion.sendImpressionEvent$default(companion, arrayList, contextRequireContext, (dataSources == null || (viewDataSource = (ViewDataSource) CollectionsKt.getOrNull(dataSources, 0)) == null) ? null : viewDataSource.getContainerInstanceId(), SFConstants.SMART_ICON_LIST_MORE, position, null, 32, null);
    }

    public final SFCategoryAdapter getCategoryAdapter() {
        SFCategoryAdapter sFCategoryAdapter = this.categoryAdapter;
        if (sFCategoryAdapter != null) {
            return sFCategoryAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
        return null;
    }

    public final SFCategoryItemAdapter getCategoryItemAdapter() {
        SFCategoryItemAdapter sFCategoryItemAdapter = this.categoryItemAdapter;
        if (sFCategoryItemAdapter != null) {
            return sFCategoryItemAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("categoryItemAdapter");
        return null;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public String getStorefrontUIType() {
        return "v2";
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context baseContext = SFArtifact.getInstance().getCommunicationListener().getBaseContext(context);
        if (baseContext != null) {
            super.onAttach(baseContext);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        return ITabFragment.DefaultImpls.onBackPressed(this);
    }

    @Override // net.one97.storefront.view.actions.ICategoryClickListener
    public void onCategoryClick(String category, int position) {
        Intrinsics.checkNotNullParameter(category, "category");
        if (this.categoryAdapter == null || this.categoryItemAdapter == null) {
            return;
        }
        getCategoryAdapter().updateSelectedPosition(position);
        SFCategoryItemAdapter categoryItemAdapter = getCategoryItemAdapter();
        HashMap<String, List<View>> map = this.categoriesMap;
        String lowerCase = category.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ArrayList<View> arrayList = (ArrayList) map.get(lowerCase);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        categoryItemAdapter.updateList(arrayList);
        sendGAForCategoryClick(category, position + 1);
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isBottomTabFragment()) {
            vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), R.layout.fragment_secondary_bnv, container, false);
        } else {
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBindingInflate = FragmentSfbrowseCategoryBinding.inflate(inflater, container, false);
            this.binding = fragmentSfbrowseCategoryBindingInflate;
            vI3TfJlkOZ7qYn = fragmentSfbrowseCategoryBindingInflate;
            if (fragmentSfbrowseCategoryBindingInflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vI3TfJlkOZ7qYn = null;
            }
        }
        if (!isBottomTabFragment()) {
            taskOfOnCreateView();
        }
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding != null && Build.VERSION.SDK_INT < 35) {
            if (fragmentSfbrowseCategoryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding = null;
            }
            RecyclerView recyclerView = fragmentSfbrowseCategoryBinding.rvCategory;
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = this.binding;
            if (fragmentSfbrowseCategoryBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding2 = null;
            }
            int paddingLeft = fragmentSfbrowseCategoryBinding2.rvCategory.getPaddingLeft();
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
            if (fragmentSfbrowseCategoryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding3 = null;
            }
            int paddingTop = fragmentSfbrowseCategoryBinding3.rvCategory.getPaddingTop();
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding4 = this.binding;
            if (fragmentSfbrowseCategoryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding4 = null;
            }
            recyclerView.setPadding(paddingLeft, paddingTop, fragmentSfbrowseCategoryBinding4.rvCategory.getPaddingRight(), 0);
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding5 = this.binding;
            if (fragmentSfbrowseCategoryBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding5 = null;
            }
            RecyclerView recyclerView2 = fragmentSfbrowseCategoryBinding5.rvCategoryItems;
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding6 = this.binding;
            if (fragmentSfbrowseCategoryBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding6 = null;
            }
            int paddingLeft2 = fragmentSfbrowseCategoryBinding6.rvCategory.getPaddingLeft();
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding7 = this.binding;
            if (fragmentSfbrowseCategoryBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding7 = null;
            }
            int paddingTop2 = fragmentSfbrowseCategoryBinding7.rvCategory.getPaddingTop();
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding8 = this.binding;
            if (fragmentSfbrowseCategoryBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding8 = null;
            }
            recyclerView2.setPadding(paddingLeft2, paddingTop2, fragmentSfbrowseCategoryBinding8.rvCategory.getPaddingRight(), 0);
        } else if (fragmentSfbrowseCategoryBinding != null) {
            if (fragmentSfbrowseCategoryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding = null;
            }
            fragmentSfbrowseCategoryBinding.actionBarTransparentOverlay.setVisibility(0);
        }
        android.view.View root = vI3TfJlkOZ7qYn != null ? vI3TfJlkOZ7qYn.getRoot() : null;
        Intrinsics.checkNotNull(root);
        return root;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onHomeSettle() {
        ViewStub viewStub;
        android.view.View view = getView();
        if (view == null || (viewStub = (ViewStub) view.findViewById(R.id.fragmentViewStuBNV)) == null) {
            return;
        }
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.fragment.SFBrowseCategoryFragment$onHomeSettle$1$1
            @Override // android.view.ViewStub.OnInflateListener
            public void onInflate(ViewStub stub, android.view.View inflated) {
                SFBrowseCategoryFragment sFBrowseCategoryFragment = this.this$0;
                Intrinsics.checkNotNull(inflated);
                androidx.databinding.VI3TfJlk vI3TfJlkEszJ2B0a = androidx.databinding.W7Cnq5.eszJ2B0a(inflated);
                Intrinsics.checkNotNull(vI3TfJlkEszJ2B0a);
                sFBrowseCategoryFragment.binding = (FragmentSfbrowseCategoryBinding) vI3TfJlkEszJ2B0a;
                this.this$0.taskOfOnCreateView();
            }
        });
        viewStub.inflate();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding == null) {
            return null;
        }
        if (fragmentSfbrowseCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfbrowseCategoryBinding = null;
        }
        return fragmentSfbrowseCategoryBinding.rvCategory;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabReSelected() {
        FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding = this.binding;
        if (fragmentSfbrowseCategoryBinding != null) {
            FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding2 = null;
            if (fragmentSfbrowseCategoryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfbrowseCategoryBinding = null;
            }
            if (fragmentSfbrowseCategoryBinding.rvCategoryItems.computeVerticalScrollOffset() > 0) {
                FragmentSfbrowseCategoryBinding fragmentSfbrowseCategoryBinding3 = this.binding;
                if (fragmentSfbrowseCategoryBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSfbrowseCategoryBinding2 = fragmentSfbrowseCategoryBinding3;
                }
                fragmentSfbrowseCategoryBinding2.rvCategoryItems.smoothScrollToPosition(0);
            }
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabSelected() {
        if (this.binding != null) {
            getShowMoreCallMade();
        }
    }

    public final void setCategoryAdapter(SFCategoryAdapter sFCategoryAdapter) {
        Intrinsics.checkNotNullParameter(sFCategoryAdapter, "<set-?>");
        this.categoryAdapter = sFCategoryAdapter;
    }

    public final void setCategoryItemAdapter(SFCategoryItemAdapter sFCategoryItemAdapter) {
        Intrinsics.checkNotNullParameter(sFCategoryItemAdapter, "<set-?>");
        this.categoryItemAdapter = sFCategoryItemAdapter;
    }

    private final String getSFBrowserUrl(String deeplinkUrl) {
        Uri uri;
        String str;
        String queryParameter;
        if (TextUtils.isEmpty(deeplinkUrl) || (uri = Uri.parse(deeplinkUrl)) == null || (queryParameter = uri.getQueryParameter((str = SMGb.oUEDW))) == null || queryParameter.length() <= 0) {
            return "";
        }
        uri.getQueryParameter(str);
        String queryParameter2 = uri.getQueryParameter(str);
        if (queryParameter2 == null) {
            return "";
        }
        return queryParameter2;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public Fragment getFragment() {
        return this;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabUnselected() {
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onForeGround(boolean isCurrentFragment) {
    }
}
