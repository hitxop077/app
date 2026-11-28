package net.one97.storefront.view.activity;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.BottomSheetFragmentBinding;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0000¨\u0006\u000b"}, d2 = {"sfSliderHeaderCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", p497q7.SFMiYa.IS_DARK_ENABLED, "", "applySfSliderHeaderPalette", "", "binding", "Lnet/one97/storefront/databinding/BottomSheetFragmentBinding;", "ctx", "Landroid/content/Context;", "customAction", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFSliderActivityKt {

    /* JADX INFO: renamed from: net.one97.storefront.view.activity.SFSliderActivityKt$sfSliderHeaderCustomAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"net/one97/storefront/view/activity/SFSliderActivityKt$sfSliderHeaderCustomAction$1", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "isPaytmDarkEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements ISFContainerDataProvider {
        final /* synthetic */ boolean $isDark;

        public AnonymousClass1(boolean z10) {
            this.$isDark = z10;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public HashMap<String, Integer> getBundledIconMap() {
            return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public MetaDetails getMetaDetails() {
            return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public Function0<List<View>> getPageObstructions() {
            return new Function0() { // from class: net.one97.storefront.view.activity.IMpOqqn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollectionsKt.emptyList();
                }
            };
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: getSFFlavour */
        public String getSfFlavour() {
            return ISFContainerDataProvider.DefaultImpls.getSFFlavour(this);
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public String getStorefrontUIType() {
            return "v1";
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public ITooltipManager getTooltipManager() {
            return new SfTooltipManager();
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        public boolean isHomeExperimentEnabled() {
            return true;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmColorSupported */
        public boolean get$isDarkMode() {
            return true;
        }

        @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
        /* JADX INFO: renamed from: isPaytmDarkEnabled, reason: from getter */
        public boolean get$isDark() {
            return this.$isDark;
        }
    }

    public static final void applySfSliderHeaderPalette(BottomSheetFragmentBinding binding, Context ctx, CustomAction customAction) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Drawable background = binding.accSheetTitle.getBackground();
        if (background != null && (drawableMutate = background.mutate()) != null) {
            binding.accSheetTitle.setBackground(drawableMutate);
        }
        ConstraintLayout accSheetTitle = binding.accSheetTitle;
        Intrinsics.checkNotNullExpressionValue(accSheetTitle, "accSheetTitle");
        SFPaletteUtility.setSfBgColor(accSheetTitle, SFPaletteUtility.createSfBgColor(SFPalette.BG.BOTTOMSHEET_BG_COLOR, R.color.sf_slider_bg_color_dark, null, customAction));
        TextView sliderTitle = binding.sliderTitle;
        Intrinsics.checkNotNullExpressionValue(sliderTitle, "sliderTitle");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.sf_white;
        SFPaletteUtility.setSfTextColor(sliderTitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        TextView sliderSubTitle = binding.sliderSubTitle;
        Intrinsics.checkNotNullExpressionValue(sliderSubTitle, "sliderSubTitle");
        SFPaletteUtility.setSfTextColor(sliderSubTitle, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_SUBTITLE_COLOR, i10, null, customAction));
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(ctx, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.divider_color_dark, null, customAction), false, 4, null);
        Drawable drawable = binding.divider.getDrawable();
        Drawable drawableMutate2 = drawable != null ? drawable.mutate() : null;
        if (drawableMutate2 instanceof GradientDrawable) {
            ((GradientDrawable) drawableMutate2).setColor(iResolveColor$default);
            binding.divider.setImageDrawable(drawableMutate2);
        }
    }

    public static final CustomAction sfSliderHeaderCustomAction(boolean z10) {
        return new CustomAction.Builder().setISFContainerDataProvider(new AnonymousClass1(z10)).build();
    }
}
