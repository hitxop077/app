package Z9;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r implements Window.Callback {
    public final Rule gmzPK;
    public final Window.Callback njNibPNp;
    public final S2Bdu vo5p9AUA;

    public AXWzg4r(Window.Callback originalCallback, S2Bdu delegate, Rule rule) {
        Intrinsics.checkNotNullParameter(originalCallback, "originalCallback");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.njNibPNp = originalCallback;
        this.vo5p9AUA = delegate;
        this.gmzPK = rule;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.njNibPNp.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.njNibPNp.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.njNibPNp.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.njNibPNp.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            boolean z10 = event.getToolType(0) != 0;
            this.vo5p9AUA.eLbhX59K = z10;
            LogUtil.INSTANCE.getClass();
            if (event.getActionMasked() == 0 && !z10 && this.vo5p9AUA.aXYSYCVY()) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.gmzPK, "TouchEvent || ToolType: " + event.getToolType(0));
            }
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
        }
        return this.njNibPNp.dispatchTouchEvent(event);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.njNibPNp.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.njNibPNp.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.njNibPNp.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.njNibPNp.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.njNibPNp.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu p10) {
        Intrinsics.checkNotNullParameter(p10, "p1");
        return this.njNibPNp.onCreatePanelMenu(i10, p10);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i10) {
        return this.njNibPNp.onCreatePanelView(i10);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.njNibPNp.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem p10) {
        Intrinsics.checkNotNullParameter(p10, "p1");
        return this.njNibPNp.onMenuItemSelected(i10, p10);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i10, Menu p10) {
        Intrinsics.checkNotNullParameter(p10, "p1");
        return this.njNibPNp.onMenuOpened(i10, p10);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i10, Menu p10) {
        Intrinsics.checkNotNullParameter(p10, "p1");
        this.njNibPNp.onPanelClosed(i10, p10);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu p10) {
        Intrinsics.checkNotNullParameter(p10, "p2");
        return this.njNibPNp.onPreparePanel(i10, view, p10);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.njNibPNp.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.njNibPNp.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        this.njNibPNp.onWindowFocusChanged(z10);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.njNibPNp.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.njNibPNp.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
        return this.njNibPNp.onWindowStartingActionMode(callback, i10);
    }
}
