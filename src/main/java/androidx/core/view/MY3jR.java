package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    private static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    /* JADX INFO: renamed from: androidx.core.view.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0580MY3jR extends View.AccessibilityDelegate {
        public final MY3jR eszJ2B0a;

        public C0580MY3jR(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.eszJ2B0a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            n61oxo9k.RkdvoZ accessibilityNodeProvider = this.eszJ2B0a.getAccessibilityNodeProvider(view);
            if (accessibilityNodeProvider != null) {
                return (AccessibilityNodeProvider) accessibilityNodeProvider.ivfTYNl();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.eszJ2B0a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            n61oxo9k.LksRT6 lksRT6IqeJCB = n61oxo9k.LksRT6.iqeJCB(accessibilityNodeInfo);
            lksRT6IqeJCB.pjLCAo(B7egvu.jNLC3lHE(view));
            lksRT6IqeJCB.o2Yc6s8(B7egvu.rrOpSI(view));
            lksRT6IqeJCB.sxIF4R1(B7egvu.yxejkub(view));
            lksRT6IqeJCB.bYzRfh(B7egvu.egsKh(view));
            this.eszJ2B0a.onInitializeAccessibilityNodeInfo(view, lksRT6IqeJCB);
            lksRT6IqeJCB.osx7Pl0E(accessibilityNodeInfo.getText(), view);
            List<n61oxo9k.LksRT6.MY3jR> actionList = MY3jR.getActionList(view);
            for (int i10 = 0; i10 < actionList.size(); i10++) {
                lksRT6IqeJCB.aXYSYCVY(actionList.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.eszJ2B0a.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.eszJ2B0a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.eszJ2B0a.performAccessibilityAction(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.eszJ2B0a.sendAccessibilityEvent(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.eszJ2B0a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }

    public MY3jR() {
        this(DEFAULT_DELEGATE);
    }

    public static List<n61oxo9k.LksRT6.MY3jR> getActionList(View view) {
        List<n61oxo9k.LksRT6.MY3jR> list = (List) view.getTag(qojn7z.RFQ3AA8.tag_accessibility_actions);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final boolean aXYSYCVY(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(qojn7z.RFQ3AA8.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!eszJ2B0a(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean eszJ2B0a(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrOyaOvpOs = n61oxo9k.LksRT6.oyaOvpOs(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; clickableSpanArrOyaOvpOs != null && i10 < clickableSpanArrOyaOvpOs.length; i10++) {
                if (clickableSpan.equals(clickableSpanArrOyaOvpOs[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    public n61oxo9k.RkdvoZ getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.mOriginalDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new n61oxo9k.RkdvoZ(accessibilityNodeProvider);
        }
        return null;
    }

    public View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, lksRT6.pe41HzYS());
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
        List<n61oxo9k.LksRT6.MY3jR> actionList = getActionList(view);
        boolean zPerformAccessibilityAction = false;
        for (int i11 = 0; i11 < actionList.size(); i11++) {
            n61oxo9k.LksRT6.MY3jR mY3jR = actionList.get(i11);
            if (mY3jR.aXYSYCVY() == i10) {
                zPerformAccessibilityAction = mY3jR.zDWsfFRp(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.mOriginalDelegate.performAccessibilityAction(view, i10, bundle);
        }
        return (zPerformAccessibilityAction || i10 != qojn7z.RFQ3AA8.accessibility_action_clickable_span || bundle == null) ? zPerformAccessibilityAction : aXYSYCVY(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void sendAccessibilityEvent(View view, int i10) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, i10);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public MY3jR(View.AccessibilityDelegate accessibilityDelegate) {
        this.mOriginalDelegate = accessibilityDelegate;
        this.mBridge = new C0580MY3jR(this);
    }
}
