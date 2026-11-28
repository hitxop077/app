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
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.client.internal.SFReminderHandler$handleItem$1$3$2", f = "SFReminderHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFReminderHandler$handleItem$1$3$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ HighOperationClassModelV2 $dataModel;
    final /* synthetic */ View $lastReco;
    final /* synthetic */ SFRVHybridAdapter<?> $rv;
    final /* synthetic */ SFCacheItem $sfCacheItem;
    final /* synthetic */ Ref.IntRef $viewPos;
    final /* synthetic */ Ref.ObjectRef<ArrayList<View>> $views;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFReminderHandler$handleItem$1$3$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFReminderHandler$handleItem$1$3$2$1", f = "SFReminderHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ SFRVHybridAdapter<?> $rv;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Item item, SFRVHybridAdapter<?> sFRVHybridAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$rv = sFRVHybridAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, this.$rv, continuation);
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReminderHandler$handleItem$1$3$2(View view, SFCacheItem sFCacheItem, Ref.IntRef intRef, SFRVHybridAdapter<?> sFRVHybridAdapter, Ref.ObjectRef<ArrayList<View>> objectRef, HighOperationClassModelV2 highOperationClassModelV2, Continuation<? super SFReminderHandler$handleItem$1$3$2> continuation) {
        super(2, continuation);
        this.$lastReco = view;
        this.$sfCacheItem = sFCacheItem;
        this.$viewPos = intRef;
        this.$rv = sFRVHybridAdapter;
        this.$views = objectRef;
        this.$dataModel = highOperationClassModelV2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef objectRef, SFRVHybridAdapter sFRVHybridAdapter) {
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
            LogUtils.e("SFContainerImpl", "Error saving layout state in reminder handler", e10);
        }
        objectRef.element = tOnSaveInstanceState;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(Ref.ObjectRef objectRef, SFRVHybridAdapter sFRVHybridAdapter) {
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
    public static final void invokeSuspend$lambda$3(Ref.ObjectRef objectRef, View view, Function0 function0) {
        ((ArrayList) objectRef.element).size();
        ((ArrayList) objectRef.element).indexOf(view);
        view.getItems().size();
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SFReminderHandler$handleItem$1$3$2 sFReminderHandler$handleItem$1$3$2 = new SFReminderHandler$handleItem$1$3$2(this.$lastReco, this.$sfCacheItem, this.$viewPos, this.$rv, this.$views, this.$dataModel, continuation);
        sFReminderHandler$handleItem$1$3$2.L$0 = obj;
        return sFReminderHandler$handleItem$1$3$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
        this.$lastReco.setItemData(false);
        this.$lastReco.getType();
        this.$lastReco.getItems().size();
        SFCacheItem sFCacheItem = this.$sfCacheItem;
        Item item = sFCacheItem != null ? sFCacheItem.getItem() : null;
        if (item != null) {
            item.setParentPosition(this.$lastReco.getGaData());
        }
        if (item != null) {
            item.setGaData(this.$lastReco.getGaData());
        }
        if (item != null) {
            item.setItemListSize(this.$lastReco.getItems().size() + 1);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eszJ2B0a(), null, new AnonymousClass1(item, this.$rv, null), 2, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final SFRVHybridAdapter<?> sFRVHybridAdapter = this.$rv;
        final Function0 function0 = new Function0() { // from class: net.one97.storefront.client.internal.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFReminderHandler$handleItem$1$3$2.invokeSuspend$lambda$0(objectRef, sFRVHybridAdapter);
            }
        };
        if (this.$viewPos.element == -1) {
            final SFRVHybridAdapter<?> sFRVHybridAdapter2 = this.$rv;
            ArrayList<View> arrayList = this.$views.element;
            Runnable runnable = new Runnable() { // from class: net.one97.storefront.client.internal.H8UuVVi
                @Override // java.lang.Runnable
                public final void run() {
                    SFReminderHandler$handleItem$1$3$2.invokeSuspend$lambda$2(objectRef, sFRVHybridAdapter2);
                }
            };
            final Ref.ObjectRef<ArrayList<View>> objectRef2 = this.$views;
            final View view = this.$lastReco;
            sFRVHybridAdapter2.updateAdapter(arrayList, runnable, new Runnable() { // from class: net.one97.storefront.client.internal.LksRT6
                @Override // java.lang.Runnable
                public final void run() {
                    SFReminderHandler$handleItem$1$3$2.invokeSuspend$lambda$3(objectRef2, view, function0);
                }
            });
        } else {
            HighOperationClassModelV2 highOperationClassModelV2 = this.$dataModel;
            if (highOperationClassModelV2 == null || highOperationClassModelV2.getOperation() != SFConstants.UPDATE_CACHE_ITEM) {
                HighOperationClassModelV2 highOperationClassModelV3 = this.$dataModel;
                if (highOperationClassModelV3 != null && highOperationClassModelV3.getOperation() == SFConstants.DELETE_CACHE_ITEM) {
                    RecoUtils recoUtils = new RecoUtils();
                    List<Item> items = this.$lastReco.getItems();
                    Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                    ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null);
                    if (filteredItemList$default == null || filteredItemList$default.isEmpty()) {
                        int i10 = this.$viewPos.element;
                        this.$lastReco.getItems().size();
                        this.$rv.notifyModelRemovedWithModel(this.$viewPos.element, this.$lastReco);
                    } else {
                        int i11 = this.$viewPos.element;
                        this.$lastReco.getItems().size();
                        this.$rv.notifyModelChanged(this.$viewPos.element);
                    }
                }
            } else {
                int i12 = this.$viewPos.element;
                this.$lastReco.getItems().size();
                this.$rv.notifyModelChanged(this.$viewPos.element);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFReminderHandler$handleItem$1$3$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
