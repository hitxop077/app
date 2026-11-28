package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.scannerV2.fastscan.view.CameraPreviewView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentScannerV2Binding implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final FrameLayout scannerV2EmptyUiContainer;
    public final ConstraintLayout scannerV2Main;
    public final CameraPreviewView scannerV2Preview;

    public FragmentScannerV2Binding(ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, CameraPreviewView cameraPreviewView) {
        this.njNibPNp = constraintLayout;
        this.scannerV2EmptyUiContainer = frameLayout;
        this.scannerV2Main = constraintLayout2;
        this.scannerV2Preview = cameraPreviewView;
    }

    public static FragmentScannerV2Binding bind(View view) {
        int i10 = R.id.scanner_v2_empty_ui_container;
        FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = R.id.scanner_v2_preview;
            CameraPreviewView cameraPreviewView = (CameraPreviewView) AAnYcst.eszJ2B0a(view, i11);
            if (cameraPreviewView != null) {
                return new FragmentScannerV2Binding(constraintLayout, frameLayout, constraintLayout, cameraPreviewView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static FragmentScannerV2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScannerV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanner_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
