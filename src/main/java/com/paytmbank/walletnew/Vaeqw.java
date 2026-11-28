package com.paytmbank.walletnew;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.walletaddmoney.status.view.AddMoneyStatusActivity;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Vaeqw extends p562sd.HicDZW implements PiBgHC {
    public View bBHqyf;
    public String cOkM2;
    public View ca3iT;
    public QKCGraM dNE3s;
    public TextView fdmP9GD;
    public LinearLayout gmzPK;
    public View i2VlO;
    public IxACKa njNibPNp;
    public int pz7TsV;
    public XVd5q sRtu3PUY;
    public LottieAnimationView vo5p9AUA;
    public TextView vskcqLTQ;
    public TextView xINpNt2d;
    public double xnFvJEz;
    public boolean ytgMq;
    public EditText zYD7SXW6;
    public View zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XVd5q xVd5q = Vaeqw.this.sRtu3PUY;
            if (xVd5q != null && xVd5q.validateOnProceed() && Vaeqw.this.catQJwg()) {
                Vaeqw vaeqw = Vaeqw.this;
                vaeqw.njNibPNp.oZ7qYn(vaeqw.zYD7SXW6.getText().toString(), Vaeqw.this.sRtu3PUY.getAmount().doubleValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Vaeqw.this.zYD7SXW6.setText("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Zi6Nv.eLbhX59K(Vaeqw.this.getActivity())) {
                return;
            }
            AddMoneyListenerProvider.getAddMoneyListener().getAJRSetPasscodeIntent(Vaeqw.this.getActivity());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Vaeqw.this.njNibPNp.v();
        }
    }

    private void a() {
        this.vskcqLTQ.setText(getString(KOcix7AQ.uam_available_ppb_balance, p497q7.Lx1jI.rJf1uA1G(this.cOkM2)));
        this.bBHqyf.setOnClickListener(new MY3jR());
        this.gmzPK.setOnClickListener(new AAnYcst());
        this.fdmP9GD.setOnClickListener(new RFQ3AA8());
        this.zYD7SXW6.addTextChangedListener(new LNd998w());
        this.i2VlO.setOnClickListener(new N1vNRFSd());
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void c1pvtY(String str, String str2) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        try {
            if (this.dNE3s == null) {
                this.dNE3s = new QKCGraM(getActivity());
            }
            if (!TextUtils.isEmpty(str)) {
                this.dNE3s.zDWsfFRp(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.dNE3s.aXYSYCVY(str2);
            }
            this.dNE3s.eLbhX59K();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final boolean catQJwg() {
        String string = this.zYD7SXW6.getText().toString();
        if (string.length() == 0) {
            this.xINpNt2d.setVisibility(0);
            this.zYD7SXW6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_et_red_border));
            this.xINpNt2d.setText(KOcix7AQ.uam_error_enter_passcode);
            return false;
        }
        if (string.length() >= 4) {
            return true;
        }
        this.xINpNt2d.setVisibility(0);
        this.zYD7SXW6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_et_red_border));
        this.xINpNt2d.setText(KOcix7AQ.uam_error_enter_valid_passcode);
        return false;
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void e() {
        startActivity(AddMoneyListenerProvider.getAddMoneyListener().getAJRForgotpasswordIntent(getActivity()));
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void egsKh() {
        QKCGraM qKCGraM = this.dNE3s;
        if (qKCGraM != null) {
            qKCGraM.eszJ2B0a();
        }
    }

    public void ekiPo(XVd5q xVd5q) {
        this.sRtu3PUY = xVd5q;
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public double getAmount() {
        XVd5q xVd5q = this.sRtu3PUY;
        if (xVd5q == null) {
            return 0.0d;
        }
        double dDoubleValue = xVd5q.getAmount().doubleValue();
        this.xnFvJEz = dDoubleValue;
        return dDoubleValue;
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void k() {
        this.xINpNt2d.setVisibility(8);
        this.zYD7SXW6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_et_blue_border));
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void oZ7qYn(HashMap map) {
        Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
        PBRechargePayment pBRechargePaymentZPJpxWz = mY3jR.eszJ2B0a().zPJpxWz();
        Intent intentForAJRRechargePaymentActivity = AddMoneyListenerProvider.getAddMoneyListener().getIntentForAJRRechargePaymentActivity(getActivity());
        pBRechargePaymentZPJpxWz.setmPGParams(map);
        pBRechargePaymentZPJpxWz.setmPGUrlToHit(AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_PROCESS_TRANSACTION_URL) + "?mid=" + mY3jR.eszJ2B0a().uTIfLNK0() + "&orderId=" + mY3jR.eszJ2B0a().uYRSwDm());
        intentForAJRRechargePaymentActivity.putExtra("Recharge_Payment_info", pBRechargePaymentZPJpxWz);
        intentForAJRRechargePaymentActivity.putExtra("uam_add_money", true);
        startActivityForResult(intentForAJRRechargePaymentActivity, 1004);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1) {
            if (this.ytgMq) {
                getActivity().setResult(0);
                getActivity().finish();
                return;
            }
            return;
        }
        if (i10 == 1004) {
            String stringExtra = intent.getStringExtra("retry_allowed");
            String stringExtra2 = intent.getStringExtra("error_message");
            if (!TextUtils.isEmpty(stringExtra) && "true".equalsIgnoreCase(stringExtra)) {
                p497q7.Lx1jI.iu8f9oI(getContext(), "Error", stringExtra2);
                return;
            }
            if (this.ytgMq) {
                getActivity().setResult(-1);
                getActivity().finish();
                return;
            }
            intent.getStringExtra("extra_data");
            Intent intent2 = new Intent(getActivity(), (Class<?>) AddMoneyStatusActivity.class);
            intent2.putExtra("destinationAddMoney", this.pz7TsV);
            intent2.putExtra(AddMoneyConstants.SOURCE_TYPE, Ojk7cd.PPB.b());
            intent2.putExtra("sourceName", "Paytm Payments Bank");
            intent2.putExtra(AddMoneyConstants.SOURCE_DESC, "");
            intent2.putExtra(AddMoneyConstants.SOURCE_IMAGE, "");
            intent2.putExtra("Amount", this.xnFvJEz);
            intent2.putExtra("mid", intent.getStringExtra("merchant_id"));
            intent2.putExtra("orderId", intent.getStringExtra("order_id"));
            startActivity(intent2);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.pz7TsV = getArguments().getInt("destinationAddMoney", UEMbFFg.NO_CARD.b());
        this.xnFvJEz = getArguments().getDouble("amount");
        this.cOkM2 = getArguments().getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_BALANCE, "---");
        this.ytgMq = getArguments().getBoolean("destroy_self", false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.njNibPNp = new W5mV2ako(this, NZ3tK.eLbhX59K(getContext(), getParentFragment()), this.pz7TsV, this.xnFvJEz);
        View viewInflate = layoutInflater.inflate(UpCEL.uam_fragment_source_ppb, viewGroup, false);
        this.gmzPK = (LinearLayout) viewInflate.findViewById(IN53Wicu.llProceed);
        this.zYD7SXW6 = (EditText) viewInflate.findViewById(IN53Wicu.etPasscode);
        this.xINpNt2d = (TextView) viewInflate.findViewById(IN53Wicu.tvError);
        this.vskcqLTQ = (TextView) viewInflate.findViewById(IN53Wicu.tv_ppb_balance);
        this.vo5p9AUA = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.lavProgress);
        this.fdmP9GD = (TextView) viewInflate.findViewById(IN53Wicu.tvForgotPasscode);
        this.i2VlO = viewInflate.findViewById(IN53Wicu.setPaytmPasscodeBtn);
        this.zigsCJW = viewInflate.findViewById(IN53Wicu.noPasscodeLayout);
        this.ca3iT = viewInflate.findViewById(IN53Wicu.normalLayout);
        this.bBHqyf = viewInflate.findViewById(IN53Wicu.crossBtn);
        a();
        this.njNibPNp.start();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.njNibPNp.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (Zi6Nv.eLbhX59K(getActivity())) {
            this.ca3iT.setVisibility(0);
            this.zigsCJW.setVisibility(8);
        } else {
            this.ca3iT.setVisibility(8);
            this.zigsCJW.setVisibility(0);
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), Vaeqw.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void sMxPLer(String str) {
        this.xINpNt2d.setVisibility(0);
        this.zYD7SXW6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_et_red_border));
        this.xINpNt2d.setText(str);
    }

    @Override // com.paytmbank.walletnew.PiBgHC
    public void showSessionTimeoutAlert() {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), null, null, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Vaeqw.this.xINpNt2d.setVisibility(8);
            Vaeqw vaeqw = Vaeqw.this;
            vaeqw.zYD7SXW6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(vaeqw.getActivity(), VxC6IxVA.uam_ppb_et_blue_border));
            if (editable.length() == 0) {
                Vaeqw.this.bBHqyf.setVisibility(8);
                return;
            }
            Vaeqw.this.bBHqyf.setVisibility(0);
            if (editable.length() == 4) {
                p497q7.Lx1jI.mO2eijT(Vaeqw.this.getActivity());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
