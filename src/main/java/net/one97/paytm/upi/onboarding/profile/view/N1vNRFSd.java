package net.one97.paytm.upi.onboarding.profile.view;

import Mj.UpiProfileDetail;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class N1vNRFSd extends p562sd.HicDZW implements Zn.LNd998w {
    public UpiSinglePspBankAccount bBHqyf;
    public boolean ca3iT;
    public TextView dNE3s;
    public ProgressBar fdmP9GD;
    public TextView gmzPK;
    public TextView i2VlO;
    public Zn.RFQ3AA8 njNibPNp;
    public TextView pz7TsV;
    public TextView vo5p9AUA;
    public TextView vskcqLTQ;
    public LinearLayout xINpNt2d;
    public LinearLayout zYD7SXW6;
    public ProgressDialog zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            N1vNRFSd.this.njNibPNp.zDWsfFRp(UpiGTMLoader.pv6OM().wzitIAJ8());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            N1vNRFSd.this.oXxpXY();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.view.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class DialogInterfaceOnClickListenerC2058N1vNRFSd implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC2058N1vNRFSd() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            if (N1vNRFSd.this.getActivity() instanceof UpiProfileActivity) {
                N1vNRFSd.this.getActivity().setResult(-1);
                N1vNRFSd.this.getActivity().finish();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            N1vNRFSd.this.njNibPNp.aXYSYCVY(false);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements DialogInterface.OnClickListener {
        public XbU7b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    private void k1LND7E1(int i10) {
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        Zj.LNd998w.aXYSYCVY((PaytmActivity) getActivity(), new W7Cnq5(), true, true, "", "", "", "", null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oBgel() {
        UpiPluginBankLAPActivity.ytgMq(this, 103);
    }

    public static N1vNRFSd wPmIc() {
        return new N1vNRFSd();
    }

    private void yhZm6() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(getActivity());
        mY3jR.aXYSYCVY(false);
        mY3jR.ivfTYNl(Gyx10a.upi_post_deregister_msg);
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new DialogInterfaceOnClickListenerC2058N1vNRFSd());
        mY3jR.uYRSwDm();
    }

    private void zPJpxWz() {
        ProgressDialog progressDialog = this.zigsCJW;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.zigsCJW.dismiss();
    }

    private void zQo6G() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(getActivity());
        mY3jR.aXYSYCVY(true);
        mY3jR.ivfTYNl(Gyx10a.upi_deregister_msg);
        mY3jR.uTIfLNK0(Gyx10a.upi_deregister_profile);
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new RFQ3AA8());
        mY3jR.setNegativeButton(Gyx10a.cancel, new LNd998w());
        mY3jR.uYRSwDm();
    }

    @Override // Zn.LNd998w
    public void dUI84(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str) {
        SingleBankLinkingActivity.xnFvJEz(this, c1889MY3jR, str, 101, "");
    }

    public final void dxmdhl6() {
        if (getActivity() != null) {
            getActivity().invalidateOptionsMenu();
        }
    }

    @Override // Zn.LNd998w
    public void eImdmIyv() {
        UpiProfileCreateVpaActivity.kbvYIwF(this, 100, "", "");
    }

    @Override // Zn.LNd998w
    public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        this.pz7TsV.setText(Gyx10a.upi_profile_loading_error);
        this.fdmP9GD.setVisibility(8);
        this.zYD7SXW6.setVisibility(8);
        this.xINpNt2d.setVisibility(0);
        if (n1vNRFSd == null || !"401".equalsIgnoreCase(n1vNRFSd.getMessage())) {
            return;
        }
        QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), n1vNRFSd, N1vNRFSd.class.getName(), new Bundle(), "");
    }

    public final void kizXFy(UpiProfileDetail upiProfileDetail) {
        ArrayList<UpiSinglePspBankAccount> arrayList = (ArrayList) upiProfileDetail.getSinglePspInstrumentList();
        ArrayList<UpiSinglePspBankAccount> arrayList2 = new ArrayList();
        for (UpiVpaDetails upiVpaDetails : upiProfileDetail.getUpiVpaDetails()) {
            UpiSinglePspBankAccount singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(upiVpaDetails.getDefaultAccRefId());
            singlePspInstrumentByAccRefId.setQrData(upiVpaDetails.getQrData());
            arrayList2.add(singlePspInstrumentByAccRefId);
        }
        arrayList2.size();
        if (arrayList2.size() >= UpiGTMLoader.pv6OM().wzitIAJ8()) {
            this.gmzPK.setVisibility(8);
        } else {
            this.gmzPK.setVisibility(0);
        }
        dxmdhl6();
        for (UpiSinglePspBankAccount upiSinglePspBankAccount : arrayList2) {
        }
        if (!this.ca3iT || arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.ca3iT = false;
        if (this.bBHqyf == null) {
            UpiProfileAccountDetailActivity.ytgMq(this, (UpiSinglePspBankAccount) arrayList.get(arrayList.size() - 1), ((UpiSinglePspBankAccount) arrayList2.get(0)).getPspLinkedAccount().getVpa(), 102, "", "");
            return;
        }
        for (UpiSinglePspBankAccount upiSinglePspBankAccount2 : arrayList) {
            if (upiSinglePspBankAccount2.getDerivedAccRefId().equals(this.bBHqyf.getDerivedAccRefId())) {
                UpiProfileAccountDetailActivity.ytgMq(this, upiSinglePspBankAccount2, ((UpiSinglePspBankAccount) arrayList2.get(0)).getPspLinkedAccount().getVpa(), 102, "", "");
                return;
            }
        }
    }

    public boolean lF33E() {
        return Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(getContext().getApplicationContext());
    }

    public final /* synthetic */ void lambda$onCreateView$0(View view) {
        if (mEx3H()) {
            oBgel();
        } else {
            k1LND7E1(104);
        }
    }

    public boolean mEx3H() {
        return ZTkvew3.gOqrBax(requireContext());
    }

    public final void ncaY0ovd(String str) {
        ProgressDialog progressDialog = new ProgressDialog(getActivity());
        this.zigsCJW = progressDialog;
        progressDialog.setMessage(str);
        this.zigsCJW.setCancelable(false);
        this.zigsCJW.show();
    }

    @Override // Zn.LNd998w
    public void nyeBEo(String str) {
        zPJpxWz();
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(getActivity(), Gyx10a.upi_some_went_wrong, 1).show();
        } else {
            Toast.makeText(getActivity(), str, 1).show();
        }
    }

    public void oXxpXY() {
        this.njNibPNp.zPJpxWz(true);
        zECWbFJ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100) {
            if (i11 == -1) {
                oXxpXY();
                return;
            }
            return;
        }
        if (i10 == 101) {
            if (i11 == -1) {
                this.ca3iT = true;
            }
            oXxpXY();
            return;
        }
        if (i10 == 103) {
            if (i11 == -1) {
                this.njNibPNp.eLbhX59K((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) intent.getSerializableExtra("account_provider"));
                return;
            }
            return;
        }
        if (i10 != 102) {
            if (i10 == 104 && i11 == -1) {
                oBgel();
                return;
            }
            return;
        }
        if (i11 == -1) {
            if (intent != null) {
                this.ca3iT = intent.getBooleanExtra("launch_account_detail", false);
                this.bBHqyf = (UpiSinglePspBankAccount) intent.getSerializableExtra("selected_bank");
            }
            oXxpXY();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = new net.one97.paytm.upi.onboarding.profile.presenter.RFQ3AA8(Vj.MY3jR.oZ7qYn(getActivity()), Vj.MY3jR.rjljd6i(getActivity(), Vj.MY3jR.aXYSYCVY(getActivity(), null)), net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(requireContext(), null), this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(U080F.upi_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(SFMiYa.fragment_upi_profile, viewGroup, false);
        this.vo5p9AUA = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_vpa_label);
        this.gmzPK = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_add_new_vpa);
        this.zYD7SXW6 = (LinearLayout) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.ll_upi_section_container);
        this.xINpNt2d = (LinearLayout) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.ll_error_container);
        this.fdmP9GD = (ProgressBar) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.progress_bar);
        this.vskcqLTQ = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_retry);
        this.pz7TsV = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_error_msg);
        this.dNE3s = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_deregister);
        this.i2VlO = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_link_bank_acc);
        setHasOptionsMenu(true);
        this.i2VlO.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreateView$0(view);
            }
        });
        this.vskcqLTQ.setOnClickListener(new MY3jR());
        this.gmzPK.setOnClickListener(new AAnYcst());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.njNibPNp.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == net.one97.paytm.upi.Bv3FS.upi_deregister) {
            zQo6G();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        menu.findItem(net.one97.paytm.upi.Bv3FS.upi_deregister).setVisible(lF33E());
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.njNibPNp.start();
    }

    @Override // Zn.LNd998w
    public void q1ORKN() {
        ncaY0ovd(getString(Gyx10a.upi_deleting_profile));
    }

    @Override // Zn.LNd998w
    public void rJZoEBN() {
        this.fdmP9GD.setVisibility(8);
        this.zYD7SXW6.setVisibility(8);
        this.xINpNt2d.setVisibility(8);
    }

    @Override // Zn.LNd998w
    public void showLoading() {
        this.fdmP9GD.setVisibility(0);
        this.xINpNt2d.setVisibility(8);
        this.zYD7SXW6.setVisibility(8);
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: tGEOvI2, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Zn.RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // Zn.LNd998w
    public void uTIfLNK0() {
        zPJpxWz();
        yhZm6();
        rJZoEBN();
        dxmdhl6();
    }

    @Override // Zn.LNd998w
    public void vdTItb1(UpiProfileDetail upiProfileDetail) {
        this.fdmP9GD.setVisibility(8);
        this.zYD7SXW6.setVisibility(0);
        this.xINpNt2d.setVisibility(8);
        kizXFy(upiProfileDetail);
    }

    @Override // Zn.LNd998w
    public void yiLiUsMh(int i10) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(getActivity());
        mY3jR.osx7Pl0E(getString(Gyx10a.upi_vpa_limit_error, Integer.valueOf(i10)));
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new XbU7b());
        mY3jR.uYRSwDm();
    }

    public final void zECWbFJ() {
        Intent intent = new Intent("refresh_upi_landing_receiver");
        intent.putExtra("refresh_upi_landing", true);
        aedbszp.MY3jR.aXYSYCVY(getActivity()).zDWsfFRp(intent);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements Zj.RFQ3AA8 {
        public W7Cnq5() {
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            N1vNRFSd.this.oBgel();
        }

        @Override // Zj.RFQ3AA8
        public void onError(String str) {
        }
    }
}
