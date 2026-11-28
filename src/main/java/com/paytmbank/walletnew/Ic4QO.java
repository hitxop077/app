package com.paytmbank.walletnew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Ic4QO extends W8ZYB {
    public Switch njNibPNp;
    public LinearLayout vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CompoundButton.OnCheckedChangeListener {
        public MY3jR() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            CJRWalletUtility.INSTANCE.setPrefRefundSetting(Ic4QO.this.getActivity(), z10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(UpCEL.wallet_fragment_add_money_refund, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.njNibPNp = (Switch) getView().findViewById(IN53Wicu.refund_toggle_button);
        this.vo5p9AUA = (LinearLayout) getView().findViewById(IN53Wicu.root_layout);
        Switch r10 = this.njNibPNp;
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        r10.setChecked(cJRWalletUtility.getPrefRefundSetting(getActivity()));
        this.njNibPNp.setClickable(false);
        this.njNibPNp.setOnCheckedChangeListener(new MY3jR());
        this.vo5p9AUA.setVisibility(8);
        try {
            VTg4Z0fL[] vTg4Z0fLArrValues = VTg4Z0fL.values();
            String walletGrade = cJRWalletUtility.getWalletGrade(getActivity().getApplicationContext());
            String strC = pJAFbdR.dSEtURMS;
            for (VTg4Z0fL vTg4Z0fL : vTg4Z0fLArrValues) {
                if (walletGrade != null && (walletGrade.equalsIgnoreCase(vTg4Z0fL.b()) || walletGrade.equalsIgnoreCase(vTg4Z0fL.c()))) {
                    strC = vTg4Z0fL.c();
                }
            }
            String[] strArrSplit = PaymentsLimitHelper.getProvider().addMoneyRefundToggleVisibility().split(",");
            if (strArrSplit != null && strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    if (str.equalsIgnoreCase(strC)) {
                        this.vo5p9AUA.setVisibility(0);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
