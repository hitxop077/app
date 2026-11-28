package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemReco4xRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.adapter.SmartRemainderAdapter;
import net.one97.storefront.view.customviews.CustomLinearLayoutManager;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010$\u001a\u00020\u00122\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001fj\b\u0012\u0004\u0012\u00020\u001b` 2\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010\u0016J\u000f\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010\u0016J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010\u0016J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\u0016J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010\u0016J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0012¢\u0006\u0004\b4\u0010\u0016J\u001d\u00109\u001a\u00020\u00122\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0012¢\u0006\u0004\b;\u0010\u0016J\u000f\u0010<\u001a\u00020\u000eH\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0012¢\u0006\u0004\b>\u0010\u0016J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010\u0016J\u0017\u0010B\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010E\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010KR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010LR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010#\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u00103R6\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001` 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010PR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001c\u0010w\u001a\b\u0012\u0004\u0012\u00020@0v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010KR\u0016\u0010z\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010PR\u0016\u0010{\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010KR\u0016\u0010|\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010PR\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0082\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010x¨\u0006\u0083\u0001"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartRemainderVH;", "Lnet/one97/storefront/view/viewholder/BaseHorizontalVH;", "Lcom/paytm/eventflux/sdk/JQAVH;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lnet/one97/storefront/databinding/ItemReco4xRvBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "listener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "type", "Landroid/view/ViewGroup;", "parent", "", "storefrontUiType", "<init>", "(Lnet/one97/storefront/databinding/ItemReco4xRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILandroid/view/ViewGroup;Ljava/lang/String;)V", "", "updateWidgetForV2AndDarkType", "(Lnet/one97/storefront/databinding/ItemReco4xRvBinding;)V", "showHideTitle", "()V", "count", "closeCountText", "(I)V", "hideShowMoreButton", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "postRefreshReminderEventFlux", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "filteredList", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "updateItemListInAdapter", "(Ljava/util/ArrayList;Lnet/one97/storefront/modal/sfcommon/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncScrollIndicatorWithPosition", "setupScrollListener", "setupScrollIndicator", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "setupScrollIndicatorWithCount", "updateScrollIndicator", "deselectAllDots", "selectCurrentDot", "updateIndicatorDots", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "registerPublisher", "Lcom/paytm/eventflux/sdk/HicDZW;", "sfEventType", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lcom/paytm/eventflux/sdk/HicDZW;Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "unRegisterPublisher", "getPublisherName", "()Ljava/lang/String;", "registerFluxManager", "unregisterFluxManager", "Landroid/view/View;", "textView", "handleMoreClick", "(Landroid/view/View;)V", "data", "refreshReminder", "(Ljava/lang/String;)V", "Lnet/one97/storefront/databinding/ItemReco4xRvBinding;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "I", "Landroid/view/ViewGroup;", "Ljava/lang/String;", "", "fluxSubscription", "Z", "Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;", "linearLayoutManager", "Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;", "getLinearLayoutManager", "()Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;", "setLinearLayoutManager", "(Lnet/one97/storefront/view/customviews/CustomLinearLayoutManager;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "Ljava/util/ArrayList;", "getFilteredList", "()Ljava/util/ArrayList;", "setFilteredList", "(Ljava/util/ArrayList;)V", "Lnet/one97/storefront/view/adapter/SmartRemainderAdapter;", "smartRemainderAdapter", "Lnet/one97/storefront/view/adapter/SmartRemainderAdapter;", "getSmartRemainderAdapter", "()Lnet/one97/storefront/view/adapter/SmartRemainderAdapter;", "setSmartRemainderAdapter", "(Lnet/one97/storefront/view/adapter/SmartRemainderAdapter;)V", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "getSfFluxManager", "()Lnet/one97/storefront/client/internal/SFFluxManager;", "setSfFluxManager", "(Lnet/one97/storefront/client/internal/SFFluxManager;)V", "Landroidx/recyclerview/widget/RkdvoZ;", "snapHelper", "Landroidx/recyclerview/widget/RkdvoZ;", "isPeakinMode", "Landroid/widget/LinearLayout;", "scrollIndicator", "Landroid/widget/LinearLayout;", "", "indicatorDots", "Ljava/util/List;", "scrollIndicatorCurrentPage", "isManuallyUpdatingIndicator", "previousItemCount", "isInitialSetup", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "smartRemainderListener", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "", "Lnet/one97/paytm/eventflux/EventType;", "pubEventTypes", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SmartRemainderVH extends BaseHorizontalVH implements com.paytm.eventflux.sdk.JQAVH, SFReminderFluxActions {
    public static final int $stable = 8;
    private final ItemReco4xRvBinding binding;
    private final CustomAction customAction;
    private ArrayList<Item> filteredList;
    private boolean fluxSubscription;
    private List<View> indicatorDots;
    private boolean isInitialSetup;
    private boolean isManuallyUpdatingIndicator;
    private boolean isPeakinMode;
    protected CustomLinearLayoutManager linearLayoutManager;
    private final ViewGroup parent;
    private int previousItemCount;
    private final List<EventType> pubEventTypes;
    private LinearLayout scrollIndicator;
    private int scrollIndicatorCurrentPage;
    private SFFluxManager sfFluxManager;
    private SmartRemainderAdapter smartRemainderAdapter;
    private final SmartRemainderListener smartRemainderListener;
    private androidx.recyclerview.widget.RkdvoZ snapHelper;
    private final String storefrontUiType;
    private final int type;
    private net.one97.storefront.modal.sfcommon.View view;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartRemainderVH$updateItemListInAdapter$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SmartRemainderVH$updateItemListInAdapter$2", f = "SmartRemainderVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28092 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<Item> $filteredList;
        final /* synthetic */ net.one97.storefront.modal.sfcommon.View $view;
        int label;
        final /* synthetic */ SmartRemainderVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28092(ArrayList<Item> arrayList, net.one97.storefront.modal.sfcommon.View view, SmartRemainderVH smartRemainderVH, Continuation<? super C28092> continuation) {
            super(2, continuation);
            this.$filteredList = arrayList;
            this.$view = view;
            this.this$0 = smartRemainderVH;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28092(this.$filteredList, this.$view, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList<Item> arrayList = new ArrayList<>();
            arrayList.addAll(this.$filteredList);
            SFUtils.INSTANCE.addSmartReminderIcons(arrayList, this.$view);
            this.$view.setItems(this.$filteredList);
            SmartRemainderAdapter smartRemainderAdapter = this.this$0.getSmartRemainderAdapter();
            if (smartRemainderAdapter != null) {
                smartRemainderAdapter.setItem(arrayList, this.$view);
            }
            this.this$0.hideShowMoreButton();
            if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == this.this$0.type) {
                if (this.$filteredList.isEmpty()) {
                    this.this$0.scrollIndicatorCurrentPage = 0;
                } else if (this.this$0.scrollIndicatorCurrentPage >= this.$filteredList.size()) {
                    this.this$0.scrollIndicatorCurrentPage = this.$filteredList.size() - 1;
                }
                this.this$0.setupScrollIndicatorWithCount(this.$filteredList.size());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28092) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartRemainderVH(ItemReco4xRvBinding binding, IGAHandlerListener listener, CustomAction customAction, int i10, ViewGroup parent, String storefrontUiType) {
        super(binding, listener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.binding = binding;
        this.customAction = customAction;
        this.type = i10;
        this.parent = parent;
        this.storefrontUiType = storefrontUiType;
        this.sfFluxManager = new SFFluxManager(this);
        this.indicatorDots = new ArrayList();
        this.isInitialSetup = true;
        SmartRemainderVH$smartRemainderListener$1 smartRemainderVH$smartRemainderListener$1 = new SmartRemainderVH$smartRemainderListener$1(this);
        this.smartRemainderListener = smartRemainderVH$smartRemainderListener$1;
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.isReminderFamilyViewType(i10)) {
            Context context = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setLinearLayoutManager(new CustomLinearLayoutManager(context, 0, false));
            binding.accExpandGroup4x.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SmartRemainderVH.1
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, fsCaRAQgJwKsm.yyWTfAUcGFpl);
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent2.getChildAdapterPosition(view);
                    if (childAdapterPosition == -1) {
                        return;
                    }
                    RecyclerView.GU39Hcg adapter = parent2.getAdapter();
                    int itemCount = adapter != null ? adapter.getItemCount() : 0;
                    boolean zEquals = Integer.valueOf(ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER)).equals(Integer.valueOf(SmartRemainderVH.this.type));
                    if (StringsKt.equals("v2", SmartRemainderVH.this.storefrontUiType, true)) {
                        if (!zEquals || SmartRemainderVH.this.isPeakinMode) {
                            if (itemCount <= 0 || childAdapterPosition != itemCount - 1) {
                                outRect.right = (int) WidgetUtil.INSTANCE.getWLeftRightItemSpacingV2();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (zEquals && !SmartRemainderVH.this.isPeakinMode) {
                        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
                        outRect.left = iOsx7Pl0E;
                        outRect.right = iOsx7Pl0E;
                    } else if (itemCount <= 0 || childAdapterPosition != itemCount - 1) {
                        if (zEquals) {
                            outRect.right = p497q7.LNd998w.osx7Pl0E(12);
                        } else {
                            outRect.right = (int) WidgetUtil.INSTANCE.getItemLeftMargin();
                        }
                    }
                }
            });
            binding.showMore.setVisibility(8);
            if (StringsKt.equals("v2", storefrontUiType, true)) {
                updateWidgetForV2AndDarkType(binding);
            }
        } else if (i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_RECO_RECHARGE)) {
            ConstraintLayout constraintLayout = binding.accMainLayout;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), 0, binding.accMainLayout.getPaddingRight(), binding.accMainLayout.getPaddingBottom());
            Context context2 = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            setLinearLayoutManager(new CustomLinearLayoutManager(context2, 1, false));
            binding.accExpandGroup4x.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SmartRemainderVH.2
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                    outRect.top = (int) widgetUtil.getItemLeftMargin();
                    outRect.bottom = (int) widgetUtil.getItemLeftMargin();
                }
            });
            binding.showMore.setVisibility(0);
        }
        this.smartRemainderAdapter = new SmartRemainderAdapter(listener, getCustomAction(), getLinearLayoutManager(), smartRemainderVH$smartRemainderListener$1, parent, storefrontUiType);
        RecyclerView recyclerView = binding.accExpandGroup4x;
        recyclerView.setLayoutManager(getLinearLayoutManager());
        recyclerView.setAdapter(this.smartRemainderAdapter);
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == i10) {
            this.scrollIndicator = binding.scrollIndicator;
            setupScrollListener();
            binding.accExpandGroup4x.setPadding(0, 0, 0, 0);
            ConstraintLayout constraintLayout2 = binding.accMainLayout;
            int paddingLeft = constraintLayout2.getPaddingLeft();
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            constraintLayout2.setPadding(paddingLeft, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), binding.accMainLayout.getPaddingRight(), homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        } else {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.wTopBottomNonBorderedNonBannerMargin);
            binding.accMainLayout.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            binding.reccoTitle.setTextSize(1, 18.0f);
        }
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            HomeRevampV3 homeRevampV4 = HomeRevampV3.INSTANCE;
            TextView reccoTitle = binding.reccoTitle;
            Intrinsics.checkNotNullExpressionValue(reccoTitle, "reccoTitle");
            homeRevampV4.setTitleStyle(reccoTitle, getmCustomAction());
        }
        registerFluxManager();
        CustomAction customAction2 = getCustomAction();
        RecyclerView accExpandGroup4x = binding.accExpandGroup4x;
        Intrinsics.checkNotNullExpressionValue(accExpandGroup4x, "accExpandGroup4x");
        sFUtils.setScrollObserverForImpression(customAction2, accExpandGroup4x, null, null);
        this.pubEventTypes = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeCountText(int count) {
        CustomAction customAction;
        SFListener sfListener;
        if (count == 0 && (customAction = getCustomAction()) != null && (sfListener = customAction.getSfListener()) != null) {
            sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), this.view);
        }
        hideShowMoreButton();
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == this.type) {
            if (this.scrollIndicatorCurrentPage >= count && count > 0) {
                this.scrollIndicatorCurrentPage = count - 1;
            } else if (count == 0) {
                this.scrollIndicatorCurrentPage = 0;
            }
            setupScrollIndicatorWithCount(count);
        }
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
                view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SCROLL_INDICATOR_BG_COLOR, R.color.color_D8E7F7, null, getCustomAction()), false, 4, null)));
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideShowMoreButton() {
        if (this.type == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_RECO_RECHARGE)) {
            SmartRemainderAdapter smartRemainderAdapter = this.smartRemainderAdapter;
            if ((smartRemainderAdapter != null ? smartRemainderAdapter.getActualCount() : 0) <= 3) {
                ConstraintLayout constraintLayout = this.binding.accMainLayout;
                constraintLayout.setPadding(constraintLayout.getPaddingLeft(), this.binding.accMainLayout.getPaddingTop(), this.binding.accMainLayout.getPaddingRight(), 0);
                this.binding.showMore.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRefreshReminderEventFlux(Item item) {
        if (CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), getCustomAction()) != null) {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, null, SFConstants.SF_REFRESH_REMINDER, RecoUtils.INSTANCE.createReminderRemoveEventMetaData(item, String.valueOf(hashCode()))));
        }
    }

    public static /* synthetic */ void postRefreshReminderEventFlux$default(SmartRemainderVH smartRemainderVH, Item item, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postRefreshReminderEventFlux");
        }
        if ((i10 & 1) != 0) {
            item = null;
        }
        smartRemainderVH.postRefreshReminderEventFlux(item);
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
            view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SCROLL_INDICATOR_THUMB_COLOR, R.color.color_73ADE9, null, getCustomAction()), false, 4, null)));
        }
        view.setLayoutParams(layoutParams2);
    }

    private final void setupScrollIndicator() {
        setupScrollIndicatorWithCount(RecoUtils.getFilteredItemList$default(new RecoUtils(), this.filteredList, false, 2, null).size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupScrollIndicatorWithCount(int itemCount) {
        final LinearLayout linearLayout;
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) != this.type || (linearLayout = this.scrollIndicator) == null) {
            return;
        }
        linearLayout.removeAllViews();
        this.indicatorDots.clear();
        linearLayout.requestLayout();
        if (itemCount <= 1 || this.isPeakinMode) {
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
            View view = new View(this.binding.getRoot().getContext());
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
        linearLayout.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.I6nB5EO
            @Override // java.lang.Runnable
            public final void run() {
                SmartRemainderVH.setupScrollIndicatorWithCount$lambda$8$lambda$7(this.njNibPNp, linearLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupScrollIndicatorWithCount$lambda$8$lambda$7(final SmartRemainderVH smartRemainderVH, LinearLayout linearLayout) {
        smartRemainderVH.isManuallyUpdatingIndicator = true;
        smartRemainderVH.updateIndicatorDots();
        linearLayout.postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.RB7yZ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.isManuallyUpdatingIndicator = false;
            }
        }, 100L);
    }

    private final void setupScrollListener() {
        this.binding.accExpandGroup4x.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.SmartRemainderVH.setupScrollListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (SmartRemainderVH.this.isManuallyUpdatingIndicator) {
                    return;
                }
                SmartRemainderVH.this.updateScrollIndicator();
            }
        });
    }

    private final void showHideTitle() {
        net.one97.storefront.modal.sfcommon.View view = this.view;
        String title = view != null ? view.getTitle() : null;
        if (title == null || title.length() == 0 || checkWidgetHeaderVisibility(this.view)) {
            this.binding.reccoTitle.setVisibility(8);
        } else {
            this.binding.reccoTitle.setVisibility(0);
        }
    }

    private final void syncScrollIndicatorWithPosition() {
        RecyclerView.VI3TfJlk layoutManager = this.binding.accExpandGroup4x.getLayoutManager();
        CustomLinearLayoutManager customLinearLayoutManager = layoutManager instanceof CustomLinearLayoutManager ? (CustomLinearLayoutManager) layoutManager : null;
        if (customLinearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = customLinearLayoutManager.findFirstVisibleItemPosition();
            int iFindFirstCompletelyVisibleItemPosition = customLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                iFindFirstVisibleItemPosition = iFindFirstCompletelyVisibleItemPosition;
            }
            if (iFindFirstVisibleItemPosition >= 0) {
                this.scrollIndicatorCurrentPage = iFindFirstVisibleItemPosition;
            }
        }
    }

    private final void updateIndicatorDots() {
        deselectAllDots();
        selectCurrentDot();
        LinearLayout linearLayout = this.scrollIndicator;
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateItemListInAdapter(ArrayList<Item> arrayList, net.one97.storefront.modal.sfcommon.View view, Continuation<? super Unit> continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eLbhX59K(), new C28092(arrayList, view, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateScrollIndicator() {
        RecyclerView.VI3TfJlk layoutManager = this.binding.accExpandGroup4x.getLayoutManager();
        CustomLinearLayoutManager customLinearLayoutManager = layoutManager instanceof CustomLinearLayoutManager ? (CustomLinearLayoutManager) layoutManager : null;
        if (customLinearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = customLinearLayoutManager.findFirstVisibleItemPosition();
            int iFindFirstCompletelyVisibleItemPosition = customLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                iFindFirstVisibleItemPosition = iFindFirstCompletelyVisibleItemPosition;
            }
            if (iFindFirstVisibleItemPosition == this.scrollIndicatorCurrentPage || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition >= this.indicatorDots.size()) {
                return;
            }
            this.scrollIndicatorCurrentPage = iFindFirstVisibleItemPosition;
            updateIndicatorDots();
        }
    }

    private final void updateWidgetForV2AndDarkType(final ItemReco4xRvBinding binding) {
        ViewStub viewStubRjljd6i;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accMainLayout = binding.accMainLayout;
        Intrinsics.checkNotNullExpressionValue(accMainLayout, "accMainLayout");
        widgetUtil.setWidgetContainerPadding(accMainLayout, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        RecyclerView accExpandGroup4x = binding.accExpandGroup4x;
        Intrinsics.checkNotNullExpressionValue(accExpandGroup4x, "accExpandGroup4x");
        widgetUtil.setWidgetContainerPadding(accExpandGroup4x, widgetUtil.getWLeftRightMarginV2(), -1.0f, widgetUtil.getWLeftRightMarginV2(), -1.0f);
        binding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.UWNdZ28P
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                SmartRemainderVH.updateWidgetForV2AndDarkType$lambda$1(binding, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWidgetForV2AndDarkType$lambda$1(ItemReco4xRvBinding itemReco4xRvBinding, ViewStub viewStub, View view) {
        ViewGroup.LayoutParams layoutParams = itemReco4xRvBinding.accExpandGroup4x.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).zPJpxWz = viewStub.getId();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        int size;
        int i10;
        androidx.recyclerview.widget.RkdvoZ rkdvoZ;
        Intrinsics.checkNotNullParameter(view, "view");
        setGAData(view.getGaData());
        this.view = view;
        registerFluxManager();
        showHideTitle();
        this.binding.accExpandGroup4x.setItemAnimator(null);
        this.binding.setVariable(BR.view, view);
        this.binding.setVariable(BR.handler, this);
        this.binding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.binding.setVariable(BR.isCollapsed, Boolean.valueOf(!view.isViewExpanded()));
        boolean z10 = this.isPeakinMode;
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == this.type) {
            boolean z11 = this.isPeakinMode;
            MetaLayout metaLayout = view.getmMetaLayout();
            boolean z12 = metaLayout != null && metaLayout.isPeakin();
            this.isPeakinMode = z12;
            if (!z12 && this.snapHelper == null) {
                androidx.recyclerview.widget.Jg4Z0Io9 jg4Z0Io9 = new androidx.recyclerview.widget.Jg4Z0Io9();
                this.snapHelper = jg4Z0Io9;
                jg4Z0Io9.attachToRecyclerView(this.binding.accExpandGroup4x);
            } else if (z12 && (rkdvoZ = this.snapHelper) != null) {
                if (rkdvoZ != null) {
                    rkdvoZ.attachToRecyclerView(null);
                }
                this.snapHelper = null;
            }
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
            if (!this.isPeakinMode) {
                iOsx7Pl0E = 0;
            }
            if (this.binding.accExpandGroup4x.getPaddingStart() != iOsx7Pl0E || this.binding.accExpandGroup4x.getPaddingEnd() != iOsx7Pl0E) {
                RecyclerView recyclerView = this.binding.accExpandGroup4x;
                recyclerView.setPaddingRelative(iOsx7Pl0E, recyclerView.getPaddingTop(), iOsx7Pl0E, this.binding.accExpandGroup4x.getPaddingBottom());
            }
            if (z11 != this.isPeakinMode) {
                this.binding.accExpandGroup4x.invalidateItemDecorations();
            }
        }
        RecoUtils recoUtils = new RecoUtils();
        List<Item> items = view.getItems();
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
        this.filteredList = RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null);
        boolean zIsCacheItemAvailable = SFCacheUtils.INSTANCE.isCacheItemAvailable(view.getStorefrontId());
        ArrayList<Item> arrayList = this.filteredList;
        if (arrayList != null && arrayList.isEmpty() && !zIsCacheItemAvailable) {
            this.binding.accMainLayout.setVisibility(8);
            this.binding.accExpandGroup4x.setVisibility(8);
            this.binding.reccoTitle.setVisibility(8);
            ConstraintLayout constraintLayout = this.binding.accMainLayout;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), 0, this.binding.accMainLayout.getPaddingRight(), 0);
            return;
        }
        ArrayList<Item> arrayList2 = this.filteredList;
        if (arrayList2 != null && arrayList2.isEmpty() && RecoUtils.INSTANCE.isLocalReminderConfig(view) && !zIsCacheItemAvailable) {
            closeCountText(0);
            return;
        }
        ArrayList<Item> arrayList3 = new ArrayList<>();
        ArrayList<Item> arrayList4 = this.filteredList;
        if (arrayList4 != null) {
            arrayList3.addAll(arrayList4);
        }
        SFUtils.INSTANCE.addSmartReminderIcons(arrayList3, view);
        SmartRemainderAdapter smartRemainderAdapter = this.smartRemainderAdapter;
        if (smartRemainderAdapter != null) {
            smartRemainderAdapter.setItem(arrayList3, view);
        }
        if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == this.type) {
            if (arrayList3.isEmpty()) {
                this.scrollIndicatorCurrentPage = 0;
            } else if (this.scrollIndicatorCurrentPage >= arrayList3.size()) {
                this.scrollIndicatorCurrentPage = arrayList3.size() - 1;
            } else if (!this.isInitialSetup && (size = arrayList3.size() - this.previousItemCount) > 0 && (i10 = this.scrollIndicatorCurrentPage) != 0) {
                int i11 = i10 + size;
                this.scrollIndicatorCurrentPage = i11;
                if (i11 >= arrayList3.size()) {
                    this.scrollIndicatorCurrentPage = arrayList3.size() - 1;
                }
            }
            this.previousItemCount = arrayList3.size();
            this.isInitialSetup = false;
            setupScrollIndicatorWithCount(RecoUtils.getFilteredItemList$default(new RecoUtils(), arrayList3, false, 2, null).size());
        } else {
            setupScrollIndicator();
        }
        ConstraintLayout constraintLayout2 = this.binding.accMainLayout;
        SFPalette.BG bg2 = SFPalette.BG.BG_TRANSPARENT;
        MetaLayout metaLayout2 = view.getmMetaLayout();
        constraintLayout2.setBackgroundColor(resolveColorInVH(bg2, metaLayout2 != null ? metaLayout2.getBgColor() : null, R.color.transparent));
        this.binding.accMainLayout.setVisibility(0);
        this.binding.accExpandGroup4x.setVisibility(0);
        int iOsx7Pl0E2 = StringsKt.equals("v1", this.storefrontUiType, true) ? p497q7.LNd998w.osx7Pl0E(5) : p497q7.LNd998w.osx7Pl0E(8);
        if (this.type == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER)) {
            iOsx7Pl0E2 = HomeRevampV3.INSTANCE.getTOP_BOTTOM_MARGIN_V3();
            if (z10 != this.isPeakinMode) {
                getLinearLayoutManager().scrollToPositionWithOffset(0, 0);
            }
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accMainLayout = this.binding.accMainLayout;
        Intrinsics.checkNotNullExpressionValue(accMainLayout, "accMainLayout");
        float f10 = iOsx7Pl0E2;
        WidgetUtil.setWidgetContainerPadding$default(widgetUtil, accMainLayout, -1.0f, f10, 0.0f, f10, 8, null);
    }

    public CustomAction getCustomAction() {
        return this.customAction;
    }

    public final ArrayList<Item> getFilteredList() {
        return this.filteredList;
    }

    public final CustomLinearLayoutManager getLinearLayoutManager() {
        CustomLinearLayoutManager customLinearLayoutManager = this.linearLayoutManager;
        if (customLinearLayoutManager != null) {
            return customLinearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
        return null;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + getClass().getSimpleName();
    }

    @Override // net.one97.storefront.view.viewholder.BaseHorizontalVH
    public RecyclerView getRecyclerView() {
        RecyclerView accExpandGroup4x = this.binding.accExpandGroup4x;
        Intrinsics.checkNotNullExpressionValue(accExpandGroup4x, "accExpandGroup4x");
        return accExpandGroup4x;
    }

    public final SFFluxManager getSfFluxManager() {
        return this.sfFluxManager;
    }

    public final SmartRemainderAdapter getSmartRemainderAdapter() {
        return this.smartRemainderAdapter;
    }

    public final net.one97.storefront.modal.sfcommon.View getView() {
        return this.view;
    }

    public void handleMoreClick(View textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
    }

    public final void postEvent(com.paytm.eventflux.sdk.HicDZW sfEventType, SFEventModel sfEventModel) {
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
        Intrinsics.checkNotNullParameter(sfEventModel, "sfEventModel");
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, sfEventType, sfEventModel);
        unRegisterPublisher();
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String data) {
        net.one97.storefront.modal.sfcommon.View view;
        if (String.valueOf(hashCode()).equals(data) || (view = this.view) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new SmartRemainderVH$refreshReminder$1$1(this, view, null), 3, null);
    }

    public final void registerFluxManager() {
        if (this.fluxSubscription) {
            return;
        }
        this.fluxSubscription = true;
        this.sfFluxManager.subscribe();
        Objects.toString(this.sfFluxManager);
    }

    public final void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String str, Function1<? super Boolean, Unit> function1) {
        SFReminderFluxActions.DefaultImpls.removeReminder(this, str, function1);
    }

    public final void setFilteredList(ArrayList<Item> arrayList) {
        this.filteredList = arrayList;
    }

    public final void setLinearLayoutManager(CustomLinearLayoutManager customLinearLayoutManager) {
        Intrinsics.checkNotNullParameter(customLinearLayoutManager, "<set-?>");
        this.linearLayoutManager = customLinearLayoutManager;
    }

    public final void setSfFluxManager(SFFluxManager sFFluxManager) {
        Intrinsics.checkNotNullParameter(sFFluxManager, "<set-?>");
        this.sfFluxManager = sFFluxManager;
    }

    public final void setSmartRemainderAdapter(SmartRemainderAdapter smartRemainderAdapter) {
        this.smartRemainderAdapter = smartRemainderAdapter;
    }

    public final void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.view = view;
    }

    public final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public final void unregisterFluxManager() {
        if (this.fluxSubscription) {
            Objects.toString(this.sfFluxManager);
            this.fluxSubscription = false;
            this.sfFluxManager.stopSubscribe();
        }
    }
}
