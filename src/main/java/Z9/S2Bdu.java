package Z9;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class S2Bdu extends View.AccessibilityDelegate {
    public final Rule aXYSYCVY;
    public volatile boolean eLbhX59K;
    public final Context eszJ2B0a;

    public S2Bdu(Context appContext, Rule rule) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = rule;
    }

    public final boolean aXYSYCVY() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        try {
            Object systemService = this.eszJ2B0a.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            return accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) != null && (enabledAccessibilityServiceList.isEmpty() ^ true);
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
            return false;
        }
    }

    public final boolean eLbhX59K() {
        try {
            Object systemService = this.eszJ2B0a.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
            return false;
        }
    }

    public final void eszJ2B0a(AccessibilityEvent accessibilityEvent) {
        if (eLbhX59K()) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(accessibilityEvent.getClassName());
        logUtil.getClass();
        if (this.eLbhX59K) {
            return;
        }
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        Rule rule = this.aXYSYCVY;
        CharSequence className = accessibilityEvent.getClassName();
        Ncz6mJ.xAepMXB(rule, "click | realTouch=false | class=" + ((Object) className) + " | text=" + accessibilityEvent.getText() + " ");
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (event.getEventType() == 1) {
                eszJ2B0a(event);
            }
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
        }
        return super.onRequestSendAccessibilityEvent(host, child, event);
    }
}
