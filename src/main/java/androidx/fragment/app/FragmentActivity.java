package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements ypmo8tp.AAnYcst.N1vNRFSd {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final androidx.lifecycle.PGzD6265 mFragmentLifecycleRegistry;
    final JmXmcSi mFragments;
    boolean mResumed;
    boolean mStopped;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends XR9Xco implements fc6oya3h.N1vNRFSd, fc6oya3h.XbU7b, ypmo8tp.XR9Xco, ypmo8tp.H8UuVVi, VaiTyLF, androidx.activity.RNKsLmd, by9d0b1.N1vNRFSd, sw8h7mi.JQAVH, Qq2TyU2J, androidx.core.view.H8UuVVi {
        public MY3jR() {
            super(FragmentActivity.this);
        }

        @Override // androidx.core.view.H8UuVVi
        public void addMenuProvider(androidx.core.view.AliKj1I aliKj1I) {
            FragmentActivity.this.addMenuProvider(aliKj1I);
        }

        @Override // fc6oya3h.N1vNRFSd
        public void addOnConfigurationChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.addOnConfigurationChangedListener(mY3jR);
        }

        @Override // ypmo8tp.XR9Xco
        public void addOnMultiWindowModeChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(mY3jR);
        }

        @Override // ypmo8tp.H8UuVVi
        public void addOnPictureInPictureModeChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(mY3jR);
        }

        @Override // fc6oya3h.XbU7b
        public void addOnTrimMemoryListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.addOnTrimMemoryListener(mY3jR);
        }

        @Override // androidx.fragment.app.AXWzg4r
        public View eLbhX59K(int i10) {
            return FragmentActivity.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.Qq2TyU2J
        public void eszJ2B0a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // by9d0b1.N1vNRFSd
        public by9d0b1.LNd998w getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.RkdvoZ
        public androidx.lifecycle.VI3TfJlk getLifecycle() {
            return FragmentActivity.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.RNKsLmd
        public androidx.activity.EY5bX getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // sw8h7mi.JQAVH
        public sw8h7mi.W7Cnq5 getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.VaiTyLF
        public PNhZ1c getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.XR9Xco
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public FragmentActivity zPJpxWz() {
            return FragmentActivity.this;
        }

        @Override // androidx.fragment.app.XR9Xco
        public void mTWLV() {
            rJCQt16();
        }

        @Override // androidx.fragment.app.XR9Xco
        public LayoutInflater qLLw0g() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        public void rJCQt16() {
            FragmentActivity.this.invalidateMenu();
        }

        @Override // androidx.core.view.H8UuVVi
        public void removeMenuProvider(androidx.core.view.AliKj1I aliKj1I) {
            FragmentActivity.this.removeMenuProvider(aliKj1I);
        }

        @Override // fc6oya3h.N1vNRFSd
        public void removeOnConfigurationChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.removeOnConfigurationChangedListener(mY3jR);
        }

        @Override // ypmo8tp.XR9Xco
        public void removeOnMultiWindowModeChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(mY3jR);
        }

        @Override // ypmo8tp.H8UuVVi
        public void removeOnPictureInPictureModeChangedListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(mY3jR);
        }

        @Override // fc6oya3h.XbU7b
        public void removeOnTrimMemoryListener(wodoxfe.MY3jR mY3jR) {
            FragmentActivity.this.removeOnTrimMemoryListener(mY3jR);
        }

        @Override // androidx.fragment.app.XR9Xco
        public void rjljd6i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.XR9Xco
        public boolean uTIfLNK0(String str) {
            return ypmo8tp.AAnYcst.eTQUrp(FragmentActivity.this, str);
        }

        @Override // androidx.fragment.app.AXWzg4r
        public boolean zDWsfFRp() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }
    }

    public FragmentActivity() {
        this.mFragments = JmXmcSi.aXYSYCVY(new MY3jR());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.PGzD6265(this);
        this.mStopped = true;
        init();
    }

    public static boolean eeLOeo0r(FragmentManager fragmentManager, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        boolean zEeLOeo0r = false;
        for (Fragment fragment : fragmentManager.oG3PNj()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zEeLOeo0r |= eeLOeo0r(fragment.getChildFragmentManager(), aAnYcst);
                }
                CWlPQz9u cWlPQz9u = fragment.mViewLifecycleOwner;
                if (cWlPQz9u != null && cWlPQz9u.getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
                    fragment.mViewLifecycleOwner.osx7Pl0E(aAnYcst);
                    zEeLOeo0r = true;
                }
                if (fragment.mLifecycleRegistry.aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
                    fragment.mLifecycleRegistry.uYRSwDm(aAnYcst);
                    zEeLOeo0r = true;
                }
            }
        }
        return zEeLOeo0r;
    }

    private void init() {
        getSavedStateRegistry().eLbhX59K(LIFECYCLE_TAG, new sw8h7mi.W7Cnq5.AAnYcst() { // from class: androidx.fragment.app.U080F
            @Override // sw8h7mi.W7Cnq5.AAnYcst
            public final Bundle eszJ2B0a() {
                return FragmentActivity.qIyFhFZs(this.eszJ2B0a);
            }
        });
        addOnConfigurationChangedListener(new wodoxfe.MY3jR() { // from class: androidx.fragment.app.VI3TfJlk
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                this.eszJ2B0a.mFragments.uTIfLNK0();
            }
        });
        addOnNewIntentListener(new wodoxfe.MY3jR() { // from class: androidx.fragment.app.Gyx10a
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                this.eszJ2B0a.mFragments.uTIfLNK0();
            }
        });
        addOnContextAvailableListener(new yyp6zw.AAnYcst() { // from class: androidx.fragment.app.NUIvmoc
            @Override // yyp6zw.AAnYcst
            public final void onContextAvailable(Context context) {
                this.eszJ2B0a.mFragments.eszJ2B0a(null);
            }
        });
    }

    public static /* synthetic */ Bundle qIyFhFZs(FragmentActivity fragmentActivity) {
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP);
        return new Bundle();
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.uYRSwDm(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.MY3jR.aXYSYCVY(this).eszJ2B0a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.q1ORKN().dhljW(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.q1ORKN();
    }

    @Deprecated
    public androidx.loader.app.MY3jR getSupportLoaderManager() {
        return androidx.loader.app.MY3jR.aXYSYCVY(this);
    }

    public void markFragmentsCreated() {
        while (eeLOeo0r(getSupportFragmentManager(), androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.uTIfLNK0();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE);
        this.mFragments.ivfTYNl();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.osx7Pl0E();
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.zDWsfFRp(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.dUI84();
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.uTIfLNK0();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.uTIfLNK0();
        super.onResume();
        this.mResumed = true;
        this.mFragments.qLLw0g();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME);
        this.mFragments.oZ7qYn();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.uTIfLNK0();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.eLbhX59K();
        }
        this.mFragments.qLLw0g();
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_START);
        this.mFragments.rjljd6i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.uTIfLNK0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.zPJpxWz();
        this.mFragmentLifecycleRegistry.rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP);
    }

    public void setEnterSharedElementCallback(ypmo8tp.ItX6BnZf itX6BnZf) {
        ypmo8tp.AAnYcst.eImdmIyv(this, itX6BnZf);
    }

    public void setExitSharedElementCallback(ypmo8tp.ItX6BnZf itX6BnZf) {
        ypmo8tp.AAnYcst.mK94T(this, itX6BnZf);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            ypmo8tp.AAnYcst.wtGiK9b(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        ypmo8tp.AAnYcst.n84TFkA9(this);
    }

    public void supportPostponeEnterTransition() {
        ypmo8tp.AAnYcst.bsO5Vo(this);
    }

    public void supportStartPostponedEnterTransition() {
        ypmo8tp.AAnYcst.jdF33N(this);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            ypmo8tp.AAnYcst.nyeBEo(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public FragmentActivity(int i10) {
        super(i10);
        this.mFragments = JmXmcSi.aXYSYCVY(new MY3jR());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.PGzD6265(this);
        this.mStopped = true;
        init();
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // ypmo8tp.AAnYcst.N1vNRFSd
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }
}
