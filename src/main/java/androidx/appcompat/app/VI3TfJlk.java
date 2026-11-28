package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.UvR31Td;
import androidx.lifecycle.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk extends androidx.activity.Gyx10a implements RFQ3AA8 {
    private N1vNRFSd mDelegate;
    private final androidx.core.view.JmXmcSi.MY3jR mKeyDispatcher;

    public VI3TfJlk(Context context) {
        this(context, 0);
    }

    public static int getThemeResId(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(phbrmr.MY3jR.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    private void zDWsfFRp() {
        ROakya.aXYSYCVY(getWindow().getDecorView(), this);
        sw8h7mi.SFMiYa.aXYSYCVY(getWindow().getDecorView(), this);
        UvR31Td.aXYSYCVY(getWindow().getDecorView(), this);
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().ivfTYNl(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().eTQUrp();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.JmXmcSi.ivfTYNl(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        return (T) getDelegate().q1ORKN(i10);
    }

    public N1vNRFSd getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = N1vNRFSd.qLLw0g(this, this);
        }
        return this.mDelegate;
    }

    public ActionBar getSupportActionBar() {
        return getDelegate().n84TFkA9();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().sMxPLer();
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().bsO5Vo();
        super.onCreate(bundle);
        getDelegate().mK94T(bundle);
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().fk0tr();
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public nozcevf.AAnYcst onWindowStartingSupportActionMode(nozcevf.AAnYcst.MY3jR mY3jR) {
        return null;
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(int i10) {
        zDWsfFRp();
        getDelegate().d3penA(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().sVizei(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i10) {
        return getDelegate().ceTXybVl(i10);
    }

    public VI3TfJlk(Context context, int i10) {
        super(context, getThemeResId(context, i10));
        this.mKeyDispatcher = new androidx.core.view.JmXmcSi.MY3jR() { // from class: androidx.appcompat.app.U080F
            @Override // androidx.core.view.JmXmcSi.MY3jR
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.njNibPNp.superDispatchKeyEvent(keyEvent);
            }
        };
        N1vNRFSd delegate = getDelegate();
        delegate.fIz14cTt(getThemeResId(context, i10));
        delegate.mK94T(null);
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(View view) {
        zDWsfFRp();
        getDelegate().f4bPf(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        getDelegate().sVizei(getContext().getString(i10));
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        zDWsfFRp();
        getDelegate().myMyVU(view, layoutParams);
    }

    public VI3TfJlk(Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.mKeyDispatcher = new androidx.core.view.JmXmcSi.MY3jR() { // from class: androidx.appcompat.app.U080F
            @Override // androidx.core.view.JmXmcSi.MY3jR
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.njNibPNp.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public void onSupportActionModeFinished(nozcevf.AAnYcst aAnYcst) {
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public void onSupportActionModeStarted(nozcevf.AAnYcst aAnYcst) {
    }
}
