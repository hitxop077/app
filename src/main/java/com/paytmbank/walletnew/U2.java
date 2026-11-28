package com.paytmbank.walletnew;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.databinding.ObservableBoolean;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletaddmoney.status.view.AddMoneyStatusActivity;
import java.util.HashMap;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class U2 extends p562sd.HicDZW implements ZSJvWug, View.OnClickListener {
    public String bBHqyf;
    public z9 cOkM2;
    public String ca3iT;
    public Double dNE3s;
    public z9 gmzPK;
    public QKCGraM i2VlO;
    public boolean lw3QOa;
    public x9 njNibPNp;
    public int pz7TsV;
    public OeX8efFe sRtu3PUY;
    public TyQwcK3 vo5p9AUA;
    public int xnFvJEz;
    public XVd5q ytgMq;
    public String zYD7SXW6;
    public String zigsCJW;
    public final String xINpNt2d = " •••• ";
    public final char fdmP9GD = '-';
    public final char vskcqLTQ = '/';
    public BroadcastReceiver qLTwSRg = new j();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ z9 njNibPNp;
        public final /* synthetic */ OeX8efFe vo5p9AUA;

        public AAnYcst(z9 z9Var, OeX8efFe oeX8efFe) {
            this.njNibPNp = z9Var;
            this.vo5p9AUA = oeX8efFe;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() && U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                U2.this.lF33E(this.njNibPNp, this.vo5p9AUA);
                return;
            }
            U2 u10 = U2.this;
            u10.cOkM2 = this.njNibPNp;
            u10.sRtu3PUY = this.vo5p9AUA;
            u10.o();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements CompoundButton.OnCheckedChangeListener {
        public Bv3FS() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            U2.this.vo5p9AUA.b(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements CompoundButton.OnCheckedChangeListener {
        public GU39Hcg() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            U2.this.vo5p9AUA.c(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements CompoundButton.OnCheckedChangeListener {
        public HicDZW() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            U2.this.vo5p9AUA.pXVfQS(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements RadioGroup.OnCheckedChangeListener {
        public Lx1jI() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            if (((RadioButton) radioGroup.findViewById(IN53Wicu.rb_otp)).isChecked()) {
                return;
            }
            U2.this.njNibPNp.f3771e.setText("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ z9 njNibPNp;
        public final /* synthetic */ OeX8efFe vo5p9AUA;

        public MY3jR(z9 z9Var, OeX8efFe oeX8efFe) {
            this.njNibPNp = z9Var;
            this.vo5p9AUA = oeX8efFe;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() && U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                U2.this.lF33E(this.njNibPNp, this.vo5p9AUA);
                return;
            }
            U2 u10 = U2.this;
            u10.cOkM2 = this.njNibPNp;
            u10.sRtu3PUY = this.vo5p9AUA;
            u10.o();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ z9 njNibPNp;
        public final /* synthetic */ OeX8efFe vo5p9AUA;

        public N1vNRFSd(z9 z9Var, OeX8efFe oeX8efFe) {
            this.njNibPNp = z9Var;
            this.vo5p9AUA = oeX8efFe;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XVd5q xVd5q = U2.this.ytgMq;
            if (xVd5q != null && xVd5q.validateOnProceed()) {
                U2.this.f();
                if (TextUtils.isEmpty(U2.this.zYD7SXW6)) {
                    Toast.makeText(U2.this.getActivity(), U2.this.getResources().getString(KOcix7AQ.uam_otp_pin_auth_mode), 1).show();
                    return;
                }
                if (this.njNibPNp.f3793b.getVisibility() != 0) {
                    this.njNibPNp.f3794c.setText("");
                } else if (this.vo5p9AUA.eLbhX59K().equalsIgnoreCase("Amex")) {
                    if (this.njNibPNp.f3794c.getText().toString().trim().length() != 4) {
                        Toast.makeText(U2.this.getActivity(), U2.this.getResources().getString(KOcix7AQ.uam_enter_valid_cvv), 1).show();
                        return;
                    }
                } else if (!this.vo5p9AUA.eLbhX59K().equalsIgnoreCase("MAESTRO") && this.njNibPNp.f3794c.getText().toString().trim().length() != 3) {
                    Toast.makeText(U2.this.getActivity(), U2.this.getResources().getString(KOcix7AQ.uam_enter_valid_cvv), 1).show();
                    return;
                }
                TyQwcK3 tyQwcK3 = U2.this.vo5p9AUA;
                OeX8efFe oeX8efFe = this.vo5p9AUA;
                String strTrim = this.njNibPNp.f3794c.getText().toString().trim();
                U2 u10 = U2.this;
                tyQwcK3.aXYSYCVY(oeX8efFe, strTrim, u10.zYD7SXW6, u10.getAmount());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ z9 njNibPNp;
        public final /* synthetic */ OeX8efFe vo5p9AUA;

        public RFQ3AA8(z9 z9Var, OeX8efFe oeX8efFe) {
            this.njNibPNp = z9Var;
            this.vo5p9AUA = oeX8efFe;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() && U2.this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                U2.this.lF33E(this.njNibPNp, this.vo5p9AUA);
                return;
            }
            U2 u10 = U2.this;
            u10.cOkM2 = this.njNibPNp;
            u10.sRtu3PUY = this.vo5p9AUA;
            u10.o();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements View.OnClickListener {
        public SFMiYa() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XVd5q xVd5q = U2.this.ytgMq;
            if (xVd5q != null && xVd5q.validateOnProceed()) {
                U2 u10 = U2.this;
                u10.vo5p9AUA.eszJ2B0a(u10.getAmount());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements View.OnClickListener {
        public VVpVRy() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            U2.this.vo5p9AUA.j();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements Runnable {
        public final /* synthetic */ EditText njNibPNp;

        public W7Cnq5(EditText editText) {
            this.njNibPNp = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (U2.this.isAdded()) {
                    ((InputMethodManager) U2.this.getActivity().getSystemService("input_method")).showSoftInput(this.njNibPNp, 1);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p497q7.Lx1jI.mO2eijT(U2.this.getActivity());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class j extends BroadcastReceiver {
        public j() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction().equals(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED)) {
                int intExtra = intent.getIntExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, -1);
                U2 u10 = U2.this;
                if (intExtra == u10.xnFvJEz || intExtra == -1) {
                    return;
                }
                u10.a();
                return;
            }
            if (intent != null && intent.getAction().equals(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_DC)) {
                if (intent.getBooleanExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_IS_VALID, false)) {
                    U2 u11 = U2.this;
                    u11.lF33E(u11.cOkM2, u11.sRtu3PUY);
                    return;
                } else {
                    U2 u12 = U2.this;
                    u12.cOkM2 = null;
                    u12.sRtu3PUY = null;
                    return;
                }
            }
            if (intent == null || !intent.getAction().equals(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_CC)) {
                return;
            }
            if (intent.getBooleanExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_IS_VALID, false)) {
                U2 u13 = U2.this;
                u13.lF33E(u13.cOkM2, u13.sRtu3PUY);
            } else {
                U2 u14 = U2.this;
                u14.cOkM2 = null;
                u14.sRtu3PUY = null;
            }
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void a(String str) {
        if (isAdded()) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), str);
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void aXYSYCVY(List list) {
        String strTGEOvI2;
        if (isAdded()) {
            this.njNibPNp.f3768b.removeAllViews();
            if (list != null && list.size() > 0) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    OeX8efFe oeX8efFe = (OeX8efFe) list.get(i10);
                    if (this.pz7TsV == UEMbFFg.TO_PAYTM_BANK.b()) {
                        if (!"PAYTM".equalsIgnoreCase(oeX8efFe.eszJ2B0a()) || !oBgel(oeX8efFe.ivfTYNl())) {
                            strTGEOvI2 = tGEOvI2(oeX8efFe.dUI84(), oeX8efFe.qLLw0g());
                        }
                    } else {
                        strTGEOvI2 = this.pz7TsV == UEMbFFg.TO_WALLET.b() ? tGEOvI2(oeX8efFe.dUI84(), oeX8efFe.qLLw0g()) : "";
                    }
                    NyWcguYa nyWcguYa = new NyWcguYa(oeX8efFe.ivfTYNl(), strTGEOvI2, "");
                    z9 z9Var = (z9) androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), UpCEL.uam_save_card_layout, null, false);
                    z9Var.a(nyWcguYa);
                    z9Var.a(nyWcguYa);
                    z9Var.f3802k.setTag(Integer.valueOf(i10));
                    z9Var.f3795d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), c.eszJ2B0a.nyeBEo(oeX8efFe.eLbhX59K())));
                    z9Var.f3800i.setOnClickListener(new MY3jR(z9Var, oeX8efFe));
                    z9Var.f3801j.setOnClickListener(new AAnYcst(z9Var, oeX8efFe));
                    z9Var.f3802k.setOnClickListener(new RFQ3AA8(z9Var, oeX8efFe));
                    z9Var.f3796e.setClickable(false);
                    z9Var.f3792a.setTag(Integer.valueOf(i10));
                    if (list.size() == 1 && this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() && this.xnFvJEz != Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                        nyWcguYa.eLbhX59K = new ObservableBoolean(true);
                        z9Var.f3796e.setChecked(true);
                        z9Var.f3800i.performClick();
                    }
                    this.njNibPNp.f3768b.addView(z9Var.getRoot());
                }
            }
            if (this.njNibPNp.f3768b.getChildCount() == 0) {
                a(true);
                this.njNibPNp.f3777k.setVisibility(0);
                this.njNibPNp.f3776j.setVisibility(8);
            } else {
                a(false);
                this.njNibPNp.f3776j.setVisibility(0);
                this.njNibPNp.f3777k.setVisibility(8);
            }
            n();
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void akPTh9t() {
        this.njNibPNp.f3773g.setVisibility(8);
        this.njNibPNp.f3775i.setVisibility(8);
        this.njNibPNp.f3787u.setVisibility(8);
        this.njNibPNp.f3787u.clearCheck();
        this.njNibPNp.f3771e.setVisibility(0);
    }

    public void b() {
        this.njNibPNp.f3770d.setCustomSelectionActionModeCallback(new JQAVH());
        this.njNibPNp.f3787u.setOnCheckedChangeListener(new Lx1jI());
        m();
        h();
        this.njNibPNp.f3780n.setOnCheckedChangeListener(new Bv3FS());
        this.njNibPNp.f3770d.setLongClickable(false);
        this.njNibPNp.f3779m.setText(Html.fromHtml(getResources().getString(KOcix7AQ.uam_debit_use_3d_secure_pin_or_otp)));
        this.njNibPNp.f3778l.setText(Html.fromHtml(getResources().getString(KOcix7AQ.uam_debit_use_atm_pin)));
        this.njNibPNp.f3786t.setOnClickListener(this);
        this.njNibPNp.f3783q.setOnClickListener(new VVpVRy());
        this.njNibPNp.f3767a.setOnClickListener(new SFMiYa());
        this.njNibPNp.f3780n.setChecked(true);
        if (this.zigsCJW.equals("DEBIT_CARD")) {
            this.njNibPNp.f3786t.setText("+    " + getString(KOcix7AQ.uam_source_debit_add_new_card));
            return;
        }
        this.njNibPNp.f3786t.setText("+    " + getString(KOcix7AQ.uam_source_credit_add_new_card));
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void bbHLTg0(Mck3C6 mck3C6) {
        TL9Sj tL9SjLF33E = TL9Sj.lF33E(mck3C6);
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = getActivity().getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.oZ7qYn("cvvsheet");
        tL9SjLF33E.show(uvR31TdRtsRj, (String) null);
    }

    public void c() {
        wPmIc(false, "", "");
    }

    public void catQJwg(Editable editable) {
        if (editable.length() > 0 && editable.length() % 5 == 0 && '-' == editable.charAt(editable.length() - 1)) {
            editable.delete(editable.length() - 1, editable.length());
        }
        if (editable.length() > 0 && editable.length() % 5 == 0 && Character.isDigit(editable.charAt(editable.length() - 1)) && TextUtils.split(editable.toString(), String.valueOf('-')).length <= 4) {
            editable.insert(editable.length() - 1, String.valueOf('-'));
        }
        l7N8t(false, 1);
        this.vo5p9AUA.c(editable.toString());
    }

    public final void d() {
        Intent intent = new Intent(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED);
        intent.putExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, this.xnFvJEz);
        aedbszp.MY3jR.aXYSYCVY(getActivity()).zDWsfFRp(intent);
    }

    public void dxmdhl6(Editable editable) {
        l7N8t(false, 3);
        this.vo5p9AUA.a(editable.toString());
    }

    public void ekiPo(Context context, String str) {
        if (context != null || getActivity().isFinishing()) {
            wPmIc(true, str, null);
        }
    }

    public final void f() {
        if (this.pz7TsV == UEMbFFg.TO_WALLET.ordinal()) {
            MkXy0K3.aXYSYCVY(getActivity(), Ac.RFQ3AA8.GTM_EVENT_CATEGORY_ADD_MONEY_WALLET, "proceed_button_clicked", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY_WALLET, Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_METHOD_DEBIT_CARD, null);
        }
    }

    public final void fNlKEW8(EditText editText) {
        editText.postDelayed(new W7Cnq5(editText), 100L);
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void fk0tr(boolean z10, String str) {
        this.njNibPNp.f3775i.setVisibility(z10 ? 0 : 8);
        this.njNibPNp.f3775i.setText(str);
    }

    public double getAmount() {
        XVd5q xVd5q = this.ytgMq;
        if (xVd5q == null) {
            return 0.0d;
        }
        Double amount = xVd5q.getAmount();
        this.dNE3s = amount;
        return amount.doubleValue();
    }

    public final void h() {
        this.njNibPNp.f3779m.setOnCheckedChangeListener(new GU39Hcg());
        this.njNibPNp.f3778l.setOnCheckedChangeListener(new HicDZW());
    }

    public final void k1LND7E1(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("payments_loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void l() {
        p497q7.Lx1jI.mO2eijT(getActivity());
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void l7N8t(boolean z10, int i10) {
        if (i10 == 1) {
            if (z10) {
                this.njNibPNp.f3784r.setText(getResources().getString(KOcix7AQ.uam_enter_valid_card_number));
                this.njNibPNp.f3784r.setTextColor(-65536);
                this.njNibPNp.f3770d.setBackgroundResource(VxC6IxVA.edit_text_error_bg);
                return;
            } else {
                this.njNibPNp.f3784r.setText(getResources().getString(KOcix7AQ.uam_card_number));
                this.njNibPNp.f3784r.setTextColor(getResources().getColor(GOEop.color_444444));
                this.njNibPNp.f3770d.setBackgroundResource(VxC6IxVA.white_background_with_border_addmoney);
                return;
            }
        }
        if (i10 == 2) {
            if (z10) {
                this.njNibPNp.f3785s.setText(getResources().getString(KOcix7AQ.uam_enter_valid_expiry));
                this.njNibPNp.f3785s.setTextColor(-65536);
                this.njNibPNp.f3772f.setBackgroundResource(VxC6IxVA.edit_text_error_bg);
                return;
            } else {
                this.njNibPNp.f3785s.setText(getResources().getString(KOcix7AQ.uam_expiry_validity_date));
                this.njNibPNp.f3785s.setTextColor(getResources().getColor(GOEop.color_444444));
                this.njNibPNp.f3772f.setBackgroundResource(VxC6IxVA.white_background_with_border_addmoney);
                return;
            }
        }
        if (i10 == 3) {
            if (z10) {
                this.njNibPNp.f3782p.setText(getResources().getString(KOcix7AQ.uam_enter_valid_cvv));
                this.njNibPNp.f3782p.setTextColor(-65536);
                this.njNibPNp.f3771e.setBackgroundResource(VxC6IxVA.edit_text_error_bg);
                return;
            } else {
                this.njNibPNp.f3782p.setText(getResources().getString(KOcix7AQ.cvv));
                this.njNibPNp.f3782p.setTextColor(getResources().getColor(GOEop.color_444444));
                this.njNibPNp.f3771e.setBackgroundResource(VxC6IxVA.white_background_with_border_addmoney);
                return;
            }
        }
        if (i10 != 4) {
            return;
        }
        if (z10) {
            this.njNibPNp.f3784r.setText(KOcix7AQ.rupay_card_error_text);
            this.njNibPNp.f3784r.setTextColor(-65536);
            this.njNibPNp.f3770d.setBackgroundResource(VxC6IxVA.edit_text_error_bg);
        } else {
            this.njNibPNp.f3784r.setText(getResources().getString(KOcix7AQ.uam_card_number));
            this.njNibPNp.f3784r.setTextColor(getResources().getColor(GOEop.color_444444));
            this.njNibPNp.f3770d.setBackgroundResource(VxC6IxVA.white_background_with_border_addmoney);
        }
    }

    public final void lF33E(z9 z9Var, OeX8efFe oeX8efFe) {
        if (z9Var == null || oeX8efFe == null) {
            return;
        }
        if (this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
            d();
        }
        a();
        this.njNibPNp.f3777k.setVisibility(8);
        z9Var.f3792a.setVisibility(0);
        z9Var.f3796e.setChecked(true);
        z9Var.f3796e.setTag(oeX8efFe);
        z9Var.f3793b.setVisibility(0);
        z9Var.f3804m.setVisibility(8);
        z9Var.f3798g.setChecked(true);
        z9Var.f3793b.setVisibility(0);
        this.zYD7SXW6 = "otp";
        if (oeX8efFe.eLbhX59K().equalsIgnoreCase("MAESTRO")) {
            z9Var.f3793b.setVisibility(8);
        }
        getResources().getString(KOcix7AQ.uam_use_otp);
        getResources().getString(KOcix7AQ.uam_use_otp_subtitle);
        getResources().getString(KOcix7AQ.uam_use_atm);
        getResources().getString(KOcix7AQ.uam_use_atm_subtitle);
        z9Var.f3798g.setText(Html.fromHtml(getString(KOcix7AQ.uam_debit_use_3d_secure_pin_or_otp)));
        z9Var.f3797f.setText(Html.fromHtml(getString(KOcix7AQ.uam_debit_use_atm_pin)));
        this.zYD7SXW6 = "otp";
        z9Var.f3793b.setVisibility(0);
        this.gmzPK = z9Var;
        z9Var.f3794c.addTextChangedListener(new LNd998w(oeX8efFe));
        z9Var.f3792a.setOnClickListener(new N1vNRFSd(z9Var, oeX8efFe));
        if (z9Var.f3793b.getVisibility() == 0) {
            fNlKEW8(z9Var.f3794c);
        } else {
            new Handler().postDelayed(new XbU7b(), 200L);
        }
    }

    public final void m() {
        this.njNibPNp.f3770d.addTextChangedListener(new U080F());
        this.njNibPNp.f3771e.addTextChangedListener(new VI3TfJlk());
        this.njNibPNp.f3772f.addTextChangedListener(new Gyx10a());
    }

    public void mEx3H(XVd5q xVd5q) {
        this.ytgMq = xVd5q;
    }

    public final void n() {
        if (this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b()) {
            this.njNibPNp.f3777k.setVisibility(8);
            this.njNibPNp.f3776j.setVisibility(8);
            this.njNibPNp.f3768b.setVisibility(0);
        } else if (this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
            this.njNibPNp.f3777k.setVisibility(8);
            this.njNibPNp.f3776j.setVisibility(8);
            this.njNibPNp.f3768b.setVisibility(0);
        } else {
            this.njNibPNp.f3777k.setVisibility(0);
            this.njNibPNp.f3776j.setVisibility(8);
            this.njNibPNp.f3768b.setVisibility(8);
        }
    }

    public final void o() {
        Intent intent = new Intent(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION);
        intent.putExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, this.xnFvJEz);
        aedbszp.MY3jR.aXYSYCVY(getActivity()).zDWsfFRp(intent);
    }

    public final boolean oBgel(String str) {
        KUMoJVd kUMoJVdQ1ORKN = Ak77mr0Z.qLLw0g.eszJ2B0a().q1ORKN();
        if (kUMoJVdQ1ORKN == null) {
            return false;
        }
        String strD = kUMoJVdQ1ORKN.d();
        if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(str)) {
            try {
                if (strD.substring(0, 4).equalsIgnoreCase(str.substring(0, 4)) && strD.substring(strD.length() - 4).equalsIgnoreCase(str.substring(str.length() - 4))) {
                    return true;
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return false;
    }

    public final void oXxpXY(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.cancelAnimation();
        lottieAnimationView.setVisibility(8);
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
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
        if (isAdded()) {
            if (i11 != -1) {
                if (this.lw3QOa) {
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
                if (this.lw3QOa) {
                    getActivity().setResult(-1);
                    getActivity().finish();
                    return;
                }
                intent.getStringExtra("extra_data");
                Intent intent2 = new Intent(getActivity(), (Class<?>) AddMoneyStatusActivity.class);
                intent2.putExtra("destinationAddMoney", this.pz7TsV);
                if (this.zigsCJW.equals("CREDIT_CARD")) {
                    intent2.putExtra(AddMoneyConstants.SOURCE_TYPE, Ojk7cd.CREDIT_CARD.b());
                } else if (this.zigsCJW.equals("DEBIT_CARD")) {
                    intent2.putExtra(AddMoneyConstants.SOURCE_TYPE, Ojk7cd.DEBIT_CARD.b());
                }
                intent2.putExtra("sourceName", tGEOvI2(this.vo5p9AUA.n(), this.zigsCJW));
                intent2.putExtra(AddMoneyConstants.SOURCE_DESC, zECWbFJ(this.vo5p9AUA.qLLw0g()));
                intent2.putExtra(AddMoneyConstants.SOURCE_IMAGE, this.vo5p9AUA.f());
                intent2.putExtra(AddMoneyConstants.PPB_ACCOUNT_NO, this.vo5p9AUA.egsKh());
                intent2.putExtra("Amount", this.dNE3s);
                intent2.putExtra("mid", intent.getStringExtra("merchant_id"));
                intent2.putExtra("orderId", intent.getStringExtra("order_id"));
                startActivity(intent2);
                getActivity().finish();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == IN53Wicu.tvPayWithNewDebitCard) {
            if (this.njNibPNp.f3777k.getVisibility() == 0) {
                this.njNibPNp.f3777k.setVisibility(8);
                this.njNibPNp.f3768b.setVisibility(0);
                this.njNibPNp.f3786t.setText("+    " + getString(KOcix7AQ.uam_source_debit_add_new_card));
                a(false);
                l();
                return;
            }
            this.njNibPNp.f3777k.setVisibility(0);
            this.njNibPNp.f3768b.setVisibility(8);
            this.njNibPNp.f3786t.setText("+    " + getString(KOcix7AQ.uam_saved_cards));
            this.njNibPNp.f3770d.requestFocus();
            fNlKEW8(this.njNibPNp.f3770d);
            a(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.xnFvJEz = getArguments().getInt("item_type");
        this.lw3QOa = getArguments().getBoolean("destroy_self", false);
        int i10 = this.xnFvJEz;
        Ojk7cd ojk7cd = Ojk7cd.PAYMENT_ITEM_TYPE_DC;
        if (i10 == ojk7cd.b() || this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
            IntentFilter intentFilter = new IntentFilter(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED);
            if (this.xnFvJEz == ojk7cd.b()) {
                intentFilter.addAction(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_DC);
            } else if (this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                intentFilter.addAction(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_CC);
            }
            aedbszp.MY3jR.aXYSYCVY(getContext()).eLbhX59K(this.qLTwSRg, intentFilter);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.njNibPNp = (x9) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, UpCEL.uam_fragment_source_debit_card_layout, viewGroup, false);
        this.dNE3s = Double.valueOf(getArguments().getDouble("amount"));
        this.pz7TsV = getArguments().getInt("destinationAddMoney");
        this.zigsCJW = getArguments().getString("paymentMode");
        this.ca3iT = getArguments().getString("mid");
        n();
        if (this.zigsCJW == null) {
            this.zigsCJW = "DEBIT_CARD";
        }
        this.vo5p9AUA = new QChIE25g(this, Wg91SLQ.wtGiK9b(IMpOqqn.wtGiK9b(getActivity(), getParentFragment()), UvR31Td.wtGiK9b(getActivity(), getParentFragment())), this.pz7TsV, this.dNE3s.doubleValue(), this.zigsCJW, this.ca3iT);
        b();
        this.vo5p9AUA.start();
        return this.njNibPNp.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if ((this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || this.xnFvJEz == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) && this.qLTwSRg != null) {
            aedbszp.MY3jR.aXYSYCVY(getContext()).osx7Pl0E(this.qLTwSRg);
            this.qLTwSRg = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.vo5p9AUA.destroy();
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), U2.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
        if (z10) {
            k1LND7E1(this.njNibPNp.f3788v);
        } else {
            oXxpXY(this.njNibPNp.f3788v);
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void showProgressLoading(boolean z10) {
        if (isAdded()) {
            if (z10) {
                ekiPo(getActivity(), null);
            } else {
                c();
            }
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void showSessionTimeoutAlert() {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), null, null, null);
        }
    }

    public String tGEOvI2(String str, String str2) {
        if ("PPBL".equalsIgnoreCase(str)) {
            str = getString(KOcix7AQ.uam_ppbl);
        }
        if ("CREDIT_CARD".equalsIgnoreCase(str2)) {
            return str + " - " + getString(KOcix7AQ.uam_credit_card_source_card_title);
        }
        return str + " - " + getString(KOcix7AQ.uam_debit_card_source_card_title);
    }

    public void wPmIc(boolean z10, String str, String str2) {
        try {
            if (this.i2VlO == null) {
                this.i2VlO = new QKCGraM(getActivity());
            }
            if (!TextUtils.isEmpty(str)) {
                this.i2VlO.zDWsfFRp(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.i2VlO.aXYSYCVY(str2);
            }
            if (z10) {
                this.i2VlO.eLbhX59K();
            } else {
                this.i2VlO.eszJ2B0a();
            }
        } catch (Exception e10) {
            AddMoneyListenerProvider.getAddMoneyListener().logCrash(e10);
        }
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public boolean yxejkub(int i10) {
        if (i10 == LDeUE.RADIO_ATM_NEW_CARD.b()) {
            return this.njNibPNp.f3778l.isChecked();
        }
        if (i10 == LDeUE.RADIO_OTP_NEW_CARD.b()) {
            return this.njNibPNp.f3779m.isChecked();
        }
        return false;
    }

    public final String zECWbFJ(String str) {
        String strReplaceAll = str.replaceAll(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
        StringBuilder sb2 = new StringBuilder(strReplaceAll.substring(0, 4));
        sb2.append(" ");
        for (int i10 = 0; i10 < 10; i10++) {
            if (i10 % 5 != 0) {
                sb2.append(Typography.bullet);
            } else {
                sb2.append("  ");
            }
        }
        sb2.append("  " + strReplaceAll.substring(strReplaceAll.length() - 4));
        return sb2.toString();
    }

    public void zQo6G(Editable editable) {
        l7N8t(false, 2);
        if (this.bBHqyf.length() > editable.length()) {
            if (editable.length() > 0 && editable.length() == 2) {
                editable.charAt(editable.length() - 1);
                editable.delete(editable.length() - 1, editable.length());
            }
        } else if (editable.length() > 0 && editable.length() == 2 && Character.isDigit(editable.charAt(editable.length() - 1))) {
            editable.insert(editable.length(), String.valueOf('/'));
        }
        this.vo5p9AUA.b(editable.toString());
    }

    @Override // com.paytmbank.walletnew.ZSJvWug
    public void a(int i10) {
        if (i10 == LDeUE.NEW_EXPIRY.b()) {
            this.njNibPNp.f3772f.requestFocus();
            return;
        }
        if (i10 == LDeUE.NEW_CVV.b()) {
            if (this.njNibPNp.f3771e.getVisibility() == 0 && this.njNibPNp.f3771e.isEnabled()) {
                this.njNibPNp.f3771e.requestFocus();
                return;
            } else {
                l();
                return;
            }
        }
        if (i10 == LDeUE.NEW_CARD_NUMBER.b()) {
            this.njNibPNp.f3770d.requestFocus();
        }
    }

    public final void a() {
        z9 z9Var = this.gmzPK;
        if (z9Var != null) {
            z9Var.f3796e.setChecked(false);
            this.gmzPK.f3794c.setText("");
            this.gmzPK.f3793b.setVisibility(8);
            this.gmzPK.f3792a.setVisibility(8);
            this.gmzPK.f3804m.clearCheck();
            this.gmzPK.f3804m.setVisibility(8);
        }
        this.gmzPK = null;
    }

    public final void a(boolean z10) {
        Intent intent = new Intent(AddMoneyConstants.ACTION_DC_BUTTON_CLICKED);
        intent.putExtra(AddMoneyConstants.EXTRA_NEW_CARD, z10);
        aedbszp.MY3jR.aXYSYCVY(getActivity()).zDWsfFRp(intent);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements ActionMode.Callback {
        public JQAVH() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Gyx10a implements TextWatcher {
        public Gyx10a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            U2.this.zQo6G(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            U2.this.bBHqyf = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public final /* synthetic */ OeX8efFe njNibPNp;

        public LNd998w(OeX8efFe oeX8efFe) {
            this.njNibPNp = oeX8efFe;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (this.njNibPNp.eLbhX59K().equalsIgnoreCase("Amex")) {
                if (editable.toString().trim().length() == 4) {
                    p497q7.Lx1jI.mO2eijT(U2.this.getActivity());
                }
            } else if (editable.toString().trim().length() == 3) {
                p497q7.Lx1jI.mO2eijT(U2.this.getActivity());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements TextWatcher {
        public U080F() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            U2.this.catQJwg(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk implements TextWatcher {
        public VI3TfJlk() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            U2.this.dxmdhl6(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
