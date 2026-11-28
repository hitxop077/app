package net.one97.storefront.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.LytViewAllBottomBinding;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J;\u0010$\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0007¢\u0006\u0004\b,\u0010-J/\u00101\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020&H\u0007¢\u0006\u0004\b1\u0010-R\u0014\u00102\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lnet/one97/storefront/utils/BottomViewAllCtaHelper;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/ViewTab;", "viewTab", "", "shouldShow", "(Lnet/one97/storefront/modal/sfcommon/ViewTab;)Z", "Landroidx/databinding/Gyx10a;", "stubProxy", "Lnet/one97/storefront/databinding/LytViewAllBottomBinding;", "existing", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "handler", "ensureInflated", "(Landroidx/databinding/Gyx10a;Lnet/one97/storefront/databinding/LytViewAllBottomBinding;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;)Lnet/one97/storefront/databinding/LytViewAllBottomBinding;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "", "hide", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "binding", "Landroid/content/Context;", "context", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "bind", "(Lnet/one97/storefront/databinding/LytViewAllBottomBinding;Lnet/one97/storefront/modal/sfcommon/ViewTab;Landroid/content/Context;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "hasBgColor", "applyWidthAndClickTarget", "(Landroidx/constraintlayout/widget/ConstraintLayout;Z)V", "", "bgColor", "applyPillBackground", "(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/content/Context;Ljava/lang/String;ZLnet/one97/storefront/widgets/callback/CustomAction;)V", "", "anchorId", "gapPx", "anchorBelowAndOwnParentBottom", "(Landroidx/constraintlayout/widget/ConstraintLayout;II)V", "bottomGuidelineId", "anchorBelowAndOwnGuidelineBottom", "(Landroidx/constraintlayout/widget/ConstraintLayout;III)V", "topAnchorId", "bottomAnchorId", "topGapPx", "anchorBetween", RkpDetection.RKP_TAG, "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BottomViewAllCtaHelper {
    public static final int $stable = 0;
    public static final BottomViewAllCtaHelper INSTANCE = new BottomViewAllCtaHelper();
    private static final String TAG = "BottomViewAllCtaHelper";

    private BottomViewAllCtaHelper() {
    }

    @JvmStatic
    public static final void anchorBelowAndOwnParentBottom(ConstraintLayout container, int anchorId, int gapPx) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.zPJpxWz = anchorId;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = gapPx;
        layoutParams2.qLLw0g = -1;
        layoutParams2.q1ORKN = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = gapPx;
        container.setLayoutParams(layoutParams2);
    }

    @JvmStatic
    public static final void anchorBetween(ConstraintLayout container, int topAnchorId, int bottomAnchorId, int topGapPx) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.zPJpxWz = topAnchorId;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = topGapPx;
        layoutParams2.qLLw0g = bottomAnchorId;
        layoutParams2.q1ORKN = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        container.setLayoutParams(layoutParams2);
    }

    private final void applyPillBackground(ConstraintLayout container, Context context, String bgColor, boolean hasBgColor, CustomAction customAction) {
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(40);
        SFPalette.BG bg2 = SFPalette.BG.VIEW_TAB_BG_COLOR;
        int i10 = R.color.transparent;
        if (!hasBgColor) {
            bgColor = null;
        }
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, bgColor, customAction), false, 4, null);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        container.setBackground(widgetUtil.getCustomBackground(context, iResolveColor$default, iOsx7Pl0E, fc6oya3h.RFQ3AA8.eLbhX59K(context, i10), 0, null, null));
        container.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(iOsx7Pl0E), customAction));
    }

    private final void applyWidthAndClickTarget(ConstraintLayout container, boolean hasBgColor) {
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.oyaOvpOs = 0;
        layoutParams2.bsO5Vo = 0;
        layoutParams2.z3luKc = 0.5f;
        if (hasBgColor) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
            container.setPadding(iOsx7Pl0E, container.getPaddingTop(), iOsx7Pl0E, container.getPaddingBottom());
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            container.setPadding(0, container.getPaddingTop(), 0, container.getPaddingBottom());
        }
        container.setLayoutParams(layoutParams2);
    }

    @JvmStatic
    public static final void bind(LytViewAllBottomBinding binding, ViewTab viewTab, Context context, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewTab, "viewTab");
        Intrinsics.checkNotNullParameter(context, "context");
        ConstraintLayout accViewAllBottomContainer = binding.accViewAllBottomContainer;
        Intrinsics.checkNotNullExpressionValue(accViewAllBottomContainer, "accViewAllBottomContainer");
        boolean z10 = !TextUtils.isEmpty(viewTab.getBgColor());
        BottomViewAllCtaHelper bottomViewAllCtaHelper = INSTANCE;
        bottomViewAllCtaHelper.applyWidthAndClickTarget(accViewAllBottomContainer, z10);
        bottomViewAllCtaHelper.applyPillBackground(accViewAllBottomContainer, context, viewTab.getBgColor(), z10, customAction);
        accViewAllBottomContainer.setVisibility(0);
        accViewAllBottomContainer.setContentDescription(viewTab.getLabel());
        binding.viewAllBottomText.setText(viewTab.getLabel());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView viewAllBottomText = binding.viewAllBottomText;
        Intrinsics.checkNotNullExpressionValue(viewAllBottomText, "viewAllBottomText");
        companion.setCustomFont(viewAllBottomText, context, SFConstants.INTER_SEMIBOLD);
        TextView viewAllBottomText2 = binding.viewAllBottomText;
        Intrinsics.checkNotNullExpressionValue(viewAllBottomText2, "viewAllBottomText");
        SFPaletteUtility.setSfTextColor(viewAllBottomText2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, viewTab.getTextColour(), customAction));
        if (TextUtils.isEmpty(viewTab.getImageUrl())) {
            binding.viewAllBottomIcon.setVisibility(8);
        } else {
            binding.viewAllBottomIcon.setVisibility(0);
            ClickableRVChildViewHolder.setImageUrl(binding.viewAllBottomIcon, viewTab.getImageUrl(), 0, false, true, CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction) ? R.drawable.sf_rounded_oval_shape_dark : R.drawable.picasso_default_placeholder, context, false, customAction, true);
        }
    }

    @JvmStatic
    public static final LytViewAllBottomBinding ensureInflated(androidx.databinding.Gyx10a stubProxy, LytViewAllBottomBinding existing, View view, ClickableRVChildViewHolder handler) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (existing != null) {
            existing.setView(view);
            existing.setHandler(handler);
            existing.executePendingBindings();
            return existing;
        }
        if (stubProxy == null) {
            return null;
        }
        try {
            if (!stubProxy.zPJpxWz()) {
                ViewStub viewStubRjljd6i = stubProxy.rjljd6i();
                if (viewStubRjljd6i == null) {
                    return null;
                }
                viewStubRjljd6i.inflate();
            }
            androidx.databinding.VI3TfJlk vI3TfJlkDUI84 = stubProxy.dUI84();
            LytViewAllBottomBinding lytViewAllBottomBinding = vI3TfJlkDUI84 instanceof LytViewAllBottomBinding ? (LytViewAllBottomBinding) vI3TfJlkDUI84 : null;
            if (lytViewAllBottomBinding == null) {
                return null;
            }
            lytViewAllBottomBinding.setView(view);
            lytViewAllBottomBinding.setHandler(handler);
            lytViewAllBottomBinding.executePendingBindings();
            return lytViewAllBottomBinding;
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    @JvmStatic
    public static final void hide(ConstraintLayout container) {
        if (container != null) {
            container.setVisibility(8);
        }
    }

    @JvmStatic
    public static final boolean shouldShow(ViewTab viewTab) {
        return (viewTab == null || !StringsKt.equals("text", viewTab.getType(), true) || TextUtils.isEmpty(viewTab.getLabel())) ? false : true;
    }

    @JvmStatic
    public static final void anchorBelowAndOwnGuidelineBottom(ConstraintLayout container, int anchorId, int bottomGuidelineId, int gapPx) {
        Intrinsics.checkNotNullParameter(container, zkhTrzmEWKTQ.oIZPOWOD);
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.zPJpxWz = anchorId;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = gapPx;
        layoutParams2.qLLw0g = -1;
        layoutParams2.q1ORKN = bottomGuidelineId;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = gapPx;
        container.setLayoutParams(layoutParams2);
    }
}
