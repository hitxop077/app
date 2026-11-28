package p533re;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.Objects;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.design.element.SUkpKn2;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import p497q7.BgOcqi;
import p503qe.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class N1vNRFSd extends SUkpKn2 {
    public ImageView ca3iT;
    public TextView dNE3s;
    public LinearLayout fdmP9GD;
    public TextView gmzPK;
    public Button i2VlO;
    public RFQ3AA8 njNibPNp;
    public TextView pz7TsV;
    public TextView vo5p9AUA;
    public LinearLayout vskcqLTQ;
    public Handler zYD7SXW6;
    public Button zigsCJW;
    public View.OnClickListener bBHqyf = new MY3jR();
    public String xINpNt2d = "en";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (N1vNRFSd.this.njNibPNp != null) {
                N1vNRFSd.this.njNibPNp.aXYSYCVY(N1vNRFSd.this.getArguments().getString("languageCode"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (N1vNRFSd.this.njNibPNp != null) {
                N1vNRFSd.this.njNibPNp.eszJ2B0a(N1vNRFSd.this.xINpNt2d);
            }
            N1vNRFSd.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: renamed from: re.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC2218N1vNRFSd {
        LOADING,
        ERROR
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface RFQ3AA8 {
        void aXYSYCVY(String str);

        void eszJ2B0a(String str);
    }

    private void ncaY0ovd() {
        this.i2VlO.setOnClickListener(new AAnYcst());
        this.zigsCJW.setOnClickListener(this.bBHqyf);
        this.ca3iT.setOnClickListener(this.bBHqyf);
    }

    public void eKMa02P(final String str) {
        Handler handler = this.zYD7SXW6;
        if (handler != null) {
            handler.post(new Runnable() { // from class: re.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.tGEOvI2(str);
                }
            });
        }
    }

    public void kizXFy() {
        eKMa02P(getString(R.string.language_change_error_message));
    }

    public void nZA6mbkU(EnumC2218N1vNRFSd enumC2218N1vNRFSd) {
        this.fdmP9GD.setVisibility(8);
        this.vskcqLTQ.setVisibility(8);
        int iOrdinal = enumC2218N1vNRFSd.ordinal();
        if (iOrdinal == 0) {
            this.fdmP9GD.setVisibility(0);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            this.vskcqLTQ.setVisibility(0);
        }
    }

    public final boolean oBgel(Context context) {
        return context instanceof PhoenixActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zYD7SXW6 = new Handler(Looper.getMainLooper());
        View viewInflate = layoutInflater.cloneInContext(Uc.AAnYcst.zDWsfFRp(requireContext(), CJRJarvisApplication.isPaytmDarkModeEnabled() ? Uc.MY3jR.PAYTM_PRO : Uc.MY3jR.PAYTM_PRO_LIGHT)).inflate(R.layout.language_bottom_sheet, (ViewGroup) null, false);
        this.fdmP9GD = (LinearLayout) viewInflate.findViewById(R.id.loading_state_container);
        this.vskcqLTQ = (LinearLayout) viewInflate.findViewById(R.id.error_state_container);
        this.vo5p9AUA = (TextView) viewInflate.findViewById(R.id.tv_please_wait);
        this.gmzPK = (TextView) viewInflate.findViewById(R.id.tv_download_language_status);
        if (oBgel(requireContext())) {
            this.vo5p9AUA.setVisibility(8);
        }
        this.pz7TsV = (TextView) viewInflate.findViewById(R.id.tv_error_title);
        this.dNE3s = (TextView) viewInflate.findViewById(R.id.tv_error_message);
        this.i2VlO = (Button) viewInflate.findViewById(R.id.btn_try_again);
        this.zigsCJW = (Button) viewInflate.findViewById(R.id.btn_go_back);
        this.ca3iT = (ImageView) viewInflate.findViewById(R.id.error_close_button);
        yhZm6();
        ncaY0ovd();
        nZA6mbkU(EnumC2218N1vNRFSd.LOADING);
        return viewInflate;
    }

    public final /* synthetic */ void tGEOvI2(String str) {
        nZA6mbkU(EnumC2218N1vNRFSd.ERROR);
        if (str == null || str.isEmpty()) {
            return;
        }
        this.dNE3s.setText(str);
    }

    public final void yhZm6() {
        if (getArguments() == null || getArguments().getString("languageCode") == null) {
            return;
        }
        this.xINpNt2d = BgOcqi.eszJ2B0a();
        String string = getArguments().getString("languageCode");
        Objects.requireNonNull(string);
        this.gmzPK.setText(getString(R.string.language_switch_msg));
        this.vo5p9AUA.setText(getString(Bv3FS.eLbhX59K(string)));
    }

    public final /* synthetic */ void zECWbFJ(DialogInterface dialogInterface) {
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(Uc.AAnYcst.zDWsfFRp(requireContext(), CJRJarvisApplication.isPaytmDarkModeEnabled() ? Uc.MY3jR.PAYTM_PRO : Uc.MY3jR.PAYTM_PRO_LIGHT), R.drawable.language_bottom_sheet_bg));
        }
    }

    public void zQo6G(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // net.one97.paytm.design.element.SUkpKn2, com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(bundle);
        bottomSheetDialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: re.RFQ3AA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.eszJ2B0a.zECWbFJ(dialogInterface);
            }
        });
        return bottomSheetDialogOnCreateDialog;
    }

    public void awwDYus() {
    }

    public void sxFvHXY(int i10) {
    }
}
