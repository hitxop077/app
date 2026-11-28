package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.SFHybridAdapterListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\u001c\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0002H\u0016J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0002H\u0016J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006'"}, d2 = {"Lnet/one97/storefront/view/adapter/SFHybridRVAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "hybridAdapterListner", "Lnet/one97/storefront/listeners/SFHybridAdapterListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/listeners/SFHybridAdapterListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "type", "", "getItemClassType", "", "getItemViewTypeInString", "onBindViewHolder", "", "sfBaseViewHolder", "position", "getItemViewType", "getItemCount", "updateData", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "onViewAttachedToWindow", "holder", "onViewDetachedFromWindow", "payloads", "", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFHybridRVAdapter extends DiffItemAdapter<SFItemRVViewHolder> {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final SFHybridAdapterListener hybridAdapterListner;
    private final IGAHandlerListener igaHandlerListener;

    public SFHybridRVAdapter(IGAHandlerListener iGAHandlerListener, SFHybridAdapterListener sFHybridAdapterListener, CustomAction customAction) {
        super(null, 1, null);
        this.igaHandlerListener = iGAHandlerListener;
        this.hybridAdapterListner = sFHybridAdapterListener;
        this.customAction = customAction;
    }

    private final String getItemClassType() {
        SFHybridAdapterListener sFHybridAdapterListener = this.hybridAdapterListner;
        return (sFHybridAdapterListener == null || StringUtils.isEmpty(sFHybridAdapterListener.getClassType())) ? "" : this.hybridAdapterListner.getClassType();
    }

    private final String getItemViewTypeInString(int type) {
        String type2;
        String itemViewTypeInString;
        SFHybridAdapterListener sFHybridAdapterListener = this.hybridAdapterListner;
        if (sFHybridAdapterListener != null && (itemViewTypeInString = sFHybridAdapterListener.getItemViewTypeInString(type)) != null) {
            return itemViewTypeInString;
        }
        View view = getView();
        return (view == null || (type2 = view.getType()) == null) ? "" : type2;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return getItems().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        Integer itemViewType;
        SFHybridAdapterListener sFHybridAdapterListener = this.hybridAdapterListner;
        return (sFHybridAdapterListener == null || (itemViewType = sFHybridAdapterListener.getItemViewType(getItems().get(position))) == null) ? super.getItemViewType(position) : itemViewType.intValue();
    }

    public final void updateData(View view, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(items, "items");
        DiffItemAdapter.updateItems$default(this, items, view, null, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        String itemViewTypeInString = getItemViewTypeInString(type);
        SFItemRVViewHolder sFItemRVViewHolder = ItemViewHolderFactory.getSFItemRVViewHolder(viewGroup, itemViewTypeInString, this.igaHandlerListener, this.customAction, getItemClassType());
        SFPreInflateLayoutManager.INSTANCE.logD("Hybrid Child VH create call " + itemViewTypeInString);
        SFHybridAdapterListener sFHybridAdapterListener = this.hybridAdapterListner;
        if (sFHybridAdapterListener != null) {
            Intrinsics.checkNotNull(sFItemRVViewHolder);
            sFHybridAdapterListener.createViewHolder(sFItemRVViewHolder, viewGroup, type);
        }
        Intrinsics.checkNotNull(sFItemRVViewHolder);
        return sFItemRVViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(SFItemRVViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((RecyclerView.GMtmhHQ) holder);
        try {
            int adapterPosition = holder.getAdapterPosition();
            List<Item> items = getItems();
            if (adapterPosition >= items.size() || adapterPosition < 0) {
                return;
            }
            Item item = items.get(adapterPosition);
            holder.attachItem(item);
            holder.handleGAImpression(item, adapterPosition);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewDetachedFromWindow(SFItemRVViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow((RecyclerView.GMtmhHQ) holder);
        int adapterPosition = holder.getAdapterPosition();
        List<Item> items = getItems();
        if (adapterPosition >= items.size() || adapterPosition < 0) {
            return;
        }
        holder.detachItem(items.get(adapterPosition));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sfBaseViewHolder, int position) {
        MetaLayout metaLayout;
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
        if (item != null) {
            SFPreInflateLayoutManager.Companion companion = SFPreInflateLayoutManager.INSTANCE;
            SFHybridAdapterListener sFHybridAdapterListener = this.hybridAdapterListner;
            String aspectRatio = null;
            companion.logD("Hybrid child bindViewHolder Start " + (sFHybridAdapterListener != null ? sFHybridAdapterListener.getItemViewType(item) : null));
            View view = getView();
            item.setGaData(view != null ? view.getGaData() : null);
            View view2 = getView();
            if (view2 != null && (metaLayout = view2.getmMetaLayout()) != null) {
                aspectRatio = metaLayout.getAspectRatio();
            }
            item.setRatio(aspectRatio);
            item.setSpanCount(getItems().size());
            SFHybridAdapterListener sFHybridAdapterListener2 = this.hybridAdapterListner;
            if (sFHybridAdapterListener2 != null) {
                sFHybridAdapterListener2.bindViewHolder(sfBaseViewHolder, item, position);
            }
            sfBaseViewHolder.bindItem(item, position);
        }
        SFPreInflateLayoutManager.INSTANCE.logD("Hybrid child bindViewHolder end");
    }

    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
        onViewAttachedToWindow(holder);
    }
}
