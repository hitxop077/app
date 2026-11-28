package p239ho;

import Hj.AXWzg4r;
import Mj.UpiSinglePspBankAccount;
import Zj.GU39Hcg;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.AliKj1I;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.PGzD6265;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.onboarding.profile.view.UpiProfileAccountDetailActivity;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;
import p497q7.SFMiYa;
import p539rk.W7Cnq5;
import p562sd.HicDZW;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class N1vNRFSd extends HicDZW implements View.OnClickListener, W7Cnq5.XbU7b, p177fo.LNd998w, UPICheckBalanceWrapper.UPICheckBalanceListener {
    public Dialog aunfN;
    public TextView bBHqyf;
    public boolean c7YX1WU9;
    public TextView cOkM2;
    public TextView ca3iT;
    public ImageView dNE3s;
    public String egwiL;
    public ImageView fdmP9GD;
    public TextView gmzPK;
    public boolean hPPIn;
    public TextView i2VlO;
    public String jac3rpKK;
    public AliKj1I kEFka3;
    public RecyclerView lw3QOa;
    public boolean lxTJQA;
    public p177fo.RFQ3AA8 nhkrxQ;
    public TextView njNibPNp;
    public ImageView pz7TsV;
    public p239ho.LNd998w qLTwSRg;
    public TextView sRtu3PUY;
    public boolean tEbMphw;
    public boolean unpHX;
    public TextView vo5p9AUA;
    public ImageView vskcqLTQ;
    public UPICheckBalanceHelper vzUOf;
    public RelativeLayout xINpNt2d;
    public RelativeLayout xnFvJEz;
    public String ytgMq;
    public RelativeLayout zYD7SXW6;
    public TextView zigsCJW;
    public List gzG2nSGx = new ArrayList();
    public UpiSinglePspBankAccount tsE7SX = null;
    public BroadcastReceiver rNBr2J6 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public final /* synthetic */ UpiSinglePspBankAccount njNibPNp;
        public final /* synthetic */ PGzD6265 vo5p9AUA;

        public LNd998w(UpiSinglePspBankAccount upiSinglePspBankAccount, PGzD6265 pGzD6265) {
            this.njNibPNp = upiSinglePspBankAccount;
            this.vo5p9AUA = pGzD6265;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            N1vNRFSd.this.lw3QOa(this.njNibPNp);
            this.vo5p9AUA.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"action_refresh_linked_accounts".equalsIgnoreCase(intent.getAction()) || N1vNRFSd.this.nhkrxQ == null) {
                return;
            }
            N1vNRFSd.this.nhkrxQ.jdF33N();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ UpiSinglePspBankAccount njNibPNp;
        public final /* synthetic */ PGzD6265 vo5p9AUA;

        public RFQ3AA8(UpiSinglePspBankAccount upiSinglePspBankAccount, PGzD6265 pGzD6265) {
            this.njNibPNp = upiSinglePspBankAccount;
            this.vo5p9AUA = pGzD6265;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            N1vNRFSd.this.nhkrxQ.rtsRj(this.njNibPNp);
            this.vo5p9AUA.dismiss();
        }
    }

    private void initView(View view) {
        this.xINpNt2d = (RelativeLayout) view.findViewById(Bv3FS.parentContainer);
        this.njNibPNp = (TextView) view.findViewById(Bv3FS.tv_vpa);
        this.vo5p9AUA = (TextView) view.findViewById(Bv3FS.tv_add_bank_account);
        this.gmzPK = (TextView) view.findViewById(Bv3FS.tv_heading);
        this.zYD7SXW6 = (RelativeLayout) view.findViewById(Bv3FS.top_banks_card);
        this.xnFvJEz = (RelativeLayout) view.findViewById(Bv3FS.link_account_header);
        this.cOkM2 = (TextView) view.findViewById(Bv3FS.tv_header_add_bank);
        this.sRtu3PUY = (TextView) view.findViewById(Bv3FS.tv_saved_cards_label);
        view.findViewById(Bv3FS.item1_ll).setOnClickListener(this);
        view.findViewById(Bv3FS.item2_ll).setOnClickListener(this);
        view.findViewById(Bv3FS.item3_ll).setOnClickListener(this);
        view.findViewById(Bv3FS.item4_ll).setOnClickListener(this);
        view.findViewById(Bv3FS.other_bank_ll).setOnClickListener(this);
        this.fdmP9GD = (ImageView) view.findViewById(Bv3FS.icon1);
        this.vskcqLTQ = (ImageView) view.findViewById(Bv3FS.icon2);
        this.pz7TsV = (ImageView) view.findViewById(Bv3FS.icon3);
        this.dNE3s = (ImageView) view.findViewById(Bv3FS.icon4);
        this.i2VlO = (TextView) view.findViewById(Bv3FS.item1_tv);
        this.zigsCJW = (TextView) view.findViewById(Bv3FS.item2_tv);
        this.ca3iT = (TextView) view.findViewById(Bv3FS.item3_tv);
        this.bBHqyf = (TextView) view.findViewById(Bv3FS.item4_tv);
        this.vo5p9AUA.setOnClickListener(this);
        this.cOkM2.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(Bv3FS.bank_account_list);
        this.lw3QOa = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        p239ho.LNd998w lNd998w = new p239ho.LNd998w(this.nhkrxQ, getActivity(), k1LND7E1());
        this.qLTwSRg = lNd998w;
        this.lw3QOa.setAdapter(lNd998w);
        if ("UpiLanding".equalsIgnoreCase(this.egwiL) || "saved_payment".equalsIgnoreCase(this.egwiL)) {
            this.lw3QOa.setNestedScrollingEnabled(false);
            this.gmzPK.setVisibility(8);
        }
    }

    public static N1vNRFSd lF33E(String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("source", str);
        bundle.putBoolean("do_show_swipe", z10);
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setArguments(bundle);
        return n1vNRFSd;
    }

    private void oXxpXY(boolean z10) {
        if (isAdded()) {
            net.one97.paytm.upi.common.util.Bv3FS.nZA6mbkU(new AAnYcst(), getChildFragmentManager(), z10);
        }
    }

    private void wPmIc() {
        if (!TextUtils.isEmpty(this.ytgMq)) {
            UpiPluginBankLAPActivity.ytgMq(this, 1001);
        } else if (getActivity() != null) {
            Toast.makeText(getActivity(), getActivity().getResources().getString(Gyx10a.upi_vpa_missing_error_message), 1).show();
        }
    }

    @Override // p177fo.LNd998w
    public void cVvgdo(String str) {
        if (getActivity() == null || !isAdded() || TextUtils.isEmpty(str)) {
            return;
        }
        this.ytgMq = str;
        this.njNibPNp.setText(String.format(getString(Gyx10a.money_transfer_upi_without_bold), str));
        if (this.tEbMphw) {
            this.njNibPNp.setVisibility(0);
            this.xnFvJEz.setVisibility(0);
            this.gmzPK.setVisibility(8);
        } else {
            this.njNibPNp.setVisibility(8);
            this.xnFvJEz.setVisibility(8);
        }
        if ("saved_payment".equalsIgnoreCase(this.egwiL)) {
            this.vo5p9AUA.setVisibility(8);
            return;
        }
        this.vo5p9AUA.setVisibility(8);
        this.xnFvJEz.setVisibility(0);
        this.sRtu3PUY.setText(getString(Gyx10a.upi_saved_bank));
    }

    @Override // p177fo.LNd998w
    public void dNE3s() {
        if (mEx3H()) {
            wPmIc();
        } else {
            zECWbFJ();
        }
    }

    @Override // p177fo.LNd998w
    public void dUI84(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str) {
        SingleBankLinkingActivity.i2VlO(this, c1889MY3jR, str, 1002);
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: dxmdhl6, reason: merged with bridge method [inline-methods] */
    public void setPresenter(p177fo.RFQ3AA8 rfq3aa8) {
        this.nhkrxQ = rfq3aa8;
    }

    @Override // p177fo.LNd998w
    public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null || n1vNRFSd.getmErrorCode() == null) {
            return;
        }
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(n1vNRFSd.getmErrorCode())) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), N1vNRFSd.class.getName(), null, "");
            return;
        }
        String alertMessage = n1vNRFSd.getAlertMessage();
        if (TextUtils.isEmpty(alertMessage)) {
            alertMessage = getString(Gyx10a.upi_error_something_went_wrong);
        }
        IMpOqqn.rjljd6i(getActivity(), "Error", alertMessage);
    }

    @Override // p177fo.LNd998w
    public void hPPIn() {
        this.xINpNt2d.setVisibility(8);
    }

    @Override // p177fo.LNd998w
    public void iAc5tE(ArrayList arrayList) {
        this.gzG2nSGx.clear();
        this.gzG2nSGx = arrayList;
        this.qLTwSRg.notifyDataSetChanged();
    }

    @Override // p177fo.LNd998w
    public void j7Fl83() {
        xKNXp(true, "");
    }

    @Override // p177fo.LNd998w
    public void jG3Kcwxd(String str) {
        if (this.c7YX1WU9 && !this.lxTJQA && "linkBank".equalsIgnoreCase(this.jac3rpKK)) {
            this.lxTJQA = true;
            wPmIc();
        }
    }

    @Override // p177fo.LNd998w
    public void jdF33N(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        String str2 = YiyAhAFssd.aHwyjK;
        xKNXp(false, str2);
        if ("88".equals(str) || "80".equals(str)) {
            Toast.makeText(getActivity(), Gyx10a.upi_delete_default_bank, 1).show();
            return;
        }
        if ("1006".equals(str)) {
            ZTkvew3.rrOpSI();
            zECWbFJ();
            return;
        }
        if ("102".equals(str) || "INT-1199".equals(str)) {
            Toast.makeText(getActivity(), Gyx10a.upi_delete_default_bank_vpa, 1).show();
            return;
        }
        if ("INT-4051".equals(str)) {
            Toast.makeText(getActivity(), Gyx10a.upi_delete_error_msg, 1).show();
            return;
        }
        if (n1vNRFSd.getmErrorCode() != null) {
            str2 = n1vNRFSd.getmErrorCode();
        }
        if (TextUtils.isEmpty(str2) || !SFMiYa.NETWORK_ERROR_CODE.equals(str2)) {
            Toast.makeText(getActivity(), Gyx10a.upi_some_went_wrong, 1).show();
        } else {
            IMpOqqn.rjljd6i(getActivity(), getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
        }
    }

    public String k1LND7E1() {
        return this.egwiL;
    }

    @Override // p177fo.LNd998w
    public void lw3QOa(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intent intent = new Intent(getActivity(), (Class<?>) UpiSetMPINActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(upiSinglePspBankAccount);
        ItX6BnZf itX6BnZfEszJ2B0a = new ItX6BnZf.MY3jR(null, upiSinglePspBankAccount.getPspLinkedAccount().getVpa()).dUI84(arrayList).eszJ2B0a();
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, itX6BnZfEszJ2B0a);
        if (itX6BnZfEszJ2B0a.getBankAccountList() != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiLinkedAccountsFragment", itX6BnZfEszJ2B0a.getBankAccountList().size() + "_" + itX6BnZfEszJ2B0a.selectedBankIdx);
        } else {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiLinkedAccountsFragment", "null_" + itX6BnZfEszJ2B0a.selectedBankIdx);
        }
        startActivityForResult(intent, 10);
    }

    public final boolean mEx3H() {
        return ZTkvew3.gOqrBax(requireContext());
    }

    @Override // p177fo.LNd998w
    public void myMyVU() {
        xKNXp(true, "");
    }

    public void oBgel(boolean z10) {
        try {
            if (!z10) {
                Dialog dialog = this.aunfN;
                if (dialog == null || !dialog.isShowing()) {
                    return;
                }
                this.aunfN.dismiss();
                return;
            }
            if (this.aunfN == null) {
                this.aunfN = VVpVRy.c1pvtY(getActivity());
            }
            Dialog dialog2 = this.aunfN;
            if (dialog2 == null || dialog2.isShowing()) {
                return;
            }
            this.aunfN.show();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (getActivity() != null && i10 != 112) {
            if (i10 == 1001) {
                if (i11 == -1) {
                    this.nhkrxQ.eLbhX59K((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) intent.getSerializableExtra("account_provider"));
                } else if (this.lxTJQA) {
                    getActivity().finish();
                }
            } else if (i10 == 1002) {
                if (i11 == -1) {
                    this.nhkrxQ.jdF33N();
                    getActivity().setResult(-1);
                } else if (this.lxTJQA) {
                    getActivity().finish();
                }
            } else if (i10 == 1003) {
                if (i11 == -1) {
                    this.nhkrxQ.jdF33N();
                    if (getActivity() != null && (getActivity() instanceof UpiLandingPageActivity)) {
                        ((UpiLandingPageActivity) getActivity()).jjhZYMmG();
                    }
                }
            } else if (i10 == 10 && i11 == -1) {
                this.nhkrxQ.jdF33N();
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == Bv3FS.tv_add_bank_account || id2 == Bv3FS.tv_header_add_bank) {
            Qq2TyU2J.aXYSYCVY(getActivity(), "paytm_bhim_upi", "add_new_bank_account_clicked", "", "", "", "/bhim-upi/landing-screen", "paytm");
            Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "add_bank_acc_clicked", "", "", "", "/upi_profile", "paytm");
            if (mEx3H()) {
                wPmIc();
                return;
            } else {
                zECWbFJ();
                return;
            }
        }
        if (id2 == Bv3FS.item1_ll) {
            this.nhkrxQ.wtGiK9b(0);
            return;
        }
        if (id2 == Bv3FS.item2_ll) {
            this.nhkrxQ.wtGiK9b(1);
            return;
        }
        if (id2 == Bv3FS.item3_ll) {
            this.nhkrxQ.wtGiK9b(2);
        } else if (id2 == Bv3FS.item4_ll) {
            this.nhkrxQ.wtGiK9b(3);
        } else if (id2 == Bv3FS.other_bank_ll) {
            this.nhkrxQ.z3luKc();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.jac3rpKK = getArguments().getString("feature_type");
            this.c7YX1WU9 = getArguments().getBoolean("is_deeplink", false);
            this.egwiL = getArguments().getString("source");
            this.unpHX = getArguments().getBoolean("do_show_swipe", false);
            this.hPPIn = getArguments().getBoolean("show_favorite_banks", false);
            this.tEbMphw = getArguments().getBoolean("show_vpa", false);
        }
        aedbszp.MY3jR.aXYSYCVY(getActivity().getApplicationContext()).eLbhX59K(this.rNBr2J6, new IntentFilter("action_refresh_linked_accounts"));
        this.nhkrxQ = new p208go.AAnYcst(this, Vj.MY3jR.rjljd6i(getActivity(), Vj.MY3jR.aXYSYCVY(getActivity(), null)), Vj.MY3jR.oZ7qYn(getActivity()), Ak.MY3jR.eLbhX59K.eszJ2B0a(requireContext()), Vj.MY3jR.aXYSYCVY(getActivity(), this));
        this.vzUOf = new UPICheckBalanceHelper.MY3jR(getActivity(), this, "landing-screen", SDKConstants.GA_CHECK_BALANCE_ACTION).eLbhX59K(112).oZ7qYn(getClass().getName()).rjljd6i(getClass().getName()).osx7Pl0E(this).eszJ2B0a();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_upi_linked_banks, viewGroup, false);
        initView(viewInflate);
        if ("saved_payment".equalsIgnoreCase(this.egwiL)) {
            this.nhkrxQ.gA0EO();
            return viewInflate;
        }
        this.nhkrxQ.jdF33N();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.rNBr2J6 != null) {
            aedbszp.MY3jR.aXYSYCVY(getActivity()).osx7Pl0E(this.rNBr2J6);
            this.rNBr2J6 = null;
        }
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum) {
        if (uPICheckBalanceErrorEnum == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN) {
            oXxpXY(false);
        } else if (uPICheckBalanceErrorEnum == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES) {
            oXxpXY(true);
        } else {
            ZTkvew3.m7KrVcu(getActivity(), uPICheckBalanceErrorEnum);
        }
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onFetchBalanceSuccess(String str, String str2, String str3) {
        this.nhkrxQ.myMyVU(str, str2, str3);
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestEnd() {
        oBgel(false);
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestStart() {
        oBgel(true);
    }

    @Override // p177fo.LNd998w
    public void p7HVIC(int i10) {
        Toast.makeText(getActivity(), Gyx10a.upi_bank_delete_success, 1).show();
        this.gzG2nSGx.remove(i10);
        if (this.gzG2nSGx.size() >= 1) {
            this.nhkrxQ.jdF33N();
        } else {
            xKNXp(false, "");
            this.qLTwSRg.notifyDataSetChanged();
        }
        if (getActivity() != null && (getActivity() instanceof UpiLandingPageActivity)) {
            ((UpiLandingPageActivity) getActivity()).jjhZYMmG();
        }
        getActivity().setResult(-1);
    }

    @Override // p177fo.LNd998w
    public void pdXyh7Bq(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        PGzD6265 pGzD6265 = new PGzD6265(getActivity());
        pGzD6265.eszJ2B0a();
        pGzD6265.zDWsfFRp(getString(Gyx10a.mpin_missing_dlg_txt));
        pGzD6265.eLbhX59K(-2, getString(Gyx10a.upi_do_it_later), new RFQ3AA8(upiSinglePspBankAccount, pGzD6265));
        pGzD6265.eLbhX59K(-1, getString(Gyx10a.set_upi_pin), new LNd998w(upiSinglePspBankAccount, pGzD6265));
        pGzD6265.show();
    }

    @Override // p177fo.LNd998w
    public void rtsRj(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.vzUOf.nyeBEo(upiSinglePspBankAccount.getDerivedAccRefId());
    }

    public void tGEOvI2(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intent intent = new Intent(getActivity(), (Class<?>) UpiSetMPINActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(upiSinglePspBankAccount);
        ItX6BnZf itX6BnZfEszJ2B0a = new ItX6BnZf.MY3jR(null, upiSinglePspBankAccount.getPspLinkedAccount().getVpa()).dUI84(arrayList).eszJ2B0a();
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, itX6BnZfEszJ2B0a);
        if (itX6BnZfEszJ2B0a.getBankAccountList() != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiLinkedAccountsFragment", itX6BnZfEszJ2B0a.getBankAccountList().size() + "_" + itX6BnZfEszJ2B0a.selectedBankIdx);
        } else {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiLinkedAccountsFragment", "null_" + itX6BnZfEszJ2B0a.selectedBankIdx);
        }
        intent.putExtra("came_from_incorrect_mpin_dialog", true);
        startActivityForResult(intent, 10);
    }

    @Override // p177fo.LNd998w
    public void ueK9oLv(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Qq2TyU2J.aXYSYCVY(getActivity(), "paytm_bhim_upi", "saved_account_clicked", "", "", "", "/bhim-upi/landing-screen", "paytm");
        UpiProfileAccountDetailActivity.ytgMq(this, upiSinglePspBankAccount, this.ytgMq, 1003, "landing-screen", "bank_linking_via_lap");
    }

    @Override // p177fo.LNd998w
    public boolean vY04b() {
        return GU39Hcg.mTWLV().rtsRj().nyeBEo(getActivity());
    }

    @Override // p177fo.LNd998w
    public void xKNXp(boolean z10, String str) {
        try {
            if (this.kEFka3 == null) {
                this.kEFka3 = new AliKj1I(getActivity());
            }
            if (!z10) {
                this.kEFka3.eszJ2B0a();
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.kEFka3.aXYSYCVY(str);
            }
            this.kEFka3.eLbhX59K();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // p177fo.LNd998w
    public void yeAakhkZ(UpiSinglePspBankAccount upiSinglePspBankAccount, AXWzg4r.AAnYcst aAnYcst) {
        if (aAnYcst == AXWzg4r.AAnYcst.CREDIT) {
            if (upiSinglePspBankAccount != null) {
                Toast.makeText(getActivity(), getString(Gyx10a.upi_default_account_success, upiSinglePspBankAccount.getBank()), 1).show();
            } else {
                Toast.makeText(getActivity(), "Default bank changed", 1).show();
            }
            this.nhkrxQ.jdF33N();
            if (getActivity() == null || !(getActivity() instanceof UpiLandingPageActivity)) {
                return;
            }
            ((UpiLandingPageActivity) getActivity()).jjhZYMmG();
        }
    }

    @Override // p177fo.LNd998w
    public void zgyCN88q() {
        xKNXp(false, "");
        Toast.makeText(getActivity(), Gyx10a.upi_some_went_wrong, 1).show();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            n1vNRFSd.tGEOvI2(n1vNRFSd.tsE7SX);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            N1vNRFSd.this.vzUOf.nyeBEo(N1vNRFSd.this.tsE7SX.getDerivedAccRefId());
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
        }
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceConnected() {
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceDisconnected() {
    }

    public void zECWbFJ() {
    }
}
