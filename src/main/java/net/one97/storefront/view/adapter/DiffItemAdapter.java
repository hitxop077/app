package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.GMtmhHQ;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 $*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001$B\u0019\b\u0007\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00050\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR,\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!\u0012\u0004\u0012\u00020\u000b0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "VH", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "Lnet/one97/storefront/modal/sfcommon/Item;", "differ", "<init>", "(Landroidx/recyclerview/widget/JQAVH$XbU7b;)V", "", "newItems", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Ljava/lang/Runnable;", "runnable", "", "updateItems", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/Runnable;)V", "getItems", "()Ljava/util/List;", "Landroidx/recyclerview/widget/LNd998w;", "kotlin.jvm.PlatformType", "mDiffer", "Landroidx/recyclerview/widget/LNd998w;", "", "items", "Ljava/util/List;", "value", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "Ljava/util/Deque;", "Landroid/util/Pair;", "Ljava/util/List;", "pendingUpdates", "Ljava/util/Deque;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DiffItemAdapter<VH extends RecyclerView.GMtmhHQ> extends RecyclerView.GU39Hcg {
    private final List<Item> items;
    private final androidx.recyclerview.widget.LNd998w mDiffer;
    private final Deque<Pair<List<Item>, View>> pendingUpdates;
    private View view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final androidx.recyclerview.widget.JQAVH.XbU7b DIFF_CALLBACK = new androidx.recyclerview.widget.JQAVH.XbU7b() { // from class: net.one97.storefront.view.adapter.DiffItemAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areContentsTheSame(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return SFUtils.areItemsSame(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areItemsTheSame(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.equals(newItem);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public Object getChangePayload(Item oldItem, Item newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            Bundle bundle = new Bundle();
            ProgrammaticIconAdsHelper.carryImageDownloadStateIfSameCreative(oldItem, newItem);
            bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame(oldItem, newItem) && SFUtils.INSTANCE.isImageDownloaded(oldItem, newItem));
            return bundle;
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/adapter/DiffItemAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "Lnet/one97/storefront/modal/sfcommon/Item;", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/JQAVH$XbU7b;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.recyclerview.widget.JQAVH.XbU7b getDIFF_CALLBACK() {
            return DiffItemAdapter.DIFF_CALLBACK;
        }

        private Companion() {
        }
    }

    public DiffItemAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void updateItems$default(DiffItemAdapter diffItemAdapter, List list, View view, Runnable runnable, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateItems");
        }
        if ((i10 & 4) != 0) {
            runnable = null;
        }
        diffItemAdapter.updateItems(list, view, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateItems$lambda$0(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public final List<Item> getItems() {
        List<Item> listAXYSYCVY = this.mDiffer.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getCurrentList(...)");
        return listAXYSYCVY;
    }

    public final View getView() {
        return this.view;
    }

    public void updateItems(List<? extends Item> newItems, View view, final Runnable runnable) {
        this.view = view;
        if (newItems != null) {
            List<? extends Item> list = newItems;
            if (list.isEmpty()) {
                return;
            }
            this.mDiffer.osx7Pl0E(new ArrayList(list), new Runnable() { // from class: net.one97.storefront.view.adapter.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    DiffItemAdapter.updateItems$lambda$0(runnable);
                }
            });
        }
    }

    public DiffItemAdapter(androidx.recyclerview.widget.JQAVH.XbU7b differ) {
        Intrinsics.checkNotNullParameter(differ, "differ");
        this.mDiffer = new androidx.recyclerview.widget.LNd998w(this, differ);
        this.items = new ArrayList();
        this.pendingUpdates = new ArrayDeque();
    }

    public /* synthetic */ DiffItemAdapter(androidx.recyclerview.widget.JQAVH.XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? DIFF_CALLBACK : xbU7b);
    }
}
