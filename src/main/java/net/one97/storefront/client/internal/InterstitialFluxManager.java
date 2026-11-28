package net.one97.storefront.client.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0013\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/client/internal/InterstitialFluxManager;", "", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "fluxActionImpl", "<init>", "(Lnet/one97/storefront/client/internal/BaseFluxAction;)V", "", p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, "()V", "stopSubscribe", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "", "Lnet/one97/paytm/eventflux/EventType;", "subEventTypes", "Ljava/util/List;", "net/one97/storefront/client/internal/InterstitialFluxManager$subscriber$1", "subscriber", "Lnet/one97/storefront/client/internal/InterstitialFluxManager$subscriber$1;", "Lkotlinx/coroutines/IDClkQ0;", "job", "Lkotlinx/coroutines/IDClkQ0;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialFluxManager {
    public static final String VERTICAL_NAME = "Storefront-BI";
    private final String TAG;
    private final BaseFluxAction fluxActionImpl;
    private IDClkQ0 job;
    private final Handler mainHandler;
    private final List<EventType> subEventTypes;
    private final InterstitialFluxManager$subscriber$1 subscriber;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.InterstitialFluxManager$subscribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"net/one97/storefront/client/internal/InterstitialFluxManager$subscribe$1", "Lnet/one97/storefront/client/internal/EventFLuxHelper$EventFluxCallbackListener;", "Lcom/paytm/eventflux/sdk/MY3jR;", GAUtil.EVENT, "", "onFilter", "(Lcom/paytm/eventflux/sdk/MY3jR;)Z", "onCollect", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements EventFLuxHelper.EventFluxCallbackListener {
        public AnonymousClass1() {
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onCollect(com.paytm.eventflux.sdk.MY3jR event) {
            LogUtils.e(InterstitialFluxManager.this.TAG, "beginSubscribe subscriber :: collect " + event);
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event != null ? event.eszJ2B0a() : null;
            if (gU39HcgEszJ2B0a instanceof p289jd.N1vNRFSd) {
                p289jd.XbU7b xbU7bEszJ2B0a = ((p289jd.N1vNRFSd) gU39HcgEszJ2B0a).eszJ2B0a();
                if (xbU7bEszJ2B0a instanceof jd.XbU7b.Lx1jI) {
                    if (InterstitialFluxManager.this.fluxActionImpl instanceof BISFluxActions) {
                        ((BISFluxActions) InterstitialFluxManager.this.fluxActionImpl).securityShieldEnabled();
                        return true;
                    }
                } else if ((xbU7bEszJ2B0a instanceof jd.XbU7b.JQAVH) && (InterstitialFluxManager.this.fluxActionImpl instanceof InterstitialFluxAction)) {
                    BaseFluxAction baseFluxAction = InterstitialFluxManager.this.fluxActionImpl;
                    Intrinsics.checkNotNull(baseFluxAction, "null cannot be cast to non-null type net.one97.storefront.client.internal.InterstitialFluxAction");
                    final InterstitialFluxAction interstitialFluxAction = (InterstitialFluxAction) baseFluxAction;
                    InterstitialFluxManager.this.mainHandler.post(new Runnable() { // from class: net.one97.storefront.client.internal.RFQ3AA8
                        @Override // java.lang.Runnable
                        public final void run() {
                            interstitialFluxAction.dismissISView();
                        }
                    });
                    return true;
                }
            }
            return false;
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onFilter(com.paytm.eventflux.sdk.MY3jR event) {
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [net.one97.storefront.client.internal.InterstitialFluxManager$subscriber$1] */
    public InterstitialFluxManager(BaseFluxAction fluxActionImpl) {
        Intrinsics.checkNotNullParameter(fluxActionImpl, "fluxActionImpl");
        this.fluxActionImpl = fluxActionImpl;
        this.TAG = InterstitialFluxManager.class.getSimpleName();
        this.subEventTypes = CollectionsKt.listOf(EventType.HOME_EVENT);
        this.subscriber = new com.paytm.eventflux.sdk.Lx1jI() { // from class: net.one97.storefront.client.internal.InterstitialFluxManager$subscriber$1
            @Override // com.paytm.eventflux.sdk.Lx1jI
            public String getSubscriberName() {
                return InterstitialFluxManager.VERTICAL_NAME;
            }
        };
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public final void stopSubscribe() {
        LogUtils.d(this.TAG, "stop Subscribe");
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
            iDClkQ0 = null;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
    }

    public final void subscribe() {
        LogUtils.d(this.TAG, "beginSubscribe");
        this.job = EventFLuxHelper.subscribe(this.subscriber, this.subEventTypes, new AnonymousClass1());
    }
}
