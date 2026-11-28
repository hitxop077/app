package net.one97.paytm.upi.onboarding.profile.view;

import Mj.UpiSinglePspBankAccount;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.common.util.U080F;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class XbU7b extends p562sd.HicDZW implements Zn.GU39Hcg {
    public boolean dNE3s = false;
    public FrameLayout fdmP9GD;
    public TextView gmzPK;
    public String i2VlO;
    public ImageView njNibPNp;
    public Zn.W7Cnq5 pz7TsV;
    public TextView vo5p9AUA;
    public PopupWindow vskcqLTQ;
    public TextView xINpNt2d;
    public TextView zYD7SXW6;
    public UpiSinglePspBankAccount zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XbU7b.this.pz7TsV.yxejkub();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (XbU7b.this.lF33E()) {
                XbU7b.this.oXxpXY();
            } else {
                XbU7b.this.oBgel();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (XbU7b.this.getContext() != null) {
                QLaNltKD.aXYSYCVY(XbU7b.this.getContext().getApplicationContext()).eImdmIyv(SFMiYa.PREF_KEY_IS_UPI_PROFILE_TIP_CLICKED, true, true);
                XbU7b.this.oXxpXY();
                XbU7b.this.vskcqLTQ.dismiss();
            }
        }
    }

    private void showErrorDialog(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(str);
        builder.setNegativeButton(R.string.ok, new LNd998w());
        builder.show();
    }

    public static XbU7b wPmIc(UpiSinglePspBankAccount upiSinglePspBankAccount, boolean z10) {
        XbU7b xbU7b = new XbU7b();
        Bundle bundle = new Bundle();
        bundle.putSerializable("profile_vpa_info", upiSinglePspBankAccount);
        bundle.putBoolean("isToShowSelectBankBottomSheetOnLaunch", z10);
        xbU7b.setArguments(bundle);
        return xbU7b;
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: dxmdhl6, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Zn.W7Cnq5 w7Cnq5) {
        if (w7Cnq5 != null) {
            this.pz7TsV = w7Cnq5;
            w7Cnq5.start();
        }
    }

    @Override // Zn.GU39Hcg
    public void fRUMnd(String str, boolean z10, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        this.i2VlO = str;
        this.zigsCJW = upiSinglePspBankAccount;
        if (upiSinglePspBankAccount == null) {
            this.gmzPK.setVisibility(8);
        }
        try {
            ImageView imageView = this.njNibPNp;
            U080F u080f = U080F.eszJ2B0a;
            Context context = getContext();
            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
            imageView.setImageBitmap(u080f.eszJ2B0a(str2, context, gyx10a.rjljd6i(110.0f, getContext()), gyx10a.rjljd6i(110.0f, getContext()), false));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        this.vo5p9AUA.setText(str);
        if (this.zigsCJW == null) {
            this.zYD7SXW6.setVisibility(8);
        } else {
            this.zYD7SXW6.setVisibility(0);
            this.zYD7SXW6.setText(ZTkvew3.mK94T(getContext(), this.zigsCJW.getBank(), this.zigsCJW.getDerivedAccRefId(), ZTkvew3.MY3jR.BANK_ACC_NO));
        }
    }

    @Override // Zn.GU39Hcg
    public void iAHTCl() {
        Intent intent = new Intent(getActivity(), (Class<?>) UpiQrCodeActivity.class);
        intent.putExtra("vpa-data", this.pz7TsV.d3penA());
        getActivity().startActivity(intent, ypmo8tp.N1vNRFSd.aXYSYCVY(getActivity(), this.fdmP9GD, Ac.RFQ3AA8.GTM_KEY_SEND_MONEY_OPTION_QR).eLbhX59K());
    }

    public final boolean lF33E() {
        return QLaNltKD.aXYSYCVY(getContext().getApplicationContext()).qLLw0g(SFMiYa.PREF_KEY_IS_UPI_PROFILE_TIP_CLICKED, false, true);
    }

    @Override // Zn.GU39Hcg
    public void mam7B() {
        showErrorDialog(getString(net.one97.paytm.upi.Gyx10a.please_add_a_bank_account));
    }

    public final void oBgel() {
        PopupWindow popupWindow = this.vskcqLTQ;
        if (popupWindow == null || !popupWindow.isShowing()) {
            View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(net.one97.paytm.upi.SFMiYa.layout_upi_profile_tip, (ViewGroup) null);
            PopupWindow popupWindow2 = new PopupWindow(viewInflate, -2, -2);
            this.vskcqLTQ = popupWindow2;
            popupWindow2.setElevation(5.0f);
            viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_upi_tip_ok).setOnClickListener(new RFQ3AA8());
            this.vskcqLTQ.setOutsideTouchable(true);
            this.vskcqLTQ.showAsDropDown(this.zYD7SXW6);
        }
    }

    public final void oXxpXY() {
        Lx1jI.lF33E(this.i2VlO, this.zigsCJW).show(getChildFragmentManager(), "UpiSelectDefaultAccountFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_upi_profile_qr, viewGroup, false);
        this.fdmP9GD = (FrameLayout) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.fl_qr_container);
        this.njNibPNp = (ImageView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.qr_image);
        this.vo5p9AUA = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_qr_vpa);
        this.zYD7SXW6 = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_bank_account);
        this.xINpNt2d = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_primary_account);
        this.gmzPK = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_tap_enlarge);
        this.zYD7SXW6.setOnClickListener(new MY3jR());
        viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.qr_layout).setOnClickListener(new AAnYcst());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            new net.one97.paytm.upi.onboarding.profile.presenter.LNd998w(Vj.MY3jR.oZ7qYn(getActivity()), this, (UpiSinglePspBankAccount) getArguments().get("profile_vpa_info"));
            boolean z10 = getArguments().getBoolean("isToShowSelectBankBottomSheetOnLaunch");
            this.dNE3s = z10;
            if (z10) {
                this.dNE3s = false;
                oXxpXY();
            }
        }
    }
}
