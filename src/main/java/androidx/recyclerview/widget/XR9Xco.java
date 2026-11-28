package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.B7egvu;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XR9Xco extends androidx.core.view.MY3jR {
    private final MY3jR mItemDelegate;
    final RecyclerView mRecyclerView;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.core.view.MY3jR {
        private Map<View, androidx.core.view.MY3jR> mOriginalItemDelegates = new WeakHashMap();
        final XR9Xco mRecyclerViewDelegate;

        public MY3jR(XR9Xco xR9Xco) {
            this.mRecyclerViewDelegate = xR9Xco;
        }

        @Override // androidx.core.view.MY3jR
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            return mY3jR != null ? mY3jR.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.core.view.MY3jR
        public n61oxo9k.RkdvoZ getAccessibilityNodeProvider(View view) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            return mY3jR != null ? mY3jR.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        public androidx.core.view.MY3jR getAndRemoveOriginalDelegateForItem(View view) {
            return this.mOriginalItemDelegates.remove(view);
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                mY3jR.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                return;
            }
            this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, lksRT6);
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                mY3jR.onInitializeAccessibilityNodeInfo(view, lksRT6);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            }
        }

        @Override // androidx.core.view.MY3jR
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                mY3jR.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.MY3jR
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(viewGroup);
            return mY3jR != null ? mY3jR.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                if (mY3jR.performAccessibilityAction(view, i10, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            return this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i10, bundle);
        }

        public void saveOriginalDelegate(View view) {
            androidx.core.view.MY3jR mY3jRQ1ORKN = B7egvu.q1ORKN(view);
            if (mY3jRQ1ORKN == null || mY3jRQ1ORKN == this) {
                return;
            }
            this.mOriginalItemDelegates.put(view, mY3jRQ1ORKN);
        }

        @Override // androidx.core.view.MY3jR
        public void sendAccessibilityEvent(View view, int i10) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                mY3jR.sendAccessibilityEvent(view, i10);
            } else {
                super.sendAccessibilityEvent(view, i10);
            }
        }

        @Override // androidx.core.view.MY3jR
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.MY3jR mY3jR = this.mOriginalItemDelegates.get(view);
            if (mY3jR != null) {
                mY3jR.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public XR9Xco(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        androidx.core.view.MY3jR itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof MY3jR)) {
            this.mItemDelegate = new MY3jR(this);
        } else {
            this.mItemDelegate = (MY3jR) itemDelegate;
        }
    }

    public androidx.core.view.MY3jR getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // androidx.core.view.MY3jR
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.MY3jR
    public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
        super.onInitializeAccessibilityNodeInfo(view, lksRT6);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        this.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(lksRT6);
    }

    @Override // androidx.core.view.MY3jR
    public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
        if (super.performAccessibilityAction(view, i10, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        return this.mRecyclerView.getLayoutManager().performAccessibilityAction(i10, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
