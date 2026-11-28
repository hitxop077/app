package net.one97.storefront.view.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.client.SFUIType;
import net.one97.storefront.client.internal.SFContainerImpl;
import net.one97.storefront.databinding.LayoutSfMenuItemBinding;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0011J+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u000fH\u0014¢\u0006\u0004\b(\u0010\u0011J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u001fH\u0014¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b-\u0010.J6\u00105\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t04\u0012\u0006\u0012\u0004\u0018\u000101032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0094@¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\u0006\u0012\u0002\b\u000307H\u0014¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0014¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010\u0011J\u000f\u0010@\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010\u0011J\u000f\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bA\u0010\u0011J\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u001b\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0F0EH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH\u0014¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010R\u001a\u0006\u0012\u0002\b\u00030F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lnet/one97/storefront/view/fragment/SFMenuItemFragment;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "<init>", "()V", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "verticalClickListener", "constructClickListener", "(Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;)Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "", "showLoader", "hideLoader", "showNoNetwork", "hideNoNetwork", "showErrorLayout", "", "isLoaderVisible", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "isHeaderSFSupported", "canHandleRender", "onBackPressSFSupported", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "dismissWithSlideDown", "shouldHandleViewsInitialization", "arguments", "processArguments", "(Landroid/os/Bundle;)V", "fragArguments", "isSFMenuData", "(Landroid/os/Bundle;)Z", "Lkotlinx/coroutines/QLaNltKD;", "uiCoroutineScope", "", "data", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "triggerPrefetchedResponseRendering", "(Lkotlinx/coroutines/QLaNltKD;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "getCustomClickListener", "()Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "isRVAnimationDisabled", "isCurvyV3DesignEnabled", "isDarkModeSupported", "", "getStorefrontUIType", "()Ljava/lang/String;", "Lkotlin/Function0;", "", "getPageObstructions", "()Lkotlin/jvm/functions/Function0;", "Lnet/one97/storefront/client/SFUIType;", "forceUIType", "()Lnet/one97/storefront/client/SFUIType;", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "getTooltipManager", "()Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "Lnet/one97/storefront/databinding/LayoutSfMenuItemBinding;", "binding", "Lnet/one97/storefront/databinding/LayoutSfMenuItemBinding;", SFAsyncDataSourceManager.DESTINATION_VIEWS, "Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFMenuItemFragment extends SFBaseFragment implements ISFContainerDataProvider {
    public static final int $stable = 8;
    private LayoutSfMenuItemBinding binding;
    private List<?> views;

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFMenuItemFragment$triggerPrefetchedResponseRendering$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.view.fragment.SFMenuItemFragment$triggerPrefetchedResponseRendering$2", f = "SFMenuItemFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $data;
        int label;
        final /* synthetic */ SFMenuItemFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, SFMenuItemFragment sFMenuItemFragment, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$data = obj;
            this.this$0 = sFMenuItemFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$data;
            if (obj2 instanceof List) {
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list != null) {
                    SFRVHybridAdapter.updateAdapter$default(this.this$0.getAdapter(), list, null, 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final VerticalVHClickListener constructClickListener(final VerticalVHClickListener verticalClickListener) {
        return new VerticalVHClickListener() { // from class: net.one97.storefront.view.fragment.SFMenuItemFragment.constructClickListener.1
            private final boolean handleItemClickDefault(Item item, int position) {
                Objects.toString(item);
                if (StringsKt.equals(item.getTag(), "cancel_button_tag", true)) {
                    this.dismissWithSlideDown();
                    return true;
                }
                this.dismissWithSlideDown();
                return false;
            }

            @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
            public boolean onItemClick(Item item, int position) {
                Intrinsics.checkNotNullParameter(item, "item");
                VerticalVHClickListener verticalVHClickListener = verticalClickListener;
                Boolean boolValueOf = verticalVHClickListener != null ? Boolean.valueOf(verticalVHClickListener.onItemClick(item, position)) : null;
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    return handleItemClickDefault(item, position);
                }
                Objects.toString(item);
                return boolValueOf.booleanValue();
            }

            @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
            public boolean onLocalVerticalViewAllClick(View view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                VerticalVHClickListener verticalVHClickListener = verticalClickListener;
                if (verticalVHClickListener != null) {
                    return verticalVHClickListener.onLocalVerticalViewAllClick(view, url);
                }
                return false;
            }

            @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
            public boolean onToggleClick(Item item, int position, boolean toggleValue) {
                Intrinsics.checkNotNullParameter(item, "item");
                VerticalVHClickListener verticalVHClickListener = verticalClickListener;
                if (verticalVHClickListener != null) {
                    return verticalVHClickListener.onToggleClick(item, position, toggleValue);
                }
                return false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissWithSlideDown$lambda$5(SFMenuItemFragment sFMenuItemFragment) {
        FragmentActivity activity = sFMenuItemFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList getPageObstructions$lambda$8() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(SFMenuItemFragment sFMenuItemFragment, ConstraintLayout constraintLayout) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(sFMenuItemFragment), null, null, new SFMenuItemFragment$onViewCreated$1$1(sFMenuItemFragment, constraintLayout, null), 3, null);
    }

    public static /* synthetic */ Object triggerPrefetchedResponseRendering$suspendImpl(SFMenuItemFragment sFMenuItemFragment, kotlinx.coroutines.QLaNltKD qLaNltKD, Object obj, Continuation<? super Function1<? super Continuation<? super Unit>, ? extends Object>> continuation) {
        return new AnonymousClass2(obj, sFMenuItemFragment, null);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean canHandleRender() {
        return true;
    }

    public final void dismissWithSlideDown() {
        LayoutSfMenuItemBinding layoutSfMenuItemBinding = this.binding;
        if (layoutSfMenuItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSfMenuItemBinding = null;
        }
        ConstraintLayout clMenuRoot = layoutSfMenuItemBinding.clMenuRoot;
        Intrinsics.checkNotNullExpressionValue(clMenuRoot, "clMenuRoot");
        clMenuRoot.animate().translationY(clMenuRoot.getHeight()).setDuration(200L).withEndAction(new Runnable() { // from class: net.one97.storefront.view.fragment.EY5bX
            @Override // java.lang.Runnable
            public final void run() {
                SFMenuItemFragment.dismissWithSlideDown$lambda$5(this.njNibPNp);
            }
        }).start();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFUIType forceUIType() {
        return SFUIType.UI_TYPE_V1;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public HashMap<String, Integer> getBundledIconMap() {
        return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public CustomAction getCustomAction() {
        Objects.toString(getAdapter().getCustomAction());
        return getAdapter().getCustomAction();
    }

    public VerticalVHClickListener getCustomClickListener() {
        return null;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new SFDataObserver() { // from class: net.one97.storefront.view.fragment.SFMenuItemFragment.getDataObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public MetaDetails getMetaDetails() {
        return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public Function0<List<android.view.View>> getPageObstructions() {
        return new Function0() { // from class: net.one97.storefront.view.fragment.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMenuItemFragment.getPageObstructions$lambda$8();
            }
        };
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        LayoutSfMenuItemBinding layoutSfMenuItemBinding = this.binding;
        if (layoutSfMenuItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSfMenuItemBinding = null;
        }
        RecyclerView rvMenu = layoutSfMenuItemBinding.rvMenu;
        Intrinsics.checkNotNullExpressionValue(rvMenu, "rvMenu");
        return rvMenu;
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

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFRVHybridAdapter<?> getVerticalAdapter() {
        SFRVHybridAdapter<?> verticalAdapter = super.getVerticalAdapter();
        verticalAdapter.setCustomAction(new CustomAction.Builder().hostVerticalClickListener(constructClickListener(getCustomClickListener())).setISFContainerDataProvider(this).build());
        CustomAction customAction = verticalAdapter.getCustomAction();
        Objects.toString(customAction != null ? customAction.getVerticalClickListener() : null);
        return verticalAdapter;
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

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isHomeExperimentEnabled() {
        return ISFContainerDataProvider.DefaultImpls.isHomeExperimentEnabled(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmColorSupported */
    public boolean get$isDarkMode() {
        return ISFContainerDataProvider.DefaultImpls.isPaytmColorSupported(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmDarkEnabled */
    public boolean get$isDark() {
        return ISFContainerDataProvider.DefaultImpls.isPaytmDarkEnabled(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isRVAnimationDisabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isSFMenuData(Bundle fragArguments) {
        return (fragArguments != null ? fragArguments.getSerializable("sf_menu_model") : null) instanceof List;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = (LayoutSfMenuItemBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.layout_sf_menu_item_, container, false);
        SFContainer sfManagerService = getSfManagerService();
        LayoutSfMenuItemBinding layoutSfMenuItemBinding = null;
        SFContainerImpl sFContainerImpl = sfManagerService instanceof SFContainerImpl ? (SFContainerImpl) sfManagerService : null;
        if (sFContainerImpl != null) {
            sFContainerImpl.setDirectRenderingEnabled(true);
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(SFConstants.SF_BG_COLOR) : null;
        if (Build.VERSION.SDK_INT <= 35) {
            LayoutSfMenuItemBinding layoutSfMenuItemBinding2 = this.binding;
            if (layoutSfMenuItemBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSfMenuItemBinding2 = null;
            }
            layoutSfMenuItemBinding2.actionBarTransparentOverlay.setVisibility(8);
            LayoutSfMenuItemBinding layoutSfMenuItemBinding3 = this.binding;
            if (layoutSfMenuItemBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSfMenuItemBinding3 = null;
            }
            layoutSfMenuItemBinding3.bottomBarTransparentOverlay.setVisibility(8);
        }
        if (string != null) {
            int parsedColor = SFSColorUtils.getParsedColor(string, getActivity());
            LayoutSfMenuItemBinding layoutSfMenuItemBinding4 = this.binding;
            if (layoutSfMenuItemBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSfMenuItemBinding4 = null;
            }
            layoutSfMenuItemBinding4.getRoot().setBackgroundColor(parsedColor);
            LayoutSfMenuItemBinding layoutSfMenuItemBinding5 = this.binding;
            if (layoutSfMenuItemBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSfMenuItemBinding5 = null;
            }
            layoutSfMenuItemBinding5.actionBarTransparentOverlay.setBackgroundColor(parsedColor);
            LayoutSfMenuItemBinding layoutSfMenuItemBinding6 = this.binding;
            if (layoutSfMenuItemBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSfMenuItemBinding6 = null;
            }
            layoutSfMenuItemBinding6.bottomBarTransparentOverlay.setBackgroundColor(parsedColor);
        } else {
            Context context = getContext();
            if (context != null) {
                LayoutSfMenuItemBinding layoutSfMenuItemBinding7 = this.binding;
                if (layoutSfMenuItemBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    layoutSfMenuItemBinding7 = null;
                }
                android.view.View view = layoutSfMenuItemBinding7.actionBarTransparentOverlay;
                int i10 = R.color.transparent;
                view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
                LayoutSfMenuItemBinding layoutSfMenuItemBinding8 = this.binding;
                if (layoutSfMenuItemBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    layoutSfMenuItemBinding8 = null;
                }
                layoutSfMenuItemBinding8.bottomBarTransparentOverlay.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
            }
        }
        LayoutSfMenuItemBinding layoutSfMenuItemBinding9 = this.binding;
        if (layoutSfMenuItemBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSfMenuItemBinding9 = null;
        }
        layoutSfMenuItemBinding9.getRoot().setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.fragment.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                this.njNibPNp.dismissWithSlideDown();
            }
        });
        LayoutSfMenuItemBinding layoutSfMenuItemBinding10 = this.binding;
        if (layoutSfMenuItemBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSfMenuItemBinding = layoutSfMenuItemBinding10;
        }
        android.view.View root = layoutSfMenuItemBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LayoutSfMenuItemBinding layoutSfMenuItemBinding = this.binding;
        LayoutSfMenuItemBinding layoutSfMenuItemBinding2 = null;
        if (layoutSfMenuItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSfMenuItemBinding = null;
        }
        final ConstraintLayout clMenuRoot = layoutSfMenuItemBinding.clMenuRoot;
        Intrinsics.checkNotNullExpressionValue(clMenuRoot, "clMenuRoot");
        LayoutSfMenuItemBinding layoutSfMenuItemBinding3 = this.binding;
        if (layoutSfMenuItemBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSfMenuItemBinding2 = layoutSfMenuItemBinding3;
        }
        layoutSfMenuItemBinding2.rvMenu.post(new Runnable() { // from class: net.one97.storefront.view.fragment.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                SFMenuItemFragment.onViewCreated$lambda$4(this.njNibPNp, clMenuRoot);
            }
        });
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void processArguments(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Serializable serializable = arguments.getSerializable("sf_menu_model");
        if (serializable != null) {
            if (serializable instanceof List) {
                this.views = (List) serializable;
            }
            setUrl("");
            setScreenName("");
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean shouldHandleViewsInitialization() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public Object triggerPrefetchedResponseRendering(kotlinx.coroutines.QLaNltKD qLaNltKD, Object obj, Continuation<? super Function1<? super Continuation<? super Unit>, ? extends Object>> continuation) {
        return triggerPrefetchedResponseRendering$suspendImpl(this, qLaNltKD, obj, continuation);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
    }
}
