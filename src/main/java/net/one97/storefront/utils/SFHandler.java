package net.one97.storefront.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.ITimerListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00030\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/utils/SFHandler;", "Landroid/os/Handler;", "listener", "Lnet/one97/storefront/listeners/ITimerListener;", "delayMillis", "", "messageKey", "", "<init>", "(Lnet/one97/storefront/listeners/ITimerListener;JI)V", "timerListener", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "handleMessage", "", "msg", "Landroid/os/Message;", "startHandler", "stopHandler", "restartHandler", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFHandler extends Handler {
    public static final int $stable = 8;
    private final long delayMillis;
    private final int messageKey;
    private final WeakReference<ITimerListener> timerListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFHandler(ITimerListener listener, long j10, int i10) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.delayMillis = j10;
        this.messageKey = i10;
        this.timerListener = new WeakReference<>(listener);
        startHandler();
    }

    private final void startHandler() {
        sendEmptyMessageDelayed(this.messageKey, this.delayMillis);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ITimerListener iTimerListener = this.timerListener.get();
        Activity view = iTimerListener != null ? iTimerListener.getView() : null;
        try {
            if (msg.what != this.messageKey || view == null || view.isFinishing()) {
                this.timerListener.clear();
                stopHandler();
            } else {
                ITimerListener iTimerListener2 = this.timerListener.get();
                if (iTimerListener2 != null) {
                    iTimerListener2.onTick();
                }
                startHandler();
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        super.handleMessage(msg);
    }

    public final void restartHandler() {
        stopHandler();
        startHandler();
    }

    public final void stopHandler() {
        removeMessages(this.messageKey);
    }
}
