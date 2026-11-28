package net.one97.storefront.client;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.GlobalCustomWidgetRegistry;
import net.one97.storefront.client.internal.SFDefaultGaListener;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.ISFRVObsProvider;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\b\u0002\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBS\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\b\u0002\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0012Bg\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\b\u0002\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0017J3\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J%\u0010-\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0013H\u0000¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u00103R\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R8\u0010?\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`>0\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lnet/one97/storefront/client/SFLifeCycleDataModel;", "", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "rvadapter", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "gaCallbackListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/listeners/IGAEnableListener;", "gaEnableListener", "<init>", "(Landroidx/lifecycle/RkdvoZ;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/client/SFRVHybridAdapter;Lnet/one97/storefront/common/StoreFrontGAHandler;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAEnableListener;)V", "Landroidx/fragment/app/FragmentManager;", "verticalFragmentManager", "(Landroidx/lifecycle/RkdvoZ;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/client/SFRVHybridAdapter;Lnet/one97/storefront/common/StoreFrontGAHandler;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAEnableListener;Landroidx/fragment/app/FragmentManager;)V", "Lkotlin/Function0;", "Ljava/util/ArrayList;", "Landroid/view/View;", "pageObstructions", "(Landroidx/lifecycle/RkdvoZ;Lkotlin/jvm/functions/Function0;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/client/SFRVHybridAdapter;Lnet/one97/storefront/common/StoreFrontGAHandler;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAEnableListener;Landroidx/fragment/app/FragmentManager;)V", "Ljava/util/HashMap;", "", "Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "registryMap", "validateGlobalCustomWidgetRegistry", "(Ljava/util/HashMap;)Ljava/util/HashMap;", "msg", "", "logGCW", "(Ljava/lang/String;)V", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "isfContainerDataProvider", "registerStorefrontDataProvider$storefront_release", "(Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;)V", "registerStorefrontDataProvider", "Lnet/one97/storefront/client/SFContainerModel;", "sfInitiateModel", "", "checkIfCacheRender", "registerGAListener$storefront_release", "(Lnet/one97/storefront/client/SFContainerModel;Lkotlin/jvm/functions/Function0;)V", "registerGAListener", "Landroidx/lifecycle/RkdvoZ;", "getLifecycleOwner", "()Landroidx/lifecycle/RkdvoZ;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getRvadapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "Lnet/one97/storefront/listeners/IGAEnableListener;", "Landroidx/fragment/app/FragmentManager;", "getVerticalFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setVerticalFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "Lkotlin/collections/ArrayList;", "pageObstructionLambda", "Lkotlin/jvm/functions/Function0;", "getPageObstructionLambda", "()Lkotlin/jvm/functions/Function0;", "setPageObstructionLambda", "(Lkotlin/jvm/functions/Function0;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFLifeCycleDataModel {
    public static final int $stable = 8;
    private final StoreFrontGAHandler gaCallbackListener;
    private final IGAEnableListener gaEnableListener;
    private final RkdvoZ lifecycleOwner;
    private Function0<? extends ArrayList<View>> pageObstructionLambda;
    private final RecyclerView recyclerView;
    private final SFRVHybridAdapter<?> rvadapter;
    private FragmentManager verticalFragmentManager;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView) {
        this(lifecycleOwner, recyclerView, (SFRVHybridAdapter) null, (StoreFrontGAHandler) null, (CustomAction) null, (IGAEnableListener) null, 60, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public static RkdvoZ aXYSYCVY(SFLifeCycleDataModel sFLifeCycleDataModel) {
        return sFLifeCycleDataModel.lifecycleOwner;
    }

    private final void logGCW(String msg) {
        GlobalCustomWidgetRegistry.INSTANCE.logMsg(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList pageObstructionLambda$lambda$0() {
        return new ArrayList();
    }

    private final HashMap<String, GlobalCustomWidgetHandler> validateGlobalCustomWidgetRegistry(HashMap<String, GlobalCustomWidgetHandler> registryMap) {
        ArrayList<String> arrayList = new ArrayList();
        Iterator<Map.Entry<String, GlobalCustomWidgetHandler>> it2 = registryMap.entrySet().iterator();
        while (it2.hasNext()) {
            String key = it2.next().getKey();
            GlobalCustomWidgetRegistry globalCustomWidgetRegistry = GlobalCustomWidgetRegistry.INSTANCE;
            int iIdFor$default = GlobalCustomWidgetRegistry.idFor$default(globalCustomWidgetRegistry, key, false, 2, null);
            String strStringFor = globalCustomWidgetRegistry.stringFor(iIdFor$default);
            if (iIdFor$default >= 0) {
                logGCW("ViewType " + key + " is not negative.");
                arrayList.add(key);
            } else if (!key.equals(strStringFor)) {
                logGCW("ViewType " + key + " is not correctly mapped to name " + strStringFor + ". skipping this widget");
                arrayList.add(key);
            }
        }
        for (String str : arrayList) {
            registryMap.remove(str);
            logGCW("Removed invalid global custom widget type: " + str + " with viewType " + str);
        }
        return registryMap;
    }

    public static Unit zDWsfFRp(final SFLifeCycleDataModel sFLifeCycleDataModel, final SFRVObserver sFRVObserver, CustomAction.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.hostLifeCycleOwnerListener(new LifeCycleModelListener() { // from class: net.one97.storefront.client.MY3jR
            @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
            public final RkdvoZ getLifeCycleOwner() {
                return SFLifeCycleDataModel.aXYSYCVY(this.njNibPNp);
            }
        });
        builder.hostRVObserver(new ISFRVObsProvider() { // from class: net.one97.storefront.client.AAnYcst
            @Override // net.one97.storefront.widgets.callback.ISFRVObsProvider
            public final SFRVObserver getRVObserver() {
                return SFLifeCycleDataModel.eLbhX59K(sFRVObserver);
            }
        });
        return Unit.INSTANCE;
    }

    public final RkdvoZ getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final Function0<ArrayList<View>> getPageObstructionLambda() {
        return this.pageObstructionLambda;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final SFRVHybridAdapter<?> getRvadapter() {
        return this.rvadapter;
    }

    public final FragmentManager getVerticalFragmentManager() {
        return this.verticalFragmentManager;
    }

    public final void registerGAListener$storefront_release(final SFContainerModel sfInitiateModel, final Function0<Boolean> checkIfCacheRender) {
        Intrinsics.checkNotNullParameter(sfInitiateModel, "sfInitiateModel");
        Intrinsics.checkNotNullParameter(checkIfCacheRender, "checkIfCacheRender");
        this.rvadapter.setGaListener("not_implemented".equals(this.gaCallbackListener.getVerticalID()) ? new StoreFrontGAHandler() { // from class: net.one97.storefront.client.SFLifeCycleDataModel$registerGAListener$1
            @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
            public void fireImpression(Item item, int position) {
                if (this.this$0.gaEnableListener.isGAEnabled() && checkIfCacheRender.invoke().booleanValue()) {
                    super.fireImpression(item, position);
                }
            }

            @Override // net.one97.storefront.listeners.IClientListener
            public int getClient() {
                return sfInitiateModel.getClientType();
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                return sfInitiateModel.getVerticalName();
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                return sfInitiateModel.getVerticalName();
            }

            @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAClickListener
            public void onItemClick(Item item, int position, boolean isCustomGA) {
                if (this.this$0.gaEnableListener.isGAEnabled() && checkIfCacheRender.invoke().booleanValue()) {
                    super.onItemClick(item, position, isCustomGA);
                }
            }
        } : this.gaCallbackListener);
    }

    public final void registerStorefrontDataProvider$storefront_release(ISFContainerDataProvider isfContainerDataProvider) {
        ISFRVObsProvider sfRVProvider;
        SFRVObserver rVObserver;
        Intrinsics.checkNotNullParameter(isfContainerDataProvider, "isfContainerDataProvider");
        CustomAction customAction = this.rvadapter.getCustomAction();
        if (customAction != null) {
            customAction.setIsfContainerDataProvider(isfContainerDataProvider);
        }
        CustomAction customAction2 = this.rvadapter.getCustomAction();
        if (customAction2 == null || (sfRVProvider = customAction2.getSfRVProvider()) == null || (rVObserver = sfRVProvider.getRVObserver()) == null) {
            return;
        }
        ITooltipManager tooltipManager = isfContainerDataProvider.getTooltipManager();
        rVObserver.setTooltipManager(tooltipManager instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager : null);
    }

    public final void setPageObstructionLambda(Function0<? extends ArrayList<View>> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.pageObstructionLambda = function0;
    }

    public final void setVerticalFragmentManager(FragmentManager fragmentManager) {
        this.verticalFragmentManager = fragmentManager;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter) {
        this(lifecycleOwner, recyclerView, rvadapter, (StoreFrontGAHandler) null, (CustomAction) null, (IGAEnableListener) null, 56, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter, StoreFrontGAHandler gaCallbackListener) {
        this(lifecycleOwner, recyclerView, rvadapter, gaCallbackListener, (CustomAction) null, (IGAEnableListener) null, 48, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
        Intrinsics.checkNotNullParameter(gaCallbackListener, "gaCallbackListener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter, StoreFrontGAHandler gaCallbackListener, CustomAction customAction) {
        this(lifecycleOwner, recyclerView, rvadapter, gaCallbackListener, customAction, (IGAEnableListener) null, 32, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
        Intrinsics.checkNotNullParameter(gaCallbackListener, "gaCallbackListener");
    }

    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter, StoreFrontGAHandler gaCallbackListener, CustomAction customAction, IGAEnableListener gaEnableListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
        Intrinsics.checkNotNullParameter(gaCallbackListener, "gaCallbackListener");
        Intrinsics.checkNotNullParameter(gaEnableListener, "gaEnableListener");
        this.lifecycleOwner = lifecycleOwner;
        this.recyclerView = recyclerView;
        this.rvadapter = rvadapter;
        this.gaCallbackListener = gaCallbackListener;
        this.gaEnableListener = gaEnableListener;
        this.pageObstructionLambda = new Function0() { // from class: net.one97.storefront.client.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFLifeCycleDataModel.pageObstructionLambda$lambda$0();
            }
        };
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: net.one97.storefront.client.SFLifeCycleDataModel$5$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
            public void onLayoutChildren(RecyclerView.Jg4Z0Io9 recycler, RecyclerView.IMpOqqn state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        });
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.setItemPrefetchEnabled(false);
        }
        final SFRVObserver sFRVObserver = new SFRVObserver(recyclerView, CustomActionHelper.INSTANCE.getHostActivity(recyclerView.getContext(), customAction));
        rvadapter.setCustomAction(new CustomAction.Builder().clone$storefront_release(customAction, new Function1() { // from class: net.one97.storefront.client.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFLifeCycleDataModel.zDWsfFRp(this.njNibPNp, sFRVObserver, (CustomAction.Builder) obj);
            }
        }));
        rvadapter.setFragmentManager(this.verticalFragmentManager);
        HashMap<String, GlobalCustomWidgetHandler> globalCustomWidgetRegistryMap = SFArtifact.getInstance().getCommunicationListener().getGlobalCustomWidgetRegistryMap();
        Intrinsics.checkNotNull(globalCustomWidgetRegistryMap);
        rvadapter.setupGlobalVHProvider(validateGlobalCustomWidgetRegistry(globalCustomWidgetRegistryMap));
        recyclerView.setAdapter(rvadapter);
    }

    public /* synthetic */ SFLifeCycleDataModel(RkdvoZ rkdvoZ, RecyclerView recyclerView, SFRVHybridAdapter sFRVHybridAdapter, StoreFrontGAHandler storeFrontGAHandler, CustomAction customAction, IGAEnableListener iGAEnableListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rkdvoZ, recyclerView, (i10 & 4) != 0 ? new SFRVAdapterV2(null, 1, 0 == true ? 1 : 0) : sFRVHybridAdapter, (i10 & 8) != 0 ? new SFDefaultGaListener() : storeFrontGAHandler, (i10 & 16) != 0 ? null : customAction, (i10 & 32) != 0 ? new IGAEnableListener() { // from class: net.one97.storefront.client.SFLifeCycleDataModel.1
            @Override // net.one97.storefront.listeners.IGAEnableListener
            public boolean isGAEnabled() {
                return true;
            }
        } : iGAEnableListener);
    }

    public /* synthetic */ SFLifeCycleDataModel(RkdvoZ rkdvoZ, RecyclerView recyclerView, SFRVHybridAdapter sFRVHybridAdapter, StoreFrontGAHandler storeFrontGAHandler, CustomAction customAction, IGAEnableListener iGAEnableListener, FragmentManager fragmentManager, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rkdvoZ, recyclerView, (i10 & 4) != 0 ? new SFRVAdapterV2(null, 1, 0 == true ? 1 : 0) : sFRVHybridAdapter, (i10 & 8) != 0 ? new SFDefaultGaListener() : storeFrontGAHandler, (i10 & 16) != 0 ? null : customAction, (i10 & 32) != 0 ? new IGAEnableListener() { // from class: net.one97.storefront.client.SFLifeCycleDataModel.2
            @Override // net.one97.storefront.listeners.IGAEnableListener
            public boolean isGAEnabled() {
                return true;
            }
        } : iGAEnableListener, (i10 & 64) != 0 ? null : fragmentManager);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter, StoreFrontGAHandler gaCallbackListener, CustomAction customAction, IGAEnableListener gaEnableListener, FragmentManager fragmentManager) {
        this(lifecycleOwner, recyclerView, rvadapter, gaCallbackListener, customAction, gaEnableListener);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
        Intrinsics.checkNotNullParameter(gaCallbackListener, "gaCallbackListener");
        Intrinsics.checkNotNullParameter(gaEnableListener, "gaEnableListener");
        this.verticalFragmentManager = fragmentManager;
    }

    public static SFRVObserver eLbhX59K(SFRVObserver sFRVObserver) {
        return sFRVObserver;
    }

    public /* synthetic */ SFLifeCycleDataModel(RkdvoZ rkdvoZ, Function0 function0, RecyclerView recyclerView, SFRVHybridAdapter sFRVHybridAdapter, StoreFrontGAHandler storeFrontGAHandler, CustomAction customAction, IGAEnableListener iGAEnableListener, FragmentManager fragmentManager, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        SFRVHybridAdapter sFRVAdapterV2;
        androidx.recyclerview.widget.JQAVH.XbU7b xbU7b = null;
        byte b10 = 0;
        if ((i10 & 8) != 0) {
            sFRVAdapterV2 = new SFRVAdapterV2(xbU7b, 1, b10 == true ? 1 : 0);
        } else {
            sFRVAdapterV2 = sFRVHybridAdapter;
        }
        this(rkdvoZ, (Function0<? extends ArrayList<View>>) function0, recyclerView, (SFRVHybridAdapter<?>) sFRVAdapterV2, (i10 & 16) != 0 ? new SFDefaultGaListener() : storeFrontGAHandler, (i10 & 32) != 0 ? null : customAction, (i10 & 64) != 0 ? new IGAEnableListener() { // from class: net.one97.storefront.client.SFLifeCycleDataModel.3
            @Override // net.one97.storefront.listeners.IGAEnableListener
            public boolean isGAEnabled() {
                return true;
            }
        } : iGAEnableListener, (i10 & 128) != 0 ? null : fragmentManager);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFLifeCycleDataModel(RkdvoZ lifecycleOwner, Function0<? extends ArrayList<View>> pageObstructions, RecyclerView recyclerView, SFRVHybridAdapter<?> rvadapter, StoreFrontGAHandler gaCallbackListener, CustomAction customAction, IGAEnableListener gaEnableListener, FragmentManager fragmentManager) {
        this(lifecycleOwner, recyclerView, rvadapter, gaCallbackListener, customAction, gaEnableListener);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pageObstructions, "pageObstructions");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(rvadapter, "rvadapter");
        Intrinsics.checkNotNullParameter(gaCallbackListener, "gaCallbackListener");
        Intrinsics.checkNotNullParameter(gaEnableListener, "gaEnableListener");
        this.pageObstructionLambda = pageObstructions;
        LogUtils.d("ads-obstruction", "in new constructor " + pageObstructions.invoke());
        this.verticalFragmentManager = fragmentManager;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: net.one97.storefront.client.SFLifeCycleDataModel$4$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
            public void onLayoutChildren(RecyclerView.Jg4Z0Io9 recycler, RecyclerView.IMpOqqn state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        });
        rvadapter.setFragmentManager(fragmentManager);
        recyclerView.setAdapter(rvadapter);
    }
}
