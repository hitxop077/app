package net.one97.storefront.widgets.component.viewholder;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import androidx.databinding.VI3TfJlk;
import com.paytm.utility.imagelib.VVpVRy;
import ffhdx.Lx1jI;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FabBaseVH extends ClickableRVChildViewHolder {
    private static final int ANIMATION_DURATION = 300;
    private static final float FINAL_SCALE = 1.5f;
    private static final float INITIAL_SCALE = 1.0f;
    public static final int ITEM_TYPE_MULTI = 101;
    public static final int ITEM_TYPE_SINGLE = 100;

    public FabBaseVH(VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playDefaultAnimation(final View view, final Animation.AnimationListener animationListener) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, FINAL_SCALE, 1.0f, FINAL_SCALE, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setFillAfter(true);
        final ScaleAnimation scaleAnimation2 = new ScaleAnimation(FINAL_SCALE, 1.0f, FINAL_SCALE, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(300L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.widgets.component.viewholder.FabBaseVH.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Animation.AnimationListener animationListener2 = animationListener;
                if (animationListener2 != null) {
                    scaleAnimation2.setAnimationListener(animationListener2);
                }
                view.startAnimation(scaleAnimation2);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(scaleAnimation);
    }

    public abstract void bindItem(Item item, net.one97.storefront.modal.sfcommon.View view);

    public String getAnimationUrl() {
        return null;
    }

    public abstract View getImageView();

    public abstract View getLottieView();

    public void handleDeepLink(View view, Item item, int i10) {
        super.handleDeepLink(item, i10);
        if (item.isNotificationActive()) {
            item.setNotificationActive(false);
        }
    }

    public void playAnimation(final Animation.AnimationListener animationListener) {
        String animationUrl = getAnimationUrl();
        if (animationUrl == null) {
            playDefaultAnimation(getImageView(), animationListener);
        } else {
            final ImageView imageView = (ImageView) getLottieView();
            VVpVRy.zPJpxWz(getContext()).pIeOLUO0(animationUrl).gbFHS2(null, new RFQ3AA8() { // from class: net.one97.storefront.widgets.component.viewholder.FabBaseVH.1
                @Override // B7.RFQ3AA8
                public void onError(Exception exc) {
                    FabBaseVH fabBaseVH = FabBaseVH.this;
                    fabBaseVH.playDefaultAnimation(fabBaseVH.getImageView(), animationListener);
                }

                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable drawable, LNd998w lNd998w) {
                    if (drawable != null) {
                        if (drawable instanceof ufnph8.RFQ3AA8) {
                            ufnph8.RFQ3AA8 rfq3aa8 = (ufnph8.RFQ3AA8) drawable;
                            rfq3aa8.uYRSwDm(1);
                            rfq3aa8.yxejkub();
                        } else if (drawable instanceof Lx1jI) {
                            Lx1jI lx1jI = (Lx1jI) drawable;
                            if (SFUtils.INSTANCE.isGif(lx1jI)) {
                                lx1jI.yxejkub(1);
                                lx1jI.mTWLV();
                            }
                        }
                        imageView.setImageDrawable(drawable);
                        imageView.setVisibility(0);
                        FabBaseVH.this.getImageView().setVisibility(4);
                    }
                }
            });
        }
    }
}
