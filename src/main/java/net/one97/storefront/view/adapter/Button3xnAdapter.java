package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemButton3xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.SFItemDiffCallback;
import net.one97.storefront.view.viewholder.Button3xnItemViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001dH\u0016J(\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001d2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0016J\u001e\u0010(\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010&R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lnet/one97/storefront/view/adapter/Button3xnAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "id", "", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/Long;Ljava/lang/String;)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Ljava/lang/Long;", "getStorefrontUiType", "()Ljava/lang/String;", "setStorefrontUiType", "(Ljava/lang/String;)V", "mItems", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/Button3xnItemViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "", "sfBaseViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "holder", "payloads", "", "", "setItems", "newItems", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Button3xnAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final Long id;
    private final IGAHandlerListener igaHandlerListener;
    private final List<Item> mItems;
    private String storefrontUiType;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Button3xnAdapter(View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, Long l10, String storefrontUiType) {
        super(view, view != null ? view.mItems : null, iGAHandlerListener, view != null ? view.getId() : null, customAction);
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        this.id = l10;
        this.storefrontUiType = storefrontUiType;
        this.mItems = new ArrayList();
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mItems.size();
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final void setItems(View view, List<? extends Item> newItems) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (newItems != null) {
            List<Item> mItemList = this.mItemList;
            Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
            androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SFItemDiffCallback(mItemList, newItems, null, 4, null));
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
            updateVariables(view, newItems, this.id);
            this.mItems.clear();
            this.mItems.addAll(newItems);
            n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        }
    }

    public final void setStorefrontUiType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storefrontUiType = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<? extends Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sfBaseViewHolder, int position) {
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        super.onBindViewHolder(sfBaseViewHolder, position);
        if (!(sfBaseViewHolder instanceof Button3xnItemViewHolder) || this.mItems.isEmpty() || position >= this.mItems.size()) {
            return;
        }
        ((Button3xnItemViewHolder) sfBaseViewHolder).setTextWithImageSpan(this.mItems.get(position));
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public Button3xnItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.item_button_3xn);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new Button3xnItemViewHolder((ItemButton3xnBinding) viewBinding, this.igaHandlerListener, this.customAction);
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
