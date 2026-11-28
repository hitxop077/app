package net.one97.storefront.view.viewholder;

import android.app.Activity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFUrgenCommsFluxActions;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.DotsIndicatorDecoration;
import net.one97.storefront.databinding.LytUrgentCommsBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.RecoUtilsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.view.actions.UrgentCommsListener;
import net.one97.storefront.view.adapter.UrgentCommsAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.SFListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 X2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001XB)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J'\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\n2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b,\u0010\u001eJ!\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000f¢\u0006\u0004\b5\u0010\u0013J\u000f\u00106\u001a\u000201H\u0016¢\u0006\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0016\u0010<\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER6\u0010H\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0018\u00010Fj\n\u0012\u0004\u0012\u00020\u0019\u0018\u0001`G8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lnet/one97/storefront/view/viewholder/UrgentCommsVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lcom/paytm/eventflux/sdk/JQAVH;", "Lnet/one97/storefront/client/internal/SFUrgenCommsFluxActions;", "Lnet/one97/storefront/databinding/LytUrgentCommsBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "listener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "type", "<init>", "(Lnet/one97/storefront/databinding/LytUrgentCommsBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;I)V", "pos", "", "updateList", "(I)V", "updateItemDecoration", "()V", "count", "closeCountText", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "Lnet/one97/storefront/modal/sfcommon/Item;", "list", "setUpRecyclerAndBindingParams", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;)V", "updateAccessibility", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/customviews/DotsIndicatorDecoration;", "getDotIndicator", "()Lnet/one97/storefront/customviews/DotsIndicatorDecoration;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setSnapHelper", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/recyclerview/widget/RecyclerView;)V", "lastItemPosition", "", "items", "", "isLastPosInRange", "(ILjava/util/List;)Z", "doBinding", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "onViewDetachedFromWindow", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/View;)V", "", "data", "removeItem", "(Ljava/lang/String;)V", "registerFluxManager", "getPublisherName", "()Ljava/lang/String;", "Lnet/one97/storefront/databinding/LytUrgentCommsBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "I", "isCarouselNeeded", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "dotsIndicator", "Lnet/one97/storefront/customviews/DotsIndicatorDecoration;", "mView", "Lnet/one97/storefront/modal/sfcommon/View;", "Lnet/one97/storefront/view/adapter/UrgentCommsAdapter;", "adapter", "Lnet/one97/storefront/view/adapter/UrgentCommsAdapter;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "filteredList", "Ljava/util/ArrayList;", "getFilteredList", "()Ljava/util/ArrayList;", "setFilteredList", "(Ljava/util/ArrayList;)V", "Lnet/one97/storefront/view/actions/UrgentCommsListener;", "urgentCommsListener", "Lnet/one97/storefront/view/actions/UrgentCommsListener;", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "getSfFluxManager", "()Lnet/one97/storefront/client/internal/SFFluxManager;", "setSfFluxManager", "(Lnet/one97/storefront/client/internal/SFFluxManager;)V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrgentCommsVH extends ClickableRVChildViewHolder implements com.paytm.eventflux.sdk.JQAVH, SFUrgenCommsFluxActions {
    public static final float GAP = 14.0f;
    private UrgentCommsAdapter adapter;
    private final LytUrgentCommsBinding binding;
    private final CustomAction customAction;
    private DotsIndicatorDecoration dotsIndicator;
    private ArrayList<Item> filteredList;
    private boolean isCarouselNeeded;
    private final IGAHandlerListener listener;
    private View mView;
    private RecyclerView recyclerView;
    private SFFluxManager sfFluxManager;
    private final int type;
    private final UrgentCommsListener urgentCommsListener;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrgentCommsVH(LytUrgentCommsBinding binding, IGAHandlerListener listener, CustomAction customAction, int i10) {
        super(binding, listener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding = binding;
        this.listener = listener;
        this.customAction = customAction;
        this.type = i10;
        UrgentCommsListener urgentCommsListener = new UrgentCommsListener() { // from class: net.one97.storefront.view.viewholder.UrgentCommsVH$urgentCommsListener$1
            @Override // net.one97.storefront.view.actions.UrgentCommsListener
            public void updateAdapter(int pos) {
                ArrayList<Item> filteredList = this.this$0.getFilteredList();
                if (filteredList != null) {
                    filteredList.size();
                }
                this.this$0.updateList(pos);
                this.this$0.updateItemDecoration();
                ArrayList<Item> filteredList2 = this.this$0.getFilteredList();
                if (filteredList2 != null) {
                    filteredList2.size();
                }
            }
        };
        this.urgentCommsListener = urgentCommsListener;
        this.sfFluxManager = new SFFluxManager(this);
        this.dotsIndicator = getDotIndicator();
        RecyclerView recyclerView = binding.accUrgentCommsRv;
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        this.adapter = new UrgentCommsAdapter(null, null, listener, customAction, urgentCommsListener);
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setAdapter(this.adapter);
        registerFluxManager();
    }

    private final void closeCountText(int count) {
        CustomAction customAction;
        SFListener sfListener;
        if (count != 0 || (customAction = this.customAction) == null || (sfListener = customAction.getSfListener()) == null) {
            return;
        }
        sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), this.mView);
    }

    private final DotsIndicatorDecoration getDotIndicator() {
        return new DotsIndicatorDecoration(this.binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.radius_banner), this.binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.dimen_8dp), 0, SFSColorUtils.getParsedColor("", getContext(), R.color.color_CACACA), resolveColorInVH(SFPalette.BG.BANNER_INDICATOR_ACTIVE, (String) null, R.color.color_00B8F5), ViewUtils.convertDpToPixel(14.0f, this.binding.getRoot().getContext()));
    }

    private final boolean isLastPosInRange(int lastItemPosition, List<? extends Item> items) {
        return (items == null || lastItemPosition == -1 || lastItemPosition >= items.size()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeItem$lambda$7$lambda$6$lambda$5$lambda$4(UrgentCommsVH urgentCommsVH, int i10) {
        UrgentCommsAdapter urgentCommsAdapter = urgentCommsVH.adapter;
        if (urgentCommsAdapter != null) {
            urgentCommsAdapter.notifyItemRemoved(i10);
        }
        urgentCommsVH.urgentCommsListener.updateAdapter(i10);
    }

    private final void setSnapHelper(View view, RecyclerView recyclerView) {
        DotsIndicatorDecoration dotsIndicatorDecoration;
        ArrayList<Item> arrayList = this.filteredList;
        if (arrayList != null && arrayList != null && (!arrayList.isEmpty())) {
            ArrayList<Item> arrayList2 = this.filteredList;
            Integer numValueOf = arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 1) {
                if (recyclerView.getItemDecorationCount() == 0 && (dotsIndicatorDecoration = this.dotsIndicator) != null) {
                    Intrinsics.checkNotNull(dotsIndicatorDecoration);
                    recyclerView.addItemDecoration(dotsIndicatorDecoration);
                }
                new androidx.recyclerview.widget.Jg4Z0Io9().attachToRecyclerView(recyclerView);
                return;
            }
        }
        new androidx.recyclerview.widget.VI3TfJlk().attachToRecyclerView(recyclerView);
        if (recyclerView.getItemDecorationCount() <= 0 || !(recyclerView.getItemDecorationAt(0) instanceof DotsIndicatorDecoration)) {
            return;
        }
        recyclerView.removeItemDecorationAt(0);
    }

    private final void setUpRecyclerAndBindingParams(View view, List<Item> list) {
        if (view != null) {
            SFJsonObject propertiesMap = view.getPropertiesMap();
            boolean z10 = false;
            if (propertiesMap != null && propertiesMap.getBoolean("carousel")) {
                z10 = true;
            }
            this.isCarouselNeeded = z10;
            list.size();
            UrgentCommsAdapter urgentCommsAdapter = this.adapter;
            if (urgentCommsAdapter != null) {
                urgentCommsAdapter.isCarouselNeeded(this.isCarouselNeeded);
            }
            UrgentCommsAdapter urgentCommsAdapter2 = this.adapter;
            if (urgentCommsAdapter2 != null) {
                urgentCommsAdapter2.setData(view, list, view.getId());
            }
            this.binding.setVariable(BR.adapter, this.adapter);
            this.binding.setVariable(BR.view, view);
            updateAccessibility(view);
        }
    }

    private final void updateAccessibility(View view) {
        if (view != null) {
            if (view.getAccessibility() != null && view.getAccessibility().getAccessibilityLabel() != null) {
                String accessibilityLabel = view.getAccessibility().getAccessibilityLabel();
                Intrinsics.checkNotNullExpressionValue(accessibilityLabel, "getAccessibilityLabel(...)");
                if (accessibilityLabel.length() != 0) {
                    this.binding.accMainLayout.setContentDescription(view.getAccessibility().getAccessibilityLabel());
                    return;
                }
            }
            this.binding.accMainLayout.setContentDescription(view.getTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateItemDecoration() {
        ArrayList<Item> arrayList;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null && recyclerView2.isComputingLayout()) {
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 != null) {
                recyclerView3.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.WLWkA
                    @Override // java.lang.Runnable
                    public final void run() {
                        UrgentCommsVH.updateItemDecoration$lambda$3(this.njNibPNp);
                    }
                });
                return;
            }
            return;
        }
        RecyclerView recyclerView4 = this.recyclerView;
        Integer numValueOf = recyclerView4 != null ? Integer.valueOf(recyclerView4.getItemDecorationCount()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            RecyclerView recyclerView5 = this.recyclerView;
            if (!((recyclerView5 != null ? recyclerView5.getItemDecorationAt(0) : null) instanceof DotsIndicatorDecoration) || (arrayList = this.filteredList) == null || arrayList.size() != 1 || (recyclerView = this.recyclerView) == null) {
                return;
            }
            recyclerView.removeItemDecorationAt(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateItemDecoration$lambda$3(UrgentCommsVH urgentCommsVH) {
        ArrayList<Item> arrayList;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = urgentCommsVH.recyclerView;
        Integer numValueOf = recyclerView2 != null ? Integer.valueOf(recyclerView2.getItemDecorationCount()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            RecyclerView recyclerView3 = urgentCommsVH.recyclerView;
            if (!((recyclerView3 != null ? recyclerView3.getItemDecorationAt(0) : null) instanceof DotsIndicatorDecoration) || (arrayList = urgentCommsVH.filteredList) == null || arrayList.size() != 1 || (recyclerView = urgentCommsVH.recyclerView) == null) {
                return;
            }
            recyclerView.removeItemDecorationAt(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateList(final int pos) {
        final ArrayList<Item> arrayList = this.filteredList;
        if (arrayList == null || arrayList.size() <= pos) {
            return;
        }
        final Function1 function1 = new Function1() { // from class: net.one97.storefront.view.viewholder.FkAZ9SA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UrgentCommsVH.updateList$lambda$2$lambda$0(arrayList, pos, (Item) obj));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: net.one97.storefront.view.viewholder.S2Bdu
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UrgentCommsVH.updateList$lambda$2$lambda$1(function1, obj);
            }
        });
        closeCountText(arrayList.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateList$lambda$2$lambda$0(ArrayList arrayList, int i10, Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strUniqueId = RecoUtilsKt.uniqueId(item);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        if (Intrinsics.areEqual(strUniqueId, RecoUtilsKt.uniqueId((Item) obj))) {
            new RecoUtils().addItemForCurrentSession(arrayList, i10);
        }
        String strUniqueId2 = RecoUtilsKt.uniqueId(item);
        Object obj2 = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        return Intrinsics.areEqual(strUniqueId2, RecoUtilsKt.uniqueId((Item) obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateList$lambda$2$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        this.mView = view;
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setOnFlingListener(null);
        RecoUtils recoUtils = new RecoUtils();
        List<Item> items = view != null ? view.getItems() : null;
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
        this.filteredList = RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null);
        RecoUtils recoUtils2 = new RecoUtils();
        ArrayList<Item> arrayList = this.filteredList;
        Intrinsics.checkNotNull(arrayList);
        this.filteredList = recoUtils2.getItemForCurrentSession(arrayList);
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        RecyclerView.VI3TfJlk layoutManager = recyclerView2.getLayoutManager();
        if (layoutManager != null && isLastPosInRange(view.getLastItemPosition(), view.getItems())) {
            layoutManager.scrollToPosition(view.getLastItemPosition());
        }
        view.setGaData(getGAData());
        ArrayList<Item> arrayList2 = this.filteredList;
        Intrinsics.checkNotNull(arrayList2);
        setUpRecyclerAndBindingParams(view, arrayList2);
        if (this.isCarouselNeeded) {
            RecyclerView recyclerView3 = this.recyclerView;
            Intrinsics.checkNotNull(recyclerView3);
            setSnapHelper(view, recyclerView3);
        }
        super.doBinding(view);
    }

    public final ArrayList<Item> getFilteredList() {
        return this.filteredList;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + UrgentCommsVH.class.getSimpleName();
    }

    public final SFFluxManager getSfFluxManager() {
        return this.sfFluxManager;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        if (view != null) {
            RecyclerView recyclerView = this.recyclerView;
            RecyclerView.VI3TfJlk layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            if (layoutManager instanceof LinearLayoutManager) {
                view.setLastItemPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
            }
        }
    }

    public final void registerFluxManager() {
        this.sfFluxManager.subscribe();
        Objects.toString(this.sfFluxManager);
    }

    @Override // net.one97.storefront.client.internal.SFUrgenCommsFluxActions
    public void removeItem(String data) {
        Activity hostActivity;
        if (data != null) {
            Thread.currentThread().getName();
            UrgentCommsAdapter urgentCommsAdapter = this.adapter;
            List<Item> items = urgentCommsAdapter != null ? urgentCommsAdapter.getItems() : null;
            Objects.toString(items);
            Iterator<Item> it2 = items != null ? items.iterator() : null;
            while (it2 != null && it2.hasNext()) {
                Item next = it2.next();
                next.getUniqueId();
                if (Intrinsics.areEqual(next.getUniqueId(), data)) {
                    final int iIndexOf = items.indexOf(next);
                    it2.remove();
                    new RecoUtils().dismissReco(next);
                    if (this.customAction != null && (hostActivity = CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction)) != null) {
                        hostActivity.runOnUiThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.B7bW3g
                            @Override // java.lang.Runnable
                            public final void run() {
                                UrgentCommsVH.removeItem$lambda$7$lambda$6$lambda$5$lambda$4(this.njNibPNp, iIndexOf);
                            }
                        });
                    }
                }
            }
        }
    }

    public final void setFilteredList(ArrayList<Item> arrayList) {
        this.filteredList = arrayList;
    }

    public final void setSfFluxManager(SFFluxManager sFFluxManager) {
        Intrinsics.checkNotNullParameter(sFFluxManager, "<set-?>");
        this.sfFluxManager = sFFluxManager;
    }
}
