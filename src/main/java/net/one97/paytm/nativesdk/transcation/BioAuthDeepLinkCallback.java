package net.one97.paytm.nativesdk.transcation;

import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/BioAuthDeepLinkCallback;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "listener", "Lnet/one97/paytm/nativesdk/transcation/BioAuthDeepLinkCallback$BioAuthDeepLinkListener;", "mainHandler", "Landroid/os/Handler;", "registerListener", "", "unregisterListener", "notifyDeepLinkReceived", "appStatus", "hasListener", "", "BioAuthDeepLinkListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BioAuthDeepLinkCallback {
    private static final String TAG = "BioAuthDeepLinkCallback";
    private static volatile BioAuthDeepLinkListener listener;
    public static final BioAuthDeepLinkCallback INSTANCE = new BioAuthDeepLinkCallback();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/BioAuthDeepLinkCallback$BioAuthDeepLinkListener;", "", "onDeepLinkReceived", "", "appStatus", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface BioAuthDeepLinkListener {
        void onDeepLinkReceived(String appStatus);
    }

    private BioAuthDeepLinkCallback() {
    }

    public final boolean hasListener() {
        return listener != null;
    }

    public final void notifyDeepLinkReceived(final String appStatus) {
        Objects.toString(listener);
        final BioAuthDeepLinkListener bioAuthDeepLinkListener = listener;
        if (bioAuthDeepLinkListener != null) {
            mainHandler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    bioAuthDeepLinkListener.onDeepLinkReceived(appStatus);
                }
            });
        }
    }

    public final void registerListener(BioAuthDeepLinkListener listener2) {
        Intrinsics.checkNotNullParameter(listener2, "listener");
        listener = listener2;
        Objects.toString(listener2);
    }

    public final void unregisterListener(BioAuthDeepLinkListener listener2) {
        Intrinsics.checkNotNullParameter(listener2, "listener");
        if (Intrinsics.areEqual(listener, listener2)) {
            listener = null;
        }
    }
}
