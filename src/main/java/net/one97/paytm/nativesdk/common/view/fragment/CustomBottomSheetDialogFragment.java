package net.one97.paytm.nativesdk.common.view.fragment;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fc6oya3h.RFQ3AA8;
import java.lang.ref.WeakReference;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.widget.CustomBottomSheetDialog;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CustomBottomSheetDialogFragment extends W7Cnq5 {
    private static final String TAG = "CustomBottomSheetDialogFragment";
    private boolean isFullScreen = false;
    protected WeakReference<ProgressDialog> mProgressDialog = null;

    public final void hideLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        this.mProgressDialog.get().dismiss();
        this.mProgressDialog = null;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        return new CustomBottomSheetDialog(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.isFullScreen) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.findViewById(R.id.design_bottom_sheet).getLayoutParams().height = -1;
            }
            final View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.common.view.fragment.CustomBottomSheetDialogFragment.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) ((CoordinatorLayout.LayoutParams) ((View) view.getParent()).getLayoutParams()).getBehavior();
                        if (bottomSheetBehavior != null) {
                            bottomSheetBehavior.setPeekHeight(view.getMeasuredHeight());
                        }
                    }
                });
            }
        }
    }

    public void setFullScreen(boolean z10) {
        this.isFullScreen = z10;
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String str) {
        try {
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            uvR31TdRtsRj.ivfTYNl(this, str);
            uvR31TdRtsRj.qLLw0g();
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final void showLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing()) {
            WeakReference<ProgressDialog> weakReference2 = new WeakReference<>(DialogUtility.createProgressDialog(getContext()));
            this.mProgressDialog = weakReference2;
            try {
                weakReference2.get().setIndeterminateDrawable(RFQ3AA8.osx7Pl0E(getContext(), R.drawable.promo_custom_progress_bar));
                this.mProgressDialog.get().setMessage(getString(R.string.pg_please_wait_progress_msg));
                this.mProgressDialog.get().setCancelable(false);
                this.mProgressDialog.get().setCanceledOnTouchOutside(false);
                this.mProgressDialog.get().show();
                DialogUtility.applyProgressDialogTheme(this.mProgressDialog.get());
            } catch (IllegalArgumentException e10) {
                LogUtility.printStackTrace(TAG, e10);
            } catch (Exception unused) {
            }
        }
    }
}
