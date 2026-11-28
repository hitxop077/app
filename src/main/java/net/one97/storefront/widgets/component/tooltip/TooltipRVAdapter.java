package net.one97.storefront.widgets.component.tooltip;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.databinding.TooltipPopupWindowItemBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter$TooltipItemVH;", "tooltips", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "fireTooltipGA", "TooltipItemVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TooltipRVAdapter extends DiffItemAdapter<TooltipItemVH> {
    public static final int $stable = 8;
    private final String id;
    private final List<Item> tooltips;

    /* JADX INFO: compiled from: Obfuscated */
    @ExcludeFromJacocoGeneratedReport
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter$TooltipItemVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/TooltipPopupWindowItemBinding;", "<init>", "(Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter;Lnet/one97/storefront/databinding/TooltipPopupWindowItemBinding;)V", "getBinding", "()Lnet/one97/storefront/databinding/TooltipPopupWindowItemBinding;", "onBind", "", "position", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TooltipItemVH extends ClickableRVChildViewHolder {
        private final TooltipPopupWindowItemBinding binding;
        final /* synthetic */ TooltipRVAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TooltipItemVH(TooltipRVAdapter tooltipRVAdapter, TooltipPopupWindowItemBinding binding) {
            super(binding, null, null);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = tooltipRVAdapter;
            this.binding = binding;
        }

        public final TooltipPopupWindowItemBinding getBinding() {
            return this.binding;
        }

        public final void onBind(int position) {
            this.binding.title.setText(((Item) this.this$0.tooltips.get(position)).getmName());
            Item.LayoutData layout = ((Item) this.this$0.tooltips.get(0)).getLayout();
            String textColor = layout != null ? layout.getTextColor() : null;
            if (textColor != null && textColor.length() != 0) {
                TextView textView = this.binding.title;
                Item.LayoutData layout2 = ((Item) this.this$0.tooltips.get(0)).getLayout();
                textView.setTextColor(SFSColorUtils.getParsedColor(layout2 != null ? layout2.getTextColor() : null, this.binding.title.getContext()));
            }
            if (position == 0) {
                TooltipRVAdapter tooltipRVAdapter = this.this$0;
                tooltipRVAdapter.fireTooltipGA(position, tooltipRVAdapter.tooltips, this.this$0.id);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TooltipRVAdapter(List<? extends Item> tooltips, String str) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(tooltips, "tooltips");
        this.tooltips = tooltips;
        this.id = str;
    }

    public final void fireTooltipGA(int position, List<? extends Item> tooltips, String id2) {
        Intrinsics.checkNotNullParameter(tooltips, "tooltips");
        if (position < 0 || position >= tooltips.size()) {
            return;
        }
        tooltips.get(position).setItemListSize(tooltips.size());
        tooltips.get(position).setmClassName(id2);
        if (tooltips.get(position).getGaData() == null) {
            tooltips.get(position).setParentPosition(tooltips.get(position).getGaData());
            Item item = tooltips.get(position);
            HashMap map = new HashMap();
            map.put("vertical_name", tooltips.get(position).getVerticalName());
            map.put("screenName", tooltips.get(position).getScreenName());
            item.setGaData(map);
        }
        SFUtils.handleGAImpression(tooltips.get(position), position, null, "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.tooltips.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(TooltipItemVH holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public TooltipItemVH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TooltipPopupWindowItemBinding tooltipPopupWindowItemBindingInflate = TooltipPopupWindowItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(tooltipPopupWindowItemBindingInflate, "inflate(...)");
        return new TooltipItemVH(this, tooltipPopupWindowItemBindingInflate);
    }
}
