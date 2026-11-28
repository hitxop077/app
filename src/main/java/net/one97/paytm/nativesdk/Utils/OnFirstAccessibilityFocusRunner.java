package net.one97.paytm.nativesdk.Utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J \u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/OnFirstAccessibilityFocusRunner;", "Landroid/view/View$AccessibilityDelegate;", "Ljava/lang/Runnable;", "rootView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "hasAlreadyRun", "", "init", "", "onRequestSendAccessibilityEvent", "host", "Landroid/view/ViewGroup;", "child", GAUtil.EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class OnFirstAccessibilityFocusRunner extends View.AccessibilityDelegate implements Runnable {
    public static final int $stable = 8;
    private boolean hasAlreadyRun;
    private final View rootView;

    public OnFirstAccessibilityFocusRunner(View view) {
        this.rootView = view;
        init();
    }

    private final void init() {
        View view = this.rootView;
        if (view != null) {
            view.setAccessibilityDelegate(this);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.hasAlreadyRun && event.getEventType() == 32768) {
            this.hasAlreadyRun = true;
            View view = this.rootView;
            if (view != null) {
                view.setAccessibilityDelegate(null);
            }
            run();
        }
        return super.onRequestSendAccessibilityEvent(host, child, event);
    }
}
