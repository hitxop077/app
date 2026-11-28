package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.Tabbed1ListItemNewBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.InfiniteGridRVAdapterListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.view.customviews.StrikeThroughTextView;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J \u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0002J\u001a\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u0005H\u0016J)\u0010.\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005J\b\u00101\u001a\u00020'H\u0002J\b\u00102\u001a\u00020'H\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\u0010\u00106\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00067"}, d2 = {"Lnet/one97/storefront/view/viewholder/Tabbed1ListItemViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "sfItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "size", "", "viewDataBinding", "Lnet/one97/storefront/databinding/Tabbed1ListItemNewBinding;", "mListener", "Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "sfView", "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/databinding/Tabbed1ListItemNewBinding;Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/modal/sfcommon/View;)V", "getSfItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getSize", "()I", "getViewDataBinding", "()Lnet/one97/storefront/databinding/Tabbed1ListItemNewBinding;", "setViewDataBinding", "(Lnet/one97/storefront/databinding/Tabbed1ListItemNewBinding;)V", "getMListener", "()Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "setMListener", "(Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getSfView", "()Lnet/one97/storefront/modal/sfcommon/View;", "handleGAProductImpression", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/grid/CJRGridProduct;", "position", "contentSize", "handleGridDeepLink", "grid", "createItemFromCJRGrid", "(Lnet/one97/storefront/modal/grid/CJRGridProduct;ILjava/lang/Integer;)Lnet/one97/storefront/modal/sfcommon/Item;", "bind", "handleDividerVisibility", "handleAccessibility", "getPointsText", "", "pointsPrice", "handleImage", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1ListItemViewHolder extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private InfiniteGridRVAdapterListener mListener;
    private final Item sfItem;
    private final View sfView;
    private final int size;
    private Tabbed1ListItemNewBinding viewDataBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tabbed1ListItemViewHolder(Item item, int i10, Tabbed1ListItemNewBinding viewDataBinding, InfiniteGridRVAdapterListener infiniteGridRVAdapterListener, CustomAction customAction, IGAHandlerListener iGAHandlerListener, View view) {
        super(viewDataBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewDataBinding, "viewDataBinding");
        this.sfItem = item;
        this.size = i10;
        this.viewDataBinding = viewDataBinding;
        this.mListener = infiniteGridRVAdapterListener;
        this.customAction = customAction;
        this.gaListener = iGAHandlerListener;
        this.sfView = view;
    }

    private final Item createItemFromCJRGrid(CJRGridProduct item, int position, Integer size) {
        String parentId;
        String parentId2;
        View view = this.sfView;
        Long lValueOf = null;
        setGAData(view != null ? view.getGaData() : null);
        Item item2 = new Item();
        item2.setmId(item != null ? item.getProductID() : null);
        item2.setmName(item != null ? item.getBrand() : null);
        Item item3 = this.sfItem;
        item2.setParentType(item3 != null ? item3.getParentType() : null);
        Item item4 = this.sfItem;
        item2.setScreenName(item4 != null ? item4.getScreenName() : null);
        Item item5 = this.sfItem;
        item2.setVerticalName(item5 != null ? item5.getVerticalName() : null);
        Item item6 = this.sfItem;
        item2.setAdRequestId(item6 != null ? item6.getAdRequestId() : null);
        item2.setPosition(position);
        item2.setmTitle(item != null ? item.getName() : null);
        item2.setGaData(item != null ? item.getGaData() : null);
        item2.setItemListSize(size != null ? size.intValue() : 0);
        Item item7 = this.sfItem;
        item2.setViewTag(item7 != null ? item7.getViewTag() : null);
        Item item8 = this.sfItem;
        item2.setContainerinstatnceid(item8 != null ? item8.getContainerinstatnceid() : null);
        Item item9 = this.sfItem;
        item2.setmGaCategory(item9 != null ? item9.getmGaCategory() : null);
        Item item10 = this.sfItem;
        item2.setVariantInstanceId(item10 != null ? item10.getVariantInstanceId() : null);
        Item item11 = this.sfItem;
        item2.setStorefrontId(item11 != null ? item11.getStorefrontId() : null);
        Item item12 = this.sfItem;
        item2.setSanitizeTime(item12 != null ? item12.getSanitizeTime() : null);
        Item item13 = this.sfItem;
        item2.setServerTime(item13 != null ? item13.getServerTime() : null);
        Item item14 = this.sfItem;
        item2.setCtCampaignId(item14 != null ? item14.getCtCampaignId() : null);
        Item item15 = this.sfItem;
        item2.setCtVariantId(item15 != null ? item15.getCtVariantId() : null);
        item2.setmTitle(item != null ? item.getBrand() : null);
        Item item16 = this.sfItem;
        item2.setCmpSrc(item16 != null ? item16.getCmpSrc() : null);
        item2.setmEffectivePrice(1);
        Item item17 = this.sfItem;
        item2.setParentBindPosition(item17 != null ? item17.getParentBindPosition() : 0);
        Item item18 = this.sfItem;
        String string = (item18 == null || (parentId2 = item18.getParentId()) == null) ? null : parentId2.toString();
        Item item19 = this.sfItem;
        if (item19 != null && (parentId = item19.getParentId()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(parentId));
        }
        item2.setParentId(string, lValueOf);
        return item2;
    }

    private final String getPointsText(String pointsPrice) {
        try {
            String string = ((int) Double.parseDouble(pointsPrice)) > 1 ? getContext().getResources().getString(R.string.tabbed1_points) : getContext().getResources().getString(R.string.tabbed1_point);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            String string2 = getContext().getResources().getString(R.string.tabbed1_points);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
    }

    private final void handleAccessibility() {
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        LinearLayout linearLayout2;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        LinearLayout actualStrikePrice = this.viewDataBinding.actualStrikePrice;
        Intrinsics.checkNotNullExpressionValue(actualStrikePrice, "actualStrikePrice");
        if (actualStrikePrice.getVisibility() == 0) {
            Tabbed1ListItemNewBinding tabbed1ListItemNewBinding = this.viewDataBinding;
            if (tabbed1ListItemNewBinding != null && (linearLayout2 = tabbed1ListItemNewBinding.topLayout) != null) {
                int absoluteAdapterPosition = getAbsoluteAdapterPosition() + 1;
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding2 = this.viewDataBinding;
                CharSequence text = (tabbed1ListItemNewBinding2 == null || (textView11 = tabbed1ListItemNewBinding2.textView) == null) ? null : textView11.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding3 = this.viewDataBinding;
                CharSequence text2 = (tabbed1ListItemNewBinding3 == null || (textView10 = tabbed1ListItemNewBinding3.textView2) == null) ? null : textView10.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding4 = this.viewDataBinding;
                CharSequence text3 = (tabbed1ListItemNewBinding4 == null || (textView9 = tabbed1ListItemNewBinding4.textView1) == null) ? null : textView9.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding5 = this.viewDataBinding;
                CharSequence text4 = (tabbed1ListItemNewBinding5 == null || (textView8 = tabbed1ListItemNewBinding5.textView3) == null) ? null : textView8.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding6 = this.viewDataBinding;
                CharSequence text5 = (tabbed1ListItemNewBinding6 == null || (textView7 = tabbed1ListItemNewBinding6.offerV1Text) == null) ? null : textView7.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding7 = this.viewDataBinding;
                linearLayout2.setContentDescription("Item " + absoluteAdapterPosition + "\n" + ((Object) text) + "\n" + ((Object) text2) + "\n" + ((Object) text3) + "\n" + ((Object) text4) + "\n" + ((Object) text5) + "\n" + ((Object) ((tabbed1ListItemNewBinding7 == null || (textView6 = tabbed1ListItemNewBinding7.offerV1Subtext) == null) ? null : textView6.getText())));
            }
        } else {
            Tabbed1ListItemNewBinding tabbed1ListItemNewBinding8 = this.viewDataBinding;
            if (tabbed1ListItemNewBinding8 != null && (linearLayout = tabbed1ListItemNewBinding8.topLayout) != null) {
                int absoluteAdapterPosition2 = getAbsoluteAdapterPosition() + 1;
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding9 = this.viewDataBinding;
                CharSequence text6 = (tabbed1ListItemNewBinding9 == null || (textView5 = tabbed1ListItemNewBinding9.textView) == null) ? null : textView5.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding10 = this.viewDataBinding;
                CharSequence text7 = (tabbed1ListItemNewBinding10 == null || (textView4 = tabbed1ListItemNewBinding10.textView2) == null) ? null : textView4.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding11 = this.viewDataBinding;
                CharSequence text8 = (tabbed1ListItemNewBinding11 == null || (textView3 = tabbed1ListItemNewBinding11.pointsPrice) == null) ? null : textView3.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding12 = this.viewDataBinding;
                CharSequence text9 = (tabbed1ListItemNewBinding12 == null || (textView2 = tabbed1ListItemNewBinding12.offerV1Text) == null) ? null : textView2.getText();
                Tabbed1ListItemNewBinding tabbed1ListItemNewBinding13 = this.viewDataBinding;
                linearLayout.setContentDescription("Item " + absoluteAdapterPosition2 + "\n" + ((Object) text6) + "\n" + ((Object) text7) + "\n" + ((Object) text8) + "\n" + ((Object) text9) + "\n" + ((Object) ((tabbed1ListItemNewBinding13 == null || (textView = tabbed1ListItemNewBinding13.offerV1Subtext) == null) ? null : textView.getText())));
            }
        }
        Tabbed1ListItemNewBinding tabbed1ListItemNewBinding14 = this.viewDataBinding;
        LinearLayout linearLayout3 = tabbed1ListItemNewBinding14 != null ? tabbed1ListItemNewBinding14.topLayout : null;
        Intrinsics.checkNotNull(linearLayout3);
        androidx.core.view.B7egvu.iQPti(linearLayout3, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.Tabbed1ListItemViewHolder.handleAccessibility.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(android.view.View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.cNOKsX(null);
            }
        });
    }

    private final void handleDividerVisibility() {
        if (getAbsoluteAdapterPosition() == this.size - 1) {
            this.viewDataBinding.divider.setVisibility(8);
        } else {
            this.viewDataBinding.divider.setVisibility(0);
        }
    }

    private final void handleGAProductImpression(CJRGridProduct item, int position, int contentSize) {
        handleGAImpression(createItemFromCJRGrid(item, position, Integer.valueOf(contentSize)), position);
    }

    private final void handleImage(CJRGridProduct item) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_grid_placeholder_tabbed1);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl = mY3jR.eszJ2B0a(context).ivfTYNl(B7.AAnYcst.ALL);
        Item item2 = this.sfItem;
        String verticalName = item2 != null ? item2.getVerticalName() : null;
        Item item3 = this.sfItem;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRIvfTYNl.bJd1xA(verticalName, item3 != null ? item3.getVerticalName() : null).aB0u11(drawableOsx7Pl0E), item.imageUrl, null, 2, null);
        Tabbed1ListItemNewBinding tabbed1ListItemNewBinding = this.viewDataBinding;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, tabbed1ListItemNewBinding != null ? tabbed1ListItemNewBinding.imageView : null, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0160 A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:52:0x016f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0172 A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x017a A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0187  */
    /* JADX WARN: Code duplicated, block: B:59:0x0189  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0194 A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a5 A[Catch: Exception -> 0x01b5, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ad A[Catch: Exception -> 0x01b5, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b5, blocks: (B:24:0x00d4, B:26:0x00da, B:28:0x00e0, B:31:0x00e9, B:32:0x012d, B:37:0x0140, B:42:0x014b, B:48:0x0157, B:49:0x0160, B:54:0x0172, B:56:0x0181, B:61:0x018c, B:63:0x019b, B:68:0x01a5, B:69:0x01ad, B:62:0x0194, B:55:0x017a), top: B:74:0x00d4 }] */
    public final void bind(CJRGridProduct item, int position, int contentSize) {
        boolean z10;
        boolean z11;
        String pointsPrice;
        Tabbed1ListItemNewBinding tabbed1ListItemNewBinding;
        StrikeThroughTextView strikeThroughTextView;
        Tabbed1ListItemNewBinding tabbed1ListItemNewBinding2;
        TextView textView;
        Tabbed1ListItemNewBinding tabbed1ListItemNewBinding3;
        TextView textView2;
        Intrinsics.checkNotNullParameter(item, "item");
        enableItemClick();
        item.setGaData(getGAData());
        setGAData(item.getGaData());
        handleGAProductImpression(item, position, contentSize);
        this.viewDataBinding.setProduct(item);
        this.viewDataBinding.setHolder(this);
        this.viewDataBinding.setCustomAction(this.customAction);
        this.viewDataBinding.executePendingBindings();
        handleImage(item);
        String formattedDiscount = StringUtils.getFormattedDiscount(item.getDiscountPercent());
        Intrinsics.checkNotNull(formattedDiscount);
        if (formattedDiscount.length() > 0 && (tabbed1ListItemNewBinding3 = this.viewDataBinding) != null && (textView2 = tabbed1ListItemNewBinding3.textView3) != null) {
            textView2.setText(formattedDiscount + "% off");
        }
        String formattedDiscountForOfferPrice = StringUtils.getFormattedDiscountForOfferPrice(item.getDiscountedPrice());
        Intrinsics.checkNotNull(formattedDiscountForOfferPrice);
        if (formattedDiscountForOfferPrice.length() > 0 && (tabbed1ListItemNewBinding2 = this.viewDataBinding) != null && (textView = tabbed1ListItemNewBinding2.textView1) != null) {
            textView.setText(getContext().getResources().getString(R.string.tabbed1_rupee) + formattedDiscountForOfferPrice);
        }
        String formattedDiscount2 = StringUtils.getFormattedDiscount(item.getActualPrice());
        Intrinsics.checkNotNull(formattedDiscount2);
        if (formattedDiscount2.length() > 0 && (tabbed1ListItemNewBinding = this.viewDataBinding) != null && (strikeThroughTextView = tabbed1ListItemNewBinding.actualPrice) != null) {
            strikeThroughTextView.setText(getContext().getResources().getString(R.string.tabbed1_rupee) + formattedDiscount2);
        }
        try {
            CJRGridProduct.Attribute attribute = item.getAttribute();
            if (((attribute == null || (pointsPrice = attribute.getPointsPrice()) == null) ? 0 : (int) Double.parseDouble(pointsPrice)) > 0) {
                this.viewDataBinding.actualStrikePrice.setVisibility(8);
                TextView textView3 = this.viewDataBinding.pointsPrice;
                String pointsPrice2 = item.getAttribute().getPointsPrice();
                String pointsPrice3 = item.getAttribute().getPointsPrice();
                Intrinsics.checkNotNullExpressionValue(pointsPrice3, "getPointsPrice(...)");
                textView3.setText(pointsPrice2 + " " + getPointsText(pointsPrice3));
                this.viewDataBinding.pointsPrice.setVisibility(0);
            } else {
                this.viewDataBinding.pointsPrice.setVisibility(8);
                boolean z12 = true;
                if (formattedDiscount2.length() > 0) {
                    this.viewDataBinding.actualStrikePrice.setVisibility(0);
                    if (formattedDiscount2.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        this.viewDataBinding.actualPrice.setVisibility(0);
                    } else {
                        this.viewDataBinding.actualPrice.setVisibility(8);
                    }
                    if (formattedDiscountForOfferPrice.length() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        this.viewDataBinding.textView1.setVisibility(0);
                    } else {
                        this.viewDataBinding.textView1.setVisibility(8);
                    }
                    if (formattedDiscount.length() <= 0) {
                        z12 = false;
                    }
                    if (z12) {
                        this.viewDataBinding.textView3.setVisibility(0);
                    } else {
                        this.viewDataBinding.textView3.setVisibility(8);
                    }
                } else {
                    if (formattedDiscountForOfferPrice.length() > 0) {
                        this.viewDataBinding.actualStrikePrice.setVisibility(0);
                        if (formattedDiscount2.length() > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            this.viewDataBinding.actualPrice.setVisibility(0);
                        } else {
                            this.viewDataBinding.actualPrice.setVisibility(8);
                        }
                        if (formattedDiscountForOfferPrice.length() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            this.viewDataBinding.textView1.setVisibility(0);
                        } else {
                            this.viewDataBinding.textView1.setVisibility(8);
                        }
                        if (formattedDiscount.length() <= 0) {
                            z12 = false;
                        }
                        if (z12) {
                            this.viewDataBinding.textView3.setVisibility(0);
                        } else {
                            this.viewDataBinding.textView3.setVisibility(8);
                        }
                    } else {
                        if (formattedDiscount.length() > 0) {
                            this.viewDataBinding.actualStrikePrice.setVisibility(0);
                            if (formattedDiscount2.length() > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                this.viewDataBinding.actualPrice.setVisibility(0);
                            } else {
                                this.viewDataBinding.actualPrice.setVisibility(8);
                            }
                            if (formattedDiscountForOfferPrice.length() > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                this.viewDataBinding.textView1.setVisibility(0);
                            } else {
                                this.viewDataBinding.textView1.setVisibility(8);
                            }
                            if (formattedDiscount.length() <= 0) {
                                z12 = false;
                            }
                            if (z12) {
                                this.viewDataBinding.textView3.setVisibility(0);
                            } else {
                                this.viewDataBinding.textView3.setVisibility(8);
                            }
                        } else {
                            this.viewDataBinding.actualStrikePrice.setVisibility(8);
                        }
                    }
                }
            }
        } catch (Exception unused) {
            this.viewDataBinding.pointsPrice.setVisibility(8);
            this.viewDataBinding.actualStrikePrice.setVisibility(0);
        }
        handleDividerVisibility();
        handleAccessibility();
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final InfiniteGridRVAdapterListener getMListener() {
        return this.mListener;
    }

    public final Item getSfItem() {
        return this.sfItem;
    }

    public final View getSfView() {
        return this.sfView;
    }

    public final int getSize() {
        return this.size;
    }

    public final Tabbed1ListItemNewBinding getViewDataBinding() {
        return this.viewDataBinding;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleGridDeepLink(CJRGridProduct grid, int position) {
        super.handleGridDeepLink(grid, position);
        Item itemCreateItemFromCJRGrid = createItemFromCJRGrid(grid, position, Integer.valueOf(this.size));
        ExtensionUtils.INSTANCE.setPromotionCLickData(itemCreateItemFromCJRGrid, this.customAction);
        IGAHandlerListener igaHandlerListener = getIgaHandlerListener();
        if (igaHandlerListener != null) {
            igaHandlerListener.onItemClick(itemCreateItemFromCJRGrid, position);
        }
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setMListener(InfiniteGridRVAdapterListener infiniteGridRVAdapterListener) {
        this.mListener = infiniteGridRVAdapterListener;
    }

    public final void setViewDataBinding(Tabbed1ListItemNewBinding tabbed1ListItemNewBinding) {
        Intrinsics.checkNotNullParameter(tabbed1ListItemNewBinding, "<set-?>");
        this.viewDataBinding = tabbed1ListItemNewBinding;
    }
}
