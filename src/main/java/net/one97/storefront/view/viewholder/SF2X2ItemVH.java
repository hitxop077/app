package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006)"}, d2 = {"Lnet/one97/storefront/view/viewholder/SF2X2ItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroidx/databinding/VI3TfJlk;", "itemBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "data", "ca", "Landroid/content/Context;", "ctx", "", "apply2x2RevampV3Typography", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/content/Context;)V", "Landroid/graphics/drawable/Drawable;", "root", "", "fillColor", "strokeColor", "mutateLayerListPillFillAndStroke", "(Landroid/graphics/drawable/Drawable;II)V", "drawable", "Landroid/graphics/drawable/GradientDrawable;", "findInnerGradientDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/GradientDrawable;", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Landroidx/databinding/VI3TfJlk;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layout2X2", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "tvLabel", "Landroid/widget/TextView;", "button2XNText", "textView4", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SF2X2ItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final TextView button2XNText;
    private final androidx.databinding.VI3TfJlk itemBinding;
    private final ConstraintLayout layout2X2;
    private final TextView textView4;
    private final TextView tvLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF2X2ItemVH(androidx.databinding.VI3TfJlk itemBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(itemBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
        this.itemBinding = itemBinding;
        View root = itemBinding.getRoot();
        Intrinsics.checkNotNull(root, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.layout2X2 = (ConstraintLayout) root;
        View viewFindViewById = itemBinding.getRoot().findViewById(R.id.tv_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.tvLabel = textView;
        View viewFindViewById2 = itemBinding.getRoot().findViewById(R.id.button2XNText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.button2XNText = textView2;
        View viewFindViewById3 = itemBinding.getRoot().findViewById(R.id.textView4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.textView4 = textView3;
        if (StringsKt.equals(getStorefrontUIType(), "v2", true)) {
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            companion.setCustomFont(textView, itemBinding.getRoot().getContext(), SFConstants.INTER_SEMIBOLD);
            companion.setCustomFont(textView2, itemBinding.getRoot().getContext(), SFConstants.INTER_SEMIBOLD);
            companion.setCustomFont(textView3, itemBinding.getRoot().getContext(), SFConstants.INTER_SEMIBOLD);
        }
    }

    private final void apply2x2RevampV3Typography(Item data, CustomAction ca2, Context ctx) {
        Item.LayoutData layout;
        Item.LayoutData layout2;
        TextView textView = this.tvLabel;
        textView.setTextSize(1, 10.0f);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        companion.setCustomFont(textView, ctx, SFConstants.INTER_SEMIBOLD);
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.color_ffffff, (data == null || (layout2 = data.getLayout()) == null) ? null : layout2.getLabelColor(), ca2));
        TextView textView2 = this.button2XNText;
        textView2.setTextSize(1, 16.0f);
        textView2.getPaint().setFakeBoldText(false);
        companion.setCustomFont(textView2, ctx, SFConstants.INTER_BOLD);
        SFPaletteUtility.setSfTextColor(textView2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, (data == null || (layout = data.getLayout()) == null) ? null : layout.getTitleTextColor(), ca2));
        SFPaletteUtility.setSfTextColor(this.textView4, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.color_414244, null, ca2));
        companion.setCustomFont(this.textView4, ctx, SFConstants.INTER_REGULAR);
    }

    private final GradientDrawable findInnerGradientDrawable(Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            return (GradientDrawable) drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            if (drawable instanceof InsetDrawable) {
                return findInnerGradientDrawable(((InsetDrawable) drawable).getDrawable());
            }
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i10 = 0; i10 < numberOfLayers; i10++) {
            GradientDrawable gradientDrawableFindInnerGradientDrawable = findInnerGradientDrawable(layerDrawable.getDrawable(i10));
            if (gradientDrawableFindInnerGradientDrawable != null) {
                return gradientDrawableFindInnerGradientDrawable;
            }
        }
        return null;
    }

    private final void mutateLayerListPillFillAndStroke(Drawable root, int fillColor, int strokeColor) {
        GradientDrawable gradientDrawableFindInnerGradientDrawable = findInnerGradientDrawable(root);
        if (gradientDrawableFindInnerGradientDrawable == null) {
            return;
        }
        gradientDrawableFindInnerGradientDrawable.setColor(fillColor);
        gradientDrawableFindInnerGradientDrawable.setStroke(p497q7.LNd998w.osx7Pl0E(1), strokeColor);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        CustomAction customAction;
        Item.LayoutData layout;
        Item.LayoutData layout2;
        super.bindItem(data, position);
        if (SF2X2Root.INSTANCE.shouldApply2x2WidgetHomeRevampV3(data != null ? data.getStorefrontUiType() : null) && (customAction = getmCustomAction()) != null) {
            Context context = this.itemBinding.getRoot().getContext();
            Intrinsics.checkNotNull(context);
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.white, (data == null || (layout2 = data.getLayout()) == null) ? null : layout2.getBgColor(), customAction), false, 4, null);
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, R.color.transparent, (data == null || (layout = data.getLayout()) == null) ? null : layout.getBorderColor(), customAction), false, 4, null);
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_white_rounded_bg_w_topmargin_24);
            Drawable drawableMutate = drawableOsx7Pl0E != null ? drawableOsx7Pl0E.mutate() : null;
            mutateLayerListPillFillAndStroke(drawableMutate, iResolveColor$default, iResolveColor$default2);
            this.layout2X2.setBackground(drawableMutate);
            apply2x2RevampV3Typography(data, customAction, context);
        }
    }
}
