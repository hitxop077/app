package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.UvR31Td;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ZQB7k;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.ROakya;
import ypmo8tp.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements RFQ3AA8, GMtmhHQ.MY3jR, androidx.appcompat.app.MY3jR.RFQ3AA8 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private N1vNRFSd mDelegate;
    private Resources mResources;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements yyp6zw.AAnYcst {
        public AAnYcst() {
        }

        @Override // yyp6zw.AAnYcst
        public void onContextAvailable(Context context) {
            N1vNRFSd delegate = AppCompatActivity.this.getDelegate();
            delegate.bsO5Vo();
            delegate.mK94T(AppCompatActivity.this.getSavedStateRegistry().eszJ2B0a(AppCompatActivity.DELEGATE_TAG));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements sw8h7mi.W7Cnq5.AAnYcst {
        public MY3jR() {
        }

        @Override // sw8h7mi.W7Cnq5.AAnYcst
        public Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.getDelegate().jdF33N(bundle);
            return bundle;
        }
    }

    public AppCompatActivity() {
        ziEMq();
    }

    public final boolean aVvcBYIN(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        vOPeUOp();
        getDelegate().ivfTYNl(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().rjljd6i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.dUI84()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.jAM6dcNA(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i10) {
        return (T) getDelegate().q1ORKN(i10);
    }

    public N1vNRFSd getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = N1vNRFSd.zPJpxWz(this, this);
        }
        return this.mDelegate;
    }

    @Override // androidx.appcompat.app.MY3jR.RFQ3AA8
    public androidx.appcompat.app.MY3jR.AAnYcst getDrawerToggleDelegate() {
        return getDelegate().mTWLV();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return getDelegate().rtsRj();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null && ZQB7k.eLbhX59K()) {
            this.mResources = new ZQB7k(this, super.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public ActionBar getSupportActionBar() {
        return getDelegate().n84TFkA9();
    }

    @Override // ypmo8tp.GMtmhHQ.MY3jR
    public Intent getSupportParentActivityIntent() {
        return ypmo8tp.Gyx10a.eszJ2B0a(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().sMxPLer();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().eImdmIyv(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(GMtmhHQ gMtmhHQ) {
        gMtmhHQ.zDWsfFRp(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().eTQUrp();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (aVvcBYIN(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.zPJpxWz() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().nyeBEo(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        getDelegate().wtGiK9b();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        getDelegate().gA0EO();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getDelegate().fk0tr();
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        GMtmhHQ gMtmhHQDUI84 = GMtmhHQ.dUI84(this);
        onCreateSupportNavigateUpTaskStack(gMtmhHQDUI84);
        onPrepareSupportNavigateUpTaskStack(gMtmhHQDUI84);
        gMtmhHQDUI84.sMxPLer();
        try {
            ypmo8tp.AAnYcst.oyaOvpOs(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        getDelegate().sVizei(charSequence);
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public nozcevf.AAnYcst onWindowStartingSupportActionMode(nozcevf.AAnYcst.MY3jR mY3jR) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.rtsRj()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i10) {
        vOPeUOp();
        getDelegate().d3penA(i10);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().aNB31q(toolbar);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        getDelegate().fIz14cTt(i10);
    }

    public nozcevf.AAnYcst startSupportActionMode(nozcevf.AAnYcst.MY3jR mY3jR) {
        return getDelegate().m7KrVcu(mY3jR);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().sMxPLer();
    }

    public void supportNavigateUpTo(Intent intent) {
        ypmo8tp.Gyx10a.ivfTYNl(this, intent);
    }

    public boolean supportRequestWindowFeature(int i10) {
        return getDelegate().ceTXybVl(i10);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return ypmo8tp.Gyx10a.osx7Pl0E(this, intent);
    }

    public final void vOPeUOp() {
        ROakya.aXYSYCVY(getWindow().getDecorView(), this);
        CPitRVD.aXYSYCVY(getWindow().getDecorView(), this);
        sw8h7mi.SFMiYa.aXYSYCVY(getWindow().getDecorView(), this);
        UvR31Td.aXYSYCVY(getWindow().getDecorView(), this);
    }

    public final void ziEMq() {
        getSavedStateRegistry().eLbhX59K(DELEGATE_TAG, new MY3jR());
        addOnContextAvailableListener(new AAnYcst());
    }

    public AppCompatActivity(int i10) {
        super(i10);
        ziEMq();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        vOPeUOp();
        getDelegate().f4bPf(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        vOPeUOp();
        getDelegate().myMyVU(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(p4g65ppv.JQAVH jqavh) {
    }

    public void onNightModeChanged(int i10) {
    }

    public void onPrepareSupportNavigateUpTaskStack(GMtmhHQ gMtmhHQ) {
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public void onSupportActionModeFinished(nozcevf.AAnYcst aAnYcst) {
    }

    @Override // androidx.appcompat.app.RFQ3AA8
    public void onSupportActionModeStarted(nozcevf.AAnYcst aAnYcst) {
    }

    @Deprecated
    public void setSupportProgress(int i10) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z10) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z10) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z10) {
    }
}
