package net.one97.storefront.view.viewholder;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.LayoutJourneyWidgetBinding;
import net.one97.storefront.databinding.LayoutJourneyWidgetV2Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFJourneyWidget;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "updateData", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/databinding/LayoutJourneyWidgetBinding;", "setColors", "(Lnet/one97/storefront/databinding/LayoutJourneyWidgetBinding;)V", "doBinding", "startShimmer", "stopShimmer", "setupVHForHomeRevampV3", "()V", "Landroidx/databinding/VI3TfJlk;", "getViewBinding", "()Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/widget/TextView;", "titleTv", "Landroid/widget/TextView;", "subtitleTv", "progressTv", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "Landroid/widget/LinearLayout;", "accLlChild", "Landroid/widget/LinearLayout;", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmerLayout", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "", "animationDuration", "J", "getAnimationDuration", "()J", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFJourneyWidget extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private LinearLayout accLlChild;
    private final long animationDuration;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private ProgressBar progressBar;
    private TextView progressTv;
    private ShimmerFrameLayout shimmerLayout;
    private TextView subtitleTv;
    private TextView titleTv;
    private final androidx.databinding.VI3TfJlk viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFJourneyWidget(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        if (viewBinding instanceof LayoutJourneyWidgetV2Binding) {
            this.titleTv = ((LayoutJourneyWidgetV2Binding) viewBinding).titleTv;
            this.subtitleTv = ((LayoutJourneyWidgetV2Binding) viewBinding).subtitleTv;
            this.progressTv = ((LayoutJourneyWidgetV2Binding) viewBinding).progressTv;
            this.progressBar = ((LayoutJourneyWidgetV2Binding) viewBinding).progressBar;
            this.accLlChild = ((LayoutJourneyWidgetV2Binding) viewBinding).accLlChild;
            this.shimmerLayout = ((LayoutJourneyWidgetV2Binding) viewBinding).shimmerLayout;
        } else if (viewBinding instanceof LayoutJourneyWidgetBinding) {
            this.titleTv = ((LayoutJourneyWidgetBinding) viewBinding).titleTv;
            this.subtitleTv = ((LayoutJourneyWidgetBinding) viewBinding).subtitleTv;
            this.progressTv = ((LayoutJourneyWidgetBinding) viewBinding).progressTv;
            this.progressBar = ((LayoutJourneyWidgetBinding) viewBinding).progressBar;
            this.accLlChild = ((LayoutJourneyWidgetBinding) viewBinding).accLlChild;
            this.shimmerLayout = ((LayoutJourneyWidgetBinding) viewBinding).shimmerLayout;
            setupVHForHomeRevampV3();
            setColors((LayoutJourneyWidgetBinding) viewBinding);
        }
        this.animationDuration = 1000L;
    }

    private final void setColors(LayoutJourneyWidgetBinding viewBinding) {
        RelativeLayout relativeLayout = viewBinding.accLlParent;
        Context context = viewBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
        int i10 = R.color.color_FFFFFF;
        relativeLayout.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction), false, 4, null));
        TextView textView = viewBinding.titleTv;
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i11 = R.color.home_text_color;
        setTextColor(textView, text, null, i11);
        setTextColor(viewBinding.subtitleTv, text, null, i11);
        androidx.core.widget.Lx1jI.oZ7qYn(viewBinding.subtitleTv, ColorStateList.valueOf(resolveColorInVH(text, (String) null, i11)));
        TextView textView2 = viewBinding.progressTv;
        SFPalette.BG bg3 = SFPalette.BG.ITEM_INDICATOR_BG;
        int i12 = R.color.color_158939;
        textView2.setBackgroundTintList(ColorStateList.valueOf(resolveColorInVH(bg3, (String) null, i12)));
        setCustomForeground(viewBinding.subtitleTv, 0);
        viewBinding.progressTv.setTextColor(resolveColorInVH(SFPalette.TEXT.ACTIVATE_CTA_TEXT_COLOR, (String) null, i10));
        int iResolveColorInVH = resolveColorInVH(bg3, (String) null, i12);
        int iResolveColorInVH2 = resolveColorInVH(SFPalette.BG.NON_ACTIVATE_BG_COLOR, (String) null, R.color.color_E2EAE9);
        viewBinding.progressBar.setProgressTintList(ColorStateList.valueOf(iResolveColorInVH));
        viewBinding.progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(iResolveColorInVH2));
        LinearLayout linearLayout = viewBinding.shimmerLl;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        linearLayout.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_D8E7F7, null, this.customAction), false, 4, null)));
    }

    private final void updateData(View view) {
        final Item item;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty() || (item = view.getItems().get(0)) == null) {
            return;
        }
        TextView textView = this.titleTv;
        if (textView != null) {
            textView.setText(item.getmName());
        }
        TextView textView2 = this.subtitleTv;
        if (textView2 != null) {
            textView2.setText(item.getItemSubtitle());
        }
        if (item.getmMaxQuantity() != 0) {
            ProgressBar progressBar = this.progressBar;
            if (progressBar != null) {
                ObjectAnimator.ofInt(progressBar, "progress", (item.getmMinQuantity() * 100) / item.getmMaxQuantity()).setDuration(this.animationDuration).start();
            }
        } else {
            ProgressBar progressBar2 = this.progressBar;
            if (progressBar2 != null) {
                progressBar2.setProgress(0);
            }
        }
        TextView textView3 = this.subtitleTv;
        if (textView3 != null) {
            textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.XVd5q
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view2) {
                    SFJourneyWidget.updateData$lambda$2$lambda$1(this.njNibPNp, item, view2);
                }
            });
        }
        TextView textView4 = this.progressTv;
        if (textView4 != null) {
            textView4.setText(item.getmMinQuantity() + "/" + item.getmMaxQuantity());
        }
        TextView textView5 = this.progressTv;
        if (textView5 != null) {
            textView5.setContentDescription(item.getmMinQuantity() + " by " + item.getmMaxQuantity());
        }
        handleGAImpression(item, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateData$lambda$2$lambda$1(SFJourneyWidget sFJourneyWidget, Item item, android.view.View view) {
        CharSequence text;
        TextView textView = sFJourneyWidget.subtitleTv;
        if (textView == null || (text = textView.getText()) == null || text.length() <= 0) {
            return;
        }
        sFJourneyWidget.handleDeepLink(item, 0);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        this.viewBinding.setVariable(BR.view, view);
        this.viewBinding.setVariable(BR.customAction, this.customAction);
        updateData(view);
        this.viewBinding.executePendingBindings();
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final androidx.databinding.VI3TfJlk getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
        if (vI3TfJlk instanceof LayoutJourneyWidgetBinding) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            LinearLayout accLlChild = ((LayoutJourneyWidgetBinding) vI3TfJlk).accLlChild;
            Intrinsics.checkNotNullExpressionValue(accLlChild, "accLlChild");
            widgetUtil.setWidgetContainerPadding(accLlChild, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16));
            RelativeLayout accLlParent = ((LayoutJourneyWidgetBinding) this.viewBinding).accLlParent;
            Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
            widgetUtil.setWidgetContainerPadding(accLlParent, p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(0));
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            TextView titleTv = ((LayoutJourneyWidgetBinding) this.viewBinding).titleTv;
            Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
            homeRevampV3.setTitleStyle(titleTv, getmCustomAction());
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            TextView progressTv = ((LayoutJourneyWidgetBinding) this.viewBinding).progressTv;
            Intrinsics.checkNotNullExpressionValue(progressTv, "progressTv");
            companion.setCustomFont(progressTv, getContext(), SFConstants.INTER_BOLD);
            ((LayoutJourneyWidgetBinding) this.viewBinding).accLlChild.setBackground(null);
            ViewGroup.LayoutParams layoutParams = ((LayoutJourneyWidgetBinding) this.viewBinding).progressLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(12);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(12);
            }
            ((LayoutJourneyWidgetBinding) this.viewBinding).progressLayout.setLayoutParams(marginLayoutParams);
            TextView subtitleTv = ((LayoutJourneyWidgetBinding) this.viewBinding).subtitleTv;
            Intrinsics.checkNotNullExpressionValue(subtitleTv, "subtitleTv");
            companion.setCustomFont(subtitleTv, getContext(), SFConstants.INTER_MEDIUM);
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.arrow_with_tail_right);
            if (drawableOsx7Pl0E != null) {
                Resources resources = ((LayoutJourneyWidgetBinding) this.viewBinding).getRoot().getContext().getResources();
                int i10 = R.dimen.dimen_12dp;
                drawableOsx7Pl0E.setBounds(0, 0, resources.getDimensionPixelSize(i10), ((LayoutJourneyWidgetBinding) this.viewBinding).getRoot().getContext().getResources().getDimensionPixelSize(i10));
            }
            ((LayoutJourneyWidgetBinding) this.viewBinding).subtitleTv.setCompoundDrawables(null, null, drawableOsx7Pl0E, null);
            ((LayoutJourneyWidgetBinding) this.viewBinding).subtitleTv.setCompoundDrawablePadding(p497q7.LNd998w.osx7Pl0E(2));
            ((LayoutJourneyWidgetBinding) this.viewBinding).shimmerLayout.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(108);
            ((LayoutJourneyWidgetBinding) this.viewBinding).shimmerLl.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(108);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((LayoutJourneyWidgetBinding) this.viewBinding).shimmerLl.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFSColorUtils.getParsedColor(null, getContext(), R.color.color_D8E7F7), (96 & 4) != 0 ? 0 : HomeRevampV3.getWIDGET_CORNER_RADIUS(), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            super.startShimmer(view);
            LinearLayout linearLayout = this.accLlChild;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerLayout;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.yxejkub();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        LinearLayout linearLayout = this.accLlChild;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(8);
        }
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerLayout;
        if (shimmerFrameLayout2 != null) {
            shimmerFrameLayout2.mTWLV();
        }
    }
}
