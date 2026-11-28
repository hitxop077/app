package net.one97.paytm.dynamicSplash;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.YcaGN;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import n61oxo9k.LksRT6;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.storefront.ads.AdsManager;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IClientDataListener;
import net.one97.storefront.modal.Promotion;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFSColorUtils;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010'J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0003J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J-\u00109\u001a\u0004\u0018\u0001082\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0003R\u001b\u0010C\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR&\u0010H\u001a\u0012\u0012\u0004\u0012\u0002080Dj\b\u0012\u0004\u0012\u000208`E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lnet/one97/paytm/dynamicSplash/XbU7b;", "Lsd/HicDZW;", "<init>", "()V", "", "adsItem", "", "eKMa02P", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "aspectRatio", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "yhZm6", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Landroidx/constraintlayout/widget/ConstraintLayout;)V", "optString", "Lorg/json/JSONObject;", GAUtil.CREATIVE, "rVUZ0kT", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "reason", "kizXFy", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V", "", "timerInSeconds", "verQq", "(JLcom/airbnb/lottie/LottieAnimationView;)V", "", "fromClick", "nZA6mbkU", "(Z)V", "jsonObject", "eYV4OT", "(Lcom/airbnb/lottie/LottieAnimationView;Lorg/json/JSONObject;)V", "l67YuttP", "k5jtefQd", "(Lorg/json/JSONObject;)V", "key", "y2LsG", "(Ljava/lang/String;)V", "json", "awwDYus", "bPMWP", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDetach", "njNibPNp", "Lkotlin/Lazy;", "sxFvHXY", "()Ljava/lang/String;", "deviceClass", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "obstructionList", "gmzPK", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lnet/one97/storefront/modal/sfcommon/Item;", "zYD7SXW6", "Lnet/one97/storefront/modal/sfcommon/Item;", "sfItem", "Lnet/one97/storefront/ads/modal/AdsEntity;", "xINpNt2d", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adsEntity", "fdmP9GD", "Z", "launchCountRecordedForThisSplash", "vskcqLTQ", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends p562sd.HicDZW {
    public static final String dNE3s;
    public static int i2VlO;
    public static final LinkedHashMap zigsCJW;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean launchCountRecordedForThisSplash;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LottieAnimationView lottieAnimationView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy deviceClass = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.dynamicSplash.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.ncaY0ovd();
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList obstructionList = new ArrayList();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AdsEntity adsEntity;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Item sfItem;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $adsItem;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$adsItem = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new AAnYcst(this.$adsItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            XbU7b xbU7b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                XbU7b xbU7b2 = XbU7b.this;
                SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                String str = this.$adsItem;
                this.L$0 = xbU7b2;
                this.label = 1;
                Object pojoFromJson$default = SFGsonUtils.getPojoFromJson$default(sFGsonUtils, str, Item.class, false, this, 4, null);
                if (pojoFromJson$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xbU7b = xbU7b2;
                obj = pojoFromJson$default;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xbU7b = (XbU7b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            xbU7b.sfItem = (Item) obj;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.ajI4U(LksRT6.MY3jR.rjljd6i);
            info.u4hrVG5i(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements IClientDataListener {
        public final /* synthetic */ Item njNibPNp;

        public LNd998w(Item item) {
            this.njNibPNp = item;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return this.njNibPNp.getScreenName();
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            return this.njNibPNp.getVerticalName();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.dynamicSplash.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return XbU7b.dNE3s;
        }

        public final void eLbhX59K(String str) {
            aXYSYCVY();
        }

        public final XbU7b ivfTYNl(FragmentManager fragmentManager, int i10, JSONObject json) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(json, "json");
            if (IJQvNt.aXYSYCVY(json.optString("creative_url"))) {
                eLbhX59K("Lottie URL is not present");
                return null;
            }
            String string = json.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            XbU7b xbU7bZDWsfFRp = zDWsfFRp(string);
            fragmentManager.rtsRj().n84TFkA9(i10, xbU7bZDWsfFRp, aXYSYCVY()).qLLw0g();
            xbU7bZDWsfFRp.y2LsG("object_created");
            return xbU7bZDWsfFRp;
        }

        public final XbU7b zDWsfFRp(String str) {
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putString("lottie_data", str);
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Animator.AnimatorListener {
        public final /* synthetic */ JSONObject aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONObject $jsonObject;
            int label;
            final /* synthetic */ XbU7b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b xbU7b, JSONObject jSONObject, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
                this.$jsonObject = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$jsonObject, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                XbU7b.INSTANCE.eLbhX59K("user found on Ads Fragment while lottie is playing, hence firing events");
                this.this$0.awwDYus(this.$jsonObject);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(JSONObject jSONObject) {
            this.aXYSYCVY = jSONObject;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            XbU7b.INSTANCE.eLbhX59K("animation cancelled");
            XbU7b.this.y2LsG("animation_cancelled");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            XbU7b.INSTANCE.eLbhX59K("animation ended");
            XbU7b.this.y2LsG("animation_ended");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            XbU7b.INSTANCE.eLbhX59K("animation started");
            XbU7b.this.y2LsG("animation_started");
            VVpVRy.eszJ2B0a.gbFHS2(VVpVRy.MY3jR.RUNNING);
            RkdvoZ viewLifecycleOwner = XbU7b.this.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            IMpOqqn.eszJ2B0a(viewLifecycleOwner).eLbhX59K(new MY3jR(XbU7b.this, this.aXYSYCVY, null));
            XbU7b.this.k5jtefQd(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ AdsManager $adsManager;
        final /* synthetic */ AdsEntity $data;
        final /* synthetic */ List<View> $obs;
        final /* synthetic */ LottieAnimationView $view;
        int label;
        final /* synthetic */ XbU7b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(AdsManager adsManager, LottieAnimationView lottieAnimationView, AdsEntity adsEntity, List<? extends View> list, XbU7b xbU7b, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$adsManager = adsManager;
            this.$view = lottieAnimationView;
            this.$data = adsEntity;
            this.$obs = list;
            this.this$0 = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$adsManager, this.$view, this.$data, this.$obs, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AdsManager adsManager = this.$adsManager;
                LottieAnimationView lottieAnimationView = this.$view;
                AdsEntity adsEntity = this.$data;
                List<View> list = this.$obs;
                FragmentActivity activity = this.this$0.getActivity();
                VI3TfJlk lifecycle = activity != null ? activity.getLifecycle() : null;
                this.label = 1;
                if (adsManager.callSfOmSDK(lottieAnimationView, adsEntity, list, lifecycle, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            XbU7b.INSTANCE.eLbhX59K("OM SDK Ads Fired");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends CountDownTimer {
        public final /* synthetic */ Ref.LongRef aXYSYCVY;
        public final /* synthetic */ LottieAnimationView eLbhX59K;
        public final /* synthetic */ TextView eszJ2B0a;
        public final /* synthetic */ XbU7b zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(TextView textView, Ref.LongRef longRef, LottieAnimationView lottieAnimationView, XbU7b xbU7b, long j10) {
            super(j10, 1000L);
            this.eszJ2B0a = textView;
            this.aXYSYCVY = longRef;
            this.eLbhX59K = lottieAnimationView;
            this.zDWsfFRp = xbU7b;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (this.eLbhX59K.isAnimating()) {
                XbU7b.INSTANCE.eLbhX59K("canceling animation");
                this.eLbhX59K.cancelAnimation();
            }
            XbU7b xbU7b = this.zDWsfFRp;
            xbU7b.kizXFy(xbU7b.getActivity(), "timer expired");
            this.zDWsfFRp.nZA6mbkU(false);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TextView textView = this.eszJ2B0a;
            if (textView != null) {
                textView.setText(String.valueOf(this.aXYSYCVY.element));
            }
            TextView textView2 = this.eszJ2B0a;
            if (textView2 != null) {
                textView2.setContentDescription(String.valueOf(this.aXYSYCVY.element));
            }
            Companion companion = XbU7b.INSTANCE;
            TextView textView3 = this.eszJ2B0a;
            companion.eLbhX59K("CountDownTimer onTick called for " + ((Object) (textView3 != null ? textView3.getText() : null)));
            Ref.LongRef longRef = this.aXYSYCVY;
            longRef.element = longRef.element + (-1);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.dynamicSplash.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1622XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1622XbU7b(Context context, Continuation<? super C1622XbU7b> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new C1622XbU7b(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                XbU7b xbU7b = XbU7b.this;
                String strMTWLV = VVpVRy.eszJ2B0a.mTWLV(this.$context);
                this.label = 1;
                if (xbU7b.eKMa02P(strMTWLV, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1622XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String simpleName = XbU7b.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        dNE3s = simpleName;
        i2VlO = 5;
        zigsCJW = new LinkedHashMap();
    }

    public static final void cHqesYC(LottieAnimationView lottieAnimationView, XbU7b xbU7b, long j10, JSONObject jSONObject, com.airbnb.lottie.HicDZW hicDZW) {
        int iMTWLV = (int) hicDZW.mTWLV();
        float fOsx7Pl0E = hicDZW.osx7Pl0E();
        float f10 = fOsx7Pl0E - 1;
        if (f10 > iMTWLV) {
            fOsx7Pl0E = f10;
        }
        int i10 = (int) fOsx7Pl0E;
        lottieAnimationView.setComposition(hicDZW);
        lottieAnimationView.setMinAndMaxFrame(iMTWLV, i10);
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.addAnimatorListener(xbU7b.new N1vNRFSd(jSONObject));
        lottieAnimationView.playAnimation();
        INSTANCE.eLbhX59K("setting composition from " + iMTWLV + " to " + i10 + ", lottie duration = " + hicDZW.zDWsfFRp());
        lottieAnimationView.setComposition(hicDZW);
        xbU7b.verQq(Math.min(j10, (long) i2VlO), lottieAnimationView);
    }

    public static final void dtqdTx(View view) {
        INSTANCE.eLbhX59K("fragment clicked");
    }

    public static final String ncaY0ovd() {
        return VVpVRy.eszJ2B0a.sMxPLer();
    }

    public static final void oTNo2(XbU7b xbU7b, View view) {
        xbU7b.nZA6mbkU(true);
        xbU7b.kizXFy(xbU7b.getActivity(), "skip button clicked");
    }

    public static final void xdu68(JSONObject jSONObject, XbU7b xbU7b, Throwable th2) {
        INSTANCE.eLbhX59K("failed to load lottie animation from url , clearing cache for " + jSONObject.optString("creative_url"));
        Context context = xbU7b.getContext();
        if (context != null) {
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            vVpVRy.dUI84(context);
            Item item = new Item();
            item.setVerticalName("/");
            item.setScreenName("/");
            String strOptString = jSONObject.optString("view_id", "");
            String strOptString2 = jSONObject.optString("view_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            item.setParentId(strOptString, Long.valueOf(Long.parseLong(strOptString2)));
            item.setParentType(jSONObject.optString("view_type", ""));
            item.setEventLabelGA(xbU7b.sxFvHXY());
            Item item2 = xbU7b.sfItem;
            item.setmId(item2 != null ? item2.getmId() : null);
            vVpVRy.jAM6dcNA(context, "url loading failed", item);
        }
        xbU7b.kizXFy(xbU7b.getActivity(), "failed to load lottie animation from url");
    }

    public final void awwDYus(JSONObject json) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Item item = this.sfItem;
        if (item != null) {
            Companion companion = INSTANCE;
            companion.eLbhX59K("Json Data is " + json);
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            int iRJCQt16 = vVpVRy.rJCQt16(contextRequireContext);
            String strOptString = json.optString("view_id", "");
            String strOptString2 = json.optString("view_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            item.setParentId(strOptString, Long.valueOf(Long.parseLong(strOptString2)));
            item.setScreenName(json.optString("screen_name", ""));
            item.setVerticalName(json.optString("vertical_name", ""));
            item.setParentType(json.optString("view_type", ""));
            item.setParentTitle(json.optString("view_title", ""));
            String strOptString3 = json.optString("view_id", "");
            String strOptString4 = json.optString("view_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            item.setParentId(strOptString3, Long.valueOf(Long.parseLong(strOptString4)));
            String strOptString5 = json.optString("ad_request_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            item.setAdRequestId(vVpVRy.oyaOvpOs(strOptString5, iRJCQt16));
            item.setEventLabelGA(String.valueOf(sxFvHXY()));
            item.setmPriority(String.valueOf(CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsBackgroundLaunch()));
            if (json.optBoolean("show_skip_button", false)) {
                item.setEventLabel2GA("skip_visible");
            }
            item.setCacheData(false);
            LinkedHashMap linkedHashMap = zigsCJW;
            long jLongValue = ((Number) linkedHashMap.getOrDefault("animation_started", 0L)).longValue();
            Object orDefault = linkedHashMap.getOrDefault("on_attach", 0L);
            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
            item.setSanitizeTime(String.valueOf(jLongValue - ((Number) orDefault).longValue()));
            AdsEntity adsData = ExtensionUtils.INSTANCE.toAdsData(item);
            adsData.setAdsLoaded(true);
            this.adsEntity = adsData;
            item.setItemListSize(1);
            List listEmptyList = CollectionsKt.emptyList();
            companion.eLbhX59K("Ads Data is " + this.adsEntity);
            Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, 0, 0);
            promotionBuildPromotion.setName(GaBuilder.getPromotionName(item));
            LNd998w lNd998w = new LNd998w(item);
            GaHandler gaHandler = GaHandler.getInstance();
            ArrayList arrayList = new ArrayList();
            arrayList.add(promotionBuildPromotion);
            gaHandler.submitImpressionList(arrayList, null, lNd998w, item.getCmpSrc());
            companion.eLbhX59K("Promotion Impression Fired");
            AdsManager adsManager = AdsManager.INSTANCE;
            adsManager.init();
            AdsEntity adsEntity = this.adsEntity;
            if (adsEntity != null) {
                adsManager.submitItemForAdImpressionPixel(adsEntity, 0);
                companion.eLbhX59K("EVT Impression Pixel Fired");
                LottieAnimationView lottieAnimationView = this.lottieAnimationView;
                if (lottieAnimationView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                    lottieAnimationView = null;
                }
                FragmentActivity activity = getActivity();
                if (activity != null && (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(activity)) != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(adsManager, lottieAnimationView, adsEntity, listEmptyList, this, null), 2, null);
                }
                adsManager.fireCustomViewableImpression(adsEntity);
            }
        }
        bPMWP();
    }

    public final void bPMWP() {
        if (this.launchCountRecordedForThisSplash) {
            return;
        }
        this.launchCountRecordedForThisSplash = true;
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        vVpVRy.wZvYQ(contextRequireContext);
    }

    public final Object eKMa02P(String str, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new AAnYcst(str, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void eYV4OT(final LottieAnimationView lottieView, final JSONObject jsonObject) {
        if (IJQvNt.aXYSYCVY(jsonObject.optString("creative_url"))) {
            INSTANCE.eLbhX59K("something is wrong, lottie url is missing");
            kizXFy(getActivity(), "url missing for lottie");
            return;
        }
        Companion companion = INSTANCE;
        companion.eLbhX59K("setting lottie animation url");
        final long jOptLong = jsonObject.optLong("creative_duration", i2VlO);
        companion.eLbhX59K("timeInSeconds = " + jOptLong);
        AXWzg4r.z3luKc(lottieView.getContext(), jsonObject.optString("creative_url"), dNE3s).zDWsfFRp(new YcaGN() { // from class: net.one97.paytm.dynamicSplash.RFQ3AA8
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                XbU7b.cHqesYC(lottieView, this, jOptLong, jsonObject, (com.airbnb.lottie.HicDZW) obj);
            }
        }).eLbhX59K(new YcaGN() { // from class: net.one97.paytm.dynamicSplash.LNd998w
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                XbU7b.xdu68(jsonObject, this, (Throwable) obj);
            }
        });
    }

    public final void k5jtefQd(JSONObject creative) {
        String strAXYSYCVY;
        VVpVRy.RFQ3AA8 rfq3aa8ZlPyDfl = VVpVRy.eszJ2B0a.zlPyDfl(creative);
        if (rfq3aa8ZlPyDfl.eszJ2B0a()) {
            View view = getView();
            TextView textView = view != null ? (TextView) view.findViewById(R.id.skipButton) : null;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.dynamicSplash.N1vNRFSd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        XbU7b.oTNo2(this.njNibPNp, view2);
                    }
                });
            }
            FragmentActivity activity = getActivity();
            if (activity != null && (strAXYSYCVY = rfq3aa8ZlPyDfl.aXYSYCVY()) != null && textView != null) {
                textView.setTextColor(SFSColorUtils.getParsedColor(strAXYSYCVY, activity, R.color.white));
            }
            if (textView != null) {
                this.obstructionList.add(textView);
            }
        }
    }

    public final void kizXFy(FragmentActivity activity, String reason) {
        Object objM429constructorimpl;
        if (activity != null) {
            AJRMainActivity aJRMainActivity = activity instanceof AJRMainActivity ? (AJRMainActivity) activity : null;
            if (aJRMainActivity != null) {
                aJRMainActivity.xdu68();
            }
            if (activity.isFinishing()) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                INSTANCE.eLbhX59K("dismissing splash with reason: " + reason);
                activity.getSupportFragmentManager().rtsRj().rtsRj(this).qLLw0g();
                y2LsG("dismiss_splash");
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m428boximpl(objM429constructorimpl);
        }
    }

    public final void l67YuttP() {
        View view = getView();
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.dynamicSplash.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XbU7b.dtqdTx(view2);
                }
            });
        }
        View view2 = getView();
        if (view2 != null) {
            B7egvu.iQPti(view2, new GU39Hcg());
        }
    }

    public final void nZA6mbkU(boolean fromClick) {
        Item item = this.sfItem;
        if (item == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object orDefault = zigsCJW.getOrDefault("animation_started", 0L);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        int iLongValue = (int) ((jCurrentTimeMillis - ((Number) orDefault).longValue()) / ((long) 1000));
        INSTANCE.eLbhX59K("firing dismiss event " + iLongValue);
        HashMap map = new HashMap();
        map.put("display_time", Integer.valueOf(iLongValue));
        map.put("view_id", item.getParentId());
        map.put("name", "/-" + item.getParentType());
        map.put("id", item.getmId());
        map.put("vertical_name", item.getVerticalName());
        map.put("screenName", item.getVerticalName());
        map.put("event_action", fromClick ? "skip_clicked" : SFConstants.AUTO_DISMISS);
        map.put("event_label", sxFvHXY());
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        y2LsG("on_attach");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new C1622XbU7b(context, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.layout_splash_lottie, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        y2LsG("on_detach");
        LinkedHashMap linkedHashMap = zigsCJW;
        Object orDefault = linkedHashMap.getOrDefault("object_created", 0L);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        long jLongValue = ((Number) orDefault).longValue();
        for (Pair pair : MapsKt.toList(linkedHashMap)) {
            Companion companion = INSTANCE;
            Object first = pair.getFirst();
            boolean zAreEqual = Intrinsics.areEqual(pair.getFirst(), "object_created");
            Number number = (Number) pair.getSecond();
            companion.eLbhX59K(first + " = " + (zAreEqual ? number.longValue() : number.longValue() - jLongValue));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        LottieAnimationView lottieAnimationView = null;
        String string2 = arguments != null ? arguments.getString("lottie_data") : null;
        JSONObject jSONObject = !IJQvNt.aXYSYCVY(string2) ? new JSONObject(String.valueOf(string2)) : null;
        if (jSONObject == null) {
            INSTANCE.eLbhX59K("something is wrong!, lottie json is missing");
            kizXFy(getActivity(), "json missing for lottie");
            return;
        }
        String strOptString = jSONObject.optString("creative_bg_color", "#FFFFFF");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        rVUZ0kT(strOptString, jSONObject);
        if (p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.q1ORKN()) {
            Object verticalData = SFArtifact.getInstance().getSfVerticalCacheManager().getVerticalData("debug_max_lottie_timeout");
            if (verticalData == null || (string = verticalData.toString()) == null) {
                string = "5";
            }
            i2VlO = Integer.parseInt(string);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view.findViewById(R.id.lottie_view);
        this.lottieAnimationView = lottieAnimationView2;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        String strOptString2 = jSONObject.optString("creative_aspect_ratio", "16:9");
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        Intrinsics.checkNotNull(strOptString2);
        yhZm6(lottieAnimationView, vVpVRy.d3penA(strOptString2) ? strOptString2 : "16:9", (ConstraintLayout) view.findViewById(R.id.cl_root));
        eYV4OT(lottieAnimationView, jSONObject);
        l67YuttP();
        TextView textView = (TextView) view.findViewById(R.id.countdownTimer);
        long jOptLong = jSONObject.optLong("creative_duration", i2VlO);
        if (textView != null) {
            textView.setText(String.valueOf(Math.min(jOptLong, i2VlO)));
        }
    }

    public final void rVUZ0kT(String optString, JSONObject creative) {
        INSTANCE.eLbhX59K("renderBGColor = " + optString);
        int parsedColor = SFSColorUtils.getParsedColor(optString, getActivity(), R.color.white);
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(parsedColor);
        }
        String strSupclA = VVpVRy.eszJ2B0a.supclA(creative.optString("creative_skip_text_color", ""));
        if (StringsKt.equals(optString, "#FFFFFF", true) && strSupclA == null) {
            View view2 = getView();
            TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.skipButton) : null;
            FragmentActivity activity = getActivity();
            if (activity == null || textView == null) {
                return;
            }
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, R.color.black));
        }
    }

    public final String sxFvHXY() {
        return (String) this.deviceClass.getValue();
    }

    public final void verQq(long timerInSeconds, LottieAnimationView lottieView) {
        INSTANCE.eLbhX59K("scheduling timer for " + timerInSeconds + " seconds");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = timerInSeconds;
        View view = getView();
        TextView textView = view != null ? (TextView) view.findViewById(R.id.countdownTimer) : null;
        if (textView != null) {
            this.obstructionList.add(textView);
        }
        new W7Cnq5(textView, longRef, lottieView, this, timerInSeconds * 1000).start();
    }

    public final void y2LsG(String key) {
        zigsCJW.put(key, Long.valueOf(System.currentTimeMillis()));
    }

    public final void yhZm6(LottieAnimationView lottieView, String aspectRatio, ConstraintLayout constraintLayout) {
        Companion companion = INSTANCE;
        companion.eLbhX59K("adjustAspectRatio called " + constraintLayout);
        if (constraintLayout != null) {
            List listSplit$default = StringsKt.split$default((CharSequence) aspectRatio, new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                float f10 = Float.parseFloat((String) listSplit$default.get(1)) / Float.parseFloat((String) listSplit$default.get(0));
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                float f11 = displayMetrics.widthPixels / displayMetrics.heightPixels;
                companion.eLbhX59K("device ratio = " + f11);
                companion.eLbhX59K("lottie ratio = " + f10);
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                rfq3aa8.mTWLV(constraintLayout);
                ViewGroup.LayoutParams layoutParams = lottieView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                if (f11 <= f10) {
                    companion.eLbhX59K("Rendering width first");
                    rfq3aa8.gOqrBax(lottieView.getId(), "W," + aspectRatio);
                } else {
                    companion.eLbhX59K("Rendering height first");
                    lottieView.getLayoutParams().height = -1;
                    lottieView.getLayoutParams().width = 0;
                    rfq3aa8.gOqrBax(lottieView.getId(), "H," + aspectRatio);
                }
                rfq3aa8.rjljd6i(constraintLayout);
            }
        }
    }
}
