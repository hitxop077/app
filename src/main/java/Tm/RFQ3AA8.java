package Tm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ImageUtility;
import p229he.GU39Hcg;
import p229he.LNd998w;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends SFRVHybridAdapter {
    public Vm.MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = view;
            TextView textView = (TextView) view.findViewById(W7Cnq5.no_result_sub_text);
            if (textView != null) {
                ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(ROakya.resolveColor$default(rOakya, context, LNd998w.title_color_regular, null, 4, null));
            }
        }

        public final void n84TFkA9(net.one97.storefront.modal.sfcommon.View sfView) {
            Item item;
            Intrinsics.checkNotNullParameter(sfView, "sfView");
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            List<Item> items = sfView.getItems();
            if (items == null || (item = (Item) CollectionsKt.getOrNull(items, 0)) == null) {
                return;
            }
            View view = this.njNibPNp;
            ImageView imageView = (ImageView) view.findViewById(W7Cnq5.noResultImage);
            if (imageView != null) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), item.getmImageUrl(), null, 2, null).aB0u11(ImageUtility.getPlaceholderDrawable(view.getContext(), rfq3aa8.getCustomAction())), imageView, null, 2, null);
            }
            TextView textView = (TextView) view.findViewById(W7Cnq5.no_result_sub_text);
            if (textView != null) {
                textView.setText(item.getmName());
            }
            RecyclerView.GU39Hcg bindingAdapter = getBindingAdapter();
            Intrinsics.checkNotNull(bindingAdapter, "null cannot be cast to non-null type net.one97.paytm.searchv2.adapters.SearchRvAdapter");
            IGAHandlerListener gaListener = ((RFQ3AA8) bindingAdapter).getGaListener();
            if (gaListener != null) {
                gaListener.fireImpressionForCustomWidget(sfView, 0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(Vm.MY3jR listener) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) holder;
            if (getItem(mY3jR.getAbsoluteAdapterPosition()) instanceof net.one97.storefront.modal.sfcommon.View) {
                Object item = getItem(mY3jR.getBindingAdapterPosition());
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
                mY3jR.n84TFkA9((net.one97.storefront.modal.sfcommon.View) item);
            }
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getCustomViewItemType(String type, int i10) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (StringsKt.equals("search_no_result", type, true)) {
            return 2;
        }
        return super.getCustomViewItemType(type, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        return super.getItemViewTypeFromVertical(model, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 2) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.layout_no_data, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.layout_no_data, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new MY3jR(this, viewInflate2);
    }

    public final List sMxPLer() {
        IntRange intRangeUntil = RangesKt.until(0, getItemCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            arrayList.add(getItem(((IntIterator) it2).nextInt()));
        }
        return arrayList;
    }
}
