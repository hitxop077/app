package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.ROakya;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a extends Dialog implements androidx.lifecycle.RkdvoZ, RNKsLmd, sw8h7mi.JQAVH {
    private androidx.lifecycle.PGzD6265 _lifecycleRegistry;
    private final EY5bX onBackPressedDispatcher;
    private final sw8h7mi.HicDZW savedStateRegistryController;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Context context) {
        this(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final androidx.lifecycle.PGzD6265 aXYSYCVY() {
        androidx.lifecycle.PGzD6265 pGzD6265 = this._lifecycleRegistry;
        if (pGzD6265 != null) {
            return pGzD6265;
        }
        androidx.lifecycle.PGzD6265 pGzD6266 = new androidx.lifecycle.PGzD6265(this);
        this._lifecycleRegistry = pGzD6266;
        return pGzD6266;
    }

    public static final void eLbhX59K(Gyx10a gyx10a) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.RkdvoZ
    public androidx.lifecycle.VI3TfJlk getLifecycle() {
        return aXYSYCVY();
    }

    @Override // androidx.activity.RNKsLmd
    public final EY5bX getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @Override // sw8h7mi.JQAVH
    public sw8h7mi.W7Cnq5 getSavedStateRegistry() {
        return this.savedStateRegistryController.aXYSYCVY();
    }

    public void initializeViewTreeOwners() {
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window!!.decorView");
        ROakya.aXYSYCVY(decorView, this);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        UvR31Td.aXYSYCVY(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        sw8h7mi.SFMiYa.aXYSYCVY(decorView3, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.onBackPressedDispatcher.q1ORKN();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            EY5bX eY5bX = this.onBackPressedDispatcher;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            eY5bX.yxejkub(onBackInvokedDispatcher);
        }
        this.savedStateRegistryController.zDWsfFRp(bundle);
        aXYSYCVY().rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.savedStateRegistryController.ivfTYNl(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        aXYSYCVY().rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        aXYSYCVY().rjljd6i(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        super.setContentView(i10);
    }

    public /* synthetic */ Gyx10a(Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Context context, int i10) {
        super(context, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.savedStateRegistryController = sw8h7mi.HicDZW.eLbhX59K.aXYSYCVY(this);
        this.onBackPressedDispatcher = new EY5bX(new Runnable() { // from class: androidx.activity.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                Gyx10a.eLbhX59K(this.njNibPNp);
            }
        });
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }
}
