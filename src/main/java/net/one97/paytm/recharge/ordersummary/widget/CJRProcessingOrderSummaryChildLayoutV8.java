package net.one97.paytm.recharge.ordersummary.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryChildLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0013R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010\u0013¨\u0006$"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryChildLayoutV8;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryChildLayout;", "Landroid/content/Context;", "context", "", "titleProcessing", "descriptionProcessing", "titleReceived", "descriptionReceived", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "", "layoutResId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "zPJpxWz", "()V", "postLottieAnim", "q1ORKN", "(Ljava/lang/String;)V", "title", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "Landroid/animation/AnimatorListenerAdapter;", "animEndListener", "qLLw0g", "(Ljava/lang/String;Ljava/lang/String;Landroid/animation/AnimatorListenerAdapter;)V", "uTIfLNK0", "(Landroid/animation/AnimatorListenerAdapter;)V", "njNibPNp", "Ljava/lang/String;", "getTitleReceived", "()Ljava/lang/String;", "setTitleReceived", "vo5p9AUA", "getDescriptionReceived", "setDescriptionReceived", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRProcessingOrderSummaryChildLayoutV8 extends CJRProcessingOrderSummaryChildLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String titleReceived;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String descriptionReceived;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ AnimatorListenerAdapter aXYSYCVY;

        public AAnYcst(AnimatorListenerAdapter animatorListenerAdapter) {
            this.aXYSYCVY = animatorListenerAdapter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = CJRProcessingOrderSummaryChildLayoutV8.this;
            cJRProcessingOrderSummaryChildLayoutV8.qLLw0g(cJRProcessingOrderSummaryChildLayoutV8.getTitleReceived(), CJRProcessingOrderSummaryChildLayoutV8.this.getDescriptionReceived(), this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ TextView eLbhX59K;
        public final /* synthetic */ TextView eszJ2B0a;
        public final /* synthetic */ AnimatorListenerAdapter ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public MY3jR(TextView textView, String str, TextView textView2, String str2, AnimatorListenerAdapter animatorListenerAdapter) {
            this.eszJ2B0a = textView;
            this.aXYSYCVY = str;
            this.eLbhX59K = textView2;
            this.zDWsfFRp = str2;
            this.ivfTYNl = animatorListenerAdapter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            AnimatorListenerAdapter animatorListenerAdapter = this.ivfTYNl;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationEnd(animation);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setText(this.aXYSYCVY);
            this.eLbhX59K.setText(this.zDWsfFRp);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryChildLayoutV8(Context context, String titleProcessing, String descriptionProcessing, String titleReceived, String descriptionReceived, String imageUrl, int i10) {
        super(context, titleProcessing, descriptionProcessing, imageUrl, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleProcessing, "titleProcessing");
        Intrinsics.checkNotNullParameter(descriptionProcessing, "descriptionProcessing");
        Intrinsics.checkNotNullParameter(titleReceived, "titleReceived");
        Intrinsics.checkNotNullParameter(descriptionReceived, "descriptionReceived");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.titleReceived = titleReceived;
        this.descriptionReceived = descriptionReceived;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, p497q7.Lx1jI.bsO5Vo(35));
        setLayoutParams(layoutParams);
        qLLw0g(titleProcessing, descriptionProcessing, null);
    }

    public final String getDescriptionReceived() {
        return this.descriptionReceived;
    }

    public final String getTitleReceived() {
        return this.titleReceived;
    }

    public final void q1ORKN(String postLottieAnim) {
        Intrinsics.checkNotNullParameter(postLottieAnim, "postLottieAnim");
        findViewById(net.one97.paytm.recharge.VVpVRy.progress_bar).setVisibility(4);
        findViewById(net.one97.paytm.recharge.VVpVRy.logo).setVisibility(4);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(net.one97.paytm.recharge.VVpVRy.img_lottie_logo);
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation(postLottieAnim);
        lottieAnimationView.playAnimation();
    }

    public final void qLLw0g(String title, String description, AnimatorListenerAdapter animEndListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.title);
        TextView textView2 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.description);
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new MY3jR(textView, title, textView2, description, animEndListener));
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void setDescriptionReceived(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.descriptionReceived = str;
    }

    public final void setTitleReceived(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleReceived = str;
    }

    public final void uTIfLNK0(AnimatorListenerAdapter animEndListener) {
        TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.title);
        TextView textView2 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.description);
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AAnYcst(animEndListener));
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryChildLayout
    public void zPJpxWz() {
        ((ImageView) findViewById(net.one97.paytm.recharge.VVpVRy.logo)).setImageResource(net.one97.paytm.recharge.Bv3FS.ic_os_pre_processing_bank_default_icon);
    }
}
