package net.one97.storefront.view.activity;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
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
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SFWidgetUtils;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.activity.InterstetialActivity$initViews$1$1", f = "InterstetialActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class InterstetialActivity$initViews$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterstetialActivity.InterstitialGAHandler $gaHandler;
    final /* synthetic */ Item $item;
    int label;
    final /* synthetic */ InterstetialActivity this$0;

    /* JADX INFO: renamed from: net.one97.storefront.view.activity.InterstetialActivity$initViews$1$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/storefront/view/activity/InterstetialActivity$initViews$1$1$4", "Landroid/view/View$OnClickListener;", "onClick", "", SFConstants.VIEW, "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ InterstetialActivity.InterstitialGAHandler $gaHandler;
        final /* synthetic */ Item $item;
        final /* synthetic */ InterstetialActivity this$0;

        public AnonymousClass4(InterstetialActivity interstetialActivity, InterstetialActivity.InterstitialGAHandler interstitialGAHandler, Item item) {
            this.this$0 = interstetialActivity;
            this.$gaHandler = interstitialGAHandler;
            this.$item = item;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onClick$lambda$0(InterstetialActivity interstetialActivity) {
            if (interstetialActivity.isFinishing() || interstetialActivity.isDestroyed()) {
                return;
            }
            interstetialActivity.finishActivity();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String hostScheme;
            ISFCommunicationListener communicationListener;
            ISFCommunicationListener communicationListener2;
            ISFCommunicationListener communicationListener3;
            String stringExtra = this.this$0.getIntent().getStringExtra(SFConstants.ISV_CLICK_URL);
            this.$gaHandler.onItemClick(this.$item, 0);
            if (stringExtra != null && stringExtra.length() != 0) {
                SFArtifact sFArtifact = SFArtifact.getInstance();
                if (sFArtifact == null || (communicationListener3 = sFArtifact.getCommunicationListener()) == null || (hostScheme = communicationListener3.getHostScheme()) == null) {
                    hostScheme = this.this$0.DEEPLINK;
                }
                Intrinsics.checkNotNull(stringExtra);
                if (StringsKt.startsWith$default(stringExtra, hostScheme, false, 2, (Object) null)) {
                    SFArtifact sFArtifact2 = SFArtifact.getInstance();
                    if (sFArtifact2 != null && (communicationListener2 = sFArtifact2.getCommunicationListener()) != null) {
                        communicationListener2.handleDeepLink(this.this$0, this.$item);
                    }
                    this.this$0.setDeeplinkFired(true);
                } else if (StringsKt.startsWith$default(stringExtra, this.this$0.HTTP, false, 2, (Object) null)) {
                    SFArtifact sFArtifact3 = SFArtifact.getInstance();
                    if (sFArtifact3 != null && (communicationListener = sFArtifact3.getCommunicationListener()) != null) {
                        communicationListener.openTargetScreen(this.this$0, SFConstants.TargetScreenType.SCREEN_TYPE_EMBED, SFWidgetUtils.getTargetIntent(stringExtra));
                    }
                    this.this$0.setDeeplinkFired(true);
                }
            }
            if (this.this$0.isDismissible()) {
                Handler handler = new Handler();
                final InterstetialActivity interstetialActivity = this.this$0;
                handler.postDelayed(new Runnable() { // from class: net.one97.storefront.view.activity.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterstetialActivity$initViews$1$1.AnonymousClass4.onClick$lambda$0(interstetialActivity);
                    }
                }, 2500L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstetialActivity$initViews$1$1(InterstetialActivity interstetialActivity, Item item, InterstetialActivity.InterstitialGAHandler interstitialGAHandler, Continuation<? super InterstetialActivity$initViews$1$1> continuation) {
        super(2, continuation);
        this.this$0 = interstetialActivity;
        this.$item = item;
        this.$gaHandler = interstitialGAHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterstetialActivity$initViews$1$1(this.this$0, this.$item, this.$gaHandler, continuation);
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
        SFBaseImageView sFBaseImageView = this.this$0.getBinding().ivClose;
        final InterstetialActivity interstetialActivity = this.this$0;
        sFBaseImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                interstetialActivity.onBackPressed();
            }
        });
        ConstraintLayout constraintLayout = this.this$0.getBinding().clRoot;
        final InterstetialActivity interstetialActivity2 = this.this$0;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                interstetialActivity2.onBackPressed();
            }
        });
        this.this$0.getBinding().ivAdvertisement.setContentDescription((this.$item.getAccessibility() == null || (accessibilityLabel = this.$item.getAccessibility().getAccessibilityLabel()) == null || accessibilityLabel.length() == 0) ? "Banner" : this.$item.getAccessibility().getAccessibilityLabel());
        SFBaseImageView ivAdvertisement = this.this$0.getBinding().ivAdvertisement;
        Intrinsics.checkNotNullExpressionValue(ivAdvertisement, "ivAdvertisement");
        HomeRevampV3.applyInterstitialTopCorners(ivAdvertisement);
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            sFUtils.logEventToHawkeye(this.$item, "Failure Reason : Interstitial Activity is destroyed or finishing");
            sFUtils.fireCustomEventForSFPopup(this.$item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAB0u11 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.this$0), this.this$0.getIntent().getStringExtra(SFConstants.ISV_IMG_URL), null, 2, null).aB0u11(Boxing.boxInt(R.drawable.sf_ticker_screen_bg));
            SFBaseImageView sFBaseImageView2 = this.this$0.getBinding().ivAdvertisement;
            final Item item = this.$item;
            final InterstetialActivity interstetialActivity3 = this.this$0;
            final InterstetialActivity.InterstitialGAHandler interstitialGAHandler = this.$gaHandler;
            c1237MY3jRAB0u11.gbFHS2(sFBaseImageView2, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.activity.InterstetialActivity$initViews$1$1.3
                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                    SFUtils sFUtils2 = SFUtils.INSTANCE;
                    sFUtils2.logEventToHawkeye(item, "Failure Reason : Image download failed after opening Activity");
                    sFUtils2.fireCustomEventForSFPopup(item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.IMAGE_LOADING_FAILED);
                }

                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                    String str;
                    String adRequestId;
                    SFUtils sFUtils2 = SFUtils.INSTANCE;
                    if (sFUtils2.logHomeHawkeyeLogging()) {
                        Item item2 = item;
                        if (item2 != null) {
                            item2.getParentType();
                        }
                        Item item3 = item;
                        String parentType = item3 != null ? item3.getParentType() : null;
                        Item item4 = item;
                        String str2 = (item4 == null || (adRequestId = item4.getAdRequestId()) == null) ? "" : adRequestId;
                        Item item5 = item;
                        SFUtils.logInterstitialStateOnHawkeye$default(sFUtils2, SFConstants.POPUP_SHOWN, parentType, SFUtils.getDetails$default(sFUtils2, null, str2, (item5 == null || (str = item5.getmId()) == null) ? "" : str, 1, null), null, 8, null);
                    }
                    if (interstetialActivity3.getIntent().hasExtra(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION)) {
                        item.getmId();
                        item.getStateMap().put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
                        item.setEventLabel2GA(SFConstants.RESUBMITTED_RELAUNCH);
                    }
                    interstitialGAHandler.fireImpression(item, 0);
                    CustomAction customActionBuild = new CustomAction.Builder().hostLifeCycleOwnerListener(interstetialActivity3).build();
                    SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
                    SFBaseImageView ivAdvertisement2 = interstetialActivity3.getBinding().ivAdvertisement;
                    Intrinsics.checkNotNullExpressionValue(ivAdvertisement2, "ivAdvertisement");
                    sfAdsManager.submitItemForSfOmSDK(ivAdvertisement2, item, customActionBuild);
                }
            });
            ((AppCompatImageView) this.this$0.findViewById(R.id.ivAdvertisement)).setOnClickListener(new AnonymousClass4(this.this$0, this.$gaHandler, this.$item));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((InterstetialActivity$initViews$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
