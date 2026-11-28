package net.one97.paytm.phoenix.ui.camera;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.EY5bX;
import androidx.activity.ZKBAd;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.data.CameraState;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F extends p562sd.HicDZW {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public final Lazy njNibPNp;
    public Li.LNd998w vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd {
        public AAnYcst() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            U080F.this.lF33E().znIff();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a(Uri previewImageUri) {
            Intrinsics.checkNotNullParameter(previewImageUri, "previewImageUri");
            U080F u080f = new U080F(null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("preview_image_uri", previewImageUri);
            u080f.setArguments(bundle);
            return u080f;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ U080F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final void dxmdhl6(U080F u080f, View view) {
        u080f.lF33E().t6NhO2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraViewModel lF33E() {
        return (CameraViewModel) this.njNibPNp.getValue();
    }

    public static final void oXxpXY(U080F u080f, View view) {
        u080f.lF33E().bbHLTg0();
    }

    public static final CameraViewModel tGEOvI2(U080F u080f) {
        FragmentActivity fragmentActivityRequireActivity = u080f.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CameraViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(CameraViewModel.class);
    }

    public static final void wPmIc(U080F u080f, Uri uri, View view) {
        Intrinsics.checkNotNull(uri);
        u080f.oBgel(uri);
        CameraViewModel cameraViewModelLF33E = u080f.lF33E();
        CameraState cameraState = u080f.lF33E().getCameraState();
        cameraViewModelLF33E.ueK9oLv(new Fi.MY3jR((cameraState != null ? cameraState.getLensFacing() : null) == K4.MY3jR.FRONT ? Fi.N1vNRFSd.CAMERA_FRONT : Fi.N1vNRFSd.CAMERA_BACK));
        u080f.lF33E().mO2eijT();
    }

    private final void zECWbFJ() {
        EY5bX onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.rjljd6i(viewLifecycleOwner, new AAnYcst());
    }

    public final void oBgel(Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
            OutputStream outputStreamOpenOutputStream = requireContext().getContentResolver().openOutputStream(lF33E().getOutputImageUri());
            if (inputStreamOpenInputStream != null) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        try {
                            ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, outputStreamOpenOutputStream, 0, 2, null);
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(inputStreamOpenInputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, th4);
                            throw th5;
                        }
                    }
                }
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            }
        } catch (Throwable th6) {
            YcaGN.eszJ2B0a.oZ7qYn("ImagePreviewFragment", "copyStreams failed", th6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Li.LNd998w lNd998wELbhX59K = Li.LNd998w.eLbhX59K(inflater, viewGroup, false);
        this.vo5p9AUA = lNd998wELbhX59K;
        if (lNd998wELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998wELbhX59K = null;
        }
        return lNd998wELbhX59K.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        lF33E().hdY4U1I();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        final Uri uri;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        zECWbFJ();
        Bundle arguments = getArguments();
        if (arguments == null || (uri = (Uri) arguments.getParcelable("preview_image_uri")) == null) {
            uri = Uri.EMPTY;
        }
        Li.LNd998w lNd998w = this.vo5p9AUA;
        Li.LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998w = null;
        }
        lNd998w.xINpNt2d.setImageURI(uri);
        Li.LNd998w lNd998w3 = this.vo5p9AUA;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998w3 = null;
        }
        lNd998w3.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                U080F.wPmIc(this.njNibPNp, uri, view2);
            }
        });
        Li.LNd998w lNd998w4 = this.vo5p9AUA;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998w4 = null;
        }
        lNd998w4.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                U080F.dxmdhl6(this.njNibPNp, view2);
            }
        });
        Li.LNd998w lNd998w5 = this.vo5p9AUA;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lNd998w2 = lNd998w5;
        }
        lNd998w2.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                U080F.oXxpXY(this.njNibPNp, view2);
            }
        });
    }

    public U080F() {
        this.njNibPNp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.camera.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.tGEOvI2(this.njNibPNp);
            }
        });
    }
}
