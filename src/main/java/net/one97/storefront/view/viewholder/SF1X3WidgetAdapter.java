package net.one97.storefront.view.viewholder;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewbindings.SFItemDiffCallback;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0011H\u0016J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00112\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0016J1\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0002\u0010$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/viewholder/SF1X3WidgetAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "MAX_ITEMS_TO_SHOW", "", "getMAX_ITEMS_TO_SHOW", "()I", "getItemCount", "onBindViewHolder", "", "holder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "payloads", "", "", "setData", "", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SF1X3WidgetAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final int MAX_ITEMS_TO_SHOW;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private final View view;

    public SF1X3WidgetAdapter(View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(view, view != null ? view.mItems : null, iGAHandlerListener, view != null ? view.getId() : null, customAction);
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        this.MAX_ITEMS_TO_SHOW = 3;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<Item> list = this.mItemList;
        if (list != null) {
            return Math.min(list.size(), this.MAX_ITEMS_TO_SHOW);
        }
        return 0;
    }

    public final int getMAX_ITEMS_TO_SHOW() {
        return this.MAX_ITEMS_TO_SHOW;
    }

    public final View getView() {
        return this.view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<? extends Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<Item> items, Long id2) {
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        Intrinsics.checkNotNull(items);
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SFItemDiffCallback(mItemList, CollectionsKt.toList(items), null, 4, null));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        updateVariables(view, this.mItemList, id2);
        this.mItemList.clear();
        this.mItemList.addAll(items);
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        return true;
    }

    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && (payloads.get(0) instanceof Bundle)) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            if (((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY)) {
                onViewAttachedToWindow(holder);
                return;
            }
        }
        super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, (List<Object>) payloads);
    }
}
