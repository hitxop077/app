package com.paytmbank.walletnew;

import Jq.nWf.npHpAFFKC;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.walletaddmoney.addmoneysource.netbanking.view.NBBanksListActivity;
import com.paytmbank.walletnew.walletaddmoney.status.view.AddMoneyStatusActivity;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AfGFIA extends p562sd.HicDZW implements SFMiYa {
    public boolean ca3iT;
    public String dNE3s;
    public LottieAnimationView fdmP9GD;
    public String gmzPK;
    public QKCGraM i2VlO;
    public int njNibPNp;
    public double pz7TsV;
    public L3Buo3 vo5p9AUA;
    public View vskcqLTQ;
    public RecyclerView xINpNt2d;
    public IvVqPzQ zYD7SXW6;
    public XVd5q zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(AfGFIA.this.getActivity(), (Class<?>) NBBanksListActivity.class);
            intent.putExtra("mid", AfGFIA.this.dNE3s);
            AfGFIA.this.startActivityForResult(intent, 1003);
        }
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public void a(String str) {
        if (isAdded()) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), str);
        }
    }

    public void ekiPo(XVd5q xVd5q) {
        this.zigsCJW = xVd5q;
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public double getAmount() {
        XVd5q xVd5q = this.zigsCJW;
        if (xVd5q == null) {
            return 0.0d;
        }
        double dDoubleValue = xVd5q.getAmount().doubleValue();
        this.pz7TsV = dDoubleValue;
        return dDoubleValue;
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public void j() {
        if (this.njNibPNp == UEMbFFg.TO_WALLET.ordinal()) {
            MkXy0K3.aXYSYCVY(getActivity(), Ac.RFQ3AA8.GTM_EVENT_CATEGORY_ADD_MONEY_WALLET, Ac.RFQ3AA8.GTM_EVENT_ACTION_VALUE_PROCEED_SECURELY, Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY_WALLET, Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_METHOD_NET_BANKING, null);
        }
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public void notifyAdapter() {
        this.zYD7SXW6.notifyDataSetChanged();
    }

    @Override // com.paytmbank.walletnew.SFMiYa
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
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.njNibPNp = getArguments().getInt("destinationAddMoney");
        this.gmzPK = getArguments().getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER);
        this.pz7TsV = getArguments().getDouble("amount");
        this.ca3iT = getArguments().getBoolean("destroy_self", false);
        this.dNE3s = getArguments().getString("mid");
        this.vo5p9AUA = new CPitRVD(this, Xad7syi.wtGiK9b(ZQB7k.wtGiK9b(getActivity(), getParentFragment()), MNBnd.wtGiK9b(getActivity(), getParentFragment())), this.njNibPNp, this.gmzPK, this.pz7TsV);
        View viewInflate = layoutInflater.inflate(UpCEL.uam_fragment_source_nb, viewGroup, false);
        this.fdmP9GD = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.lav_progress);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(IN53Wicu.rv_bank_list);
        this.xINpNt2d = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.otherBankButton);
        this.vskcqLTQ = viewFindViewById;
        viewFindViewById.setOnClickListener(new MY3jR());
        this.xINpNt2d.setLayoutManager(new LinearLayoutManager(getActivity()));
        IvVqPzQ ivVqPzQ = new IvVqPzQ(getActivity(), this.vo5p9AUA);
        this.zYD7SXW6 = ivVqPzQ;
        this.xINpNt2d.setAdapter(ivVqPzQ);
        this.vo5p9AUA.start();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.vo5p9AUA.destroy();
        super.onDestroyView();
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), AfGFIA.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
        try {
            if (this.i2VlO == null) {
                this.i2VlO = new QKCGraM(getActivity());
            }
            if (z10) {
                this.i2VlO.eLbhX59K();
            } else {
                this.i2VlO.eszJ2B0a();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public void showSessionTimeoutAlert() {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), null, null, null);
        }
    }

    @Override // com.paytmbank.walletnew.SFMiYa
    public boolean validateOnProceed() {
        XVd5q xVd5q = this.zigsCJW;
        if (xVd5q == null) {
            return false;
        }
        return xVd5q.validateOnProceed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1) {
            if (i10 == 1003) {
                this.vo5p9AUA.z3luKc(com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().bsO5Vo());
                return;
            }
            if (i10 == 1004) {
                String stringExtra = intent.getStringExtra("retry_allowed");
                String stringExtra2 = intent.getStringExtra("error_message");
                if (!TextUtils.isEmpty(stringExtra) && "true".equalsIgnoreCase(stringExtra)) {
                    p497q7.Lx1jI.iu8f9oI(getContext(), "Error", stringExtra2);
                    return;
                }
                if (this.ca3iT) {
                    getActivity().setResult(-1);
                    getActivity().finish();
                    return;
                }
                intent.getStringExtra("extra_data");
                Intent intent2 = new Intent(getActivity(), (Class<?>) AddMoneyStatusActivity.class);
                intent2.putExtra("destinationAddMoney", this.njNibPNp);
                intent2.putExtra(npHpAFFKC.JflYviyo, Ojk7cd.NET_BANKING.b());
                intent2.putExtra("sourceName", this.vo5p9AUA.w());
                intent2.putExtra(AddMoneyConstants.SOURCE_DESC, this.vo5p9AUA.e());
                intent2.putExtra(AddMoneyConstants.SOURCE_IMAGE, this.vo5p9AUA.l());
                intent2.putExtra("Amount", this.pz7TsV);
                intent2.putExtra("mid", intent.getStringExtra("merchant_id"));
                intent2.putExtra("orderId", intent.getStringExtra("order_id"));
                startActivity(intent2);
                getActivity().finish();
                return;
            }
            return;
        }
        if (this.ca3iT) {
            getActivity().setResult(0);
            getActivity().finish();
        }
    }
}
