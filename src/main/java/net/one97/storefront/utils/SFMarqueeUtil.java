package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J&\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011J:\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lnet/one97/storefront/utils/SFMarqueeUtil;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "HORIZONTAL_MARGIN_DP", "", "CORNER_RADIUS_DP", "BORDER_WIDTH_DP", "setupContainerStyle", "", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bgColorView", "Landroid/view/View;", "isFullWidth", "", "setupClipping", "marqueeContainer", "scrollOrRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "bgImage", "Landroid/widget/ImageView;", "setupBackground", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "context", "Landroid/content/Context;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getGradientOrientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "alignment", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeUtil {
    public static final int $stable = 0;
    private static final int BORDER_WIDTH_DP = 1;
    private static final int CORNER_RADIUS_DP = 16;
    private static final int HORIZONTAL_MARGIN_DP = 12;
    public static final SFMarqueeUtil INSTANCE = new SFMarqueeUtil();
    private static final String TAG = "SFMarqueeUtil";

    private SFMarqueeUtil() {
    }

    public final GradientDrawable.Orientation getGradientOrientation(String alignment) {
        if (StringsKt.equals(alignment, SFConstants.VERTICAL_TOP, true)) {
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        if (StringsKt.equals(alignment, SFConstants.DIAGONAL_TOP_LEFT, true)) {
            return GradientDrawable.Orientation.TL_BR;
        }
        if (StringsKt.equals(alignment, SFConstants.DIAGONAL_TOP_RIGHT, true)) {
            return GradientDrawable.Orientation.TR_BL;
        }
        return StringsKt.equals(alignment, SFConstants.HORIZONTAL_LEFT, true) ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.LEFT_RIGHT;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b3  */
    public final void setupBackground(ImageView bgImage, View bgColorView, net.one97.storefront.modal.sfcommon.View view, Context context, CustomAction customAction, boolean isFullWidth) {
        GradientDrawable gradientDrawable;
        MetaDetails metaDetails;
        ISFContainerDataProvider isfContainerDataProvider;
        MetaLayout metaLayout;
        MetaLayout metaLayout2;
        MetaLayout metaLayout3;
        Intrinsics.checkNotNullParameter(bgImage, "bgImage");
        Intrinsics.checkNotNullParameter(bgColorView, "bgColorView");
        Intrinsics.checkNotNullParameter(context, "context");
        String bgColor = (view == null || (metaLayout3 = view.getmMetaLayout()) == null) ? null : metaLayout3.getBgColor();
        String str = (view == null || (metaLayout2 = view.getmMetaLayout()) == null) ? null : metaLayout2.getmBgImage();
        String str2 = (view == null || (metaLayout = view.getmMetaLayout()) == null) ? null : metaLayout.getmBoundaryColor();
        float fOsx7Pl0E = isFullWidth ? 0.0f : p497q7.LNd998w.osx7Pl0E(16);
        Integer numValueOf = (str2 == null || StringsKt.isBlank(str2)) ? null : Integer.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.BORDER_TRANSPARENT, R.color.sf_transparent, str2, customAction), false, 4, null));
        int iOsx7Pl0E = numValueOf != null ? p497q7.LNd998w.osx7Pl0E(1) : 0;
        boolean z10 = iOsx7Pl0E > 0;
        bgImage.setVisibility(8);
        bgColorView.setBackground(null);
        if (str != null && !StringsKt.isBlank(str)) {
            if ((customAction != null ? customAction.getIsfContainerDataProvider() : null) == null) {
                metaDetails = null;
            } else {
                ISFContainerDataProvider isfContainerDataProvider2 = customAction.getIsfContainerDataProvider();
                if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) {
                    metaDetails = null;
                } else {
                    metaDetails = isfContainerDataProvider.getMetaDetails();
                }
            }
            bgImage.setVisibility(0);
            ImageUtility.getInstance().loadImageWithOutPlaceHolder(bgImage, str, false, context, view != null ? view.getVerticalName() : null, metaDetails);
            if (!isFullWidth) {
                bgImage.setClipToOutline(true);
            }
            if (z10 && numValueOf != null) {
                bgColorView.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 4) != 0 ? 0 : (int) fOsx7Pl0E, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : numValueOf.intValue(), (96 & 16) == 0 ? iOsx7Pl0E : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
            }
            return;
        }
        Integer num = numValueOf;
        int[] gradientColorArray = view != null ? WidgetUtil.getGradientColorArray(view, context) : null;
        if (gradientColorArray != null) {
            MetaLayout metaLayout4 = view.getmMetaLayout();
            gradientDrawable = new GradientDrawable(getGradientOrientation(metaLayout4 != null ? metaLayout4.getGradientAlignment() : null), gradientColorArray);
            if (!isFullWidth) {
                gradientDrawable.setCornerRadius(fOsx7Pl0E);
            }
            if (z10 && num != null) {
                gradientDrawable.setStroke(iOsx7Pl0E, num.intValue());
            }
        } else {
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.transparent, bgColor, customAction), false, 4, null);
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iResolveColor$default);
            if (!isFullWidth) {
                gradientDrawable.setCornerRadius(fOsx7Pl0E);
            }
            if (z10 && num != null) {
                gradientDrawable.setStroke(iOsx7Pl0E, num.intValue());
            }
        }
        bgColorView.setBackground(gradientDrawable);
    }

    public final void setupClipping(ConstraintLayout marqueeContainer, RecyclerView scrollOrRecyclerView, ImageView bgImage, boolean isFullWidth) {
        Intrinsics.checkNotNullParameter(marqueeContainer, "marqueeContainer");
        Intrinsics.checkNotNullParameter(scrollOrRecyclerView, "scrollOrRecyclerView");
        Intrinsics.checkNotNullParameter(bgImage, "bgImage");
        final float fOsx7Pl0E = isFullWidth ? 0.0f : p497q7.LNd998w.osx7Pl0E(16);
        ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: net.one97.storefront.utils.SFMarqueeUtil$setupClipping$outlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fOsx7Pl0E);
            }
        };
        marqueeContainer.setOutlineProvider(viewOutlineProvider);
        marqueeContainer.setClipToOutline(true);
        marqueeContainer.setClipChildren(true);
        marqueeContainer.setClipToPadding(true);
        scrollOrRecyclerView.setClipToOutline(false);
        scrollOrRecyclerView.setClipChildren(true);
        scrollOrRecyclerView.setClipToPadding(false);
        if (isFullWidth) {
            return;
        }
        bgImage.setOutlineProvider(viewOutlineProvider);
        bgImage.setClipToOutline(true);
    }

    public final void setupContainerStyle(ConstraintLayout container, View bgColorView, boolean isFullWidth) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bgColorView, "bgColorView");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (isFullWidth) {
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = 0;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = 0;
            }
            bgColorView.setBackground(null);
        } else {
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = iOsx7Pl0E;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = iOsx7Pl0E;
            }
        }
        if (marginLayoutParams != null) {
            container.setLayoutParams(marginLayoutParams);
        }
    }
}
