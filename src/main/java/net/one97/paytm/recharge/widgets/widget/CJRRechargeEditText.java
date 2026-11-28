package net.one97.paytm.recharge.widgets.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p422nm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b\u001e\u0010#J#\u0010'\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010,J\u0019\u0010.\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0014H\u0014¢\u0006\u0004\b0\u00101R\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/view/ActionMode$Callback;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/KeyEvent;", "dispatchKeyEventPreIme", "(Landroid/view/KeyEvent;)Z", "Lnm/AAnYcst;", "onKeyListener", "", "setOnKeyUpDownListener", "(Lnm/AAnYcst;)V", "callback", "Landroid/view/ActionMode;", "startActionMode", "(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;", "", "type", "(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;", "performLongClick", "()Z", "", "x", "y", "(FF)Z", "mode", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "Landroid/view/Menu;", "menu", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "onDetachedFromWindow", "()V", "njNibPNp", "Z", "isContextMenuShown", "vo5p9AUA", "Landroid/view/ActionMode$Callback;", "actioModeCallback", "recharge_widgets_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeEditText extends AppCompatEditText implements ActionMode.Callback {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isContextMenuShown;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ActionMode.Callback actioModeCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRRechargeEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent event) {
        return super.dispatchKeyEventPreIme(event);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        try {
            return super.dispatchTouchEvent(event);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
        ActionMode.Callback callback = this.actioModeCallback;
        if (callback != null) {
            return callback.onActionItemClicked(mode, item);
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
        ActionMode.Callback callback = this.actioModeCallback;
        boolean zOnCreateActionMode = callback != null ? callback.onCreateActionMode(mode, menu) : false;
        if (mode != null && mode.getType() == 1 && zOnCreateActionMode) {
            this.isContextMenuShown = true;
        }
        return zOnCreateActionMode;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        if (mode != null && mode.getType() == 1) {
            this.isContextMenuShown = false;
        }
        ActionMode.Callback callback = this.actioModeCallback;
        if (callback != null) {
            callback.onDestroyActionMode(mode);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public void onDetachedFromWindow() {
        this.actioModeCallback = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
        ActionMode.Callback callback = this.actioModeCallback;
        if (callback != null) {
            return callback.onPrepareActionMode(mode, menu);
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        this.actioModeCallback = callback;
        ActionMode actionModeStartActionMode = super.startActionMode(this);
        Intrinsics.checkNotNullExpressionValue(actionModeStartActionMode, "startActionMode(...)");
        return actionModeStartActionMode;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRRechargeEditText(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean performLongClick(float x10, float y10) {
        try {
            return super.performLongClick(x10, y10);
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int type) {
        this.actioModeCallback = callback;
        ActionMode actionModeStartActionMode = super.startActionMode(this, type);
        Intrinsics.checkNotNullExpressionValue(actionModeStartActionMode, "startActionMode(...)");
        return actionModeStartActionMode;
    }

    public final void setOnKeyUpDownListener(AAnYcst onKeyListener) {
    }
}
