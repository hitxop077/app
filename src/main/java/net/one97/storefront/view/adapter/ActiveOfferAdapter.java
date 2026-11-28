package net.one97.storefront.view.adapter;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.CbItemActiveOfferBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.SFItemDiffCallback;
import net.one97.storefront.view.viewholder.ActiveOfferVH;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J&\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J1\u0010'\u001a\u00020\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lnet/one97/storefront/view/adapter/ActiveOfferAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "type", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(ILnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getType", "()I", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "isAnimationPlayed", "", "()Z", "setAnimationPlayed", "(Z)V", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "applyV3CornerBackgroundIfEligible", "", "vh", "updateRowForDarkTheme", "onBindViewHolder", "holder", "position", "payloads", "", "", "setData", "items", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)Z", "getItemCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActiveOfferAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private boolean isAnimationPlayed;
    private final int type;
    private final View view;

    public ActiveOfferAdapter(int i10, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(view, view != null ? view.mItems : null, iGAHandlerListener, view != null ? view.getId() : null, customAction);
        this.type = i10;
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private final void applyV3CornerBackgroundIfEligible(SFItemRVViewHolder vh2) {
        if (ActiveOfferVH.INSTANCE.shouldApplyCashbackActiveOffersHomeRevampV3(SFUtils.getStorefrontUIType(this.customAction))) {
            androidx.databinding.VI3TfJlk vI3TfJlk = vh2.getmChildBinding();
            CbItemActiveOfferBinding cbItemActiveOfferBinding = vI3TfJlk instanceof CbItemActiveOfferBinding ? (CbItemActiveOfferBinding) vI3TfJlk : null;
            if (cbItemActiveOfferBinding == null) {
                return;
            }
            Context context = cbItemActiveOfferBinding.containerNewActiveOffers.getContext();
            ConstraintLayout constraintLayout = cbItemActiveOfferBinding.containerNewActiveOffers;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Intrinsics.checkNotNull(context);
            constraintLayout.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_color_active_offer_background_neutral_weak, null, this.customAction), false, 4, null), (96 & 4) != 0 ? 0 : HomeRevampV3.getWIDGET_CORNER_RADIUS(), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.sf_color_active_offer_border_neutral_weak, null, this.customAction), false, 4, null), (96 & 16) == 0 ? p497q7.LNd998w.osx7Pl0E(1) : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        }
    }

    private final void updateRowForDarkTheme(SFItemRVViewHolder vh2) {
        if (vh2.getmChildBinding() instanceof CbItemActiveOfferBinding) {
            androidx.databinding.VI3TfJlk vI3TfJlk = vh2.getmChildBinding();
            Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.CbItemActiveOfferBinding");
            CbItemActiveOfferBinding cbItemActiveOfferBinding = (CbItemActiveOfferBinding) vI3TfJlk;
            Context context = cbItemActiveOfferBinding.imageActiveOffers.getContext();
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_review_border);
            Intrinsics.checkNotNull(drawableOsx7Pl0E, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) drawableOsx7Pl0E;
            Intrinsics.checkNotNull(context);
            gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_color_active_offer_background_neutral_weak, null, this.customAction), false, 4, null));
            gradientDrawable.setStroke(1, SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.sf_color_active_offer_border_neutral_weak, null, this.customAction), false, 4, null));
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.sf_color_active_offer_description, null, this.customAction), false, 4, null);
            cbItemActiveOfferBinding.titleTextActiveOffers.setTextColor(iResolveColor$default);
            cbItemActiveOfferBinding.rightArrowActiveOffers.setImageTintList(ColorStateList.valueOf(iResolveColor$default));
            cbItemActiveOfferBinding.containerNewActiveOffers.setBackground(gradientDrawable);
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

    public final int getType() {
        return this.type;
    }

    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: isAnimationPlayed, reason: from getter */
    public final boolean getIsAnimationPlayed() {
        return this.isAnimationPlayed;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    public final void setAnimationPlayed(boolean z10) {
        this.isAnimationPlayed = z10;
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

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    public void onBindViewHolder(SFItemRVViewHolder holder, int position, List<Object> payloads) {
        Item item;
        Item item2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int i10 = 0;
        if (payloads.isEmpty() || !(payloads.get(0) instanceof Bundle)) {
            super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
        } else {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            if (!((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY)) {
                super.onBindViewHolder((RecyclerView.GMtmhHQ) holder, position, payloads);
            }
        }
        if (holder.getmChildBinding() instanceof CbItemActiveOfferBinding) {
            updateRowForDarkTheme(holder);
            applyV3CornerBackgroundIfEligible(holder);
            List<Item> list = this.mItemList;
            double d10 = (list == null || (item2 = list.get(position)) == null) ? 0 : item2.getmMinQuantity();
            List<Item> list2 = this.mItemList;
            if (list2 != null && (item = list2.get(position)) != null) {
                i10 = item.getmMaxQuantity();
            }
            double d11 = (d10 / ((double) i10)) * ((double) 100);
            if (d11 == 0.0d) {
                d11 = 4.0d;
            }
            if (this.isAnimationPlayed || !(position == 0 || position == 1)) {
                androidx.databinding.VI3TfJlk vI3TfJlk = holder.getmChildBinding();
                Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.CbItemActiveOfferBinding");
                ((CbItemActiveOfferBinding) vI3TfJlk).seekActiveOffers.setProgress((int) d11);
                return;
            }
            androidx.databinding.VI3TfJlk vI3TfJlk2 = holder.getmChildBinding();
            Intrinsics.checkNotNull(vI3TfJlk2, "null cannot be cast to non-null type net.one97.storefront.databinding.CbItemActiveOfferBinding");
            ObjectAnimator.ofInt(((CbItemActiveOfferBinding) vI3TfJlk2).seekActiveOffers, "progress", (int) d11).setDuration(700L).start();
            if (this.mItemList.size() == 1 || position == 1) {
                this.isAnimationPlayed = true;
            }
        }
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        SFItemRVViewHolder sFItemRVViewHolderOnCreateViewHolder = super.onCreateViewHolder(viewGroup, type);
        Intrinsics.checkNotNullExpressionValue(sFItemRVViewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        sFItemRVViewHolderOnCreateViewHolder.getmChildBinding().setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, this.customAction);
        if (sFItemRVViewHolderOnCreateViewHolder.getmChildBinding() instanceof CbItemActiveOfferBinding) {
            updateRowForDarkTheme(sFItemRVViewHolderOnCreateViewHolder);
            applyV3CornerBackgroundIfEligible(sFItemRVViewHolderOnCreateViewHolder);
        }
        return sFItemRVViewHolderOnCreateViewHolder;
    }
}
