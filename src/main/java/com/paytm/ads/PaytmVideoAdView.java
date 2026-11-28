package com.paytm.ads;

import R1.AdData;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.PGzD6265;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 t2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002uvB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000f2\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b \u0010\u0016J\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010,j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`-H\u0002¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0002¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u00020\u000fH\u0014¢\u0006\u0004\b1\u0010\u0011J\u000f\u00102\u001a\u00020\u000fH\u0014¢\u0006\u0004\b2\u0010\u0011J\u001f\u00107\u001a\u00020\u000f2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b9\u0010\u0016J\u0017\u0010:\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b:\u0010\u001aJ!\u0010=\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u00132\u0006\u0010<\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\u000f2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000f¢\u0006\u0004\bC\u0010\u0011R*\u0010L\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010Q\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010&\"\u0004\bP\u0010\u0016R/\u0010U\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00130,j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013`-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010/R\u001c\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR+\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020)0,j\b\u0012\u0004\u0012\u00020)`-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010/R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006w"}, d2 = {"Lcom/paytm/ads/PaytmVideoAdView;", "Lcom/google/android/exoplayer2/ui/PlayerView;", "LV1/MY3jR$MY3jR;", "Landroidx/lifecycle/XR9Xco;", "LV1/MY3jR$LNd998w;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "egsKh", "()V", "ceTXybVl", "", "json", "z3luKc", "(Ljava/lang/String;)V", "LV1/MY3jR$RFQ3AA8;", "impressionType", "f4bPf", "(LV1/MY3jR$RFQ3AA8;)V", "", "urls", "sgXstV", "(Ljava/util/List;)V", "url", "myMyVU", "", "", "getCommonMapDetails", "()Ljava/util/Map;", "getAdIdFromAdEntity", "()Ljava/lang/String;", "getAdImpressionUrls", "()Ljava/util/List;", "Lcom/paytm/ads/GU39Hcg;", "getVerificationResources", "()Lcom/paytm/ads/GU39Hcg;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAdQuartileUrls", "()Ljava/util/ArrayList;", "getSignalEvents", "onAttachedToWindow", "onDetachedFromWindow", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "setAdDataJson", "eLbhX59K", "adSessionId", "eventType", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/android/exoplayer2/MHwrO;", "player", "setPlayer", "(Lcom/google/android/exoplayer2/MHwrO;)V", "releaseVideoPlayer", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "njNibPNp", "Ljava/lang/ref/WeakReference;", "getView$paytm_ad_sdk_release", "()Ljava/lang/ref/WeakReference;", "setView$paytm_ad_sdk_release", "(Ljava/lang/ref/WeakReference;)V", SFConstants.VIEW, "vo5p9AUA", "Ljava/lang/String;", "getAdId$paytm_ad_sdk_release", "setAdId$paytm_ad_sdk_release", "adId", "gmzPK", "Lkotlin/Lazy;", "getPixelUrls", "pixelUrls", "", "zYD7SXW6", "[Ljava/lang/String;", "quartilePixelUrls", "xINpNt2d", "getAdVerificationResources", "adVerificationResources", "", "fdmP9GD", "Z", "isVideoPlayerReleased", "Lcom/google/android/exoplayer2/PGzD6265;", "vskcqLTQ", "Lcom/google/android/exoplayer2/PGzD6265;", "exoplayer", "Lb2/AAnYcst;", "pz7TsV", "Lb2/AAnYcst;", "adVideoEventHandler", "dNE3s", "Landroid/content/Context;", "appContext", "LS1/MY3jR;", "i2VlO", "LS1/MY3jR;", "adEntity", "Lkotlinx/coroutines/QLaNltKD;", "zigsCJW", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "ca3iT", "MY3jR", "AAnYcst", "paytm_ad_sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaytmVideoAdView extends PlayerView implements V1.MY3jR.InterfaceC0206MY3jR, XR9Xco, V1.MY3jR.LNd998w {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isVideoPlayerReleased;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy pixelUrls;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public S1.MY3jR adEntity;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public WeakReference view;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p036b2.AAnYcst adVideoEventHandler;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String adId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PGzD6265 exoplayer;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy adVerificationResources;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String[] quartilePixelUrls;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final QLaNltKD coroutineScope;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        FIRST(0),
        SECOND(1),
        THIRD(2),
        FOURTH(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int index;

        AAnYcst(int i10) {
            this.index = i10;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final int getIndex() {
            return this.index;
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
            return PaytmVideoAdView.this.new LNd998w(this.$json, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaytmVideoAdView.this.z3luKc(this.$json);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.ads.PaytmVideoAdView$MY3jR, reason: from kotlin metadata */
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
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
            try {
                iArr[VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[V1.MY3jR.RFQ3AA8.values().length];
            try {
                iArr2[V1.MY3jR.RFQ3AA8.VIDEO_IMPRESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[V1.MY3jR.RFQ3AA8.VIDEO_FIRST_QUARTILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[V1.MY3jR.RFQ3AA8.VIDEO_SECOND_QUARTILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[V1.MY3jR.RFQ3AA8.VIDEO_THIRD_QUARTILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[V1.MY3jR.RFQ3AA8.VIDEO_FOURTH_QUARTILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmVideoAdView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.fk0tr();
            }
        });
        String[] strArr = new String[4];
        for (int i10 = 0; i10 < 4; i10++) {
            strArr[i10] = null;
        }
        this.quartilePixelUrls = strArr;
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.jdF33N();
            }
        });
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        egsKh();
        this.appContext = context.getApplicationContext();
    }

    public static final void d3penA(PaytmVideoAdView paytmVideoAdView) {
        p036b2.AAnYcst aAnYcst;
        GU39Hcg verificationResources = paytmVideoAdView.getVerificationResources();
        if (verificationResources == null || (aAnYcst = paytmVideoAdView.adVideoEventHandler) == null) {
            return;
        }
        aAnYcst.sgXstV(paytmVideoAdView.getAdIdFromAdEntity(), paytmVideoAdView);
        aAnYcst.aNB31q(paytmVideoAdView.getSignalEvents());
        aAnYcst.ydGaB1bU(paytmVideoAdView.getCommonMapDetails());
        aAnYcst.sVizei(CollectionsKt.arrayListOf(verificationResources));
    }

    private final void egsKh() {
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

    public static final ArrayList fk0tr() {
        return new ArrayList();
    }

    private final String getAdIdFromAdEntity() {
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR != null) {
            return mY3jR.eszJ2B0a();
        }
        return null;
    }

    private final List<String> getAdImpressionUrls() {
        S1.XbU7b xbU7bEszJ2B0a;
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null) {
            return null;
        }
        return xbU7bEszJ2B0a.eLbhX59K();
    }

    private final ArrayList<String> getAdQuartileUrls() {
        S1.XbU7b xbU7bEszJ2B0a;
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null) {
            return null;
        }
        return xbU7bEszJ2B0a.zDWsfFRp();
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

    private final ArrayList<String> getPixelUrls() {
        return (ArrayList) this.pixelUrls.getValue();
    }

    private final List<String> getSignalEvents() {
        S1.XbU7b xbU7bEszJ2B0a;
        List<String> listIvfTYNl;
        S1.MY3jR mY3jR = this.adEntity;
        return (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null || (listIvfTYNl = xbU7bEszJ2B0a.ivfTYNl()) == null) ? CollectionsKt.emptyList() : listIvfTYNl;
    }

    private final GU39Hcg getVerificationResources() {
        S1.XbU7b xbU7bEszJ2B0a;
        S1.MY3jR mY3jR = this.adEntity;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null) {
            return null;
        }
        return xbU7bEszJ2B0a.osx7Pl0E();
    }

    public static final ArrayList jdF33N() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z3luKc(String json) {
        try {
            AdData adData = (AdData) new Gson().fromJson(json, AdData.class);
            Intrinsics.checkNotNull(adData);
            this.adEntity = S1.AAnYcst.aXYSYCVY(adData);
            Companion companion = INSTANCE;
            companion.eszJ2B0a("Ad_SDK - setAdDataJson() received json: " + json);
            companion.eszJ2B0a("Ad_SDK - AdEntity: " + this.adEntity);
        } catch (Exception e10) {
            INSTANCE.aXYSYCVY("Error in parsing json data: " + e10.getMessage());
        }
    }

    public final void ceTXybVl() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.paytm.ads.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                PaytmVideoAdView.d3penA(this.njNibPNp);
            }
        }, 500L);
    }

    @Override // V1.MY3jR.InterfaceC0206MY3jR
    public void eLbhX59K(V1.MY3jR.RFQ3AA8 impressionType) {
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        f4bPf(impressionType);
    }

    @Override // V1.MY3jR.LNd998w
    public void eszJ2B0a(String adSessionId, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!getSignalEvents().contains("omsdk_video") || adSessionId == null || adSessionId.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(getCommonMapDetails());
        map.put("event_label", adSessionId.toString());
        int iHashCode = eventType.hashCode();
        if (iHashCode != -919345449) {
            if (iHashCode != -303160104) {
                if (iHashCode == 1423541793 && eventType.equals("om_ad_load")) {
                    map.put("event_action", "om_ad_load");
                }
            } else if (eventType.equals(AdsSignalEventLogger.OM_SESSION_START)) {
                map.put("event_action", AdsSignalEventLogger.OM_SESSION_START);
            }
        } else if (eventType.equals("om_impression_registered")) {
            map.put("event_action", "om_impression_registered");
        }
        Z1.MY3jR.eszJ2B0a.eszJ2B0a(map);
    }

    /* JADX INFO: renamed from: getAdId$paytm_ad_sdk_release, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    public final WeakReference<View> getView$paytm_ad_sdk_release() {
        return this.view;
    }

    public final void myMyVU(String url) {
        if (url == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        X1.MY3jR mY3jR = new X1.MY3jR(context);
        List listListOf = CollectionsKt.listOf(url);
        String adIdFromAdEntity = getAdIdFromAdEntity();
        if (adIdFromAdEntity == null) {
            adIdFromAdEntity = "";
        }
        mY3jR.aXYSYCVY(listListOf, adIdFromAdEntity, new LinkedHashMap());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        INSTANCE.eszJ2B0a("Ad_SDK - onAttachedToWindow() adId: " + getAdIdFromAdEntity());
        GU39Hcg verificationResources = getVerificationResources();
        if (verificationResources == null) {
            ceTXybVl();
            return;
        }
        p036b2.AAnYcst aAnYcst = this.adVideoEventHandler;
        if (aAnYcst != null) {
            aAnYcst.sgXstV(getAdIdFromAdEntity(), this);
            aAnYcst.aNB31q(getSignalEvents());
            aAnYcst.ydGaB1bU(getCommonMapDetails());
            aAnYcst.sVizei(CollectionsKt.arrayListOf(verificationResources));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        releaseVideoPlayer();
        super.onDetachedFromWindow();
        YcaGN.osx7Pl0E(this.coroutineScope, null, 1, null);
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (RFQ3AA8.eszJ2B0a[event.ordinal()] == 1) {
            T1.LNd998w.eLbhX59K.eszJ2B0a().osx7Pl0E(this.appContext);
            source.getLifecycle().zDWsfFRp(this);
        }
    }

    public final void releaseVideoPlayer() {
        if (this.isVideoPlayerReleased) {
            return;
        }
        INSTANCE.eszJ2B0a("Ad_SDK - releaseVideoPlayer()");
        this.exoplayer = null;
        this.isVideoPlayerReleased = true;
    }

    public final void setAdDataJson(String json) {
        Lx1jI.zDWsfFRp(this.coroutineScope, null, null, new LNd998w(json, null), 3, null);
    }

    public final void setAdId$paytm_ad_sdk_release(String str) {
        this.adId = str;
    }

    @Override // com.google.android.exoplayer2.ui.PlayerView
    public void setPlayer(MHwrO player) {
        if (player instanceof PGzD6265) {
            this.exoplayer = (PGzD6265) player;
            PGzD6265 pGzD6265 = this.exoplayer;
            Intrinsics.checkNotNull(pGzD6265);
            this.adVideoEventHandler = new p036b2.AAnYcst(pGzD6265, new WeakReference(this));
            INSTANCE.eszJ2B0a("Ad_SDK - ExoPlayer instance added for Ad ID: " + getAdIdFromAdEntity());
        }
        super.setPlayer(player);
    }

    public final void setView$paytm_ad_sdk_release(WeakReference<View> weakReference) {
        this.view = weakReference;
    }

    public final void sgXstV(List urls) {
        ArrayList arrayList = new ArrayList();
        if (urls.isEmpty()) {
            return;
        }
        Iterator it2 = urls.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str != null) {
                arrayList.add(str);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (getSignalEvents().contains("impression_pixel_fired")) {
            linkedHashMap.putAll(getCommonMapDetails());
            linkedHashMap.put("event_action", "impression_pixel_fired");
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        X1.MY3jR mY3jR = new X1.MY3jR(context);
        String adIdFromAdEntity = getAdIdFromAdEntity();
        if (adIdFromAdEntity == null) {
            adIdFromAdEntity = "";
        }
        mY3jR.aXYSYCVY(arrayList, adIdFromAdEntity, linkedHashMap);
    }

    public final void f4bPf(V1.MY3jR.RFQ3AA8 impressionType) {
        int i10 = RFQ3AA8.aXYSYCVY[impressionType.ordinal()];
        String str = lkIInf.QwmYgBUzlXlKPYa;
        if (i10 == 1) {
            List<String> adImpressionUrls = getAdImpressionUrls();
            if (adImpressionUrls != null) {
                sgXstV(adImpressionUrls);
            }
            INSTANCE.eszJ2B0a("Ad_SDK Creating impression with urls:" + getAdImpressionUrls() + str + impressionType);
            return;
        }
        if (i10 == 2) {
            ArrayList<String> adQuartileUrls = getAdQuartileUrls();
            myMyVU(adQuartileUrls != null ? adQuartileUrls.get(AAnYcst.FIRST.getIndex()) : null);
            Companion companion = INSTANCE;
            ArrayList<String> adQuartileUrls2 = getAdQuartileUrls();
            companion.eszJ2B0a("Ad_SDK Creating impression with urls:" + (adQuartileUrls2 != null ? adQuartileUrls2.get(AAnYcst.FIRST.getIndex()) : null) + str + impressionType);
            return;
        }
        if (i10 == 3) {
            ArrayList<String> adQuartileUrls3 = getAdQuartileUrls();
            myMyVU(adQuartileUrls3 != null ? adQuartileUrls3.get(AAnYcst.SECOND.getIndex()) : null);
            Companion companion2 = INSTANCE;
            ArrayList<String> adQuartileUrls4 = getAdQuartileUrls();
            companion2.eszJ2B0a("Ad_SDK Creating impression with urls:" + (adQuartileUrls4 != null ? adQuartileUrls4.get(AAnYcst.SECOND.getIndex()) : null) + str + impressionType);
            return;
        }
        if (i10 == 4) {
            ArrayList<String> adQuartileUrls5 = getAdQuartileUrls();
            myMyVU(adQuartileUrls5 != null ? adQuartileUrls5.get(AAnYcst.THIRD.getIndex()) : null);
            Companion companion3 = INSTANCE;
            ArrayList<String> adQuartileUrls6 = getAdQuartileUrls();
            companion3.eszJ2B0a("Ad_SDK Creating impression with urls:" + (adQuartileUrls6 != null ? adQuartileUrls6.get(AAnYcst.THIRD.getIndex()) : null) + str + impressionType);
            return;
        }
        if (i10 != 5) {
            INSTANCE.eszJ2B0a("Ad_SDK unknown video impression type: " + impressionType);
            return;
        }
        ArrayList<String> adQuartileUrls7 = getAdQuartileUrls();
        myMyVU(adQuartileUrls7 != null ? adQuartileUrls7.get(AAnYcst.FOURTH.getIndex()) : null);
        Companion companion4 = INSTANCE;
        ArrayList<String> adQuartileUrls8 = getAdQuartileUrls();
        companion4.eszJ2B0a("Ad_SDK Creating impression with urls:" + (adQuartileUrls8 != null ? adQuartileUrls8.get(AAnYcst.FOURTH.getIndex()) : null) + str + impressionType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmVideoAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.fk0tr();
            }
        });
        String[] strArr = new String[4];
        for (int i10 = 0; i10 < 4; i10++) {
            strArr[i10] = null;
        }
        this.quartilePixelUrls = strArr;
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.jdF33N();
            }
        });
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        egsKh();
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmVideoAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pixelUrls = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.fk0tr();
            }
        });
        String[] strArr = new String[4];
        for (int i11 = 0; i11 < 4; i11++) {
            strArr[i11] = null;
        }
        this.quartilePixelUrls = strArr;
        this.adVerificationResources = LazyKt.lazy(new Function0() { // from class: com.paytm.ads.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmVideoAdView.jdF33N();
            }
        });
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        egsKh();
        this.appContext = context.getApplicationContext();
    }
}
