package S8;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"LS8/BgOcqi;", "Lsd/W7Cnq5;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LS8/I1KGSb0S;", "kycMediaChooserCallback", "lF33E", "(LS8/I1KGSb0S;)V", "njNibPNp", "LS8/I1KGSb0S;", "mKycMediaChooserCallback", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BgOcqi extends p562sd.W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public I1KGSb0S mKycMediaChooserCallback;

    public static final boolean dxmdhl6(BgOcqi bgOcqi, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        I1KGSb0S i1KGSb0S = bgOcqi.mKycMediaChooserCallback;
        if (i1KGSb0S != null) {
            i1KGSb0S.c();
        }
        return true;
    }

    public static final void wPmIc(BgOcqi bgOcqi, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(bgOcqi.requireContext(), Bv3FS.transparent));
        }
    }

    public final void lF33E(I1KGSb0S kycMediaChooserCallback) {
        Intrinsics.checkNotNullParameter(kycMediaChooserCallback, "kycMediaChooserCallback");
        this.mKycMediaChooserCallback = kycMediaChooserCallback;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        I1KGSb0S i1KGSb0S;
        if (v10 != null && v10.getId() == SFMiYa.tvOpenGallery) {
            I1KGSb0S i1KGSb0S2 = this.mKycMediaChooserCallback;
            if (i1KGSb0S2 != null) {
                i1KGSb0S2.a();
                return;
            }
            return;
        }
        if (v10 != null && v10.getId() == SFMiYa.tvOpenCamera) {
            I1KGSb0S i1KGSb0S3 = this.mKycMediaChooserCallback;
            if (i1KGSb0S3 != null) {
                i1KGSb0S3.b();
                return;
            }
            return;
        }
        if (v10 == null || v10.getId() != SFMiYa.tvCancel || (i1KGSb0S = this.mKycMediaChooserCallback) == null) {
            return;
        }
        i1KGSb0S.c();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: S8.YcaGN
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return BgOcqi.dxmdhl6(this.njNibPNp, dialogInterface, i10, keyEvent);
            }
        });
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: S8.CWlPQz9u
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BgOcqi.wPmIc(this.eszJ2B0a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(U080F.kyc_bottomsheet_open_camera, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(SFMiYa.tvOpenGallery)).setOnClickListener(this);
        ((TextView) view.findViewById(SFMiYa.tvOpenCamera)).setOnClickListener(this);
        ((TextView) view.findViewById(SFMiYa.tvCancel)).setOnClickListener(this);
    }
}
