package net.one97.storefront.view.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.DrXCNOo9;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.LottieAnimationView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFUIType;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.NetworkUtils;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.SfFragmentBinding;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0014J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0014J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\n\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u0018H\u0016J\b\u0010&\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/storefront/view/fragment/SFFragment;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "<init>", "()V", "viewBinding", "Lnet/one97/storefront/databinding/SfFragmentBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getDataObserver", "Lnet/one97/storefront/client/SFDataObserver;", "showLoader", "", "hideLoader", "showNoNetwork", "hideNoNetwork", "showErrorLayout", "updateUIForErrorAndNoInternetForDarkType", "changeIcon", "", "isLoaderVisible", "getRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "isHeaderSFSupported", "onBackPressSFSupported", "getFloatingNavContainer", "Landroid/widget/LinearLayout;", "getScrollIndicatorContainer", "forceUIType", "Lnet/one97/storefront/client/SFUIType;", "getCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "isCurvyV3DesignEnabled", "isDarkModeSupported", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFFragment extends SFBaseFragment {
    public static final int $stable = 8;
    private SfFragmentBinding viewBinding;

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFFragment$getCustomAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"net/one97/storefront/view/fragment/SFFragment$getCustomAction$1", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements ISFContainerDataProvider {
        public AnonymousClass1() {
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
            return new Function0() { // from class: net.one97.storefront.view.fragment.ItX6BnZf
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
            return "v1";
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public ITooltipManager getTooltipManager() {
            return new SfTooltipManager();
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public boolean isHomeExperimentEnabled() {
            return SFFragment.this.isCurvyV3DesignEnabled();
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmColorSupported */
        public boolean get$isDarkMode() {
            return SFFragment.this.isDarkModeSupported();
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmDarkEnabled */
        public boolean get$isDark() {
            return ISFContainerDataProvider.DefaultImpls.isPaytmDarkEnabled(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNoNetwork$lambda$1(SFFragment sFFragment, View view) {
        if (NetworkUtils.isNetworkAvailable(sFFragment.getContext())) {
            sFFragment.hideNoNetwork();
            sFFragment.showLoader();
            SFContainer.DefaultImpls.getStoreFrontReponse$default(sFFragment.getSfManagerService(), null, null, 3, null);
        }
    }

    private final void updateUIForErrorAndNoInternetForDarkType(boolean changeIcon) {
        Context context;
        if (isDarkModeSupported() && SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(requireContext())) {
            SfFragmentBinding sfFragmentBinding = this.viewBinding;
            SfFragmentBinding sfFragmentBinding2 = null;
            if (sfFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                sfFragmentBinding = null;
            }
            TextView textView = (TextView) sfFragmentBinding.sfNoNetwork.findViewById(R.id.no_network_title);
            Context contextRequireContext = requireContext();
            int i10 = R.color.title_color_dark;
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, i10));
            SfFragmentBinding sfFragmentBinding3 = this.viewBinding;
            if (sfFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                sfFragmentBinding3 = null;
            }
            ((TextView) sfFragmentBinding3.sfNoNetwork.findViewById(R.id.no_network_msg)).setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
            if (!changeIcon || (context = getContext()) == null) {
                return;
            }
            SfFragmentBinding sfFragmentBinding4 = this.viewBinding;
            if (sfFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                sfFragmentBinding4 = null;
            }
            ((ImageView) sfFragmentBinding4.sfNoNetwork.findViewById(R.id.no_network_img)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_no_internet_dark));
            SfFragmentBinding sfFragmentBinding5 = this.viewBinding;
            if (sfFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                sfFragmentBinding2 = sfFragmentBinding5;
            }
            TextView textView2 = (TextView) sfFragmentBinding2.sfNoNetwork.findViewById(R.id.retryNetwork);
            int i11 = R.color.cta_color_dark;
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
            Drawable background = textView2.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(R.dimen.dimen_1dp), fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
            textView2.setBackground(gradientDrawable);
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFUIType forceUIType() {
        return super.forceUIType();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public CustomAction getCustomAction() {
        return new CustomAction.Builder().setISFContainerDataProvider(new AnonymousClass1()).build();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new SFDataObserver() { // from class: net.one97.storefront.view.fragment.SFFragment.getDataObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.getSfWidgets().containsKey(104) && data.getSfWidgets().containsKey(113)) {
                    SfFragmentBinding sfFragmentBinding = SFFragment.this.viewBinding;
                    SfFragmentBinding sfFragmentBinding2 = null;
                    if (sfFragmentBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        sfFragmentBinding = null;
                    }
                    ViewGroup.LayoutParams layoutParams = sfFragmentBinding.scrollIndicatorContainer.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    SfFragmentBinding sfFragmentBinding3 = SFFragment.this.viewBinding;
                    if (sfFragmentBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        sfFragmentBinding3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = sfFragmentBinding3.accFloatingNavContainer.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i10 = marginLayoutParams.leftMargin;
                    int i11 = marginLayoutParams.topMargin;
                    int i12 = marginLayoutParams.rightMargin;
                    SfFragmentBinding sfFragmentBinding4 = SFFragment.this.viewBinding;
                    if (sfFragmentBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        sfFragmentBinding4 = null;
                    }
                    marginLayoutParams.setMargins(i10, i11, i12, sfFragmentBinding4.accFloatingNavContainer.getMinimumHeight() + marginLayoutParams2.bottomMargin + marginLayoutParams.bottomMargin);
                    SfFragmentBinding sfFragmentBinding5 = SFFragment.this.viewBinding;
                    if (sfFragmentBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    } else {
                        sfFragmentBinding2 = sfFragmentBinding5;
                    }
                    sfFragmentBinding2.scrollIndicatorContainer.setLayoutParams(marginLayoutParams);
                }
            }
        };
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public LinearLayout getFloatingNavContainer() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        LinearLayout accFloatingNavContainer = sfFragmentBinding.accFloatingNavContainer;
        Intrinsics.checkNotNullExpressionValue(accFloatingNavContainer, "accFloatingNavContainer");
        return accFloatingNavContainer;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        RecyclerView SFFragmentRV = sfFragmentBinding.SFFragmentRV;
        Intrinsics.checkNotNullExpressionValue(SFFragmentRV, "SFFragmentRV");
        return SFFragmentRV;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public LinearLayout getScrollIndicatorContainer() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        LinearLayout scrollIndicatorContainer = sfFragmentBinding.scrollIndicatorContainer;
        Intrinsics.checkNotNullExpressionValue(scrollIndicatorContainer, "scrollIndicatorContainer");
        return scrollIndicatorContainer;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        sfFragmentBinding.sfLoading.setVisibility(8);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        sfFragmentBinding.sfNoNetwork.setVisibility(8);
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
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        LottieAnimationView sfLoading = sfFragmentBinding.sfLoading;
        Intrinsics.checkNotNullExpressionValue(sfLoading, "sfLoading");
        return sfLoading.getVisibility() == 0;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewBinding = (SfFragmentBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.sf_fragment, container, false);
        Context context = getContext();
        SfFragmentBinding sfFragmentBinding = null;
        if (context != null) {
            SfFragmentBinding sfFragmentBinding2 = this.viewBinding;
            if (sfFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                sfFragmentBinding2 = null;
            }
            sfFragmentBinding2.flParent.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.sf_white, null, getCustomAction()), false, 4, null));
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_E7F1F8, null, getCustomAction()), false, 4, null);
            h7sblt.N1vNRFSd n1vNRFSd = new h7sblt.N1vNRFSd("**");
            j87p84j.RFQ3AA8 rfq3aa8 = new j87p84j.RFQ3AA8(new DrXCNOo9(iResolveColor$default));
            SfFragmentBinding sfFragmentBinding3 = this.viewBinding;
            if (sfFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                sfFragmentBinding3 = null;
            }
            sfFragmentBinding3.sfLoading.addValueCallback(n1vNRFSd, FsJiNjAN.f4bPf, rfq3aa8);
        }
        SfFragmentBinding sfFragmentBinding4 = this.viewBinding;
        if (sfFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            sfFragmentBinding = sfFragmentBinding4;
        }
        View root = sfFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        SfFragmentBinding sfFragmentBinding2 = null;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        sfFragmentBinding.sfNoNetwork.setVisibility(0);
        SfFragmentBinding sfFragmentBinding3 = this.viewBinding;
        if (sfFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding3 = null;
        }
        ((ImageView) sfFragmentBinding3.sfNoNetwork.findViewById(R.id.no_network_img)).setVisibility(8);
        SfFragmentBinding sfFragmentBinding4 = this.viewBinding;
        if (sfFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding4 = null;
        }
        ((TextView) sfFragmentBinding4.sfNoNetwork.findViewById(R.id.retryNetwork)).setVisibility(8);
        SfFragmentBinding sfFragmentBinding5 = this.viewBinding;
        if (sfFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding5 = null;
        }
        ((TextView) sfFragmentBinding5.sfNoNetwork.findViewById(R.id.no_network_msg)).setText(getString(R.string.sf_please_try_again));
        SfFragmentBinding sfFragmentBinding6 = this.viewBinding;
        if (sfFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            sfFragmentBinding2 = sfFragmentBinding6;
        }
        ((TextView) sfFragmentBinding2.sfNoNetwork.findViewById(R.id.no_network_title)).setText(getString(R.string.sf_something_went_wrong));
        updateUIForErrorAndNoInternetForDarkType(false);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        sfFragmentBinding.sfLoading.setVisibility(0);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
        SfFragmentBinding sfFragmentBinding = this.viewBinding;
        SfFragmentBinding sfFragmentBinding2 = null;
        if (sfFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            sfFragmentBinding = null;
        }
        sfFragmentBinding.sfNoNetwork.setVisibility(0);
        updateUIForErrorAndNoInternetForDarkType(true);
        SfFragmentBinding sfFragmentBinding3 = this.viewBinding;
        if (sfFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            sfFragmentBinding2 = sfFragmentBinding3;
        }
        ((TextView) sfFragmentBinding2.sfNoNetwork.findViewById(R.id.retryNetwork)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFFragment.showNoNetwork$lambda$1(this.njNibPNp, view);
            }
        });
    }
}
