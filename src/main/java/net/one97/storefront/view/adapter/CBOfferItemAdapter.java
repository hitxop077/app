package net.one97.storefront.view.adapter;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.storefront.R;
import net.one97.storefront.databinding.CbItemClaimOffersBinding;
import net.one97.storefront.databinding.CbItemRedeemOffersBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewbindings.SFItemDiffCallback;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J1\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"J \u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002J0\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u001dH\u0002J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0018\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u0002032\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u00104\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u00065"}, d2 = {"Lnet/one97/storefront/view/adapter/CBOfferItemAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "type", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(ILnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getType", "()I", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "onBindViewHolder", "", "holder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "position", "payloads", "", "", "setData", "", "items", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "getShape", "itemView", "Landroid/view/View;", "bgColor", "borderColor", "handleViewAllVisibility", "imageViewAll", "Landroid/widget/ImageView;", "textViewAll", "Landroid/widget/TextView;", "imageClaimOffer", "textViewClaimOffer", "isViewAll", "getItemViewType", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "getItemCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CBOfferItemAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private final int type;
    private final View view;

    public CBOfferItemAdapter(int i10, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(view, view != null ? view.mItems : null, iGAHandlerListener, view != null ? view.getId() : null, customAction);
        this.type = i10;
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private final void getShape(android.view.View itemView, int bgColor, int borderColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{16.0f, 16.0f, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(bgColor);
        gradientDrawable.setStroke(5, borderColor);
        itemView.setBackground(gradientDrawable);
    }

    private final void handleViewAllVisibility(ImageView imageViewAll, TextView textViewAll, ImageView imageClaimOffer, TextView textViewClaimOffer, boolean isViewAll) {
        if (!isViewAll) {
            if (imageViewAll.getVisibility() != 8) {
                imageViewAll.setVisibility(8);
            }
            if (textViewAll.getVisibility() != 8) {
                textViewAll.setVisibility(8);
            }
            if (imageClaimOffer.getVisibility() != 0) {
                imageClaimOffer.setVisibility(0);
            }
            if (textViewClaimOffer.getVisibility() != 0) {
                textViewClaimOffer.setVisibility(0);
                return;
            }
            return;
        }
        ImageUtility.loadDrawablePlaceholderAsync(imageViewAll, imageViewAll.getContext(), R.drawable.deal_view_all_circular);
        if (imageViewAll.getVisibility() != 0) {
            imageViewAll.setVisibility(0);
        }
        if (textViewAll.getVisibility() != 0) {
            textViewAll.setVisibility(0);
        }
        if (imageClaimOffer.getVisibility() != 8) {
            imageClaimOffer.setVisibility(8);
        }
        if (textViewClaimOffer.getVisibility() != 8) {
            textViewClaimOffer.setVisibility(8);
        }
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
            return list.size();
        }
        return 0;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        Item item = (Item) CollectionsKt.getOrNull(mItemList, position);
        return Intrinsics.areEqual(SFConstants.VIEW_MORE, item != null ? item.getItemType() : null) ? 1 : 0;
    }

    public final int getType() {
        return this.type;
    }

    public final View getView() {
        return this.view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<Item> items, Long id2) {
        List<Item> mItemList = this.mItemList;
        Intrinsics.checkNotNullExpressionValue(mItemList, "mItemList");
        Intrinsics.checkNotNull(items);
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SFItemDiffCallback(mItemList, CollectionsKt.toList(items), null, 4, null));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        updateVariables(view, items, id2);
        this.mItemList.clear();
        this.mItemList.addAll(items);
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        return true;
    }

    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<Object> payloads) {
        Item item;
        Item.LayoutData layout;
        Item item2;
        Item.LayoutData layout2;
        Item.LayoutData layout3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && (payloads.get(0) instanceof Bundle)) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            if (((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY)) {
                return;
            }
        }
        super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
        androidx.databinding.VI3TfJlk vI3TfJlk = holder.getmChildBinding();
        String borderColor = null;
        CbItemRedeemOffersBinding cbItemRedeemOffersBinding = vI3TfJlk instanceof CbItemRedeemOffersBinding ? (CbItemRedeemOffersBinding) vI3TfJlk : null;
        if (cbItemRedeemOffersBinding != null) {
            TextView textView = cbItemRedeemOffersBinding.redemptionAmountText;
            Item item3 = this.mItemList.get(position);
            CommonViewBindings.setBackGroundColorForView(textView, (item3 == null || (layout3 = item3.getLayout()) == null) ? null : layout3.getLabelBgColor(), this.customAction);
        }
        int i10 = R.color.sf_white;
        int i11 = R.color.transparent;
        android.view.View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, pdEt.TFRmEkUdH);
        List<Item> list = this.mItemList;
        int parsedColor = SFSColorUtils.getParsedColor((list == null || (item2 = (Item) CollectionsKt.getOrNull(list, position)) == null || (layout2 = item2.getLayout()) == null) ? null : layout2.getBgColor(), holder.getContext(), i10);
        List<Item> list2 = this.mItemList;
        if (list2 != null && (item = (Item) CollectionsKt.getOrNull(list2, position)) != null && (layout = item.getLayout()) != null) {
            borderColor = layout.getBorderColor();
        }
        getShape(view, parsedColor, SFSColorUtils.getParsedColor(borderColor, holder.getContext(), i11));
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        SFItemRVViewHolder sFItemRVViewHolderOnCreateViewHolder = super.onCreateViewHolder(viewGroup, type);
        Intrinsics.checkNotNullExpressionValue(sFItemRVViewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        androidx.databinding.VI3TfJlk vI3TfJlk = sFItemRVViewHolderOnCreateViewHolder.getmChildBinding();
        boolean z10 = type == 1;
        vI3TfJlk.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, this.customAction);
        CbItemClaimOffersBinding cbItemClaimOffersBinding = vI3TfJlk instanceof CbItemClaimOffersBinding ? (CbItemClaimOffersBinding) vI3TfJlk : null;
        if (cbItemClaimOffersBinding != null) {
            SFBaseImageView ivRccViewAll = cbItemClaimOffersBinding.ivRccViewAll;
            Intrinsics.checkNotNullExpressionValue(ivRccViewAll, "ivRccViewAll");
            TextView tvRccViewAll = cbItemClaimOffersBinding.tvRccViewAll;
            Intrinsics.checkNotNullExpressionValue(tvRccViewAll, "tvRccViewAll");
            CircularImageView ivClaimOffer = cbItemClaimOffersBinding.ivClaimOffer;
            Intrinsics.checkNotNullExpressionValue(ivClaimOffer, "ivClaimOffer");
            TextView tvClaimOffer = cbItemClaimOffersBinding.tvClaimOffer;
            Intrinsics.checkNotNullExpressionValue(tvClaimOffer, "tvClaimOffer");
            handleViewAllVisibility(ivRccViewAll, tvRccViewAll, ivClaimOffer, tvClaimOffer, z10);
        }
        CbItemRedeemOffersBinding cbItemRedeemOffersBinding = vI3TfJlk instanceof CbItemRedeemOffersBinding ? (CbItemRedeemOffersBinding) vI3TfJlk : null;
        if (cbItemRedeemOffersBinding != null) {
            SFBaseImageView ivCcViewAll = cbItemRedeemOffersBinding.ivCcViewAll;
            Intrinsics.checkNotNullExpressionValue(ivCcViewAll, "ivCcViewAll");
            TextView textView = cbItemRedeemOffersBinding.tvCcViewAll;
            Intrinsics.checkNotNullExpressionValue(textView, pdEt.ficMYT);
            SFBaseImageView offerBackgroundImage = cbItemRedeemOffersBinding.offerBackgroundImage;
            Intrinsics.checkNotNullExpressionValue(offerBackgroundImage, "offerBackgroundImage");
            TextView redemptionAmountText = cbItemRedeemOffersBinding.redemptionAmountText;
            Intrinsics.checkNotNullExpressionValue(redemptionAmountText, "redemptionAmountText");
            handleViewAllVisibility(ivCcViewAll, textView, offerBackgroundImage, redemptionAmountText, z10);
        }
        return sFItemRVViewHolderOnCreateViewHolder;
    }
}
