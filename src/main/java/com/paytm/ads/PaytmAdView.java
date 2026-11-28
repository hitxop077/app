package com.paytm.ads;

import R1.AdData;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002lmB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0002¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0002¢\u0006\u0004\b&\u0010$J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0014¢\u0006\u0004\b*\u0010\u0010J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0014¢\u0006\u0004\b1\u0010\u0010J\u0017\u00102\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b2\u0010\u0017J\u0019\u00104\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b;\u00105J\u0019\u0010>\u001a\u00020\u000e2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010M\u001a\u0012\u0012\u0004\u0012\u0002060Gj\b\u0012\u0004\u0012\u000206`H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u00103\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010!\"\u0004\bQ\u0010\u0017R+\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\u00140Gj\b\u0012\u0004\u0012\u00020\u0014`H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010LR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006n"}, d2 = {"Lcom/paytm/ads/PaytmAdView;", "Landroidx/appcompat/widget/AppCompatImageView;", "LV1/MY3jR$MY3jR;", "Landroidx/lifecycle/XR9Xco;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "bsO5Vo", "()V", "q1ORKN", "uTIfLNK0", "jAM6dcNA", "", "json", "rJCQt16", "(Ljava/lang/String;)V", "yxejkub", "", "", "getCommonMapDetails", "()Ljava/util/Map;", "La2/MY3jR;", "getPaytmAdSessionForAdView", "()La2/MY3jR;", "getAdIdFromAdEntity", "()Ljava/lang/String;", "", "getAdClickUrls", "()Ljava/util/List;", "getAdImpressionUrls", "getSignalEvents", "", "uYRSwDm", "()Z", "onAttachedToWindow", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "onDetachedFromWindow", "setAdDataJson", "adId", "rtsRj", "(Ljava/lang/String;)Lcom/paytm/ads/PaytmAdView;", "Lcom/paytm/ads/GU39Hcg;", "verificationResources", "n84TFkA9", "(Lcom/paytm/ads/GU39Hcg;)Lcom/paytm/ads/PaytmAdView;", "impressionPixelUrl", "oyaOvpOs", "Landroid/view/View$OnClickListener;", "onClick", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "LV1/MY3jR$RFQ3AA8;", "impressionType", "eLbhX59K", "(LV1/MY3jR$RFQ3AA8;)V", "njNibPNp", "Landroid/content/Context;", "appContext", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Lkotlin/Lazy;", "getAdVerificationResources", "()Ljava/util/ArrayList;", "adVerificationResources", "gmzPK", "Ljava/lang/String;", "getAdId$paytm_ad_sdk_release", "setAdId$paytm_ad_sdk_release", "zYD7SXW6", "getPixelUrls", "pixelUrls", "LW1/MY3jR;", "xINpNt2d", "LW1/MY3jR;", "adInstance", "LS1/MY3jR;", "fdmP9GD", "LS1/MY3jR;", "adEntity", "", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "vskcqLTQ", "Ljava/util/List;", "obstructions", "LT1/LNd998w;", "pz7TsV", "LT1/LNd998w;", "omSessionRepository", "Lkotlinx/coroutines/QLaNltKD;", "dNE3s", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "i2VlO", "MY3jR", "AAnYcst", "paytm_ad_sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PaytmAdView extends AppCompatImageView implements V1.MY3jR.InterfaceC0206MY3jR, XR9Xco {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final QLaNltKD coroutineScope;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public S1.MY3jR adEntity;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String adId;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final T1.LNd998w omSessionRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy adVerificationResources;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final List obstructions;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public W1.MY3jR adInstance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy pixelUrls;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst implements View.OnClickListener {
        public abstract void eszJ2B0a(View view);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view instanceof PaytmAdView) {
                PaytmAdView paytmAdView = (PaytmAdView) view;
                if (paytmAdView.uYRSwDm()) {
                    PaytmAdView.INSTANCE.eszJ2B0a("Ad_SDK - OnAdClickListener::onClick() - Ad with AdId:" + paytmAdView.getAdIdFromAdEntity() + " clicked");
                    paytmAdView.yxejkub();
                }
            }
            eszJ2B0a(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $json;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$json = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmAdView.this.new LNd998w(this.$json, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaytmAdView.this.rJCQt16(this.$json);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.ads.PaytmAdView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public final void eszJ2B0a(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
            try {
                iArr[VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAdView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.qLLw0g();
            }
        });
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.mTWLV();
            }
        });
        this.obstructions = new ArrayList();
        this.omSessionRepository = T1.LNd998w.eLbhX59K.eszJ2B0a();
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        bsO5Vo();
        this.appContext = context.getApplicationContext();
    }

    private final List<String> getAdClickUrls() {
        S1.XbU7b xbU7bEszJ2B0a;
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null) {
            return null;
        }
        return xbU7bEszJ2B0a.eszJ2B0a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdIdFromAdEntity() {
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR != null) {
            return mY3jR.eszJ2B0a();
        }
        return null;
    }

    private final List<String> getAdImpressionUrls() {
        S1.XbU7b xbU7bEszJ2B0a;
        List<String> listELbhX59K;
        S1.MY3jR mY3jR = this.adEntity;
        return (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null || (listELbhX59K = xbU7bEszJ2B0a.eLbhX59K()) == null) ? CollectionsKt.emptyList() : listELbhX59K;
    }

    private final ArrayList<GU39Hcg> getAdVerificationResources() {
        return (ArrayList) this.adVerificationResources.getValue();
    }

    private final Map<String, Object> getCommonMapDetails() {
        Integer numIvfTYNl;
        Integer numDUI84;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        S1.MY3jR mY3jR = this.adEntity;
        linkedHashMap.put("screen_name", String.valueOf(mY3jR != null ? mY3jR.osx7Pl0E() : null));
        S1.MY3jR mY3jR2 = this.adEntity;
        int iIntValue = -1;
        linkedHashMap.put("view_id", Integer.valueOf((mY3jR2 == null || (numDUI84 = mY3jR2.dUI84()) == null) ? -1 : numDUI84.intValue()));
        S1.MY3jR mY3jR3 = this.adEntity;
        linkedHashMap.put("banner_id", Integer.valueOf(mY3jR3 != null ? mY3jR3.zDWsfFRp() : -1));
        S1.MY3jR mY3jR4 = this.adEntity;
        linkedHashMap.put("ads_selection_id", String.valueOf(mY3jR4 != null ? mY3jR4.aXYSYCVY() : null));
        S1.MY3jR mY3jR5 = this.adEntity;
        if (mY3jR5 != null && (numIvfTYNl = mY3jR5.ivfTYNl()) != null) {
            iIntValue = numIvfTYNl.intValue();
        }
        linkedHashMap.put(SFConstants.VIEW_POSITION, Integer.valueOf(iIntValue));
        return linkedHashMap;
    }

    private final p006a2.MY3jR getPaytmAdSessionForAdView() {
        String adIdFromAdEntity = getAdIdFromAdEntity();
        if (adIdFromAdEntity != null) {
            this.omSessionRepository.zPJpxWz(adIdFromAdEntity);
        }
        return null;
    }

    private final ArrayList<String> getPixelUrls() {
        return (ArrayList) this.pixelUrls.getValue();
    }

    private final List<String> getSignalEvents() {
        S1.XbU7b xbU7bEszJ2B0a;
        List<String> listIvfTYNl;
        S1.MY3jR mY3jR = this.adEntity;
        return (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null || (listIvfTYNl = xbU7bEszJ2B0a.ivfTYNl()) == null) ? CollectionsKt.emptyList() : listIvfTYNl;
    }

    public static final ArrayList mTWLV() {
        return new ArrayList();
    }

    public static final ArrayList qLLw0g() {
        return new ArrayList();
    }

    public final void bsO5Vo() {
        VI3TfJlk lifecycle;
        a2.AAnYcst.MY3jR mY3jR = p006a2.AAnYcst.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object objEszJ2B0a = mY3jR.eszJ2B0a(context);
        if (objEszJ2B0a == null) {
            objEszJ2B0a = getContext();
        }
        RkdvoZ rkdvoZ = objEszJ2B0a instanceof RkdvoZ ? (RkdvoZ) objEszJ2B0a : null;
        if (rkdvoZ == null || (lifecycle = rkdvoZ.getLifecycle()) == null) {
            return;
        }
        lifecycle.eszJ2B0a(this);
    }

    @Override // V1.MY3jR.InterfaceC0206MY3jR
    public void eLbhX59K(V1.MY3jR.RFQ3AA8 impressionType) {
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        uTIfLNK0();
    }

    /* JADX INFO: renamed from: getAdId$paytm_ad_sdk_release, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    public final void jAM6dcNA() {
        try {
            if (getAdImpressionUrls().isEmpty()) {
                INSTANCE.eszJ2B0a("Ad_SDK - sendPixelImpression() :: Pixel Impression URL is missing/empty. adId: " + getAdIdFromAdEntity());
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (getSignalEvents().contains("impression_pixel_fired")) {
                linkedHashMap.putAll(getCommonMapDetails());
                linkedHashMap.put("event_action", "impression_pixel_fired");
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            X1.MY3jR mY3jR = new X1.MY3jR(context);
            List<String> adImpressionUrls = getAdImpressionUrls();
            String adIdFromAdEntity = getAdIdFromAdEntity();
            if (adIdFromAdEntity == null) {
                adIdFromAdEntity = "";
            }
            mY3jR.aXYSYCVY(adImpressionUrls, adIdFromAdEntity, linkedHashMap);
        } catch (Exception e10) {
            INSTANCE.aXYSYCVY("Ad_SDK - Error at createSession.sendPixelImpression() Ad_id: " + getAdIdFromAdEntity() + " error: " + e10.getMessage());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getAdIdFromAdEntity() != null) {
            q1ORKN();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YcaGN.osx7Pl0E(this.coroutineScope, null, 1, null);
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (RFQ3AA8.eszJ2B0a[event.ordinal()] == 1) {
            this.omSessionRepository.osx7Pl0E(this.appContext);
            source.getLifecycle().zDWsfFRp(this);
        }
    }

    public final void q1ORKN() {
        String adIdFromAdEntity = getAdIdFromAdEntity();
        if (adIdFromAdEntity == null) {
            adIdFromAdEntity = "";
        }
        String str = adIdFromAdEntity;
        List<String> adImpressionUrls = getAdImpressionUrls();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(adImpressionUrls, 10));
        Iterator<T> it2 = adImpressionUrls.iterator();
        while (it2.hasNext()) {
            arrayList.add((String) it2.next());
        }
        this.adInstance = new W1.MY3jR(str, arrayList, this, V1.MY3jR.RFQ3AA8.BANNER, new WeakReference(this), this.adEntity);
        V1.MY3jR.AAnYcst aAnYcst = V1.MY3jR.aXYSYCVY;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        V1.MY3jR mY3jREszJ2B0a = aAnYcst.eszJ2B0a(context);
        W1.MY3jR mY3jR = this.adInstance;
        Intrinsics.checkNotNull(mY3jR);
        mY3jREszJ2B0a.eLbhX59K(mY3jR);
    }

    public final void rJCQt16(String json) {
        try {
            AdData adData = (AdData) new Gson().fromJson(json, AdData.class);
            Intrinsics.checkNotNull(adData);
            this.adEntity = S1.AAnYcst.aXYSYCVY(adData);
            Companion companion = INSTANCE;
            companion.eszJ2B0a("Ad_SDK - setAdDataJson() received json: " + json);
            companion.eszJ2B0a("Ad_SDK - AdEntity: " + this.adEntity);
            if (getAdIdFromAdEntity() != null) {
                q1ORKN();
            }
        } catch (Exception e10) {
            INSTANCE.aXYSYCVY("Ad_SDK - Error in parsing json data: " + e10.getMessage());
        }
    }

    public final void setAdDataJson(String json) {
        Lx1jI.zDWsfFRp(this.coroutineScope, null, null, new LNd998w(json, null), 3, null);
    }

    public final void setAdId$paytm_ad_sdk_release(String str) {
        this.adId = str;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClick) throws Exception {
        if (onClick != null && (onClick instanceof AAnYcst)) {
            super.setOnClickListener(onClick);
        } else if (onClick != null) {
            throw new Exception("Ad_SDK - Please implement OnAdClickListener class instead of OnClickListener interface");
        }
    }

    public final void uTIfLNK0() {
        if (uYRSwDm()) {
            jAM6dcNA();
        }
    }

    public final boolean uYRSwDm() {
        S1.XbU7b xbU7bEszJ2B0a;
        S1.LNd998w lNd998wAXYSYCVY;
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null || (lNd998wAXYSYCVY = xbU7bEszJ2B0a.aXYSYCVY()) == null) {
            return false;
        }
        return lNd998wAXYSYCVY.aXYSYCVY();
    }

    public final void yxejkub() {
        INSTANCE.eszJ2B0a("Ad_SDK - onAdClick() View with adId: " + getAdIdFromAdEntity() + " clicked");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (getSignalEvents().contains("click_pixel_fired")) {
            linkedHashMap.putAll(getCommonMapDetails());
            linkedHashMap.put("event_action", "click_pixel_fired");
        }
        Q1.MY3jR.C0165MY3jR c0165MY3jR = Q1.MY3jR.aXYSYCVY;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Q1.MY3jR mY3jREszJ2B0a = c0165MY3jR.eszJ2B0a(context);
        String adIdFromAdEntity = getAdIdFromAdEntity();
        if (adIdFromAdEntity == null) {
            adIdFromAdEntity = "";
        }
        getPaytmAdSessionForAdView();
        mY3jREszJ2B0a.eLbhX59K(adIdFromAdEntity, null, getAdClickUrls(), linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.qLLw0g();
            }
        });
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.mTWLV();
            }
        });
        this.obstructions = new ArrayList();
        this.omSessionRepository = T1.LNd998w.eLbhX59K.eszJ2B0a();
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        bsO5Vo();
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.qLLw0g();
            }
        });
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAdView.mTWLV();
            }
        });
        this.obstructions = new ArrayList();
        this.omSessionRepository = T1.LNd998w.eLbhX59K.eszJ2B0a();
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        bsO5Vo();
        this.appContext = context.getApplicationContext();
    }

    public final PaytmAdView n84TFkA9(GU39Hcg verificationResources) {
        return this;
    }

    public final PaytmAdView oyaOvpOs(String impressionPixelUrl) {
        return this;
    }

    public final PaytmAdView rtsRj(String adId) {
        return this;
    }
}
