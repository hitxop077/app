package net.one97.storefront.client.menusheet.fragment;

import Jk.lHPv.dmEsJK;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.menusheet.fragment.SFMenuFragment;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.client.menusheet.viewmodel.SFSharedMenuVM;
import net.one97.storefront.databinding.SfLayoutMenuBinding;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.view.customviews.CustomMenuView;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJI\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0003R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00063"}, d2 = {"Lnet/one97/storefront/client/menusheet/fragment/SFMenuFragment;", "Lsd/HicDZW;", "<init>", "()V", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "sfMenuModel", "", "fromLifecycle", "", "updateMenuModel", "(Lnet/one97/storefront/client/menusheet/model/SFMenuModel;Z)V", "menuModel", "setupCustomMenuView", "(Lnet/one97/storefront/client/menusheet/model/SFMenuModel;)V", "renderUI", "", "fragmentTag", "Lkotlin/Function2;", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "Lkotlin/ParameterName;", "name", "SFActionModel", "", "position", "getImpressionLambda", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDetach", "Lnet/one97/storefront/databinding/SfLayoutMenuBinding;", "mBinder", "Lnet/one97/storefront/databinding/SfLayoutMenuBinding;", "Lnet/one97/storefront/client/menusheet/viewmodel/SFSharedMenuVM;", "sharedViewModel", "Lnet/one97/storefront/client/menusheet/viewmodel/SFSharedMenuVM;", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMenuFragment extends HicDZW {
    public static final String BUNDLE_KEY_MENU_MODEL = "sf_menu_model";
    private static final String TAG = "SFMenuFragment";
    private SfLayoutMenuBinding mBinder;
    private SFMenuModel sfMenuModel;
    private SFSharedMenuVM sharedViewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ9\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/client/menusheet/fragment/SFMenuFragment$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "containerViewId", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "sfMenuModel", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "openMenuFragment", "(Landroidx/fragment/app/FragmentActivity;ILnet/one97/storefront/client/menusheet/model/SFMenuModel;)Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "(Landroidx/lifecycle/VaiTyLF;Landroidx/fragment/app/FragmentManager;ILnet/one97/storefront/client/menusheet/model/SFMenuModel;)Landroidx/lifecycle/AfGFIA;", "", "fragmentTag", "", "dismissMenuFragment", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)Z", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)Z", "BUNDLE_KEY_MENU_MODEL", "Ljava/lang/String;", RkpDetection.RKP_TAG, "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean dismissMenuFragment$default(Companion companion, FragmentManager fragmentManager, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = SFMenuFragment.TAG;
            }
            return companion.dismissMenuFragment(fragmentManager, str);
        }

        public static /* synthetic */ AfGFIA openMenuFragment$default(Companion companion, FragmentActivity fragmentActivity, int i10, SFMenuModel sFMenuModel, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = R.id.content;
            }
            return companion.openMenuFragment(fragmentActivity, i10, sFMenuModel);
        }

        @JvmStatic
        public final boolean dismissMenuFragment(FragmentManager fragmentManager, String fragmentTag) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            Fragment fragmentIQPti = fragmentManager.iQPti(fragmentTag);
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            if (fragmentIQPti == null) {
                return false;
            }
            uvR31TdRtsRj.nyeBEo(8194);
            uvR31TdRtsRj.rtsRj(fragmentIQPti);
            uvR31TdRtsRj.qLLw0g();
            return true;
        }

        @JvmStatic
        public final AfGFIA openMenuFragment(FragmentActivity activity, int containerViewId, SFMenuModel sfMenuModel) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return openMenuFragment(activity, supportFragmentManager, containerViewId, sfMenuModel);
        }

        private Companion() {
        }

        public static /* synthetic */ AfGFIA openMenuFragment$default(Companion companion, VaiTyLF vaiTyLF, FragmentManager fragmentManager, int i10, SFMenuModel sFMenuModel, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                i10 = R.id.content;
            }
            return companion.openMenuFragment(vaiTyLF, fragmentManager, i10, sFMenuModel);
        }

        public static /* synthetic */ boolean dismissMenuFragment$default(Companion companion, FragmentActivity fragmentActivity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = SFMenuFragment.TAG;
            }
            return companion.dismissMenuFragment(fragmentActivity, str);
        }

        @JvmStatic
        public final AfGFIA openMenuFragment(VaiTyLF viewModelStoreOwner, FragmentManager fragmentManager, int containerViewId, SFMenuModel sfMenuModel) {
            Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
            Objects.toString(sfMenuModel.getActionModelList());
            if (sfMenuModel.getActionModelList().isEmpty()) {
                return null;
            }
            SFMenuFragment sFMenuFragment = new SFMenuFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("sf_menu_model", sfMenuModel);
            sFMenuFragment.setArguments(bundle);
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.nyeBEo(4097);
            String fragmentTag = sfMenuModel.getFragmentTag();
            if (fragmentTag == null) {
                fragmentTag = SFMenuFragment.TAG;
            }
            uvR31TdRtsRj.n84TFkA9(containerViewId, sFMenuFragment, fragmentTag);
            uvR31TdRtsRj.qLLw0g();
            sfMenuModel.getFragmentTag();
            return ((SFSharedMenuVM) KpPYc30.AAnYcst.zDWsfFRp(KpPYc30.aXYSYCVY, viewModelStoreOwner, null, null, 6, null).eszJ2B0a(SFSharedMenuVM.class)).getActionLiveData();
        }

        @JvmStatic
        public final boolean dismissMenuFragment(FragmentActivity activity, String fragmentTag) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return dismissMenuFragment(supportFragmentManager, fragmentTag);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.menusheet.fragment.SFMenuFragment$setupCustomMenuView$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"net/one97/storefront/client/menusheet/fragment/SFMenuFragment$setupCustomMenuView$1", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements ISFContainerDataProvider {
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
            return new Function0() { // from class: sq.LNd998w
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

    @JvmStatic
    public static final boolean dismissMenuFragment(FragmentActivity fragmentActivity, String str) {
        return INSTANCE.dismissMenuFragment(fragmentActivity, str);
    }

    private final Function2<SFActionModel, Integer, Unit> getImpressionLambda(String fragmentTag) {
        return (fragmentTag != null ? StringsKt.toIntOrNull(fragmentTag) : null) == null ? new Function2() { // from class: sq.MY3jR
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SFMenuFragment.getImpressionLambda$lambda$3((SFActionModel) obj, ((Integer) obj2).intValue());
            }
        } : new Function2() { // from class: sq.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SFMenuFragment.getImpressionLambda$lambda$4(this.njNibPNp, (SFActionModel) obj, ((Integer) obj2).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getImpressionLambda$lambda$4(SFMenuFragment sFMenuFragment, SFActionModel action, int i10) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.setFragmentTag(sFMenuFragment.getTag());
        action.setImpression(true);
        SFSharedMenuVM sFSharedMenuVM = sFMenuFragment.sharedViewModel;
        if (sFSharedMenuVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sFSharedMenuVM = null;
        }
        sFSharedMenuVM.getActionLiveData().postValue(action);
        action.toString();
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final AfGFIA openMenuFragment(FragmentActivity fragmentActivity, int i10, SFMenuModel sFMenuModel) {
        return INSTANCE.openMenuFragment(fragmentActivity, i10, sFMenuModel);
    }

    private final void renderUI(SFMenuModel sfMenuModel, boolean fromLifecycle) {
        SFActionModel cancelModel;
        String text;
        if (sfMenuModel != null && (cancelModel = sfMenuModel.getCancelModel()) != null && (text = cancelModel.getText()) != null) {
            SfLayoutMenuBinding sfLayoutMenuBinding = this.mBinder;
            if (sfLayoutMenuBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinder");
                sfLayoutMenuBinding = null;
            }
            sfLayoutMenuBinding.customMenuView.getDismissCancel().setText(text);
        }
        String bgColor = sfMenuModel != null ? sfMenuModel.getBgColor() : null;
        if (bgColor == null || bgColor.length() == 0) {
            return;
        }
        SfLayoutMenuBinding sfLayoutMenuBinding2 = this.mBinder;
        if (sfLayoutMenuBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            sfLayoutMenuBinding2 = null;
        }
        sfLayoutMenuBinding2.frameLayout.setBackgroundColor(SFSColorUtils.getParsedColor(sfMenuModel != null ? sfMenuModel.getBgColor() : null, requireContext(), net.one97.storefront.R.color.transparent));
    }

    private final void setupCustomMenuView(SFMenuModel menuModel) {
        updateMenuModel(menuModel, false);
        SfLayoutMenuBinding sfLayoutMenuBinding = this.mBinder;
        SFSharedMenuVM sFSharedMenuVM = null;
        if (sfLayoutMenuBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            sfLayoutMenuBinding = null;
        }
        sfLayoutMenuBinding.customMenuView.setCustomAction(new CustomAction.Builder().setISFContainerDataProvider(new AnonymousClass1()).build());
        SfLayoutMenuBinding sfLayoutMenuBinding2 = this.mBinder;
        if (sfLayoutMenuBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            sfLayoutMenuBinding2 = null;
        }
        CustomMenuView customMenuView = sfLayoutMenuBinding2.customMenuView;
        SFSharedMenuVM sFSharedMenuVM2 = this.sharedViewModel;
        if (sFSharedMenuVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        } else {
            sFSharedMenuVM = sFSharedMenuVM2;
        }
        AfGFIA actionLiveData = sFSharedMenuVM.getActionLiveData();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        customMenuView.setupMenu(menuModel, actionLiveData, viewLifecycleOwner, new Function1() { // from class: sq.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMenuFragment.setupCustomMenuView$lambda$1(this.njNibPNp, (SFActionModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCustomMenuView$lambda$1(SFMenuFragment sFMenuFragment, SFActionModel action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.getIsImpression();
        action.toString();
        if (!action.getIsImpression()) {
            SFSharedMenuVM sFSharedMenuVM = sFMenuFragment.sharedViewModel;
            if (sFSharedMenuVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
                sFSharedMenuVM = null;
            }
            sFSharedMenuVM.getActionLiveData().postValue(action);
        }
        return Unit.INSTANCE;
    }

    private final void updateMenuModel(SFMenuModel sfMenuModel, boolean fromLifecycle) {
        this.sfMenuModel = sfMenuModel;
        renderUI(sfMenuModel, fromLifecycle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.sharedViewModel = (SFSharedMenuVM) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(SFSharedMenuVM.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SfLayoutMenuBinding sfLayoutMenuBindingInflate = SfLayoutMenuBinding.inflate(inflater, container, false);
        this.mBinder = sfLayoutMenuBindingInflate;
        if (sfLayoutMenuBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            sfLayoutMenuBindingInflate = null;
        }
        return sfLayoutMenuBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        getTag();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SFMenuModel sFMenuModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.sharedViewModel = (SFSharedMenuVM) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(SFSharedMenuVM.class);
        Bundle arguments = getArguments();
        if (arguments == null || (sFMenuModel = (SFMenuModel) arguments.getParcelable("sf_menu_model")) == null) {
            return;
        }
        this.sfMenuModel = sFMenuModel;
        setupCustomMenuView(sFMenuModel);
    }

    @JvmStatic
    public static final boolean dismissMenuFragment(FragmentManager fragmentManager, String str) {
        return INSTANCE.dismissMenuFragment(fragmentManager, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getImpressionLambda$lambda$3(SFActionModel sFActionModel, int i10) {
        Intrinsics.checkNotNullParameter(sFActionModel, dmEsJK.bsOuPrVmj);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final AfGFIA openMenuFragment(VaiTyLF vaiTyLF, FragmentManager fragmentManager, int i10, SFMenuModel sFMenuModel) {
        return INSTANCE.openMenuFragment(vaiTyLF, fragmentManager, i10, sFMenuModel);
    }
}
