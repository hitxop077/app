package net.one97.paytm.dynamicModule;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import net.one97.paytm.R;
import net.one97.paytm.databinding.FragmentDynamicModuleLoaderBottomsheetBinding;
import p197gd.JQAVH;
import p197gd.N1vNRFSd;
import p197gd.VI3TfJlk;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AAnYcst extends W7Cnq5 implements RFQ3AA8.AAnYcst {
    public JQAVH fdmP9GD;
    public String gmzPK;
    public Context njNibPNp;
    public VI3TfJlk vo5p9AUA;
    public FragmentDynamicModuleLoaderBottomsheetBinding xINpNt2d;
    public String zYD7SXW6;

    private void initUI() {
        this.fdmP9GD = new JQAVH(this.njNibPNp, getActivity(), N1vNRFSd.eszJ2B0a);
        this.xINpNt2d.rvModuleLoader.setLayoutManager(new LinearLayoutManager(this.njNibPNp));
        this.xINpNt2d.rvModuleLoader.setAdapter(this.fdmP9GD);
    }

    public static AAnYcst kizXFy(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("module", str);
        bundle.putString("deeplink", str2);
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.setArguments(bundle);
        return aAnYcst;
    }

    public static AAnYcst ncaY0ovd(String str) {
        return kizXFy(str, "");
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        this.vo5p9AUA = null;
        super.dismissAllowingStateLoss();
    }

    public void eKMa02P(VI3TfJlk vI3TfJlk) {
        this.vo5p9AUA = vI3TfJlk;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.DdBottomSheetDialogTheme;
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void jHZuq(String str) {
        if (isAdded()) {
            yhZm6(str + ": onCancelled");
            this.fdmP9GD.sMxPLer(str, true, this.njNibPNp.getString(R.string.lbl_cancelled), 0);
        }
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void lOS5q(String str, RFQ3AA8.EnumC1620RFQ3AA8 enumC1620RFQ3AA8, int i10, String str2) {
        if (isAdded()) {
            yhZm6(str + ": onRequestFailed: " + enumC1620RFQ3AA8);
            this.fdmP9GD.sMxPLer(str, true, LNd998w.eszJ2B0a(this.njNibPNp, enumC1620RFQ3AA8), 0);
            if (enumC1620RFQ3AA8 != RFQ3AA8.EnumC1620RFQ3AA8.ACCESS_DENIED) {
                return;
            }
            if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.MODULE_UNAVAILABLE) {
                nZA6mbkU(enumC1620RFQ3AA8, i10, str2);
            } else {
                if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.NETWORK_ERROR || enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.SERVICE_DIED) {
                    return;
                }
                nZA6mbkU(enumC1620RFQ3AA8, i10, str2);
            }
        }
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void mMP995(String str, int i10) {
        if (isAdded()) {
            yhZm6(str + ": onDownloading: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            this.fdmP9GD.sMxPLer(str, false, this.njNibPNp.getString(R.string.lbl_downloading), i10);
        }
    }

    public final void nZA6mbkU(RFQ3AA8.EnumC1620RFQ3AA8 enumC1620RFQ3AA8, final int i10, final String str) {
        this.xINpNt2d.actionLabel.setVisibility(0);
        this.xINpNt2d.tvHeader.setVisibility(0);
        this.xINpNt2d.tvInfo.setVisibility(0);
        this.xINpNt2d.close.setVisibility(0);
        this.xINpNt2d.rvModuleLoader.setVisibility(4);
        this.xINpNt2d.tvHeading.setVisibility(4);
        if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE) {
            this.xINpNt2d.actionLabel.setText(getString(R.string.error_lbl_storage));
            this.xINpNt2d.actionLabel.setOnClickListener(new View.OnClickListener() { // from class: gd.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.oBgel(view);
                }
            });
            this.xINpNt2d.tvHeader.setText(getString(R.string.dd_no_space_error_lbl));
            this.xINpNt2d.tvInfo.setText(getString(R.string.dd_no_space_error_desc));
        } else if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.MODULE_UNAVAILABLE) {
            this.xINpNt2d.actionLabel.setText(getString(R.string.error_lbl_feedback));
            this.xINpNt2d.actionLabel.setOnClickListener(new View.OnClickListener() { // from class: gd.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.zECWbFJ(i10, str, view);
                }
            });
            this.xINpNt2d.tvHeader.setText(getString(R.string.dd_other_error_lbl));
            this.xINpNt2d.tvInfo.setText(getString(R.string.dd_other_error_desc));
        } else if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.OTHER) {
            this.xINpNt2d.actionLabel.setText(getString(R.string.error_lbl_playstore));
            this.xINpNt2d.actionLabel.setOnClickListener(new View.OnClickListener() { // from class: gd.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.tGEOvI2(view);
                }
            });
            this.xINpNt2d.tvHeader.setText(getString(R.string.dd_beta_error_lbl));
            this.xINpNt2d.tvInfo.setText(getString(R.string.dd_beta_error_message));
        } else {
            this.xINpNt2d.actionLabel.setVisibility(8);
        }
        this.xINpNt2d.close.setOnClickListener(new View.OnClickListener() { // from class: gd.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.zQo6G(view);
            }
        });
    }

    public final /* synthetic */ void oBgel(View view) {
        RFQ3AA8.jAM6dcNA().z3luKc(view.getContext());
        dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.njNibPNp = getActivity();
        initUI();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.gmzPK = getArguments().getString("module");
            this.zYD7SXW6 = getArguments().getString("deeplink");
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentDynamicModuleLoaderBottomsheetBinding fragmentDynamicModuleLoaderBottomsheetBinding = (FragmentDynamicModuleLoaderBottomsheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.fragment_dynamic_module_loader_bottomsheet, viewGroup, false);
        this.xINpNt2d = fragmentDynamicModuleLoaderBottomsheetBinding;
        return fragmentDynamicModuleLoaderBottomsheetBinding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        RFQ3AA8.jAM6dcNA().egsKh(this);
        if (RFQ3AA8.jAM6dcNA().bsO5Vo(this.gmzPK)) {
            dismiss();
            return;
        }
        RFQ3AA8.jAM6dcNA().sgXstV(this.gmzPK, getActivity());
        this.fdmP9GD.n84TFkA9();
        JQAVH jqavh = this.fdmP9GD;
        if (jqavh == null || jqavh.getItemCount() <= 1) {
            this.xINpNt2d.tvHeading.setVisibility(8);
        } else {
            this.xINpNt2d.tvHeading.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        RFQ3AA8.jAM6dcNA().aNB31q(this);
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void pRC4y(String str) {
        if (isAdded()) {
            yhZm6(str + ": onRequestSuccess: Download will start soon.");
            this.fdmP9GD.sMxPLer(str, false, this.njNibPNp.getString(R.string.msg_request_started_but_not_download), 0);
        }
    }

    public final /* synthetic */ void tGEOvI2(View view) {
        RFQ3AA8.jAM6dcNA().fk0tr(view.getContext());
        dismiss();
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void vBYu1(String str) {
        if (isAdded()) {
            yhZm6(str + ": onDownloaded");
            this.fdmP9GD.sMxPLer(str, false, this.njNibPNp.getString(R.string.lbl_installing), 100);
        }
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void wbdsoq(String str) {
        if (isAdded()) {
            yhZm6(str + ": onInstalled");
            this.fdmP9GD.sMxPLer(str, false, this.njNibPNp.getString(R.string.lbl_installed), 100);
            if (this.gmzPK.equalsIgnoreCase(str)) {
                VI3TfJlk vI3TfJlk = this.vo5p9AUA;
                if (vI3TfJlk != null) {
                    vI3TfJlk.eszJ2B0a();
                } else if (!TextUtils.isEmpty(this.zYD7SXW6)) {
                    try {
                        p745yi.MY3jR.aXYSYCVY(this.njNibPNp, this.zYD7SXW6);
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                dismiss();
            }
        }
    }

    public final /* synthetic */ void zECWbFJ(int i10, String str, View view) {
        RFQ3AA8.jAM6dcNA().f4bPf(view.getContext(), this.gmzPK, i10, str);
        dismiss();
    }

    public final /* synthetic */ void zQo6G(View view) {
        dismiss();
    }

    private void yhZm6(String str) {
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void p5ixf7A(String str) {
    }
}
