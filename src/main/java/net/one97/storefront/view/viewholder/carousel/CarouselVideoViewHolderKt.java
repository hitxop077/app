package net.one97.storefront.view.viewholder.carousel;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.ads.om.AdsVideoPlayer;
import net.one97.storefront.databinding.LytItemVideoPlayerBinding;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a4\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bH\u0002\u001a\u0012\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000¨\u0006\u0010"}, d2 = {"repositionCarouselVideoControlsToTop", "", "binding", "Lnet/one97/storefront/databinding/LytItemVideoPlayerBinding;", "repositionCarouselControlToTop", SFConstants.VIEW, "Landroid/view/View;", "parentId", "", "topMargin", "configure", "Lkotlin/Function1;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "hideExoOverlayDuplicateControls", "playerView", "Lnet/one97/storefront/ads/om/AdsVideoPlayer;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CarouselVideoViewHolderKt {
    public static final void hideExoOverlayDuplicateControls(AdsVideoPlayer adsVideoPlayer) {
        if (adsVideoPlayer == null) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) adsVideoPlayer.findViewById(R.id.cl_main_controller);
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        View viewFindViewById = adsVideoPlayer.findViewById(R.id.exo_play);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = adsVideoPlayer.findViewById(R.id.exo_pause);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
    }

    private static final void repositionCarouselControlToTop(View view, int i10, int i11, Function1<? super ConstraintLayout.LayoutParams, Unit> function1) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.q1ORKN = -1;
        layoutParams2.qLLw0g = -1;
        layoutParams2.zPJpxWz = -1;
        layoutParams2.rjljd6i = i10;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i11;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        function1.invoke(layoutParams2);
        view.setLayoutParams(layoutParams2);
    }

    public static final void repositionCarouselVideoControlsToTop(final LytItemVideoPlayerBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        final int id2 = binding.accRlParent.getId();
        Resources resources = binding.accRlParent.getContext().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dimen_10dp);
        int i10 = R.dimen.dimen_8dp;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i10);
        final int dimensionPixelSize3 = resources.getDimensionPixelSize(i10);
        final int dimensionPixelSize4 = resources.getDimensionPixelSize(i10);
        SFBaseImageView ivMute = binding.ivMute;
        Intrinsics.checkNotNullExpressionValue(ivMute, "ivMute");
        repositionCarouselControlToTop(ivMute, id2, dimensionPixelSize, new Function1() { // from class: net.one97.storefront.view.viewholder.carousel.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarouselVideoViewHolderKt.repositionCarouselVideoControlsToTop$lambda$0(id2, dimensionPixelSize3, (ConstraintLayout.LayoutParams) obj);
            }
        });
        ImageButton grpExoPlay = binding.grpExoPlay;
        Intrinsics.checkNotNullExpressionValue(grpExoPlay, "grpExoPlay");
        repositionCarouselControlToTop(grpExoPlay, id2, dimensionPixelSize, new Function1() { // from class: net.one97.storefront.view.viewholder.carousel.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarouselVideoViewHolderKt.repositionCarouselVideoControlsToTop$lambda$1(id2, dimensionPixelSize4, (ConstraintLayout.LayoutParams) obj);
            }
        });
        RelativeLayout grpTvCtaRl = binding.grpTvCtaRl;
        Intrinsics.checkNotNullExpressionValue(grpTvCtaRl, "grpTvCtaRl");
        repositionCarouselControlToTop(grpTvCtaRl, id2, dimensionPixelSize2, new Function1() { // from class: net.one97.storefront.view.viewholder.carousel.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarouselVideoViewHolderKt.repositionCarouselVideoControlsToTop$lambda$2(binding, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit repositionCarouselVideoControlsToTop$lambda$0(int i10, int i11, ConstraintLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.bsO5Vo = i10;
        params.setMarginEnd(i11);
        params.oyaOvpOs = -1;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit repositionCarouselVideoControlsToTop$lambda$1(int i10, int i11, ConstraintLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.oyaOvpOs = i10;
        params.setMarginStart(i11);
        params.bsO5Vo = -1;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit repositionCarouselVideoControlsToTop$lambda$2(LytItemVideoPlayerBinding lytItemVideoPlayerBinding, ConstraintLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.oyaOvpOs = lytItemVideoPlayerBinding.leftGuide.getId();
        params.bsO5Vo = lytItemVideoPlayerBinding.rightGuide.getId();
        params.setMarginStart(0);
        params.setMarginEnd(0);
        return Unit.INSTANCE;
    }
}
