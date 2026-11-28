package com.paytmbank.walletnew;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EAJDrZif extends p562sd.HicDZW implements JyjRhy, View.OnLongClickListener {
    public XVd5q dNE3s;
    public S9Hj6Bxi fdmP9GD;
    public TextView gmzPK;
    public TextView njNibPNp;
    public String pz7TsV;
    public TextView vo5p9AUA;
    public String vskcqLTQ;
    public int xINpNt2d;
    public RelativeLayout zYD7SXW6;

    private void b() {
        try {
            String strEkiPo = ekiPo();
            if (TextUtils.isEmpty(strEkiPo)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", strEkiPo);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(KOcix7AQ.uam_share_payments_bank_acc_details));
            if (intentCreateChooser.resolveActivity(getActivity().getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(getActivity(), getString(KOcix7AQ.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.paytmbank.walletnew.JyjRhy
    public void a(String str, String str2) {
        if (str != null) {
            this.vo5p9AUA.setText(str);
        }
        if (str2 != null) {
            this.gmzPK.setText(str2);
        }
    }

    public void catQJwg(XVd5q xVd5q) {
        this.dNE3s = xVd5q;
    }

    @Override // com.paytmbank.walletnew.JyjRhy
    public void eTQUrp(String str) {
        if (str != null) {
            this.njNibPNp.setText(str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(UpCEL.uam_fragment_ppb_bank_detail_card, viewGroup, false);
        this.xINpNt2d = getArguments().getInt("destinationAddMoney");
        this.vskcqLTQ = getArguments().getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER);
        this.pz7TsV = getArguments().getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IN53Wicu.lyt_bank_detail);
        this.zYD7SXW6 = relativeLayout;
        relativeLayout.setDrawingCacheEnabled(true);
        this.njNibPNp = (TextView) viewInflate.findViewById(IN53Wicu.name);
        this.vo5p9AUA = (TextView) viewInflate.findViewById(IN53Wicu.acc_number);
        this.gmzPK = (TextView) viewInflate.findViewById(IN53Wicu.ifsc_code);
        this.njNibPNp.setOnLongClickListener(this);
        this.vo5p9AUA.setOnLongClickListener(this);
        this.gmzPK.setOnLongClickListener(this);
        Sg6cNNJ sg6cNNJ = new Sg6cNNJ(this, Vq0zTrP6.wtGiK9b(JYfojWs.wtGiK9b(getActivity(), getParentFragment()), PmBelf.wtGiK9b(getActivity(), getParentFragment())), this.xINpNt2d, this.vskcqLTQ);
        this.fdmP9GD = sg6cNNJ;
        sg6cNNJ.start();
        if (!TextUtils.isEmpty(this.vskcqLTQ)) {
            this.vo5p9AUA.setText(this.vskcqLTQ);
        }
        if (!TextUtils.isEmpty(this.pz7TsV)) {
            this.gmzPK.setText(this.pz7TsV);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.fdmP9GD.destroy();
        super.onDestroyView();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view.equals(this.njNibPNp)) {
            ((ClipboardManager) getActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("account", this.njNibPNp.getText().toString()));
            Toast.makeText(getActivity(), getString(KOcix7AQ.uam_name_copied_clipboard), 0).show();
        } else if (view.equals(this.vo5p9AUA)) {
            ((ClipboardManager) getActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("account", this.vo5p9AUA.getText().toString()));
            Toast.makeText(getActivity(), getString(KOcix7AQ.uam_acc_num_copied_clipboard), 0).show();
        } else if (view.equals(this.gmzPK)) {
            ((ClipboardManager) getActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("account", this.gmzPK.getText().toString()));
            Toast.makeText(getActivity(), getString(KOcix7AQ.uam_ifsc_copied_clipboard), 0).show();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 == 103 && p497q7.VX4rr.q1ORKN(iArr)) {
            b();
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), EAJDrZif.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    public final String ekiPo() {
        V1NyTkH v1NyTkH = (V1NyTkH) getArguments().getSerializable(p497q7.SFMiYa.EXTRA_ISA_DETAILS);
        StringBuilder sb2 = new StringBuilder();
        if (v1NyTkH != null) {
            boolean zIsEmpty = TextUtils.isEmpty(v1NyTkH.a());
            String str = YiyAhAFssd.BDBgNJJjENsIWnl;
            if (!zIsEmpty) {
                sb2.append(v1NyTkH.a() + str);
            }
            if (!TextUtils.isEmpty(v1NyTkH.b())) {
                sb2.append(getString(KOcix7AQ.acc_no));
                sb2.append(" ");
                sb2.append(v1NyTkH.b());
            }
            if (!TextUtils.isEmpty(v1NyTkH.d())) {
                sb2.append(str);
                sb2.append(getString(KOcix7AQ.uam_bank_ifsc_code));
                sb2.append(" ");
                sb2.append(v1NyTkH.d());
            }
        }
        return sb2.toString();
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
    }
}
