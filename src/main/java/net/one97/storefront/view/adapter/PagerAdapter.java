package net.one97.storefront.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.Scroll4xnItemVH;
import net.one97.storefront.view.viewholder.SmartGroupGridScroll4xn;
import net.one97.storefront.widgets.callback.CustomAction;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u00152\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001a¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u001c\u0010'\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R.\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001b &*\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a0\u001a0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0019R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00104¨\u00065"}, d2 = {"Lnet/one97/storefront/view/adapter/PagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/viewholder/Scroll4xnItemVH;", "Landroid/content/Context;", "context", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "isScroll4xnV2", "<init>", "(Landroid/content/Context;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/viewholder/Scroll4xnItemVH;", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/storefront/view/viewholder/Scroll4xnItemVH;I)V", "getItemCount", "()I", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "newItems", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "updateItems", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;)V", "getItems", "()Ljava/util/List;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Landroidx/recyclerview/widget/LNd998w;", "mDiffer", "Landroidx/recyclerview/widget/LNd998w;", "CHUNK_SIZE", "I", "getCHUNK_SIZE$storefront_release", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PagerAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final int CHUNK_SIZE;
    private final String TAG;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private boolean isScroll4xnV2;
    private final androidx.recyclerview.widget.LNd998w mDiffer;
    private View view;

    public PagerAdapter(Context context, IGAHandlerListener iGAHandlerListener, CustomAction customAction, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.TAG = SmartGroupGridScroll4xn.class.getSimpleName();
        this.mDiffer = new androidx.recyclerview.widget.LNd998w(this, new androidx.recyclerview.widget.JQAVH.XbU7b() { // from class: net.one97.storefront.view.adapter.PagerAdapter$mDiffer$1
            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public boolean areContentsTheSame(List<? extends Item> oldItem, List<? extends Item> newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                int size = oldItem.size();
                int size2 = newItem.size();
                LogUtils.d(this.this$0.TAG, "areContentsTheSame || oldListSize -> " + size + " || newListSize -> " + size2);
                if (size != size2) {
                    LogUtils.d(this.this$0.TAG, "areContentsTheSame || size is not same -> true");
                    return false;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    LogUtils.d(this.this$0.TAG, "areContentsTheSame || item are not same layout -> true || oldItem -> " + oldItem.get(i10).getLayout() + " || newItem -> " + newItem.get(i10).getLayout() + " || name -> " + newItem.get(i10).getmName());
                    if (!SFUtils.areItemsSame(oldItem.get(i10), newItem.get(i10))) {
                        LogUtils.d(this.this$0.TAG, "areContentsTheSame || item are not same -> true || oldItem -> " + oldItem.get(i10).getmName() + " || newItem -> " + newItem.get(i10).getmName());
                        return false;
                    }
                }
                LogUtils.d(this.this$0.TAG, "areContentsTheSame || true");
                return true;
            }

            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public boolean areItemsTheSame(List<? extends Item> oldItem, List<? extends Item> newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                int size = oldItem.size();
                int size2 = newItem.size();
                LogUtils.d(this.this$0.TAG, "areItemsTheSame || oldListSize -> " + size + " || newListSize -> " + size2);
                if (size != size2) {
                    LogUtils.d(this.this$0.TAG, "areItemsTheSame || size is not same -> true");
                    return false;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    if (!Intrinsics.areEqual(oldItem.get(i10), newItem.get(i10))) {
                        LogUtils.d(this.this$0.TAG, "areItemsTheSame || item are not same -> true || oldItem -> " + oldItem.get(i10).getmName() + " || newItem -> " + newItem.get(i10).getmName());
                        return false;
                    }
                }
                LogUtils.d(this.this$0.TAG, "areItemsTheSame || true");
                return true;
            }

            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public Object getChangePayload(List<? extends Item> oldItem, List<? extends Item> newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                ProgrammaticIconAdsHelper.carryImageDownloadStateForLists(oldItem, newItem);
                return super.getChangePayload((Object) oldItem, (Object) newItem);
            }
        });
        this.CHUNK_SIZE = z10 ? 8 : 4;
        this.isScroll4xnV2 = z10;
    }

    /* JADX INFO: renamed from: getCHUNK_SIZE$storefront_release, reason: from getter */
    public final int getCHUNK_SIZE() {
        return this.CHUNK_SIZE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return getItems().size();
    }

    public final List<List<Item>> getItems() {
        List<List<Item>> listAXYSYCVY = this.mDiffer.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getCurrentList(...)");
        return listAXYSYCVY;
    }

    public final View getView() {
        return this.view;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void updateItems(List<? extends Item> newItems, final View view) {
        if (newItems == null || newItems.isEmpty()) {
            return;
        }
        ProgrammaticIconAdsHelper.carryImageDownloadStateForLists(CollectionsKt.flatten(getItems()), newItems);
        this.mDiffer.osx7Pl0E(CollectionsKt.chunked(newItems, this.CHUNK_SIZE), new Runnable() { // from class: net.one97.storefront.view.adapter.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.view = view;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(Scroll4xnItemVH holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindItem(this.view, position, this.isScroll4xnV2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public Scroll4xnItemVH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, this.isScroll4xnV2 ? R.layout.lyt_scroll_4xn_v2_item : R.layout.lyt_scroll_4xn_item);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new Scroll4xnItemVH(viewBinding, this.gaListener, this.customAction, this.CHUNK_SIZE, this.isScroll4xnV2);
    }
}
