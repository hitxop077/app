package net.one97.storefront.view.activity;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.internal.InterstitialFluxAction;
import net.one97.storefront.client.internal.InterstitialFluxManager;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.databinding.ActivityInterstetialBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001KB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J'\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0006J#\u0010'\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\u0002018\u0006X\u0086D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u00109\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00107R\u0016\u0010=\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0014\u0010>\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010?R\"\u0010B\u001a\u00020A8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lnet/one97/storefront/view/activity/InterstetialActivity;", "Lnet/one97/storefront/view/activity/BaseInterstitialActivity;", "Landroid/view/View$OnTouchListener;", "Lnet/one97/storefront/client/internal/InterstitialFluxAction;", "Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "<init>", "()V", "", "initViews", "Landroid/content/Context;", "context", "", "getRequestId", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hidePopUp", "Landroid/view/View;", SFConstants.VIEW, "", "yTranslation", "Landroid/view/animation/Interpolator;", "interpolator", "translateView", "(Landroid/view/View;FLandroid/view/animation/Interpolator;)V", "", "isPresentInCache", "isPresentInNetwork", "dismissViewAndRemoveVerticalData", "(ZZ)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "isDismissible", "()Z", "finish", "v", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "onDestroy", "dismissISView", "Landroidx/lifecycle/RkdvoZ;", "getLifeCycleOwner", "()Landroidx/lifecycle/RkdvoZ;", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "fluxManager", "Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "", "MIN_DISTANCE", "I", "getMIN_DISTANCE", "()I", "downX", "F", "downY", "upX", "upY", "toleranceX", "toleranceTapY", "toleranceHidePopUpY", "DEEPLINK", "Ljava/lang/String;", "HTTP", "Lnet/one97/storefront/databinding/ActivityInterstetialBinding;", "binding", "Lnet/one97/storefront/databinding/ActivityInterstetialBinding;", "getBinding", "()Lnet/one97/storefront/databinding/ActivityInterstetialBinding;", "setBinding", "(Lnet/one97/storefront/databinding/ActivityInterstetialBinding;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "InterstitialGAHandler", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InterstetialActivity extends BaseInterstitialActivity implements View.OnTouchListener, InterstitialFluxAction, LifeCycleModelListener {
    public static final int $stable = 8;
    protected ActivityInterstetialBinding binding;
    private float downX;
    private float downY;
    private Item item;
    private float upX;
    private float upY;
    private final InterstitialFluxManager fluxManager = new InterstitialFluxManager(this);
    private final int MIN_DISTANCE = 100;
    private float toleranceX = 20.0f;
    private float toleranceTapY = 40.0f;
    private float toleranceHidePopUpY = -40.0f;
    private final String DEEPLINK = "paytmmp";
    private final String HTTP = "http";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/activity/InterstetialActivity$InterstitialGAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getScreenName", "", "getVerticalID", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterstitialGAHandler extends StoreFrontGAHandler {
        public static final int $stable = 8;
        private final Item item;

        public InterstitialGAHandler(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            item.setmIsFollowing(Boolean.TRUE);
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            String screenName = this.item.getScreenName();
            return screenName == null ? "" : screenName;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            String verticalId = this.item.getVerticalId();
            return verticalId == null ? "" : verticalId;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.activity.InterstetialActivity$getRequestId$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.activity.InterstetialActivity$getRequestId$2", f = "InterstetialActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SfAdsManager.INSTANCE.getRequestId(this.$context);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void dismissViewAndRemoveVerticalData(boolean isPresentInCache, boolean isPresentInNetwork) {
        if (isPresentInCache) {
            SFCacheUtils.INSTANCE.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE);
        }
        if (isPresentInNetwork) {
            SFCacheUtils.INSTANCE.removeVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getRequestId(Context context, Continuation<? super String> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(context, null), continuation);
    }

    private final void hidePopUp() {
        SFBaseImageView ivAdvertisement = getBinding().ivAdvertisement;
        Intrinsics.checkNotNullExpressionValue(ivAdvertisement, "ivAdvertisement");
        translateView(ivAdvertisement, getBinding().ivAdvertisement.getMeasuredHeight() * 2, new AccelerateInterpolator(2.0f));
    }

    private final void initViews() {
        if (getIntent().hasExtra(SFConstants.ISV_AD_ITEM)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(SFConstants.ISV_AD_ITEM);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.Item");
            Item item = (Item) serializableExtra;
            this.item = item;
            if (item != null) {
                item.getmId();
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                Object verticalData = companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE);
                Object verticalData2 = companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK);
                Objects.toString(verticalData);
                Objects.toString(verticalData2);
                if (item.getmId() != null) {
                    boolean zEquals = item.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
                    boolean zEquals2 = item.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
                    if (zEquals || zEquals2) {
                        dismissISView();
                    }
                }
                try {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K().plus(new InterstetialActivity$initViews$lambda$1$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T))), null, null, new InterstetialActivity$initViews$1$1(this, item, new InterstitialGAHandler(item), null), 3, null);
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                    SFUtils sFUtils = SFUtils.INSTANCE;
                    sFUtils.logEventToHawkeye(item, "Failure Reason : got exception while launching Activity " + e10.getMessage());
                    sFUtils.fireCustomEventForSFPopup(item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.SF_EXCEPTION_OCCURRED);
                    Unit unit = Unit.INSTANCE;
                }
            }
            SFBaseImageView ivClose = getBinding().ivClose;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            HomeRevampV3.applyInterstitialCloseIcon(ivClose);
        }
    }

    private final void translateView(View view, float yTranslation, Interpolator interpolator) {
        getBinding().ivClose.setVisibility(8);
        view.animate().translationY(yTranslation).setInterpolator(interpolator).setDuration(500L).start();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.activity.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.finish();
            }
        }, 600L);
    }

    @Override // net.one97.storefront.client.internal.InterstitialFluxAction
    public void dismissISView() {
        Item item = this.item;
        if (item != null && item.getmId() != null) {
            String str = item.getmId();
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            boolean zEquals = str.equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_CACHE));
            boolean zEquals2 = item.getmId().equals(companion.getVerticalData(SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK));
            if (zEquals || zEquals2) {
                dismissViewAndRemoveVerticalData(zEquals, zEquals2);
            }
        }
        if (isDismissible()) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final ActivityInterstetialBinding getBinding() {
        ActivityInterstetialBinding activityInterstetialBinding = this.binding;
        if (activityInterstetialBinding != null) {
            return activityInterstetialBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final int getMIN_DISTANCE() {
        return this.MIN_DISTANCE;
    }

    @Override // net.one97.storefront.view.activity.BaseInterstitialActivity
    public boolean isDismissible() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String adRequestId;
        String str;
        if (isDismissible()) {
            super.onBackPressed();
            if (isFinishing()) {
                overridePendingTransition(R.anim.fade_out, R.anim.fade_out);
            }
            SFUtils sFUtils = SFUtils.INSTANCE;
            if (sFUtils.logHomeHawkeyeLogging()) {
                Item item = this.item;
                if (item != null) {
                    item.getParentType();
                }
                Item item2 = this.item;
                String parentType = item2 != null ? item2.getParentType() : null;
                Item item3 = this.item;
                if (item3 == null || (adRequestId = item3.getAdRequestId()) == null) {
                    adRequestId = "";
                }
                Item item4 = this.item;
                if (item4 == null || (str = item4.getmId()) == null) {
                    str = "";
                }
                SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.POPUP_DISMISSED, parentType, SFUtils.getDetails$default(sFUtils, null, adRequestId, str, 1, null), null, 8, null);
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (getIntent().getBooleanExtra(SFConstants.IS_BG_ACTIVE, false)) {
            setTheme(net.one97.storefront.R.style.SFSBackGroundAdTheme);
        }
        super.onCreate(savedInstanceState);
        this.fluxManager.subscribe();
        setBinding(ActivityInterstetialBinding.inflate(getLayoutInflater()));
        setContentView(getBinding().getRoot());
        SFBaseImageView ivAdvertisement = getBinding().ivAdvertisement;
        Intrinsics.checkNotNullExpressionValue(ivAdvertisement, "ivAdvertisement");
        ivAdvertisement.setOnTouchListener(this);
        initViews();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.fluxManager.stopSubscribe();
        if (isDismissible()) {
            M7.U080F.eszJ2B0a.n84TFkA9();
        }
        super.onDestroy();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v10, MotionEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.downX = event.getX();
            this.downY = event.getY();
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            this.upX = event.getX();
            float y10 = event.getY();
            this.upY = y10;
            float f10 = this.downY - y10;
            float f11 = this.downX - this.upX;
            if (f10 < this.toleranceHidePopUpY) {
                if (isDismissible()) {
                    hidePopUp();
                }
            } else if (Math.abs(f10) <= this.toleranceTapY && Math.abs(f11) <= this.toleranceX && v10 != null) {
                v10.performClick();
            }
        }
        return false;
    }

    public final void setBinding(ActivityInterstetialBinding activityInterstetialBinding) {
        Intrinsics.checkNotNullParameter(activityInterstetialBinding, "<set-?>");
        this.binding = activityInterstetialBinding;
    }

    @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
    public androidx.lifecycle.RkdvoZ getLifeCycleOwner() {
        return this;
    }
}
