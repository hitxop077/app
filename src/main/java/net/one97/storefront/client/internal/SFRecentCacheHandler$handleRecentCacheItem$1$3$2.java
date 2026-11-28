package net.one97.storefront.client.internal;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentCacheHandler$handleRecentCacheItem$1$3$2", f = "SFRecentCacheHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFRecentCacheHandler$handleRecentCacheItem$1$3$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ HighOperationClassModelV2 $dataModel;
    final /* synthetic */ View $lastProgressWidget;
    final /* synthetic */ SFRVHybridAdapter<?> $rv;
    final /* synthetic */ SFRecentCacheItem $sfRecentCacheItem;
    final /* synthetic */ Ref.IntRef $viewPos;
    final /* synthetic */ Ref.ObjectRef<ArrayList<View>> $views;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRecentCacheHandler$handleRecentCacheItem$1$3$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRecentCacheHandler$handleRecentCacheItem$1$3$2$3", f = "SFRecentCacheHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ SFRVHybridAdapter<?> $rv;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Item item, SFRVHybridAdapter<?> sFRVHybridAdapter, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$rv = sFRVHybridAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$item, this.$rv, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IGAHandlerListener gaListener;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$item != null && (gaListener = this.$rv.getGaListener()) != null) {
                gaListener.fireImpressionItemCreated(this.$item, 0);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFRecentCacheHandler$handleRecentCacheItem$1$3$2(View view, SFRecentCacheItem sFRecentCacheItem, Ref.IntRef intRef, SFRVHybridAdapter<?> sFRVHybridAdapter, Ref.ObjectRef<ArrayList<View>> objectRef, HighOperationClassModelV2 highOperationClassModelV2, Continuation<? super SFRecentCacheHandler$handleRecentCacheItem$1$3$2> continuation) {
        super(2, continuation);
        this.$lastProgressWidget = view;
        this.$sfRecentCacheItem = sFRecentCacheItem;
        this.$viewPos = intRef;
        this.$rv = sFRVHybridAdapter;
        this.$views = objectRef;
        this.$dataModel = highOperationClassModelV2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invokeSuspend$lambda$2(Ref.ObjectRef objectRef, SFRVHybridAdapter sFRVHybridAdapter) {
        RecyclerView.VI3TfJlk layoutManager;
        T tOnSaveInstanceState = 0;
        tOnSaveInstanceState = 0;
        tOnSaveInstanceState = 0;
        try {
            RecyclerView recyclerView = sFRVHybridAdapter.getRecyclerView();
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                tOnSaveInstanceState = layoutManager.onSaveInstanceState();
            }
        } catch (NullPointerException e10) {
            LogUtils.e("SFContainerImpl", "Error saving layout state in recent cache handler", e10);
        }
        objectRef.element = tOnSaveInstanceState;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$4(Ref.ObjectRef objectRef, SFRVHybridAdapter sFRVHybridAdapter) {
        RecyclerView recyclerView;
        RecyclerView.VI3TfJlk layoutManager;
        Parcelable parcelable = (Parcelable) objectRef.element;
        if (parcelable == null || (recyclerView = sFRVHybridAdapter.getRecyclerView()) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void invokeSuspend$lambda$5(Ref.ObjectRef objectRef, View view, Function0 function0) {
        ((ArrayList) objectRef.element).size();
        ((ArrayList) objectRef.element).indexOf(view);
        view.getItems().size();
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SFRecentCacheHandler$handleRecentCacheItem$1$3$2 sFRecentCacheHandler$handleRecentCacheItem$1$3$2 = new SFRecentCacheHandler$handleRecentCacheItem$1$3$2(this.$lastProgressWidget, this.$sfRecentCacheItem, this.$viewPos, this.$rv, this.$views, this.$dataModel, continuation);
        sFRecentCacheHandler$handleRecentCacheItem$1$3$2.L$0 = obj;
        return sFRecentCacheHandler$handleRecentCacheItem$1$3$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
        View view = this.$lastProgressWidget;
        List<Item> list = view.mItems;
        if (list != null) {
            List<Item> list2 = list;
            view.mItems = !list2.isEmpty() ? new ArrayList(list2) : new ArrayList();
        } else {
            view.mItems = new ArrayList();
        }
        this.$lastProgressWidget.setItemData(false);
        this.$lastProgressWidget.getType();
        this.$lastProgressWidget.getItems().size();
        SFRecentCacheItem sFRecentCacheItem = this.$sfRecentCacheItem;
        Item item = sFRecentCacheItem != null ? sFRecentCacheItem.getItem() : null;
        if (item != null) {
            item.setParentPosition(this.$lastProgressWidget.getGaData());
        }
        if (item != null) {
            item.setGaData(this.$lastProgressWidget.getGaData());
        }
        if (item != null) {
            item.setItemListSize(this.$lastProgressWidget.getItems().size() + 1);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eszJ2B0a(), null, new AnonymousClass3(item, this.$rv, null), 2, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final SFRVHybridAdapter<?> sFRVHybridAdapter = this.$rv;
        final Function0 function0 = new Function0() { // from class: net.one97.storefront.client.internal.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFRecentCacheHandler$handleRecentCacheItem$1$3$2.invokeSuspend$lambda$2(objectRef, sFRVHybridAdapter);
            }
        };
        if (this.$viewPos.element == -1) {
            final SFRVHybridAdapter<?> sFRVHybridAdapter2 = this.$rv;
            ArrayList<View> arrayList = this.$views.element;
            Runnable runnable = new Runnable() { // from class: net.one97.storefront.client.internal.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    SFRecentCacheHandler$handleRecentCacheItem$1$3$2.invokeSuspend$lambda$4(objectRef, sFRVHybridAdapter2);
                }
            };
            final Ref.ObjectRef<ArrayList<View>> objectRef2 = this.$views;
            final View view2 = this.$lastProgressWidget;
            sFRVHybridAdapter2.updateAdapter(arrayList, runnable, new Runnable() { // from class: net.one97.storefront.client.internal.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    SFRecentCacheHandler$handleRecentCacheItem$1$3$2.invokeSuspend$lambda$5(objectRef2, view2, function0);
                }
            });
        } else {
            HighOperationClassModelV2 highOperationClassModelV2 = this.$dataModel;
            if (highOperationClassModelV2 == null || highOperationClassModelV2.getOperation() != SFConstants.UPDATE_CACHE_ITEM) {
                HighOperationClassModelV2 highOperationClassModelV3 = this.$dataModel;
                if (highOperationClassModelV3 != null && highOperationClassModelV3.getOperation() == SFConstants.DELETE_CACHE_ITEM) {
                    RecoUtils recoUtils = new RecoUtils();
                    List<Item> items = this.$lastProgressWidget.getItems();
                    Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                    ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null);
                    if (filteredItemList$default == null || filteredItemList$default.isEmpty()) {
                        int i10 = this.$viewPos.element;
                        this.$lastProgressWidget.getItems().size();
                        this.$rv.notifyModelRemovedWithModel(this.$viewPos.element, this.$lastProgressWidget);
                    } else {
                        int i11 = this.$viewPos.element;
                        this.$lastProgressWidget.getItems().size();
                        this.$rv.notifyModelChanged(this.$viewPos.element);
                    }
                }
            } else {
                int i12 = this.$viewPos.element;
                this.$lastProgressWidget.getItems().size();
                this.$rv.notifyModelChanged(this.$viewPos.element);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFRecentCacheHandler$handleRecentCacheItem$1$3$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
