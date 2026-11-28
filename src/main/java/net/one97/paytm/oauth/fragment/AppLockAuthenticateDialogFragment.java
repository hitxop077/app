package net.one97.paytm.oauth.fragment;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.VaiTyLF;
import net.one97.paytm.oauth.view.ProgressViewButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0004J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0004J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lnet/one97/paytm/oauth/fragment/AppLockAuthenticateDialogFragment;", "Lsd/GU39Hcg;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lnet/one97/paytm/oauth/fragment/AppLockAuthenticateDialogFragment$MY3jR;", "listener", "(Lnet/one97/paytm/oauth/fragment/AppLockAuthenticateDialogFragment$MY3jR;)V", "", "applyTransparentWindowChrome", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "onStart", "initViews", "setListeners", "v", "onClick", "(Landroid/view/View;)V", "onDestroyView", "authenticateDialogListener", "Lnet/one97/paytm/oauth/fragment/AppLockAuthenticateDialogFragment$MY3jR;", "Lmg/W7Cnq5;", "binding", "Lmg/W7Cnq5;", "Companion", "AAnYcst", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLockAuthenticateDialogFragment extends p562sd.GU39Hcg implements View.OnClickListener {
    private MY3jR authenticateDialogListener;
    private p385mg.W7Cnq5 binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.AppLockAuthenticateDialogFragment$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppLockAuthenticateDialogFragment eszJ2B0a(Bundle bundle, MY3jR authenticateDialogClickListener) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(authenticateDialogClickListener, "authenticateDialogClickListener");
            AppLockAuthenticateDialogFragment appLockAuthenticateDialogFragment = new AppLockAuthenticateDialogFragment(authenticateDialogClickListener);
            appLockAuthenticateDialogFragment.setArguments(bundle);
            return appLockAuthenticateDialogFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onCancel();

        void vZ7b2();
    }

    public AppLockAuthenticateDialogFragment() {
    }

    private final void applyTransparentWindowChrome() {
        ConstraintLayout constraintLayoutAXYSYCVY;
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        p385mg.W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 == null || (constraintLayoutAXYSYCVY = w7Cnq5.getRoot()) == null) {
            return;
        }
        constraintLayoutAXYSYCVY.setClipToOutline(true);
    }

    public final void initViews() {
        ProgressViewButton progressViewButton;
        p385mg.W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 != null && (progressViewButton = w7Cnq5.zYD7SXW6) != null) {
            progressViewButton.setButtonText(getString(p261ig.NUIvmoc.lbl_unlock));
        }
        setListeners();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initViews();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnCancel;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
            MY3jR mY3jR = this.authenticateDialogListener;
            if (mY3jR != null) {
                mY3jR.onCancel();
                return;
            }
            return;
        }
        int i11 = p261ig.VI3TfJlk.btnUnlock;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            dismiss();
            MY3jR mY3jR2 = this.authenticateDialogListener;
            if (mY3jR2 != null) {
                mY3jR2.vZ7b2();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, VaiTyLF.eszJ2B0a.aXYSYCVY());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.W7Cnq5 w7Cnq5ELbhX59K = p385mg.W7Cnq5.eLbhX59K(inflater, container, false);
        this.binding = w7Cnq5ELbhX59K;
        if (w7Cnq5ELbhX59K != null) {
            return w7Cnq5ELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        applyTransparentWindowChrome();
    }

    public final void setListeners() {
        ProgressViewButton progressViewButton;
        AppCompatTextView appCompatTextView;
        p385mg.W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 != null && (appCompatTextView = w7Cnq5.gmzPK) != null) {
            appCompatTextView.setOnClickListener(this);
        }
        p385mg.W7Cnq5 w7Cnq6 = this.binding;
        if (w7Cnq6 == null || (progressViewButton = w7Cnq6.zYD7SXW6) == null) {
            return;
        }
        progressViewButton.setOnClickListener(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppLockAuthenticateDialogFragment(MY3jR listener) {
        this();
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.authenticateDialogListener = listener;
    }
}
