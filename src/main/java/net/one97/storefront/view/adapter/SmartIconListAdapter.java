package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemSmartIconListBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SmartItemListItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0017\u001a\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001fH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartIconListAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "mItemList", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "id", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/listeners/IGAHandlerListener;Ljava/lang/Long;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "updateVariables", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)V", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SmartItemListItemVH;", "viewGroup", "Landroid/view/ViewGroup;", "type", "", "onBindViewHolder", "sfBaseViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconListAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private View view;

    public SmartIconListAdapter(View view, List<Item> list, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction) {
        super(view, list, iGAHandlerListener, l10, customAction);
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    public final View getView() {
        return this.view;
    }

    public final void setView(View view) {
        this.view = view;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public void updateVariables(View view, List<Item> mItemList, Long id2) {
        super.updateVariables(view, mItemList, id2);
        this.view = view;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sfBaseViewHolder, int position) {
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        if (sfBaseViewHolder instanceof SmartItemListItemVH) {
            ((SmartItemListItemVH) sfBaseViewHolder).setView(getmView());
        }
        super.onBindViewHolder(sfBaseViewHolder, position);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartItemListItemVH onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_icon_list);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new SmartItemListItemVH((ItemSmartIconListBinding) viewBinding, this.igaHandlerListener, this.customAction, getmView());
    }
}
