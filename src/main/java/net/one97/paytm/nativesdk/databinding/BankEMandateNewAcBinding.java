package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.BankMandateViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BankEMandateNewAcBinding extends VI3TfJlk {
    public final Button btnProceedMandate;
    public final ConstraintLayout clAccountTypeRadio;
    public final ConstraintLayout clBankMandateBankForm;
    public final ConstraintLayout clMainBankMandate;
    public final ConstraintLayout clMandateBank;
    public final ImageView ivBankMandateSelectedLogo;
    protected BankMandateViewModel mBankMandateViewModel;
    public final RadioButton rbCurrentAccountType;
    public final RadioButton rbSavingsAccountType;
    public final RadioGroup rgAccountType;
    public final RecyclerView rvAuthModes;
    public final RecyclerView rvGridBankList;
    public final AppCompatEditText tiEtBankAc;
    public final AppCompatEditText tiEtIfsc;
    public final AppCompatEditText tiEtName;
    public final TextInputLayout tilEnterBankAc;
    public final TextInputLayout tilEnterIfsc;
    public final TextInputLayout tilEnterName;
    public final TextView tvAccountTypeTitle;
    public final TextView tvAuthTypeTitle;
    public final RoboTextView tvBankMandateChange;
    public final RoboTextView tvBankMandateSelectedBank;
    public final RoboTextView tvImpMsgMandate;
    public final TextView tvProceedDeductInfo;
    public final View viewMandateForm;

    public BankEMandateNewAcBinding(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ImageView imageView, RadioButton radioButton, RadioButton radioButton2, RadioGroup radioGroup, RecyclerView recyclerView, RecyclerView recyclerView2, AppCompatEditText appCompatEditText, AppCompatEditText appCompatEditText2, AppCompatEditText appCompatEditText3, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextView textView, TextView textView2, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, TextView textView3, View view2) {
        super(obj, view, i10);
        this.btnProceedMandate = button;
        this.clAccountTypeRadio = constraintLayout;
        this.clBankMandateBankForm = constraintLayout2;
        this.clMainBankMandate = constraintLayout3;
        this.clMandateBank = constraintLayout4;
        this.ivBankMandateSelectedLogo = imageView;
        this.rbCurrentAccountType = radioButton;
        this.rbSavingsAccountType = radioButton2;
        this.rgAccountType = radioGroup;
        this.rvAuthModes = recyclerView;
        this.rvGridBankList = recyclerView2;
        this.tiEtBankAc = appCompatEditText;
        this.tiEtIfsc = appCompatEditText2;
        this.tiEtName = appCompatEditText3;
        this.tilEnterBankAc = textInputLayout;
        this.tilEnterIfsc = textInputLayout2;
        this.tilEnterName = textInputLayout3;
        this.tvAccountTypeTitle = textView;
        this.tvAuthTypeTitle = textView2;
        this.tvBankMandateChange = roboTextView;
        this.tvBankMandateSelectedBank = roboTextView2;
        this.tvImpMsgMandate = roboTextView3;
        this.tvProceedDeductInfo = textView3;
        this.viewMandateForm = view2;
    }

    public static BankEMandateNewAcBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankEMandateNewAcBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public BankMandateViewModel getBankMandateViewModel() {
        return this.mBankMandateViewModel;
    }

    public abstract void setBankMandateViewModel(BankMandateViewModel bankMandateViewModel);

    @Deprecated
    public static BankEMandateNewAcBinding bind(View view, Object obj) {
        return (BankEMandateNewAcBinding) VI3TfJlk.bind(obj, view, R.layout.bank_e_mandate_new_ac);
    }

    @Deprecated
    public static BankEMandateNewAcBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankEMandateNewAcBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_new_ac, viewGroup, z10, obj);
    }

    public static BankEMandateNewAcBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankEMandateNewAcBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankEMandateNewAcBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_new_ac, null, false, obj);
    }
}
