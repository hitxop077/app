package net.one97.storefront.view.activity;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.activity.FloatingInterstitialActivity$initViews$1$1", f = "FloatingInterstitialActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class FloatingInterstitialActivity$initViews$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $allowInteraction;
    final /* synthetic */ boolean $closeButton;
    final /* synthetic */ FloatingInterstitialActivity.InterstitialGAHandler $gaHandler;
    final /* synthetic */ Item $item;
    final /* synthetic */ boolean $lottieLoop;
    final /* synthetic */ String $viewImageUrl;
    int label;
    final /* synthetic */ FloatingInterstitialActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingInterstitialActivity$initViews$1$1(FloatingInterstitialActivity floatingInterstitialActivity, boolean z10, Item item, FloatingInterstitialActivity.InterstitialGAHandler interstitialGAHandler, boolean z11, boolean z12, String str, Continuation<? super FloatingInterstitialActivity$initViews$1$1> continuation) {
        super(2, continuation);
        this.this$0 = floatingInterstitialActivity;
        this.$allowInteraction = z10;
        this.$item = item;
        this.$gaHandler = interstitialGAHandler;
        this.$lottieLoop = z11;
        this.$closeButton = z12;
        this.$viewImageUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(FloatingInterstitialActivity floatingInterstitialActivity, View view) {
        floatingInterstitialActivity.backButtonPressedByUser = false;
        floatingInterstitialActivity.sendCustomEvent("close_clicked");
        floatingInterstitialActivity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(FloatingInterstitialActivity floatingInterstitialActivity, View view) {
        floatingInterstitialActivity.backButtonPressedByUser = false;
        floatingInterstitialActivity.sendCustomEvent(SFConstants.BACKDROP_CLICKED);
        floatingInterstitialActivity.onBackPressed();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingInterstitialActivity$initViews$1$1(this.this$0, this.$allowInteraction, this.$item, this.$gaHandler, this.$lottieLoop, this.$closeButton, this.$viewImageUrl, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String accessibilityLabel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getBinding().ivClose.setContentDescription(this.this$0.getString(R.string.close));
        if (this.$allowInteraction) {
            SFBaseImageView sFBaseImageView = this.this$0.getBinding().ivClose;
            final FloatingInterstitialActivity floatingInterstitialActivity = this.this$0;
            sFBaseImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatingInterstitialActivity$initViews$1$1.invokeSuspend$lambda$0(floatingInterstitialActivity, view);
                }
            });
            ConstraintLayout constraintLayout = this.this$0.getBinding().clRoot;
            final FloatingInterstitialActivity floatingInterstitialActivity2 = this.this$0;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatingInterstitialActivity$initViews$1$1.invokeSuspend$lambda$1(floatingInterstitialActivity2, view);
                }
            });
        }
        String accessibilityLabel2 = (this.$item.getAccessibility() == null || (accessibilityLabel = this.$item.getAccessibility().getAccessibilityLabel()) == null || accessibilityLabel.length() == 0) ? "Banner" : this.$item.getAccessibility().getAccessibilityLabel();
        this.this$0.getBinding().bannerContainer.setContentDescription(accessibilityLabel2);
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            sFUtils.logEventToHawkeye(this.$item, "Failure Reason : Interstitial Activity is destroyed or finishing");
            sFUtils.fireCustomEventForSFPopup(this.$item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
        } else {
            if (this.this$0.useLottieBanner(this.$item)) {
                this.this$0.getBinding().ivAdvertisement.setVisibility(8);
                this.this$0.getBinding().lottieAdvertisement.setVisibility(0);
                FloatingInterstitialActivity floatingInterstitialActivity3 = this.this$0;
                Item item = this.$item;
                FloatingInterstitialActivity.InterstitialGAHandler interstitialGAHandler = this.$gaHandler;
                boolean z10 = this.$lottieLoop;
                Intrinsics.checkNotNull(accessibilityLabel2);
                floatingInterstitialActivity3.loadLottieBanner(item, interstitialGAHandler, z10, accessibilityLabel2);
            } else {
                this.this$0.getBinding().ivAdvertisement.setVisibility(0);
                this.this$0.getBinding().lottieAdvertisement.setVisibility(8);
                FloatingInterstitialActivity floatingInterstitialActivity4 = this.this$0;
                Item item2 = this.$item;
                FloatingInterstitialActivity.InterstitialGAHandler interstitialGAHandler2 = this.$gaHandler;
                Intrinsics.checkNotNull(accessibilityLabel2);
                floatingInterstitialActivity4.loadImageBanner(item2, interstitialGAHandler2, accessibilityLabel2);
            }
            if (this.$closeButton) {
                SFBaseImageView ivClose = this.this$0.getBinding().ivClose;
                Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
                HomeRevampV3.applyInterstitialCloseIcon(ivClose);
                String str = this.$viewImageUrl;
                if (str != null && !StringsKt.isBlank(str)) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAB0u11 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.this$0), this.$viewImageUrl, null, 2, null).aB0u11(Boxing.boxInt(Kc.N1vNRFSd.close_circle));
                    SFBaseImageView sFBaseImageView2 = this.this$0.getBinding().ivClose;
                    final FloatingInterstitialActivity floatingInterstitialActivity5 = this.this$0;
                    c1237MY3jRAB0u11.gbFHS2(sFBaseImageView2, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.activity.FloatingInterstitialActivity$initViews$1$1.3
                        @Override // B7.RFQ3AA8
                        public void onError(Exception exception) {
                            String unused = floatingInterstitialActivity5.TAG;
                        }

                        @Override // B7.RFQ3AA8
                        public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                            floatingInterstitialActivity5.getBinding().ivClose.setImageTintList(null);
                            String unused = floatingInterstitialActivity5.TAG;
                        }
                    });
                }
            } else {
                this.this$0.getBinding().ivClose.setVisibility(8);
            }
            if (this.$allowInteraction) {
                FrameLayout frameLayout = this.this$0.getBinding().bannerContainer;
                final FloatingInterstitialActivity floatingInterstitialActivity6 = this.this$0;
                final Item item3 = this.$item;
                final FloatingInterstitialActivity.InterstitialGAHandler interstitialGAHandler3 = this.$gaHandler;
                frameLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.VI3TfJlk
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        floatingInterstitialActivity6.onBannerClicked(item3, interstitialGAHandler3);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((FloatingInterstitialActivity$initViews$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
