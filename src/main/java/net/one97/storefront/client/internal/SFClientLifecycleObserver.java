package net.one97.storefront.client.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/client/internal/SFClientLifecycleObserver;", "Landroidx/lifecycle/XR9Xco;", "Lnet/one97/storefront/client/internal/SFManagerLifeCycleListener;", "listener", "<init>", "(Lnet/one97/storefront/client/internal/SFManagerLifeCycleListener;)V", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "", "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "Lnet/one97/storefront/client/internal/SFManagerLifeCycleListener;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFClientLifecycleObserver implements androidx.lifecycle.XR9Xco {
    public static final int $stable = 8;
    private final SFManagerLifeCycleListener listener;

    public SFClientLifecycleObserver(SFManagerLifeCycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            this.listener.clearSFManagerService();
        } else if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE) {
            this.listener.onPause();
        }
    }
}
