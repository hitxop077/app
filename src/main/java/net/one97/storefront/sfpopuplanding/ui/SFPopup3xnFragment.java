package net.one97.storefront.sfpopuplanding.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.IMpOqqn;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.ga.SfPopupGAHandler;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfpopuplanding.adapter.SFPopupItemAdapter;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.decoration.GridItemDecoration;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010*\u001a\u00020(H\u0002J\b\u0010+\u001a\u00020(H\u0002J\u000e\u0010\u0013\u001a\u00020(2\u0006\u0010,\u001a\u00020\u0014J\u0014\u0010-\u001a\u00020(2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070/J\b\u00100\u001a\u00020\u0016H\u0016J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0/02H\u0016J\b\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020(H\u0002J)\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020\u00162\b\u00108\u001a\u0004\u0018\u00010\f2\b\u00109\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\u0014H\u0016J\b\u0010<\u001a\u00020\u0014H\u0016R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006>"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/ui/SFPopup3xnFragment;", "Landroidx/fragment/app/Fragment;", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "<init>", "()V", "list", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "adapterr", "Lnet/one97/storefront/sfpopuplanding/adapter/SFPopupItemAdapter;", "gridSize", "", "sfPopupView", "Lnet/one97/storefront/modal/sfcommon/View;", "rvSfPopup", "Landroidx/recyclerview/widget/RecyclerView;", "gaHandler", "Lnet/one97/storefront/ga/SfPopupGAHandler;", "updateList", "", "storefrontUIType", "", "traceMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "isCacheResponse", "()Z", "setCacheResponse", "(Z)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "setAdapter", "getArgument", "boolean", "updateItem", TooltipItemAddressModel.TYPE_ITEM, "", "getStorefrontUIType", "getPageObstructions", "Lkotlin/Function0;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "sendCustomEventForError", "logTrace", "flowName", "itemSize", "localListSize", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "isHomeExperimentEnabled", "isPaytmColorSupported", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPopup3xnFragment extends Fragment implements ISFContainerDataProvider {
    private SFPopupItemAdapter adapterr;
    private int gridSize;
    private ArrayList<Item> list;
    private RecyclerView rvSfPopup;
    private View sfPopupView;
    private boolean updateList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private SfPopupGAHandler gaHandler = new SfPopupGAHandler();
    private String storefrontUIType = "v1";
    private HashMap<String, Object> traceMap = new HashMap<>();
    private boolean isCacheResponse = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/ui/SFPopup3xnFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/storefront/sfpopuplanding/ui/SFPopup3xnFragment;", "gridSize", "", "items", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "sfPopupView", "Lnet/one97/storefront/modal/sfcommon/View;", "storefrontUIType", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SFPopup3xnFragment newInstance(int gridSize, ArrayList<Item> items, View sfPopupView, String storefrontUIType) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(sfPopupView, "sfPopupView");
            Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
            SFPopup3xnFragment sFPopup3xnFragment = new SFPopup3xnFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(SFConstants.SF_POPUP_GRID_SIZE, gridSize);
            bundle.putSerializable(SFConstants.SF_POPUP_ITEM_LIST, items);
            bundle.putSerializable(SFConstants.SF_POPUP_VIEW, sfPopupView);
            bundle.putSerializable("storefront_ui_type", storefrontUIType);
            sFPopup3xnFragment.setArguments(bundle);
            return sFPopup3xnFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.sfpopuplanding.ui.SFPopup3xnFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.sfpopuplanding.ui.SFPopup3xnFragment$onViewCreated$1", f = "SFPopup3xnFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27621 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C27621(Continuation<? super C27621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFPopup3xnFragment.this.new C27621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Item> items;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFPopup3xnFragment.this.getArgument();
            SFPopup3xnFragment sFPopup3xnFragment = SFPopup3xnFragment.this;
            sFPopup3xnFragment.traceMap = SFUtils.INSTANCE.getCustomTraceMap(sFPopup3xnFragment.sfPopupView);
            SFPopup3xnFragment sFPopup3xnFragment2 = SFPopup3xnFragment.this;
            View view = sFPopup3xnFragment2.sfPopupView;
            Integer numBoxInt = (view == null || (items = view.getItems()) == null) ? null : Boxing.boxInt(items.size());
            ArrayList arrayList = SFPopup3xnFragment.this.list;
            sFPopup3xnFragment2.logTrace("onViewCreated", numBoxInt, arrayList != null ? Boxing.boxInt(arrayList.size()) : null);
            SFPopup3xnFragment.this.setAdapter();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27621) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getArgument() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.gridSize = arguments.getInt(SFConstants.SF_POPUP_GRID_SIZE);
            Serializable serializable = arguments.getSerializable(SFConstants.SF_POPUP_ITEM_LIST);
            this.list = serializable instanceof ArrayList ? (ArrayList) serializable : null;
            String string = arguments.getString("storefront_ui_type");
            if (string == null) {
                string = "v1";
            }
            this.storefrontUIType = string;
            Serializable serializable2 = arguments.getSerializable(SFConstants.SF_POPUP_VIEW);
            this.sfPopupView = serializable2 instanceof View ? (View) serializable2 : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList getPageObstructions$lambda$3() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTrace(String flowName, Integer itemSize, Integer localListSize) {
        this.traceMap.put("event_label", flowName);
        this.traceMap.put("event_label4", Integer.valueOf(itemSize != null ? itemSize.intValue() : 0));
        if (itemSize != null && itemSize.intValue() == 0) {
            this.traceMap.put("event_label6", "item_not_found");
        }
        if (localListSize != null) {
            this.traceMap.put("event_label5", localListSize);
        }
    }

    @JvmStatic
    public static final SFPopup3xnFragment newInstance(int i10, ArrayList<Item> arrayList, View view, String str) {
        return INSTANCE.newInstance(i10, arrayList, view, str);
    }

    private final void sendCustomEventForError() {
        ISFCommunicationListener communicationListener;
        Context context = getContext();
        if (context != null) {
            this.traceMap.put("event_label3", Boolean.valueOf(this.isCacheResponse));
            SFArtifact sFArtifact = SFArtifact.getInstance();
            if (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) {
                return;
            }
            communicationListener.sendCustomEventWithMap("custom_event", this.traceMap, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdapter() {
        List<Item> items;
        this.adapterr = new SFPopupItemAdapter(new ArrayList(), this.sfPopupView, this.gaHandler, new CustomAction.Builder().setISFContainerDataProvider(this).build(), ViewHolderFactory.parseViewType(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID));
        GridItemDecoration gridItemDecoration = new GridItemDecoration((int) requireContext().getResources().getDimension(R.dimen.smart_4xn_item_horizontal_margin), (int) requireContext().getResources().getDimension(R.dimen.dimen_8dp));
        gridItemDecoration.setSpanCount(this.gridSize);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.gridSize);
        RecyclerView recyclerView = this.rvSfPopup;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapterr);
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.addItemDecoration(gridItemDecoration);
        }
        View view = this.sfPopupView;
        Integer numValueOf = (view == null || (items = view.getItems()) == null) ? null : Integer.valueOf(items.size());
        ArrayList<Item> arrayList = this.list;
        logTrace("setAdapter", numValueOf, arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        ArrayList<Item> arrayList2 = this.list;
        if (arrayList2 != null) {
            updateItem(arrayList2);
        }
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
    public Function0<List<android.view.View>> getPageObstructions() {
        return new Function0() { // from class: net.one97.storefront.sfpopuplanding.ui.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFPopup3xnFragment.getPageObstructions$lambda$3();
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
        return this.storefrontUIType;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public ITooltipManager getTooltipManager() {
        return new ITooltipManager() { // from class: net.one97.storefront.sfpopuplanding.ui.SFPopup3xnFragment.getTooltipManager.1
            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public boolean fetchWalkthroughRunningStatus() {
                return false;
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void setTooltipViewProvider(TooltipViewProvider tooltipViewProvider) {
                Intrinsics.checkNotNullParameter(tooltipViewProvider, "tooltipViewProvider");
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void enableTooltipFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void hideCurrentTooltip() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void resetWalkthroughFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void updateTooltipOnUpdate(int position) {
            }
        };
    }

    /* JADX INFO: renamed from: isCacheResponse, reason: from getter */
    public final boolean getIsCacheResponse() {
        return this.isCacheResponse;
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

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_sf_popup_3xn, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.rvSfPopup = (RecyclerView) view.findViewById(R.id.recycler_view);
        IMpOqqn.eszJ2B0a(this).aXYSYCVY(new C27621(null));
    }

    public final void setCacheResponse(boolean z10) {
        this.isCacheResponse = z10;
    }

    public final void updateItem(List<? extends Item> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = new ArrayList();
        List<? extends Item> list = item;
        arrayList.addAll(list);
        SFPopupItemAdapter sFPopupItemAdapter = this.adapterr;
        if (sFPopupItemAdapter != null) {
            sFPopupItemAdapter.setItems(arrayList, this.sfPopupView);
        }
        if (this.adapterr == null || this.rvSfPopup == null) {
            Integer numValueOf = Integer.valueOf(item.size());
            ArrayList<Item> arrayList2 = this.list;
            logTrace("updateItem_error", numValueOf, arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null);
        } else {
            Integer numValueOf2 = Integer.valueOf(item.size());
            ArrayList<Item> arrayList3 = this.list;
            logTrace("updateItem", numValueOf2, arrayList3 != null ? Integer.valueOf(arrayList3.size()) : null);
        }
        if (this.updateList) {
            ArrayList<Item> arrayList4 = this.list;
            if (arrayList4 != null) {
                arrayList4.clear();
            }
            ArrayList<Item> arrayList5 = this.list;
            if (arrayList5 != null) {
                arrayList5.addAll(list);
            }
        }
        sendCustomEventForError();
    }

    public final void updateList(boolean z10) {
        this.updateList = z10;
    }
}
