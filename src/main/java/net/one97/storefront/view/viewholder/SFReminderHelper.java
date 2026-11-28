package net.one97.storefront.view.viewholder;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001PB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000f2\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00172\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001fJ\u001b\u0010\"\u001a\u00020\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0016¢\u0006\u0004\b,\u0010\rJ\u0019\u0010.\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0017H\u0016¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00172\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u00020\u00172\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J+\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00170?H\u0016¢\u0006\u0004\b\u0019\u0010@J\u000f\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010GR&\u0010H\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFReminderHelper;", "Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lcom/paytm/eventflux/sdk/JQAVH;", "Lnet/one97/storefront/view/viewholder/SFReminderCapable;", "reminderCapableVH", "<init>", "(Lnet/one97/storefront/view/viewholder/SFReminderCapable;)V", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "getFilteredItemsInternal", "()Ljava/util/ArrayList;", "viewHolder", "", "publisherVHHashCode", "", "isRecievedBySameVH", "(Lnet/one97/storefront/view/viewholder/SFReminderCapable;Ljava/lang/String;)Z", "uniqueId", "Lkotlin/Function2;", "", "", "callback", "removeReminder", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "filteredList", "updateReminderList", "(Ljava/util/ArrayList;)V", "registerFluxManager", "()V", "unregisterFluxManager", TooltipItemAddressModel.TYPE_ITEM, "postRefreshReminderEventflux", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "registerPublisher", "unRegisterPublisher", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "isReminderListEmpty", "()Z", "getFilteredReminderItems", "data", "refreshReminder", "(Ljava/lang/String;)V", "cleanup", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "adapter", "registerAdapter", "(Lnet/one97/storefront/view/viewholder/SFReminderAdapter;)V", "", "pos", "updateAdapter", "(I)V", "Lcom/paytm/eventflux/sdk/HicDZW;", "sfEventType", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lcom/paytm/eventflux/sdk/HicDZW;Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPublisherName", "()Ljava/lang/String;", "Lnet/one97/storefront/view/viewholder/SFReminderCapable;", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "Lnet/one97/storefront/modal/sfcommon/View;", "reminderItemList", "Ljava/util/ArrayList;", "sfReminderAdapter", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "fluxSubscription", "Z", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFReminderHelper implements ISFReminderHelper, SmartRemainderListener, SFReminderFluxActions, com.paytm.eventflux.sdk.JQAVH {
    private String TAG;
    private boolean fluxSubscription;
    private final SFReminderCapable reminderCapableVH;
    private ArrayList<Item> reminderItemList;
    private SFFluxManager sfFluxManager;
    private SFReminderAdapter sfReminderAdapter;
    private View view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<com.paytm.eventflux.sdk.HicDZW> pubEventTypes = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFReminderHelper$Companion;", "", "<init>", "()V", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "vh", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "sfReminderAdapter", "", "setupVHForLongPress", "(Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;Lnet/one97/storefront/view/viewholder/SFReminderAdapter;)V", "registerReminderItemVH", "", "Lcom/paytm/eventflux/sdk/HicDZW;", "pubEventTypes", "Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void setupVHForLongPress(final ClickableRVChildViewHolder vh2, final SFReminderAdapter sfReminderAdapter) {
            final SmartRemainderListener helper = sfReminderAdapter.getHelper();
            vh2.itemView.setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: net.one97.storefront.view.viewholder.XHtY1tQ
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(android.view.View view) {
                    return SFReminderHelper.Companion.setupVHForLongPress$lambda$0(vh2, sfReminderAdapter, helper, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupVHForLongPress$lambda$0(ClickableRVChildViewHolder clickableRVChildViewHolder, SFReminderAdapter sFReminderAdapter, final SmartRemainderListener smartRemainderListener, android.view.View view) {
            clickableRVChildViewHolder.dismissTooltipOnViewAllClick();
            int bindingAdapterPosition = clickableRVChildViewHolder.getBindingAdapterPosition();
            if (bindingAdapterPosition == -1) {
                return false;
            }
            List<Item> adapterItems = sFReminderAdapter.getAdapterItems();
            Item item = adapterItems.get(bindingAdapterPosition);
            if (!StringsKt.equals(SFConstants.RECCO_TYPE, item.getItemType(), true) || item.getDismissActions() == null || item.getDismissActions().isEmpty()) {
                return false;
            }
            RecoUtils.Companion.fireCustomActionEvent$default(RecoUtils.INSTANCE, SFConstants.REMINDER_LONG_PRESS, null, null, adapterItems.get(bindingAdapterPosition), null, 16, null);
            RecoUtils recoUtils = new RecoUtils();
            Context context = clickableRVChildViewHolder.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recoUtils.openDismissalBottomSheet(context, new ArrayList<>(adapterItems), bindingAdapterPosition, new RecoBottomSheetFragment.OnDismissActionListener() { // from class: net.one97.storefront.view.viewholder.SFReminderHelper$Companion$setupVHForLongPress$1$1
                @Override // net.one97.storefront.customviews.RecoBottomSheetFragment.OnDismissActionListener
                public void onActionPressed(int pos) {
                    smartRemainderListener.updateAdapter(pos);
                }
            }, clickableRVChildViewHolder.getmCustomAction());
            return true;
        }

        public final void registerReminderItemVH(ClickableRVChildViewHolder vh2, SFReminderAdapter sfReminderAdapter) {
            Intrinsics.checkNotNullParameter(vh2, "vh");
            Intrinsics.checkNotNullParameter(sfReminderAdapter, "sfReminderAdapter");
            setupVHForLongPress(vh2, sfReminderAdapter);
        }

        private Companion() {
        }
    }

    public SFReminderHelper(SFReminderCapable reminderCapableVH) {
        Intrinsics.checkNotNullParameter(reminderCapableVH, "reminderCapableVH");
        this.reminderCapableVH = reminderCapableVH;
        this.sfFluxManager = new SFFluxManager(this);
        this.reminderItemList = new ArrayList<>();
        this.TAG = "SFReminderHelper";
    }

    private final ArrayList<Item> getFilteredItemsInternal() {
        return RecoUtils.Companion.getFilterItemListInternal$default(RecoUtils.INSTANCE, this.reminderItemList, false, 2, null);
    }

    private final boolean isRecievedBySameVH(SFReminderCapable viewHolder, String publisherVHHashCode) {
        return String.valueOf(viewHolder.hashCode()).equals(publisherVHHashCode);
    }

    private final void postRefreshReminderEventflux(Item item) {
        postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, null, SFConstants.SF_REFRESH_REMINDER, RecoUtils.INSTANCE.createReminderRemoveEventMetaData(item, String.valueOf(this.reminderCapableVH.hashCode()))));
    }

    public static /* synthetic */ void postRefreshReminderEventflux$default(SFReminderHelper sFReminderHelper, Item item, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            item = null;
        }
        sFReminderHelper.postRefreshReminderEventflux(item);
    }

    private final void registerFluxManager() {
        if (this.fluxSubscription) {
            return;
        }
        this.fluxSubscription = true;
        this.sfFluxManager.subscribe();
        Objects.toString(this.sfFluxManager);
    }

    private final void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, pubEventTypes);
    }

    private final void removeReminder(String uniqueId, Function2<? super Boolean, ? super List<? extends Item>, Unit> callback) {
        boolean z10;
        ArrayList<Item> arrayList = new ArrayList<>(this.reminderItemList);
        Iterator<Item> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            Item next = it2.next();
            if (next != null) {
                z10 = true;
                if (StringsKt.equals(uniqueId, next.getUniqueId(), true)) {
                    it2.remove();
                    break;
                }
            }
        }
        if (z10) {
            updateReminderList(arrayList);
        }
        this.reminderItemList.size();
        callback.invoke(Boolean.valueOf(z10), getFilteredItemsInternal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeReminder$lambda$4(Function1 function1, SFReminderHelper sFReminderHelper, boolean z10, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (z10) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new SFReminderHelper$removeReminder$1$1(list, sFReminderHelper, null), 3, null);
        }
        function1.invoke(Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    private final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterFluxManager() {
        if (this.fluxSubscription) {
            Objects.toString(this.sfFluxManager);
            this.sfFluxManager.stopSubscribe();
            this.fluxSubscription = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateAdapter$lambda$3(SFReminderHelper sFReminderHelper, Item item, boolean z10) {
        if (z10) {
            sFReminderHelper.postRefreshReminderEventflux(item);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateReminderList(ArrayList<Item> filteredList) {
        this.reminderItemList.clear();
        this.reminderItemList.addAll(filteredList);
        filteredList.size();
    }

    @Override // net.one97.storefront.view.viewholder.ISFReminderHelper
    public void cleanup() {
        unregisterFluxManager();
        this.reminderItemList.clear();
        this.view = null;
    }

    @Override // net.one97.storefront.view.viewholder.ISFReminderHelper
    public ArrayList<Item> getFilteredReminderItems() {
        return getFilteredItemsInternal();
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + SFReminderHelper.class.getSimpleName();
    }

    @Override // net.one97.storefront.view.viewholder.ISFReminderHelper
    public boolean isReminderListEmpty() {
        return getFilteredItemsInternal().isEmpty();
    }

    public final void postEvent(com.paytm.eventflux.sdk.HicDZW sfEventType, SFEventModel sfEventModel) {
        Intrinsics.checkNotNullParameter(sfEventType, "sfEventType");
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, sfEventType, sfEventModel);
        unRegisterPublisher();
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String data) {
        View view;
        SFFluxManager sFFluxManager = this.sfFluxManager;
        View view2 = this.view;
        if (view2 != null) {
            view2.getType();
        }
        View view3 = this.view;
        if (view3 != null) {
            view3.getId();
        }
        Objects.toString(sFFluxManager);
        if (isRecievedBySameVH(this.reminderCapableVH, data) || (view = this.view) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new SFReminderHelper$refreshReminder$1$1(this, view, null), 3, null);
    }

    @Override // net.one97.storefront.view.viewholder.ISFReminderHelper
    public void registerAdapter(SFReminderAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.setHelper(this);
        this.sfReminderAdapter = adapter;
    }

    @Override // net.one97.storefront.view.actions.SmartRemainderListener
    public void updateAdapter(int pos) {
        SFReminderAdapter sFReminderAdapter = this.sfReminderAdapter;
        if (sFReminderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfReminderAdapter");
            sFReminderAdapter = null;
        }
        List<Item> adapterItems = sFReminderAdapter.getAdapterItems();
        if (adapterItems.isEmpty() || pos >= adapterItems.size()) {
            return;
        }
        final Item item = adapterItems.get(pos);
        String uniqueId = item.getUniqueId();
        if (uniqueId == null) {
            uniqueId = "";
        }
        removeReminder(uniqueId, new Function1() { // from class: net.one97.storefront.view.viewholder.JmDWKvbs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFReminderHelper.updateAdapter$lambda$3(this.njNibPNp, item, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.ISFReminderHelper
    public void updateView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        view.getId();
        this.reminderItemList.clear();
        List<Item> list = view.mItems;
        if (list != null) {
            this.reminderItemList.addAll(list);
            list.size();
        }
        registerFluxManager();
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String uniqueId, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        removeReminder(uniqueId, new Function2() { // from class: net.one97.storefront.view.viewholder.WEiZIW
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SFReminderHelper.removeReminder$lambda$4(callback, this, ((Boolean) obj).booleanValue(), (List) obj2);
            }
        });
    }
}
