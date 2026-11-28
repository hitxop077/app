package net.one97.storefront.sfpopuplanding.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFUIType;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.NetworkUtils;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.FragmentSfPopupLandingBinding;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.sfpopuplanding.adapter.PopupPagerAdapter;
import net.one97.storefront.sfpopuplanding.viewmodel.SFPopupLandingViewModel;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.customviews.SFCustomPager;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0001|B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u00106\u001a\u00020.2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020>H\u0002J\n\u0010?\u001a\u0004\u0018\u00010@H\u0014J\n\u0010A\u001a\u0004\u0018\u00010BH\u0014J@\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020JH\u0002J\u001a\u0010K\u001a\u00020>2\u0006\u0010L\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010M\u001a\u00020NH\u0014J\u0016\u0010O\u001a\u00020\u00112\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\n0QH\u0002J\b\u0010R\u001a\u00020>H\u0002J\b\u0010S\u001a\u00020>H\u0002J\u0010\u0010T\u001a\u00020>2\u0006\u0010\u000b\u001a\u00020\fH\u0002J(\u0010U\u001a\u00020>2\u0006\u0010V\u001a\u00020\f2\u0016\u0010W\u001a\u0012\u0012\u0004\u0012\u00020Y0Xj\b\u0012\u0004\u0012\u00020Y`ZH\u0002J\b\u0010[\u001a\u00020>H\u0002J\u0012\u0010\\\u001a\u00020>2\b\u0010]\u001a\u0004\u0018\u00010.H\u0016J\u001e\u0010^\u001a\u00020>2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u000eJ\b\u0010a\u001a\u00020>H\u0014J\b\u0010b\u001a\u00020>H\u0014J\b\u0010c\u001a\u00020>H\u0014J\b\u0010d\u001a\u00020>H\u0014J\b\u0010e\u001a\u00020>H\u0014J\u0018\u0010f\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010g\u001a\u00020\u0011H\u0002J\b\u0010h\u001a\u00020\u0011H\u0014J\b\u0010i\u001a\u00020jH\u0014J\b\u0010k\u001a\u00020\u0011H\u0014J\b\u0010l\u001a\u00020\u0011H\u0016J\b\u0010m\u001a\u00020\u0011H\u0016J\b\u0010n\u001a\u00020\u0011H\u0014J\b\u0010o\u001a\u00020>H\u0002J+\u0010p\u001a\u00020>2\u0006\u0010q\u001a\u00020\u000e2\b\u0010r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010tJ\u0010\u0010u\u001a\u00020>2\u0006\u0010v\u001a\u00020\fH\u0002J\b\u0010w\u001a\u00020>H\u0002J\b\u0010x\u001a\u00020>H\u0002J\b\u0010y\u001a\u00020>H\u0002J\b\u0010z\u001a\u00020\u0011H\u0016J\b\u0010{\u001a\u00020\u0011H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(`)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b3\u00104¨\u0006}"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/ui/SFPopupLandingFragment;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "pagerAdapter", "Lnet/one97/storefront/sfpopuplanding/adapter/PopupPagerAdapter;", "binding", "Lnet/one97/storefront/databinding/FragmentSfPopupLandingBinding;", "sfPopupView", "Lnet/one97/storefront/modal/sfcommon/View;", "gridSize", "", "verticalName", "", "screenName", "noItemInViews", "", SFMiYa.WIDTH, "getWidth", "()I", "setWidth", "(I)V", "height", "getHeight", "setHeight", "pivotX", "", "pivotY", "storefrontUIType", "ERROR_TEXT", "error_subtitle", OAuthDataProviderImpl.IS_DARK_MODE, "()Z", "isDarkMode$delegate", "Lkotlin/Lazy;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "traceMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "scrollIndicator", "Landroid/widget/LinearLayout;", "indicatorDots", "", "Landroid/view/View;", "scrollIndicatorCurrentPage", "isManuallyUpdatingIndicator", "viewModel", "Lnet/one97/storefront/sfpopuplanding/viewmodel/SFPopupLandingViewModel;", "getViewModel", "()Lnet/one97/storefront/sfpopuplanding/viewmodel/SFPopupLandingViewModel;", "viewModel$delegate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setColors", "", "forceUIType", "Lnet/one97/storefront/client/SFUIType;", "getCustomVerticalRequestModel", "Lnet/one97/storefront/client/VRequestModel;", "createPopupAnimation", "Landroid/view/animation/AnimationSet;", "fromX", "toX", "fromY", "toY", "duration", "", "onViewCreated", SFConstants.VIEW, "getDataObserver", "Lnet/one97/storefront/client/SFDataObserver;", "isValidWidgetPresent", "rvWidgets", "", "setOnClickListener", "setData", "populatePopup", "updateItem", "index", TooltipItemAddressModel.TYPE_ITEM, "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "viewPagerListener", "onClick", "v", "fireGACustomEvent", "eventType", GAUtil.EVENT, "showLoader", "hideLoader", "showNoNetwork", "hideNoNetwork", "showErrorLayout", "updateUIForErrorAndNoInternetForDarkType", "changeIcon", "isLoaderVisible", "getRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "isCacheDelayEnabled", "isHeaderSFSupported", "onBackPressSFSupported", "isCacheEnabled", "sendCustomEventForError", "logTrace", "flowName", "itemSize", "modifiedSize", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setupScrollIndicatorWithCount", SFMiYa.EXTRA_INTENT_ITEM_COUNT, "deselectAllDots", "selectCurrentDot", "updateIndicatorDots", "isCurvyV3DesignEnabled", "isDarkModeSupported", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPopupLandingFragment extends SFBaseFragment implements View.OnClickListener {
    private FragmentSfPopupLandingBinding binding;
    private CustomAction customAction;
    private String error_subtitle;
    private int gridSize;
    private int height;
    private boolean isManuallyUpdatingIndicator;
    private PopupPagerAdapter pagerAdapter;
    private float pivotX;
    private float pivotY;
    private LinearLayout scrollIndicator;
    private int scrollIndicatorCurrentPage;
    private net.one97.storefront.modal.sfcommon.View sfPopupView;
    private int width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String verticalName = SFConstants.FOLDER_PARTIAL_LOAD;
    private String screenName = SFConstants.FOLDER_PARTIAL_LOAD;
    private boolean noItemInViews = true;
    private String storefrontUIType = "v1";
    private final String ERROR_TEXT = "!";

    /* JADX INFO: renamed from: isDarkMode$delegate, reason: from kotlin metadata */
    private final Lazy isDarkMode = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.sfpopuplanding.ui.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SFPopupLandingFragment.isDarkMode_delegate$lambda$0(this.njNibPNp));
        }
    });
    private HashMap<String, Object> traceMap = new HashMap<>();
    private List<View> indicatorDots = new ArrayList();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.sfpopuplanding.ui.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFPopupLandingFragment.viewModel_delegate$lambda$1(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/ui/SFPopupLandingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/storefront/sfpopuplanding/ui/SFPopupLandingFragment;", "deeplink", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SFPopupLandingFragment newInstance(String deeplink) {
            SFPopupLandingFragment sFPopupLandingFragment = new SFPopupLandingFragment();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", deeplink);
            sFPopupLandingFragment.setArguments(bundle);
            return sFPopupLandingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.sfpopuplanding.ui.SFPopupLandingFragment$onCreateView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"net/one97/storefront/sfpopuplanding/ui/SFPopupLandingFragment$onCreateView$1", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C27641 implements ISFContainerDataProvider {
        public C27641() {
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public HashMap<String, Integer> getBundledIconMap() {
            return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public MetaDetails getMetaDetails() {
            return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public Function0<List<View>> getPageObstructions() {
            return new Function0() { // from class: net.one97.storefront.sfpopuplanding.ui.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollectionsKt.emptyList();
                }
            };
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: getSFFlavour */
        public String getSfFlavour() {
            return ISFContainerDataProvider.DefaultImpls.getSFFlavour(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public String getStorefrontUIType() {
            return SFPopupLandingFragment.this.storefrontUIType;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public ITooltipManager getTooltipManager() {
            return new SfTooltipManager();
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public boolean isHomeExperimentEnabled() {
            return true;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmColorSupported */
        public boolean get$isDarkMode() {
            return true;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmDarkEnabled */
        public boolean get$isDark() {
            return ISFContainerDataProvider.DefaultImpls.isPaytmDarkEnabled(this);
        }
    }

    private final AnimationSet createPopupAnimation(float fromX, float toX, float fromY, float toY, float pivotX, float pivotY, long duration) {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(new ScaleAnimation(fromX, toX, fromY, toY, pivotX, pivotY));
        animationSet.setDuration(duration);
        return animationSet;
    }

    private final void deselectAllDots() {
        int i10 = 0;
        for (Object obj : this.indicatorDots) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(4);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
            layoutParams2.width = iOsx7Pl0E;
            layoutParams2.height = iOsx7Pl0E;
            view.setBackgroundResource(R.drawable.scroll_indicator_inactive);
            Context context = getContext();
            if (context != null) {
                view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SCROLL_INDICATOR_BG_COLOR, R.color.color_D8E7F7, null, this.customAction), false, 4, null)));
            }
            if (i10 > 0) {
                layoutParams2.leftMargin = iOsx7Pl0E2;
            } else {
                layoutParams2.leftMargin = 0;
            }
            view.setLayoutParams(layoutParams2);
            i10 = i11;
        }
    }

    public static /* synthetic */ void fireGACustomEvent$default(SFPopupLandingFragment sFPopupLandingFragment, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        sFPopupLandingFragment.fireGACustomEvent(str, str2);
    }

    private final SFPopupLandingViewModel getViewModel() {
        return (SFPopupLandingViewModel) this.viewModel.getValue();
    }

    private final boolean isDarkMode() {
        return ((Boolean) this.isDarkMode.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isDarkMode_delegate$lambda$0(SFPopupLandingFragment sFPopupLandingFragment) {
        return SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(sFPopupLandingFragment.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidWidgetPresent(List<? extends net.one97.storefront.modal.sfcommon.View> rvWidgets) {
        for (net.one97.storefront.modal.sfcommon.View view : rvWidgets) {
            if (getViewModel().getGridSize(view) != -1) {
                this.sfPopupView = view;
                return true;
            }
        }
        return false;
    }

    private final void logTrace(String flowName, Integer itemSize, Integer modifiedSize) {
        this.traceMap.put("event_label", flowName);
        this.traceMap.put("event_label4", Integer.valueOf(itemSize != null ? itemSize.intValue() : 0));
        if (itemSize != null && itemSize.intValue() == 0) {
            this.traceMap.put("event_label6", "item_not_found");
        }
        if (modifiedSize != null) {
            this.traceMap.put("event_label5", modifiedSize);
        }
    }

    public static /* synthetic */ void logTrace$default(SFPopupLandingFragment sFPopupLandingFragment, String str, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num2 = null;
        }
        sFPopupLandingFragment.logTrace(str, num, num2);
    }

    @JvmStatic
    public static final SFPopupLandingFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    private final void populatePopup(int gridSize) {
        int i10;
        net.one97.storefront.modal.sfcommon.View view = this.sfPopupView;
        if (view != null) {
            view.getItems().size();
            ArrayList<ArrayList<Item>> itemsListPerView = getViewModel().getItemsListPerView(view, gridSize);
            List<Item> items = view.getItems();
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = null;
            String str = null;
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
            logTrace("getItemsListPerView", items != null ? Integer.valueOf(items.size()) : null, itemsListPerView != null ? Integer.valueOf(itemsListPerView.size()) : null);
            if (itemsListPerView.isEmpty()) {
                this.noItemInViews = true;
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
                if (fragmentSfPopupLandingBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSfPopupLandingBinding3 = null;
                }
                fragmentSfPopupLandingBinding3.title.setVisibility(8);
                if (this.error_subtitle == null) {
                    this.error_subtitle = getString(R.string.sf_please_try_again);
                }
                String str2 = this.error_subtitle;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("error_subtitle");
                } else {
                    str = str2;
                }
                this.error_subtitle = str + this.ERROR_TEXT;
                showErrorLayout();
                sendCustomEventForError();
                return;
            }
            PopupPagerAdapter popupPagerAdapter = this.pagerAdapter;
            if (popupPagerAdapter == null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                i10 = gridSize;
                this.pagerAdapter = new PopupPagerAdapter(childFragmentManager, i10, itemsListPerView, view, this.storefrontUIType);
                List<Item> items2 = view.getItems();
                logTrace("populatePopup_Adapter_Creation", items2 != null ? Integer.valueOf(items2.size()) : null, Integer.valueOf(itemsListPerView.size()));
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
                if (fragmentSfPopupLandingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSfPopupLandingBinding4 = null;
                }
                SFCustomPager sFCustomPager = fragmentSfPopupLandingBinding4.viewPager;
                if (sFCustomPager != null) {
                    sFCustomPager.setAdapter(this.pagerAdapter);
                }
            } else {
                i10 = gridSize;
                if (popupPagerAdapter == null || itemsListPerView.size() != popupPagerAdapter.getCount()) {
                    int size = itemsListPerView.size();
                    PopupPagerAdapter popupPagerAdapter2 = this.pagerAdapter;
                    Integer numValueOf = popupPagerAdapter2 != null ? Integer.valueOf(popupPagerAdapter2.getCount()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (size > numValueOf.intValue()) {
                        int i11 = 0;
                        for (Object obj : itemsListPerView) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            ArrayList<Item> arrayList = (ArrayList) obj;
                            PopupPagerAdapter popupPagerAdapter3 = this.pagerAdapter;
                            Integer numValueOf2 = popupPagerAdapter3 != null ? Integer.valueOf(popupPagerAdapter3.getCount()) : null;
                            Intrinsics.checkNotNull(numValueOf2);
                            if (numValueOf2.intValue() > i11) {
                                List<Item> items3 = view.getItems();
                                logTrace("populatePopup_MoreSize", items3 != null ? Integer.valueOf(items3.size()) : null, Integer.valueOf(itemsListPerView.size()));
                                updateItem(i11, arrayList);
                            } else {
                                PopupPagerAdapter popupPagerAdapter4 = this.pagerAdapter;
                                if (popupPagerAdapter4 != null) {
                                    popupPagerAdapter4.addItem(arrayList);
                                }
                                PopupPagerAdapter popupPagerAdapter5 = this.pagerAdapter;
                                if (popupPagerAdapter5 != null) {
                                    popupPagerAdapter5.getItem(i11);
                                }
                                PopupPagerAdapter popupPagerAdapter6 = this.pagerAdapter;
                                if (popupPagerAdapter6 != null) {
                                    popupPagerAdapter6.notifyDataSetChanged();
                                }
                            }
                            i11 = i12;
                        }
                    } else {
                        List<Item> items4 = view.getItems();
                        logTrace("populatePopup_LessSize", items4 != null ? Integer.valueOf(items4.size()) : null, Integer.valueOf(itemsListPerView.size()));
                        PopupPagerAdapter popupPagerAdapter7 = this.pagerAdapter;
                        Integer numValueOf3 = popupPagerAdapter7 != null ? Integer.valueOf(popupPagerAdapter7.getCount()) : null;
                        Intrinsics.checkNotNull(numValueOf3);
                        for (int iIntValue = numValueOf3.intValue() - 1; -1 < iIntValue; iIntValue--) {
                            if (iIntValue > itemsListPerView.size() - 1) {
                                PopupPagerAdapter popupPagerAdapter8 = this.pagerAdapter;
                                if (popupPagerAdapter8 != null) {
                                    popupPagerAdapter8.removeFragment(iIntValue);
                                }
                            } else {
                                ArrayList<Item> arrayList2 = itemsListPerView.get(iIntValue);
                                Intrinsics.checkNotNullExpressionValue(arrayList2, "get(...)");
                                updateItem(iIntValue, arrayList2);
                            }
                        }
                    }
                } else {
                    int i13 = 0;
                    for (Object obj2 : itemsListPerView) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ArrayList<Item> arrayList3 = (ArrayList) obj2;
                        List<Item> items5 = view.getItems();
                        logTrace("populatePopup_SameSize", items5 != null ? Integer.valueOf(items5.size()) : null, Integer.valueOf(itemsListPerView.size()));
                        updateItem(i13, arrayList3);
                        i13 = i14;
                    }
                }
            }
            int maxItemInOneView = getViewModel().getMaxItemInOneView(i10);
            List<Item> items6 = view.getItems();
            Integer numValueOf4 = items6 != null ? Integer.valueOf(items6.size()) : null;
            Intrinsics.checkNotNull(numValueOf4);
            if (maxItemInOneView >= numValueOf4.intValue()) {
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = this.binding;
                if (fragmentSfPopupLandingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSfPopupLandingBinding = fragmentSfPopupLandingBinding5;
                }
                fragmentSfPopupLandingBinding.scrollIndicator.setVisibility(4);
                return;
            }
            setupScrollIndicatorWithCount(itemsListPerView.size());
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding6 = this.binding;
            if (fragmentSfPopupLandingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding6;
            }
            fragmentSfPopupLandingBinding2.scrollIndicator.setVisibility(0);
        }
    }

    private final void selectCurrentDot() {
        int i10 = this.scrollIndicatorCurrentPage;
        if (i10 < 0 || i10 >= this.indicatorDots.size()) {
            return;
        }
        View view = this.indicatorDots.get(this.scrollIndicatorCurrentPage);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(4);
        layoutParams2.width = p497q7.LNd998w.osx7Pl0E(12);
        layoutParams2.height = iOsx7Pl0E;
        view.setBackgroundResource(R.drawable.scroll_indicator_active);
        Context context = getContext();
        if (context != null) {
            view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SCROLL_INDICATOR_THUMB_COLOR, R.color.color_73ADE9, null, this.customAction), false, 4, null)));
        }
        view.setLayoutParams(layoutParams2);
    }

    private final void sendCustomEventForError() {
        SFArtifact sFArtifact;
        ISFCommunicationListener communicationListener;
        Context context = getContext();
        if (context == null || (sFArtifact = SFArtifact.getInstance()) == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) {
            return;
        }
        communicationListener.sendCustomEventWithMap("custom_event", this.traceMap, context);
    }

    private final void setColors() {
        View view;
        FragmentActivity activity = getActivity();
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = null;
        Objects.toString(activity != null ? activity.getTheme() : null);
        Context context = getContext();
        if (context != null) {
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = this.binding;
            if (fragmentSfPopupLandingBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding2 = null;
            }
            CardView cardView = fragmentSfPopupLandingBinding2.cvFolderView;
            SFPalette.BG bg2 = SFPalette.BG.BOTTOMSHEET_BG_COLOR;
            int i10 = R.color.sf_white;
            cardView.setCardBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction), false, 4, null));
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
            if (fragmentSfPopupLandingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding3 = null;
            }
            TextView title = fragmentSfPopupLandingBinding3.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            homeRevampV3.setTitleStyle(title, this.customAction);
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
            if (fragmentSfPopupLandingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding4 = null;
            }
            if (fragmentSfPopupLandingBinding4 != null && (view = fragmentSfPopupLandingBinding4.shimmerLl) != null) {
                view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_FG_COLOR, i10, null, this.customAction), false, 4, null)));
            }
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = this.binding;
            if (fragmentSfPopupLandingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding5 = null;
            }
            ShimmerFrameLayout shimmerFrameLayout = fragmentSfPopupLandingBinding5.sfLoadingItem;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_EBF2FB, null, this.customAction), false, 4, null)));
            }
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding6 = this.binding;
            if (fragmentSfPopupLandingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding6 = null;
            }
            fragmentSfPopupLandingBinding6.view.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BRAND_PRIMARY_STRONG, R.color.sf_footer_top_color, null, this.customAction), false, 4, null));
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding7 = this.binding;
            if (fragmentSfPopupLandingBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding7 = null;
            }
            fragmentSfPopupLandingBinding7.view1.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BRAND_SECONDARY_STRONG, R.color.sf_footer_bottom_color, null, this.customAction), false, 4, null));
            Drawable drawableOsx7Pl0E = isDarkMode() ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_close_sf_popup_with_border_dark) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_close_sf_popup_with_border);
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding8 = this.binding;
            if (fragmentSfPopupLandingBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSfPopupLandingBinding = fragmentSfPopupLandingBinding8;
            }
            fragmentSfPopupLandingBinding.closeButton.setImageDrawable(drawableOsx7Pl0E);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setData() {
        net.one97.storefront.modal.sfcommon.View view = this.sfPopupView;
        if (view != null) {
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
            if (fragmentSfPopupLandingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding = null;
            }
            fragmentSfPopupLandingBinding.setData(view);
            this.gridSize = getViewModel().getGridSize(view);
            this.traceMap = SFUtils.INSTANCE.getCustomTraceMap(view);
            List<Item> items = view.getItems();
            logTrace("setData", items != null ? Integer.valueOf(items.size()) : null, null);
            populatePopup(this.gridSize);
        }
    }

    private final void setOnClickListener() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.closeButton.setOnClickListener(this);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
        if (fragmentSfPopupLandingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding3;
        }
        fragmentSfPopupLandingBinding2.parentCardview.setOnClickListener(this);
    }

    private final void setupScrollIndicatorWithCount(int itemCount) {
        final LinearLayout linearLayout;
        LinearLayout linearLayout2 = this.scrollIndicator;
        if (linearLayout2 != null) {
            linearLayout2.getChildCount();
        }
        LinearLayout linearLayout3 = this.scrollIndicator;
        if ((linearLayout3 == null || !Integer.valueOf(linearLayout3.getChildCount()).equals(Integer.valueOf(itemCount))) && (linearLayout = this.scrollIndicator) != null) {
            linearLayout.removeAllViews();
            this.indicatorDots.clear();
            linearLayout.requestLayout();
            if (itemCount <= 1) {
                linearLayout.setVisibility(4);
                this.scrollIndicatorCurrentPage = 0;
                return;
            }
            linearLayout.setVisibility(0);
            if (this.scrollIndicatorCurrentPage >= itemCount) {
                this.scrollIndicatorCurrentPage = itemCount - 1;
            }
            if (this.scrollIndicatorCurrentPage < 0) {
                this.scrollIndicatorCurrentPage = 0;
            }
            for (int i10 = 0; i10 < itemCount; i10++) {
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
                if (fragmentSfPopupLandingBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSfPopupLandingBinding = null;
                }
                View view = new View(fragmentSfPopupLandingBinding.getRoot().getContext());
                int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(4);
                int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iOsx7Pl0E, iOsx7Pl0E);
                if (i10 > 0) {
                    layoutParams.leftMargin = iOsx7Pl0E2;
                }
                view.setLayoutParams(layoutParams);
                linearLayout.addView(view);
                this.indicatorDots.add(view);
            }
            linearLayout.requestLayout();
            linearLayout.post(new Runnable() { // from class: net.one97.storefront.sfpopuplanding.ui.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    SFPopupLandingFragment.setupScrollIndicatorWithCount$lambda$12$lambda$11(this.njNibPNp, linearLayout);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupScrollIndicatorWithCount$lambda$12$lambda$11(final SFPopupLandingFragment sFPopupLandingFragment, LinearLayout linearLayout) {
        sFPopupLandingFragment.isManuallyUpdatingIndicator = true;
        sFPopupLandingFragment.updateIndicatorDots();
        linearLayout.postDelayed(new Runnable() { // from class: net.one97.storefront.sfpopuplanding.ui.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.isManuallyUpdatingIndicator = false;
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNoNetwork$lambda$7(SFPopupLandingFragment sFPopupLandingFragment, View view) {
        if (NetworkUtils.isNetworkAvailable(sFPopupLandingFragment.getContext())) {
            sFPopupLandingFragment.hideNoNetwork();
            sFPopupLandingFragment.showLoader();
            SFContainer.DefaultImpls.getStoreFrontReponse$default(sFPopupLandingFragment.getSfManagerService(), null, null, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIndicatorDots() {
        deselectAllDots();
        selectCurrentDot();
        LinearLayout linearLayout = this.scrollIndicator;
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
    }

    private final void updateItem(int index, ArrayList<Item> item) {
        PopupPagerAdapter popupPagerAdapter = this.pagerAdapter;
        if (popupPagerAdapter != null) {
            popupPagerAdapter.updateItemAt(item, index);
        }
        PopupPagerAdapter popupPagerAdapter2 = this.pagerAdapter;
        Fragment pagerFragment = popupPagerAdapter2 != null ? popupPagerAdapter2.getPagerFragment(index) : null;
        if (pagerFragment instanceof SFPopup3xnFragment) {
            SFPopup3xnFragment sFPopup3xnFragment = (SFPopup3xnFragment) pagerFragment;
            net.one97.storefront.modal.sfcommon.View view = this.sfPopupView;
            sFPopup3xnFragment.setCacheResponse(view != null ? view.isCacheResponse() : true);
            sFPopup3xnFragment.updateList(true);
            sFPopup3xnFragment.updateItem(item);
        }
    }

    private final void updateUIForErrorAndNoInternetForDarkType(FragmentSfPopupLandingBinding binding, boolean changeIcon) {
        Context context;
        View viewFindViewById = binding.sfNoNetwork.findViewById(R.id.no_network_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.color_141414;
        SFPaletteUtility.setSfTextColor((TextView) viewFindViewById, SFPaletteUtility.createSfTextColor(text, i10, null, this.customAction));
        View viewFindViewById2 = binding.sfNoNetwork.findViewById(R.id.no_network_msg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        SFPaletteUtility.setSfTextColor((TextView) viewFindViewById2, SFPaletteUtility.createSfTextColor(text, i10, null, this.customAction));
        if (!changeIcon || (context = getContext()) == null) {
            return;
        }
        ((ImageView) binding.sfNoNetwork.findViewById(R.id.no_network_img)).setImageDrawable(isDarkMode() ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_no_internet_dark) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_no_internet_light));
        TextView textView = (TextView) binding.sfNoNetwork.findViewById(R.id.retryNetwork);
        Intrinsics.checkNotNull(textView);
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_COLOR, R.color.cta_color_regular, null, this.customAction));
        textView.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.POPUP_BORDER_COLOR, R.color.color_e8edf3, null, this.customAction), false, 4, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SFPopupLandingViewModel viewModel_delegate$lambda$1(SFPopupLandingFragment sFPopupLandingFragment) {
        return (SFPopupLandingViewModel) new KpPYc30(sFPopupLandingFragment).eszJ2B0a(SFPopupLandingViewModel.class);
    }

    private final void viewPagerListener() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.viewPager.setSaveFromParentEnabled(false);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
        if (fragmentSfPopupLandingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding3;
        }
        fragmentSfPopupLandingBinding2.viewPager.addOnPageChangeListener(new ViewPager.HicDZW() { // from class: net.one97.storefront.sfpopuplanding.ui.SFPopupLandingFragment.viewPagerListener.1
            @Override // androidx.viewpager.widget.ViewPager.HicDZW
            public void onPageSelected(int position) {
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = SFPopupLandingFragment.this.binding;
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = null;
                if (fragmentSfPopupLandingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSfPopupLandingBinding4 = null;
                }
                SFCustomPager sFCustomPager = fragmentSfPopupLandingBinding4.viewPager;
                FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding6 = SFPopupLandingFragment.this.binding;
                if (fragmentSfPopupLandingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSfPopupLandingBinding5 = fragmentSfPopupLandingBinding6;
                }
                sFCustomPager.reMeasureCurrentPage(fragmentSfPopupLandingBinding5.viewPager.getCurrentItem());
                SFPopupLandingFragment.this.scrollIndicatorCurrentPage = position;
                SFPopupLandingFragment.this.updateIndicatorDots();
            }

            @Override // androidx.viewpager.widget.ViewPager.HicDZW
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.HicDZW
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }
        });
    }

    public final void fireGACustomEvent(String eventType, String event) {
        GaHandler.getInstance().sendSfComponentPulseEvent(event, eventType, GAUtil.FOLDER_VIEW, this.screenName, this.verticalName, "custom_event");
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFUIType forceUIType() {
        return SFUIType.UI_TYPE_V1.getSFUiType(this.storefrontUIType);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public VRequestModel getCustomVerticalRequestModel() {
        return new VRequestModel(null, false, null, null, 15, null).setFlavourBypassAllowed(true);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new SFDataObserver() { // from class: net.one97.storefront.sfpopuplanding.ui.SFPopupLandingFragment.getDataObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public boolean isAutoRenderEnabled() {
                return true;
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!NetworkUtils.isNetworkAvailable(SFPopupLandingFragment.this.getContext()) && requestType == RequestType.FRESH && SFPopupLandingFragment.this.noItemInViews) {
                    SFPopupLandingFragment.this.hideLoader();
                    SFPopupLandingFragment.this.showNoNetwork();
                }
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationFailure(RequestType requestType, Throwable error) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                if (requestType == RequestType.REFRESH && SFPopupLandingFragment.this.noItemInViews) {
                    SFPopupLandingFragment.this.hideLoader();
                    SFPopupLandingFragment.this.showErrorLayout();
                }
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
                List<Item> items;
                Item item;
                Set<Integer> labelHelperSet;
                List<Item> items2;
                Item item2;
                Set<Integer> labelHelperSet2;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                super.onSanitizationSuccess(requestType, data);
                if (!data.getRvWidgets().isEmpty() && SFPopupLandingFragment.this.isValidWidgetPresent(data.getRvWidgets())) {
                    SFPopupLandingFragment.this.noItemInViews = false;
                    HashSet hashSet = new HashSet();
                    net.one97.storefront.modal.sfcommon.View view = SFPopupLandingFragment.this.sfPopupView;
                    if (view != null && (items2 = view.getItems()) != null && (item2 = (Item) CollectionsKt.getOrNull(items2, 0)) != null && (labelHelperSet2 = item2.getLabelHelperSet()) != null) {
                        hashSet.addAll(labelHelperSet2);
                    }
                    hashSet.add(0);
                    hashSet.add(1);
                    hashSet.add(2);
                    SFPopupLandingFragment sFPopupLandingFragment = SFPopupLandingFragment.this;
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        net.one97.storefront.modal.sfcommon.View view2 = sFPopupLandingFragment.sfPopupView;
                        if (view2 != null && (items = view2.getItems()) != null && (item = (Item) CollectionsKt.getOrNull(items, 0)) != null && (labelHelperSet = item.getLabelHelperSet()) != null) {
                            labelHelperSet.add(Integer.valueOf(iIntValue % 3));
                        }
                    }
                    SFPopupLandingFragment.this.setData();
                } else if (requestType == RequestType.REFRESH && SFPopupLandingFragment.this.noItemInViews) {
                    SFPopupLandingFragment.this.noItemInViews = true;
                    SFPopupLandingFragment.this.hideLoader();
                    SFPopupLandingFragment.this.showErrorLayout();
                }
                String verticalName = data.getVerticalName();
                if (verticalName != null) {
                    SFPopupLandingFragment.this.verticalName = verticalName;
                }
                String screenNameKey = data.getScreenNameKey();
                if (screenNameKey != null) {
                    SFPopupLandingFragment.this.screenName = screenNameKey;
                }
            }
        };
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        return new RecyclerView(requireContext());
    }

    public final int getWidth() {
        return this.width;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.sfLoadingItem.setVisibility(8);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
        if (this.noItemInViews) {
            return;
        }
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.sfNoNetwork.setVisibility(8);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheDelayEnabled() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCurvyV3DesignEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isDarkModeSupported() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = (FragmentSfPopupLandingBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_sf_popup_landing, container, false);
        this.width = Resources.getSystem().getDisplayMetrics().widthPixels;
        this.height = Resources.getSystem().getDisplayMetrics().heightPixels;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = null;
        Uri uri = isDeeplinkInitialized() ? Uri.parse(getDeeplink()) : null;
        this.pivotX = (uri == null || (queryParameter2 = uri.getQueryParameter(SFConstants.SF_X)) == null) ? this.width / 2 : Float.parseFloat(queryParameter2);
        float f10 = (uri == null || (queryParameter = uri.getQueryParameter(SFConstants.SF_Y)) == null) ? this.height / 2 : Float.parseFloat(queryParameter);
        this.pivotY = f10;
        float f11 = this.pivotX;
        Long SF_POPUP_ANIMATION_DURATION = SFConstants.SF_POPUP_ANIMATION_DURATION;
        Intrinsics.checkNotNullExpressionValue(SF_POPUP_ANIMATION_DURATION, "SF_POPUP_ANIMATION_DURATION");
        AnimationSet animationSetCreatePopupAnimation = createPopupAnimation(0.0f, 1.0f, 0.0f, 1.0f, f11, f10, SF_POPUP_ANIMATION_DURATION.longValue());
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = this.binding;
        if (fragmentSfPopupLandingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding2 = null;
        }
        fragmentSfPopupLandingBinding2.parentCardview.startAnimation(animationSetCreatePopupAnimation);
        this.customAction = new CustomAction.Builder().setISFContainerDataProvider(new C27641()).build();
        setColors();
        if (Intrinsics.areEqual(this.storefrontUIType, "v1")) {
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
            if (fragmentSfPopupLandingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding3 = null;
            }
            TextView title = fragmentSfPopupLandingBinding3.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            homeRevampV3.setTitleStyle(title, this.customAction);
        }
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
        if (fragmentSfPopupLandingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding4 = null;
        }
        this.scrollIndicator = fragmentSfPopupLandingBinding4.scrollIndicator;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = this.binding;
        if (fragmentSfPopupLandingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding = fragmentSfPopupLandingBinding5;
        }
        View root = fragmentSfPopupLandingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.error_subtitle = getString(R.string.sf_please_try_again);
        setOnClickListener();
        viewPagerListener();
    }

    public final void setHeight(int i10) {
        this.height = i10;
    }

    public final void setWidth(int i10) {
        this.width = i10;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.sfNoNetwork.setVisibility(0);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
        if (fragmentSfPopupLandingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding3 = null;
        }
        ((ImageView) fragmentSfPopupLandingBinding3.sfNoNetwork.findViewById(R.id.no_network_img)).setVisibility(8);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
        if (fragmentSfPopupLandingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding4 = null;
        }
        ((TextView) fragmentSfPopupLandingBinding4.sfNoNetwork.findViewById(R.id.retryNetwork)).setVisibility(8);
        if (this.error_subtitle == null) {
            this.error_subtitle = getString(R.string.sf_please_try_again);
        }
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = this.binding;
        if (fragmentSfPopupLandingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding5 = null;
        }
        TextView textView = (TextView) fragmentSfPopupLandingBinding5.sfNoNetwork.findViewById(R.id.no_network_msg);
        String str = this.error_subtitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("error_subtitle");
            str = null;
        }
        textView.setText(str);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding6 = this.binding;
        if (fragmentSfPopupLandingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding6 = null;
        }
        ((TextView) fragmentSfPopupLandingBinding6.sfNoNetwork.findViewById(R.id.no_network_title)).setText(getString(R.string.sf_something_went_wrong));
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding7 = this.binding;
        if (fragmentSfPopupLandingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding7;
        }
        updateUIForErrorAndNoInternetForDarkType(fragmentSfPopupLandingBinding2, false);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.sfLoadingItem.setVisibility(0);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        fragmentSfPopupLandingBinding.sfNoNetwork.setVisibility(0);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
        if (fragmentSfPopupLandingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding3 = null;
        }
        updateUIForErrorAndNoInternetForDarkType(fragmentSfPopupLandingBinding3, true);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
        if (fragmentSfPopupLandingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding4;
        }
        ((TextView) fragmentSfPopupLandingBinding2.sfNoNetwork.findViewById(R.id.retryNetwork)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.sfpopuplanding.ui.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFPopupLandingFragment.showNoNetwork$lambda$7(this.njNibPNp, view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.binding;
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding2 = null;
        if (fragmentSfPopupLandingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding = null;
        }
        if (!Intrinsics.areEqual(v10, fragmentSfPopupLandingBinding.parentCardview)) {
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding3 = this.binding;
            if (fragmentSfPopupLandingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding3 = null;
            }
            if (!Intrinsics.areEqual(v10, fragmentSfPopupLandingBinding3.closeButton)) {
                return;
            }
        }
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding4 = this.binding;
        if (fragmentSfPopupLandingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding4 = null;
        }
        if (Intrinsics.areEqual(v10, fragmentSfPopupLandingBinding4.closeButton)) {
            fireGACustomEvent("", fhlIYZ.NlstK);
        } else {
            fireGACustomEvent("", GAUtil.TAPPED_OUTSIDE_DISMISS);
        }
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding5 = this.binding;
        if (fragmentSfPopupLandingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding5 = null;
        }
        fragmentSfPopupLandingBinding5.parentCardview.setClickable(false);
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding6 = this.binding;
        if (fragmentSfPopupLandingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSfPopupLandingBinding6 = null;
        }
        fragmentSfPopupLandingBinding6.closeButton.setClickable(false);
        float f10 = this.pivotX;
        float f11 = this.pivotY;
        Long SF_POPUP_ANIMATION_DURATION = SFConstants.SF_POPUP_ANIMATION_DURATION;
        Intrinsics.checkNotNullExpressionValue(SF_POPUP_ANIMATION_DURATION, "SF_POPUP_ANIMATION_DURATION");
        AnimationSet animationSetCreatePopupAnimation = createPopupAnimation(1.0f, 0.0f, 1.0f, 0.0f, f10, f11, SF_POPUP_ANIMATION_DURATION.longValue());
        FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding7 = this.binding;
        if (fragmentSfPopupLandingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSfPopupLandingBinding2 = fragmentSfPopupLandingBinding7;
        }
        fragmentSfPopupLandingBinding2.parentCardview.startAnimation(animationSetCreatePopupAnimation);
        Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() { // from class: net.one97.storefront.sfpopuplanding.ui.SFPopupLandingFragment.onClick.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new SFPopupLandingFragment$onClick$1$run$1(SFPopupLandingFragment.this, null), 3, null);
                FragmentActivity activity = SFPopupLandingFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        Intrinsics.checkNotNullExpressionValue(SF_POPUP_ANIMATION_DURATION, "SF_POPUP_ANIMATION_DURATION");
        timer.schedule(timerTask, SF_POPUP_ANIMATION_DURATION.longValue());
    }
}
