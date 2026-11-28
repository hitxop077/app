package net.one97.storefront.view.viewholder;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemCarouselFourTickerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.interfaces.IAnimationVH;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J9\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0016J\u001e\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160.H\u0002J\u001a\u0010/\u001a\u00020\u00162\b\u00100\u001a\u0004\u0018\u00010\u00182\u0006\u00101\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselFourTickerItemVH;", "Lnet/one97/storefront/view/viewholder/CarouselFourItemVH;", "Lnet/one97/storefront/view/viewholder/interfaces/IAnimationVH;", "dataBinding", "Lnet/one97/storefront/databinding/ItemCarouselFourTickerBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "widgetType", "", "itemType", "<init>", "(Lnet/one97/storefront/databinding/ItemCarouselFourTickerBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;II)V", "ANIMATION_DURATION", "INITIAL_SCALE", "", "FINAL_SCALE", RkpDetection.RKP_TAG, "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "getTextField", "Lnet/one97/storefront/customviews/SFRobotoTextView;", "getImageField", "Lnet/one97/storefront/customviews/SFImageView;", "playAnimation", "url", "count", "alwaysPlay", "", "playNativeAnimation", "showOnlyLabel", "(Ljava/lang/String;Ljava/lang/Integer;ZZZ)V", "getAnimationView", "Landroid/view/View;", "animationMeta", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "playZoomAnimation", "imageView", "Landroid/widget/ImageView;", "callback", "Lkotlin/Function0;", "showTag", TooltipItemAddressModel.TYPE_ITEM, "playShimmer", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselFourTickerItemVH extends CarouselFourItemVH implements IAnimationVH {
    public static final int $stable = 8;
    private final int ANIMATION_DURATION;
    private final float FINAL_SCALE;
    private final float INITIAL_SCALE;
    private final String TAG;
    private final ItemCarouselFourTickerBinding dataBinding;

    public /* synthetic */ CarouselFourTickerItemVH(ItemCarouselFourTickerBinding itemCarouselFourTickerBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemCarouselFourTickerBinding, iGAHandlerListener, customAction, (i12 & 8) != 0 ? "v1" : str, i10, i11);
    }

    private final void playAnimation(final String url, Integer count, final boolean alwaysPlay, boolean playNativeAnimation, boolean showOnlyLabel) {
        final int iIntValue = count != null ? count.intValue() : IntCompanionObject.MAX_VALUE;
        if (showOnlyLabel) {
            showTag(this.dataBinding.getItem(), false);
            return;
        }
        Function0<Unit> function0 = new Function0() { // from class: net.one97.storefront.view.viewholder.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarouselFourTickerItemVH.playAnimation$lambda$1(url, this, iIntValue, alwaysPlay);
            }
        };
        if (!playNativeAnimation) {
            function0.invoke();
            return;
        }
        SFImageView image1 = this.dataBinding.image1;
        Intrinsics.checkNotNullExpressionValue(image1, "image1");
        playZoomAnimation(image1, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playAnimation$lambda$1(String str, final CarouselFourTickerItemVH carouselFourTickerItemVH, int i10, final boolean z10) {
        Item item;
        if (str == null || str.length() == 0) {
            carouselFourTickerItemVH.dataBinding.imgRipple.setVisibility(4);
        } else {
            ImageUtility.loadImageWithAnimationCount(carouselFourTickerItemVH.getContext(), str, carouselFourTickerItemVH.dataBinding.imgRipple, i10, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.CarouselFourTickerItemVH$playAnimation$playLottie$1$1
                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                    this.this$0.dataBinding.imgRipple.setVisibility(4);
                    if (z10) {
                        return;
                    }
                    CarouselFourTickerItemVH carouselFourTickerItemVH2 = this.this$0;
                    carouselFourTickerItemVH2.showTag(carouselFourTickerItemVH2.dataBinding.getItem(), true);
                }

                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                    this.this$0.dataBinding.imgRipple.setVisibility(0);
                    if (z10) {
                        return;
                    }
                    CarouselFourTickerItemVH carouselFourTickerItemVH2 = this.this$0;
                    carouselFourTickerItemVH2.showTag(carouselFourTickerItemVH2.dataBinding.getItem(), true);
                }
            });
            if (!z10 && (item = carouselFourTickerItemVH.dataBinding.getItem()) != null) {
                item.setmAltImageUrl("");
            }
        }
        return Unit.INSTANCE;
    }

    private final void playZoomAnimation(final ImageView imageView, final Function0<Unit> callback) {
        float f10 = this.INITIAL_SCALE;
        float f11 = this.FINAL_SCALE;
        ScaleAnimation scaleAnimation = new ScaleAnimation(f10, f11, f10, f11, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(this.ANIMATION_DURATION);
        scaleAnimation.setFillAfter(true);
        float f12 = this.FINAL_SCALE;
        float f13 = this.INITIAL_SCALE;
        final ScaleAnimation scaleAnimation2 = new ScaleAnimation(f12, f13, f12, f13, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(this.ANIMATION_DURATION);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.view.viewholder.CarouselFourTickerItemVH.playZoomAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation p10) {
                callback.invoke();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation p10) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation p10) {
            }
        });
        scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.view.viewholder.CarouselFourTickerItemVH.playZoomAnimation.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                imageView.startAnimation(scaleAnimation2);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        imageView.startAnimation(scaleAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTag(Item item, boolean playShimmer) {
        TextView tvLabel = this.dataBinding.tvLabel;
        Intrinsics.checkNotNullExpressionValue(tvLabel, "tvLabel");
        final LottieAnimationView lottieTagShine = this.dataBinding.lottieTagShine;
        Intrinsics.checkNotNullExpressionValue(lottieTagShine, "lottieTagShine");
        if (item == null || item.getLayout() == null) {
            tvLabel.setVisibility(8);
            lottieTagShine.setVisibility(8);
            return;
        }
        Item.LayoutData layout = item.getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        if (TextUtils.isEmpty(layout.getmLabel())) {
            tvLabel.setVisibility(8);
            lottieTagShine.setVisibility(8);
            return;
        }
        tvLabel.setText(layout.getmLabel());
        setTextColor(tvLabel, SFPalette.TEXT.LABEL_TEXT_COLOR, layout.getLabelColor(), R.color.color_text_101010);
        Drawable background = tvLabel.getBackground();
        Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
        if (background instanceof GradientDrawable) {
            SFPaletteUtility.setSfBgColor(tvLabel, SFPaletteUtility.createSfBgColor(SFPalette.BG.LABEL_BG_COLOR, R.color.sf_tag_bg_color, layout.getLabelBgColor(), getmCustomAction()));
        }
        tvLabel.setVisibility(0);
        if (!playShimmer) {
            lottieTagShine.setVisibility(8);
            lottieTagShine.cancelAnimation();
        } else {
            lottieTagShine.setVisibility(0);
            lottieTagShine.setRepeatCount(0);
            lottieTagShine.playAnimation();
            lottieTagShine.addAnimatorListener(new Animator.AnimatorListener() { // from class: net.one97.storefront.view.viewholder.CarouselFourTickerItemVH.showTag.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    lottieTagShine.setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
    }

    @Override // net.one97.storefront.view.viewholder.CarouselFourItemVH, net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        super.bindItem(data, position);
        if (data != null) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            if (!sFUtils.parseObject(data.getCustomProperties().getString("show_popup")) || sFUtils.parseObject(data.getStateMap().get(SFConstants.ANIMATION_FINISHED))) {
                showTag(data, false);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IAnimationVH
    public View getAnimationView() {
        SFBaseImageView imgRipple = this.dataBinding.imgRipple;
        Intrinsics.checkNotNullExpressionValue(imgRipple, "imgRipple");
        return imgRipple;
    }

    @Override // net.one97.storefront.view.viewholder.CarouselFourItemVH
    public SFImageView getImageField() {
        androidx.databinding.VI3TfJlk viewBinding = getViewBinding();
        Intrinsics.checkNotNull(viewBinding, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCarouselFourTickerBinding");
        SFImageView image1 = ((ItemCarouselFourTickerBinding) viewBinding).image1;
        Intrinsics.checkNotNullExpressionValue(image1, "image1");
        return image1;
    }

    @Override // net.one97.storefront.view.viewholder.CarouselFourItemVH
    public SFRobotoTextView getTextField() {
        androidx.databinding.VI3TfJlk viewBinding = getViewBinding();
        Intrinsics.checkNotNull(viewBinding, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCarouselFourTickerBinding");
        SFRobotoTextView tvName = ((ItemCarouselFourTickerBinding) viewBinding).tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        return tvName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselFourTickerItemVH(ItemCarouselFourTickerBinding dataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storefrontUiType, int i10, int i11) {
        super(dataBinding, iGAHandlerListener, customAction, storefrontUiType, i10);
        Intrinsics.checkNotNullParameter(dataBinding, "dataBinding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.dataBinding = dataBinding;
        this.ANIMATION_DURATION = 300;
        this.INITIAL_SCALE = 1.0f;
        this.FINAL_SCALE = 1.5f;
        this.TAG = "CarouselFourTickerItemVH";
        if (i11 == 1) {
            dataBinding.tvSubtitle.setVisibility(8);
        } else {
            dataBinding.tvSubtitle.setVisibility(0);
            dataBinding.tvName.setMinLines(1);
            dataBinding.tvName.setMaxLines(1);
        }
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            dataBinding.imgRipple.getLayoutParams().width = p497q7.LNd998w.osx7Pl0E(48);
            dataBinding.imgRipple.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(48);
            dataBinding.image1.getLayoutParams().width = p497q7.LNd998w.osx7Pl0E(32);
            dataBinding.image1.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(32);
            ViewGroup.LayoutParams layoutParams = dataBinding.tvLabel.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.rjljd6i = dataBinding.imgRipple.getId();
            dataBinding.tvLabel.setLayoutParams(layoutParams2);
            dataBinding.tvLabel.setTextSize(1, 9.0f);
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            TextView tvLabel = dataBinding.tvLabel;
            Intrinsics.checkNotNullExpressionValue(tvLabel, "tvLabel");
            companion.setCustomFont(tvLabel, getContext(), SFConstants.INTER_MEDIUM);
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            SFRobotoTextView tvName = dataBinding.tvName;
            Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
            homeRevampV3.setItemTextStyle(tvName, customAction);
        }
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IAnimationVH
    public void playAnimation(SFJsonObject animationMeta) {
        Intrinsics.checkNotNullParameter(animationMeta, "animationMeta");
        boolean z10 = animationMeta.getBoolean(SFConstants.SHOW_LABEL_ONLY);
        Item item = this.dataBinding.getItem();
        if (item != null) {
            item.getStateMap().put(SFConstants.ANIMATION_FINISHED, Boolean.TRUE);
            String str = item.getmAltImageUrl();
            Object orDefault = item.getStateMap().getOrDefault(SFConstants.ANIMATION_LOOP_COUNT, Integer.valueOf(IntCompanionObject.MAX_VALUE));
            playAnimation(str, orDefault instanceof Integer ? (Integer) orDefault : null, false, SFUtils.INSTANCE.parseObject(item.getStateMap().get(SFConstants.SHOW_ANIMATION)), z10);
        }
    }
}
