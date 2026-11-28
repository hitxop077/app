package net.one97.storefront.utils;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.common.SFArtifact;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/utils/SFAppLifeCycleObserver;", "Landroidx/lifecycle/XR9Xco;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "registerPublisher", "unRegisterPublisher", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "postEvent", "(Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "", "getPublisherName", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "Ljava/lang/String;", "", "onStopCalledTimeStamp", "J", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFAppLifeCycleObserver implements androidx.lifecycle.XR9Xco, com.paytm.eventflux.sdk.JQAVH {
    public static final int $stable = 8;
    private final String TAG;
    private long onStopCalledTimeStamp;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SFAppLifeCycleObserver() {
        String simpleName = SFAppLifeCycleObserver.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
    }

    private final void postEvent(SFEventModel sfEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, EventType.STOREFRONT_EVENT, sfEventModel);
        unRegisterPublisher();
    }

    private final void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, CollectionsKt.listOf(EventType.STOREFRONT_EVENT));
    }

    private final void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_APP_LIFECYCLE_OBSERVER;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            this.onStopCalledTimeStamp = System.currentTimeMillis();
            return;
        }
        if (this.onStopCalledTimeStamp != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.onStopCalledTimeStamp;
            long gTMLong = SFArtifact.getInstance().getCommunicationListener().getGTMLong(SFGTMConstants.SF_WIDGET_RESET_TIME, 0L);
            if (gTMLong != 0 && jCurrentTimeMillis > gTMLong) {
                postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, SFConstants.SF_RESET_WIDGET_STATE, null, 46, null));
            }
            this.onStopCalledTimeStamp = 0L;
        }
        postEvent(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, SFConstants.SF_TOOLTIP_DISMISS, null, 46, null));
    }
}
