package net.one97.paytm.upi.onboarding.profile.view;

import Mj.UpiSinglePspBankAccount;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class Lx1jI extends p562sd.W7Cnq5 implements Zn.Bv3FS {
    public JQAVH dNE3s;
    public String fdmP9GD;
    public TextView gmzPK;
    public ImageView njNibPNp;
    public Zn.Lx1jI pz7TsV;
    public TextView vo5p9AUA;
    public UpiSinglePspBankAccount vskcqLTQ;
    public LottieAnimationView xINpNt2d;
    public RecyclerView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Lx1jI.this.startActivityForResult(new Intent(Lx1jI.this.getContext(), (Class<?>) UpiPluginBankLAPActivity.class), CJRConstants.REQUEST_CODE_UPI_REGISTRATION);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Lx1jI.this.isAdded()) {
                Lx1jI.this.dismissAllowingStateLoss();
            }
        }
    }

    private void dxmdhl6() {
        this.zYD7SXW6.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.zYD7SXW6.setAdapter(this.dNE3s);
    }

    private void initViews(View view) {
        ImageView imageView = (ImageView) view.findViewById(net.one97.paytm.upi.Bv3FS.iv_close);
        this.njNibPNp = imageView;
        imageView.setOnClickListener(new MY3jR());
        this.xINpNt2d = (LottieAnimationView) view.findViewById(net.one97.paytm.upi.Bv3FS.lav_account_loader);
        this.vo5p9AUA = (TextView) view.findViewById(net.one97.paytm.upi.Bv3FS.tv_upi_address);
        this.zYD7SXW6 = (RecyclerView) view.findViewById(net.one97.paytm.upi.Bv3FS.rv_bank_account);
        TextView textView = (TextView) view.findViewById(net.one97.paytm.upi.Bv3FS.tv_add_account);
        this.gmzPK = textView;
        textView.setOnClickListener(new AAnYcst());
    }

    public static Lx1jI lF33E(String str, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Lx1jI lx1jI = new Lx1jI();
        Bundle bundle = new Bundle();
        bundle.putString("vpa", str);
        bundle.putSerializable("selected_bank", upiSinglePspBankAccount);
        lx1jI.setArguments(bundle);
        return lx1jI;
    }

    private void setValues() {
        this.vo5p9AUA.setText(getString(Gyx10a.upi_address_placeholder, this.fdmP9GD));
    }

    @Override // Zn.Bv3FS
    public void jHUNSAOY(boolean z10) {
        if (z10) {
            this.xINpNt2d.setVisibility(0);
            SFMiYa.aXYSYCVY(this.xINpNt2d);
            this.zYD7SXW6.setVisibility(8);
        } else {
            this.xINpNt2d.setVisibility(8);
            SFMiYa.eLbhX59K(this.xINpNt2d);
            this.zYD7SXW6.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        getActivity();
        if (i11 == -1) {
            if (i10 == 288) {
                SingleBankLinkingActivity.i2VlO(this, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) intent.getSerializableExtra("account_provider"), this.fdmP9GD, 304);
                return;
            }
            if (i10 == 304) {
                this.pz7TsV.start();
                wPmIc();
            } else if (i10 == 320) {
                this.pz7TsV.start();
                wPmIc();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.fdmP9GD = getArguments().getString("vpa");
        this.vskcqLTQ = (UpiSinglePspBankAccount) getArguments().getSerializable("selected_bank");
        this.pz7TsV = new net.one97.paytm.upi.onboarding.profile.presenter.XbU7b(this, Vj.MY3jR.oZ7qYn(getContext()), this.fdmP9GD, this.vskcqLTQ.getDerivedAccRefId());
        this.dNE3s = new JQAVH(getContext(), this.pz7TsV);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_upi_saved_account, viewGroup, false);
        initViews(viewInflate);
        setValues();
        dxmdhl6();
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.pz7TsV.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.pz7TsV.start();
    }

    @Override // Zn.Bv3FS
    public void rq4qoQ(int i10, int i11) {
        JQAVH jqavh = this.dNE3s;
        if (jqavh != null) {
            jqavh.notifyItemRangeRemoved(i10, i11);
        }
    }

    @Override // Zn.Bv3FS
    public void showLoader(boolean z10) {
        if (z10) {
            this.xINpNt2d.setVisibility(0);
            SFMiYa.aXYSYCVY(this.xINpNt2d);
        } else {
            this.xINpNt2d.setVisibility(8);
            SFMiYa.eLbhX59K(this.xINpNt2d);
        }
    }

    public void wPmIc() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity instanceof UpiLandingPageActivity) {
                UpiLandingPageActivity upiLandingPageActivity = (UpiLandingPageActivity) activity;
                upiLandingPageActivity.jjhZYMmG();
                upiLandingPageActivity.gWHlGdCk();
                upiLandingPageActivity.utI2b6(true);
            }
        }
    }
}
