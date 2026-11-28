package net.one97.paytm.quickpay.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.common.entity.beneficiaryModels.CJRKYCBeneficiaryBase;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.wallet.CJRBankDetails;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AddNewQuickPaymentActivity extends QuickPaymentActivity implements View.OnClickListener {
    public AppCompatEditText aunfN;
    public RadioButton bBHqyf;
    public AppCompatEditText c7YX1WU9;
    public RelativeLayout cOkM2;
    public RadioButton ca3iT;
    public ImageView dNE3s;
    public String dUMDR3;
    public boolean egwiL;
    public TextView fdmP9GD;
    public String gWHlGdCk;
    public TextView gmzPK;
    public AppCompatEditText gzG2nSGx;
    public boolean hPPIn;
    public LinearLayout i2VlO;
    public String iAc5tE;
    public String iKLSkMU1;
    public AutoCompleteTextView jG3Kcwxd;
    public boolean jac3rpKK;
    public String jjhZYMmG;
    public TextInputLayout kEFka3;
    public String kTQyJgB;
    public TextInputLayout lw3QOa;
    public AppCompatEditText lxTJQA;
    public String mmRtg;
    public AppCompatEditText nhkrxQ;
    public net.one97.paytm.quickpay.adapter.RFQ3AA8 pLwVUFgf;
    public String pl7gz;
    public ImageView pz7TsV;
    public TextInputLayout qLTwSRg;
    public String qfNLGfG;
    public String rNBr2J6;
    public TextInputLayout sRtu3PUY;
    public boolean tEbMphw;
    public ProgressBar tsE7SX;
    public String utI2b6;
    public TextView vo5p9AUA;
    public ImageView vskcqLTQ;
    public boolean vzUOf;
    public String xDFeab8G;
    public TextView xINpNt2d;
    public RelativeLayout xnFvJEz;
    public TextInputLayout ytgMq;
    public TextView zYD7SXW6;
    public RelativeLayout zigsCJW;
    public boolean unpHX = true;
    public final int qIFPdAS = 101;
    public final String rIHX3 = AddNewQuickPaymentActivity.class.getName();
    public final String rVVCuD = AddNewQuickPaymentActivity.class.getName();
    public ArrayList x7Pg0Y = new ArrayList();
    public final String lMYBjm1Z = "QUICK_PAYMENTS";
    public final String fhDfH = SFConstants.PAYTM_CONSUMER;
    public RadioGroup.OnCheckedChangeListener xKNXp = new W7Cnq5();
    public TextWatcher w8CBmK = new GU39Hcg();
    public TextWatcher yTL1Gt = new HicDZW();
    public TextWatcher cYUiV = new JQAVH();
    public View.OnFocusChangeListener v89owQ = new Lx1jI();
    public View.OnFocusChangeListener pJRO5 = new Bv3FS();
    public TextView.OnEditorActionListener t6vEnjR = new VVpVRy();
    public AdapterView.OnItemClickListener gCEutX = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements p352le.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public AAnYcst(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }

        @Override // p352le.AAnYcst
        public void aXYSYCVY(net.one97.paytm.app.U080F u080f) {
            AddNewQuickPaymentActivity.this.removeProgressDialog();
            AddNewQuickPaymentActivity.this.ytgMq.setError(this.aXYSYCVY);
        }

        @Override // p352le.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            AddNewQuickPaymentActivity.this.removeProgressDialog();
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (!aAnYcst.isSuccess() || !"0".equalsIgnoreCase(aAnYcst.getResponse())) {
                    AddNewQuickPaymentActivity.this.ytgMq.setError(this.aXYSYCVY);
                    return;
                }
                String str = (String) aAnYcst.getMobileAppData();
                if (str.toLowerCase().contains("success")) {
                    String strSubstring = str.substring(str.indexOf(p497q7.SFMiYa.EQUAL_TO) + 1);
                    if (TextUtils.isEmpty(strSubstring)) {
                        AddNewQuickPaymentActivity.this.ytgMq.setError(this.aXYSYCVY);
                        return;
                    }
                    AddNewQuickPaymentActivity.this.hPPIn = true;
                    AddNewQuickPaymentActivity.this.pz7TsV.setVisibility(0);
                    AddNewQuickPaymentActivity.this.gmzPK.setVisibility(8);
                    AddNewQuickPaymentActivity.this.c7YX1WU9.setText(strSubstring);
                    if (this.eszJ2B0a) {
                        AddNewQuickPaymentActivity.this.cVesuPTl();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements View.OnFocusChangeListener {
        public Bv3FS() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                AddNewQuickPaymentActivity.this.sRtu3PUY.setHint(AddNewQuickPaymentActivity.this.getResources().getString(R.string.amount));
                return;
            }
            if (!TextUtils.isEmpty(AddNewQuickPaymentActivity.this.lxTJQA.getText().toString())) {
                AddNewQuickPaymentActivity.this.sRtu3PUY.setHint(AddNewQuickPaymentActivity.this.getResources().getString(R.string.amount));
            } else if (AddNewQuickPaymentActivity.this.vzUOf) {
                AddNewQuickPaymentActivity.this.sRtu3PUY.setHint(AddNewQuickPaymentActivity.this.getString(R.string.qp_enter_amount_optional));
            } else {
                AddNewQuickPaymentActivity.this.sRtu3PUY.setHint(String.format(AddNewQuickPaymentActivity.this.getString(R.string.qp_enter_amount_for), AddNewQuickPaymentActivity.this.rNBr2J6));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ StandingInstructionList njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public LNd998w(StandingInstructionList standingInstructionList, String str, String str2) {
            this.njNibPNp = standingInstructionList;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AddNewQuickPaymentActivity.this.removeProgressDialog();
            AddNewQuickPaymentActivity.this.gmzPK(this.gmzPK, "Something went wrong");
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            AddNewQuickPaymentActivity.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                AddNewQuickPaymentActivity.this.gmzPK(this.gmzPK, "Something went wrong");
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() != 200) {
                AddNewQuickPaymentActivity.this.gmzPK(this.gmzPK, quickPayAddResponse.getResponseMessage());
            } else {
                this.njNibPNp.setId(String.valueOf(quickPayAddResponse.getPayload().getSiId()));
                p540rl.MY3jR.eszJ2B0a(AddNewQuickPaymentActivity.this, this.njNibPNp);
                net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().jAM6dcNA(this.njNibPNp);
                AddNewQuickPaymentActivity.this.oXeC8(this.vo5p9AUA, quickPayAddResponse.getPayload().getSiId());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements View.OnFocusChangeListener {
        public Lx1jI() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                AddNewQuickPaymentActivity.this.kEFka3.setHint(AddNewQuickPaymentActivity.this.getResources().getString(R.string.qp_name_title));
                return;
            }
            if (!TextUtils.isEmpty(AddNewQuickPaymentActivity.this.aunfN.getText().toString())) {
                AddNewQuickPaymentActivity.this.kEFka3.setHint(AddNewQuickPaymentActivity.this.getResources().getString(R.string.qp_name_title));
                return;
            }
            AddNewQuickPaymentActivity.this.kEFka3.setHint(AddNewQuickPaymentActivity.this.utI2b6 + "'s " + AddNewQuickPaymentActivity.this.rNBr2J6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p148ep.MY3jR.InterfaceC1351MY3jR {
        public final /* synthetic */ p352le.AAnYcst eszJ2B0a;

        public MY3jR(p352le.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.aXYSYCVY(new net.one97.paytm.app.U080F());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements p352le.MY3jR {
        public RFQ3AA8() {
        }

        @Override // p352le.MY3jR
        public void mTWLV(NetworkCustomError networkCustomError) {
            AddNewQuickPaymentActivity.this.qH1ZRC(false);
            AddNewQuickPaymentActivity.this.bHQIPFRl(false);
        }

        @Override // p352le.MY3jR
        public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            AddNewQuickPaymentActivity.this.qH1ZRC(false);
            AddNewQuickPaymentActivity.this.aYNvW((CJRBankDetails) iJRPaytmDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements View.OnClickListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public SFMiYa(JmXmcSi jmXmcSi, String str, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = str;
            this.gmzPK = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            AddNewQuickPaymentActivity.this.jG3Kcwxd.setText(this.vo5p9AUA);
            AddNewQuickPaymentActivity.this.mOqPmzTu(this.vo5p9AUA, p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public U080F(JmXmcSi jmXmcSi, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            AddNewQuickPaymentActivity addNewQuickPaymentActivity = AddNewQuickPaymentActivity.this;
            addNewQuickPaymentActivity.mOqPmzTu(addNewQuickPaymentActivity.jG3Kcwxd.getText().toString(), p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements TextView.OnEditorActionListener {
        public VVpVRy() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return true;
            }
            if (!AddNewQuickPaymentActivity.this.jac3rpKK) {
                p497q7.Lx1jI.mO2eijT(AddNewQuickPaymentActivity.this);
                return true;
            }
            String string = AddNewQuickPaymentActivity.this.jG3Kcwxd.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            AddNewQuickPaymentActivity.this.ut8kMkOs(string, false);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements RadioGroup.OnCheckedChangeListener {
        public W7Cnq5() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            if (i10 == R.id.qp_paytm_rb) {
                AddNewQuickPaymentActivity.this.egwiL = true;
                AddNewQuickPaymentActivity.this.unpHX = false;
                AddNewQuickPaymentActivity.this.gzG2nSGx.requestFocus();
                AddNewQuickPaymentActivity.this.bBHqyf.setTypeface(Typeface.DEFAULT_BOLD);
                AddNewQuickPaymentActivity.this.ca3iT.setTypeface(Typeface.DEFAULT);
                AddNewQuickPaymentActivity.this.i2VlO.setVisibility(8);
                AddNewQuickPaymentActivity.this.zigsCJW.setVisibility(0);
                return;
            }
            AddNewQuickPaymentActivity.this.egwiL = false;
            AddNewQuickPaymentActivity.this.unpHX = true;
            AddNewQuickPaymentActivity.this.jG3Kcwxd.requestFocus();
            AddNewQuickPaymentActivity.this.bBHqyf.setTypeface(Typeface.DEFAULT);
            AddNewQuickPaymentActivity.this.ca3iT.setTypeface(Typeface.DEFAULT_BOLD);
            AddNewQuickPaymentActivity.this.zigsCJW.setVisibility(8);
            AddNewQuickPaymentActivity.this.i2VlO.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements AdapterView.OnItemClickListener {
        public XbU7b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            IJRPaytmDataModel item = ((net.one97.paytm.quickpay.adapter.RFQ3AA8) adapterView.getAdapter()).getItem(i10);
            if (item instanceof BeneficiaryEntity) {
                BeneficiaryEntity.InstrumentPreferences instrumentPreferences = ((BeneficiaryEntity) item).instrumentPreferences;
                BeneficiaryEntity.OtherBank otherBank = instrumentPreferences.otherBank;
                if (otherBank == null) {
                    BeneficiaryEntity.UPI upi = instrumentPreferences.upi;
                    if (upi != null) {
                        BeneficiaryEntity.UPIAccountDetail uPIAccountDetail = upi.accounts.get(0).accountDetail;
                        AddNewQuickPaymentActivity.this.lw3QOa.setVisibility(8);
                        AddNewQuickPaymentActivity.this.kTQyJgB = uPIAccountDetail.vpa;
                        AddNewQuickPaymentActivity.this.xDFeab8G = uPIAccountDetail.accountHolderName;
                        AddNewQuickPaymentActivity.this.jG3Kcwxd.setText(uPIAccountDetail.vpa);
                        AddNewQuickPaymentActivity.this.nhkrxQ.setText(AddNewQuickPaymentActivity.this.iKLSkMU1);
                        AddNewQuickPaymentActivity.this.c7YX1WU9.setText(AddNewQuickPaymentActivity.this.xDFeab8G);
                        AddNewQuickPaymentActivity.this.jac3rpKK = true;
                        AddNewQuickPaymentActivity.this.hPPIn = true;
                        AddNewQuickPaymentActivity.this.pz7TsV.setVisibility(0);
                        AddNewQuickPaymentActivity.this.gmzPK.setVisibility(8);
                        AddNewQuickPaymentActivity.this.cVesuPTl();
                        return;
                    }
                    return;
                }
                BeneficiaryEntity.OtherBankAccountDetail otherBankAccountDetail = otherBank.accounts.get(0).accountDetail;
                AddNewQuickPaymentActivity.this.pl7gz = otherBankAccountDetail.bankName;
                AddNewQuickPaymentActivity.this.qfNLGfG = otherBankAccountDetail.accountNumber;
                AddNewQuickPaymentActivity.this.iKLSkMU1 = otherBankAccountDetail.ifscCode;
                AddNewQuickPaymentActivity.this.xDFeab8G = otherBankAccountDetail.accountHolderName;
                AddNewQuickPaymentActivity.this.lw3QOa.setVisibility(8);
                AddNewQuickPaymentActivity.this.cOkM2.setVisibility(0);
                AddNewQuickPaymentActivity.this.unpHX = true;
                AddNewQuickPaymentActivity.this.xINpNt2d.setText(AddNewQuickPaymentActivity.this.pl7gz);
                AddNewQuickPaymentActivity.this.fdmP9GD.setText(AddNewQuickPaymentActivity.this.iKLSkMU1);
                AddNewQuickPaymentActivity.this.jG3Kcwxd.setText(AddNewQuickPaymentActivity.this.qfNLGfG);
                AddNewQuickPaymentActivity.this.nhkrxQ.setText(AddNewQuickPaymentActivity.this.iKLSkMU1);
                AddNewQuickPaymentActivity.this.c7YX1WU9.setText(AddNewQuickPaymentActivity.this.xDFeab8G);
                AddNewQuickPaymentActivity.this.bHQIPFRl(true);
                AddNewQuickPaymentActivity.this.cVesuPTl();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3NdtE(boolean z10) {
        if (z10) {
            this.xnFvJEz.setVisibility(8);
            this.gmzPK.setVisibility(0);
        } else {
            this.xnFvJEz.setVisibility(0);
            this.gmzPK.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aYNvW(CJRBankDetails cJRBankDetails) {
        if (cJRBankDetails.getStatusCode() == null || !cJRBankDetails.getStatusCode().equalsIgnoreCase("SUCCESS") || cJRBankDetails.getResponse() == null) {
            bHQIPFRl(false);
            return;
        }
        bHQIPFRl(true);
        this.lw3QOa.setVisibility(8);
        this.cOkM2.setVisibility(0);
        this.pl7gz = cJRBankDetails.getResponse().getBankName();
        this.fdmP9GD.setText(cJRBankDetails.getResponse().getIfscCode());
        this.xINpNt2d.setText(this.pl7gz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bHQIPFRl(boolean z10) {
        if (z10) {
            this.zYD7SXW6.setText(R.string.verified);
            this.dNE3s.setVisibility(0);
            this.tEbMphw = true;
        } else {
            this.zYD7SXW6.setText(R.string.find_ifsc);
            this.dNE3s.setVisibility(8);
            this.tEbMphw = false;
            this.lw3QOa.setError(getString(R.string.enter_valid_ifsc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cVesuPTl() {
        this.iAc5tE = this.aunfN.getText().toString();
        this.jjhZYMmG = this.lxTJQA.getText().toString();
        if (this.egwiL) {
            String string = this.gzG2nSGx.getText().toString();
            this.dUMDR3 = string;
            if (!p497q7.Lx1jI.xh7Miikf(string, this, false)) {
                this.qLTwSRg.setError(getString(R.string.enter_valid_mobile_number));
                this.gzG2nSGx.requestFocus();
                return;
            }
            StandingInstructionList standingInstructionList = new StandingInstructionList();
            if (!TextUtils.isEmpty(this.jjhZYMmG)) {
                standingInstructionList.setAmount(this.jjhZYMmG);
            }
            standingInstructionList.setType("QUICK_PAYMENTS");
            if (TextUtils.isEmpty(this.iAc5tE)) {
                standingInstructionList.setReminderDisplayName(this.rNBr2J6);
            } else {
                standingInstructionList.setReminderDisplayName(this.iAc5tE);
            }
            SupportingData supportingData = new SupportingData();
            standingInstructionList.setSupportingData(supportingData);
            supportingData.setTagName(this.rNBr2J6);
            supportingData.setTagUrl(this.mmRtg);
            supportingData.setTagId(this.gWHlGdCk);
            supportingData.setPaymentType(SFConstants.PAYTM_CONSUMER);
            supportingData.setBeneficiaryMobileNumber(this.dUMDR3);
            supportingData.setStoreFrontTitle(this.utI2b6);
            jpIDt(standingInstructionList, "wallet");
            return;
        }
        this.xDFeab8G = this.c7YX1WU9.getText().toString();
        if (this.jac3rpKK) {
            if (!this.hPPIn) {
                String string2 = this.jG3Kcwxd.getText().toString();
                if (!TextUtils.isEmpty(string2)) {
                    ut8kMkOs(string2, true);
                    return;
                } else {
                    this.ytgMq.setError("Please verify UPI ID");
                    this.jG3Kcwxd.requestFocus();
                    return;
                }
            }
            this.kTQyJgB = this.jG3Kcwxd.getText().toString();
            StandingInstructionList standingInstructionList2 = new StandingInstructionList();
            if (!TextUtils.isEmpty(this.jjhZYMmG)) {
                standingInstructionList2.setAmount(this.jjhZYMmG);
            }
            standingInstructionList2.setType("QUICK_PAYMENTS");
            if (TextUtils.isEmpty(this.iAc5tE)) {
                standingInstructionList2.setReminderDisplayName(this.rNBr2J6);
            } else {
                standingInstructionList2.setReminderDisplayName(this.iAc5tE);
            }
            SupportingData supportingData2 = new SupportingData();
            standingInstructionList2.setSupportingData(supportingData2);
            supportingData2.setTagName(this.rNBr2J6);
            supportingData2.setTagUrl(this.mmRtg);
            supportingData2.setTagId(this.gWHlGdCk);
            supportingData2.setPaymentType(SFConstants.PAYTM_CONSUMER);
            supportingData2.setBeneficiaryUpiAddress(this.kTQyJgB);
            supportingData2.setBeneficiaryName(this.xDFeab8G);
            jpIDt(standingInstructionList2, "vpa");
            return;
        }
        this.qfNLGfG = this.jG3Kcwxd.getText().toString();
        this.iKLSkMU1 = this.nhkrxQ.getText().toString();
        if (!p601tl.LNd998w.ivfTYNl(this.qfNLGfG)) {
            this.ytgMq.setError(getString(R.string.wallet_account_number_error));
            this.jG3Kcwxd.requestFocus();
            return;
        }
        if (!this.tEbMphw) {
            this.lw3QOa.setError(getString(R.string.wallet_ifsc_code_error));
            this.nhkrxQ.requestFocus();
            return;
        }
        StandingInstructionList standingInstructionList3 = new StandingInstructionList();
        if (!TextUtils.isEmpty(this.jjhZYMmG)) {
            standingInstructionList3.setAmount(this.jjhZYMmG);
        }
        standingInstructionList3.setType("QUICK_PAYMENTS");
        if (TextUtils.isEmpty(this.iAc5tE)) {
            standingInstructionList3.setReminderDisplayName(this.rNBr2J6);
        } else {
            standingInstructionList3.setReminderDisplayName(this.iAc5tE);
        }
        SupportingData supportingData3 = new SupportingData();
        standingInstructionList3.setSupportingData(supportingData3);
        supportingData3.setTagName(this.rNBr2J6);
        supportingData3.setTagUrl(this.mmRtg);
        supportingData3.setTagId(this.gWHlGdCk);
        supportingData3.setPaymentType(SFConstants.PAYTM_CONSUMER);
        supportingData3.setBeneficiaryAccountNumber(this.qfNLGfG);
        supportingData3.setBeneficiaryIfscCode(this.iKLSkMU1);
        supportingData3.setBeneficiaryName(this.xDFeab8G);
        supportingData3.setBeneficiaryBankName(this.pl7gz);
        jpIDt(standingInstructionList3, "bank_account");
    }

    private void idA9qq() {
        if (p497q7.LNd998w.dhljW(this)) {
            p601tl.LNd998w.zDWsfFRp(this, new N1vNRFSd());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jm5yZfKh() {
        this.qLTwSRg.setError(null);
        this.lw3QOa.setError(null);
        this.ytgMq.setError(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loUCr(String str) {
        if (TextUtils.isEmpty(str) || !p497q7.LNd998w.dhljW(this)) {
            return;
        }
        qH1ZRC(true);
        p601tl.LNd998w.eLbhX59K(this, str, new RFQ3AA8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mOqPmzTu(String str, String str2, boolean z10) {
        showProgressDialog(this, getResources().getString(R.string.verifying));
        ngYtJ1cC(this, str2, this.rVVCuD, this.rIHX3, str, new AAnYcst(z10, "You have entered an incorrect UPI ID"));
    }

    private void pWVfDNv() {
        this.lw3QOa.setError(null);
        p497q7.Lx1jI.mO2eijT(this);
        if (this.zYD7SXW6.getText().toString().equalsIgnoreCase(getResources().getString(R.string.verify))) {
            if (p497q7.LNd998w.dhljW(this)) {
                loUCr(this.nhkrxQ.getText().toString());
                return;
            } else {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
                return;
            }
        }
        if (this.zYD7SXW6.getText().toString().equalsIgnoreCase(getResources().getString(R.string.find_ifsc))) {
            Intent intent = new Intent(this, (Class<?>) AJRConfirmIFSCActivity.class);
            intent.putExtra(p497q7.SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
            startActivityForResult(intent, 101);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qH1ZRC(boolean z10) {
        if (!z10) {
            this.tsE7SX.setVisibility(8);
            this.zYD7SXW6.setVisibility(0);
        } else {
            this.tsE7SX.setVisibility(0);
            this.zYD7SXW6.setVisibility(8);
            this.dNE3s.setVisibility(8);
        }
    }

    private void rezJjFJo(Intent intent) {
        this.xnFvJEz.setVisibility(8);
        if (intent != null) {
            this.vzUOf = intent.getBooleanExtra("is_other_default_quick_pay", false);
            if (intent.hasExtra(p497q7.SFMiYa.TAG_NAME)) {
                String stringExtra = intent.getStringExtra(p497q7.SFMiYa.TAG_NAME);
                this.rNBr2J6 = stringExtra;
                this.vo5p9AUA.setText(stringExtra);
                ((TextView) findViewById(R.id.qp_message)).setText(getResources().getString(R.string.aqp_message));
            }
            if (intent.hasExtra(p497q7.SFMiYa.TAG_URL)) {
                String stringExtra2 = intent.getStringExtra(p497q7.SFMiYa.TAG_URL);
                this.mmRtg = stringExtra2;
                if (TextUtils.isEmpty(stringExtra2)) {
                    this.vskcqLTQ.setImageResource(R.drawable.ic_other);
                } else {
                    com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).pIeOLUO0(this.mmRtg).oFBLnx7(this.vskcqLTQ);
                }
            }
            if (intent.hasExtra("tag_id")) {
                this.gWHlGdCk = intent.getStringExtra("tag_id");
            }
            if (intent.hasExtra("tag_title")) {
                this.utI2b6 = intent.getStringExtra("tag_title");
                this.kEFka3.setHint(this.utI2b6 + "'s " + getString(R.string.qp_name_optional));
            }
            if (intent.hasExtra("view_id")) {
                hbAvDA5(intent.getStringExtra("view_id"));
            }
            if (this.vzUOf) {
                this.sRtu3PUY.setHint(getString(R.string.qp_enter_amount_optional));
            } else {
                this.sRtu3PUY.setHint(String.format(getString(R.string.qp_enter_amount_for), this.rNBr2J6));
            }
            h8vFiYqL(this.vzUOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ut8kMkOs(String str, boolean z10) {
        if (!p497q7.LNd998w.dhljW(this)) {
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
            return;
        }
        this.ytgMq.setError(null);
        p497q7.Lx1jI.mO2eijT(this);
        if (yfybksym(str)) {
            if (!str.toLowerCase().contains(".com")) {
                mOqPmzTu(str, p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, z10);
                return;
            }
            String strEszJ2B0a = p395mq.MY3jR.eszJ2B0a(str);
            JmXmcSi jmXmcSi = new JmXmcSi(this);
            jmXmcSi.zDWsfFRp(String.format(getString(R.string.did_you_mean_to_enter_quick), strEszJ2B0a));
            jmXmcSi.eLbhX59K(-1, SDKConstants.GA_YES, new SFMiYa(jmXmcSi, strEszJ2B0a, z10));
            jmXmcSi.eLbhX59K(-2, SDKConstants.GA_NO, new U080F(jmXmcSi, z10));
            jmXmcSi.show();
        }
    }

    private boolean yfybksym(String str) {
        if (TextUtils.isEmpty(str)) {
            this.ytgMq.setError(getString(R.string.upi_empty_vpa_error));
            return false;
        }
        if (str.length() > 255) {
            this.ytgMq.setError(getString(R.string.upi_vpa_length_breach));
            return false;
        }
        if (str.matches("[a-zA-Z0-9.-]+@[a-zA-Z0-9.-]+")) {
            return true;
        }
        this.ytgMq.setError(getString(R.string.upi_invalid_upi));
        return false;
    }

    private void ymaVJO() {
        findViewById(R.id.qp_back_iv).setOnClickListener(this);
        ((RadioGroup) findViewById(R.id.qp_select_rg)).setOnCheckedChangeListener(this.xKNXp);
        this.jG3Kcwxd.addTextChangedListener(this.w8CBmK);
        this.jG3Kcwxd.setThreshold(1);
        this.jG3Kcwxd.setOnEditorActionListener(this.t6vEnjR);
        this.lxTJQA.setOnFocusChangeListener(this.pJRO5);
        this.aunfN.setOnFocusChangeListener(this.v89owQ);
        this.gmzPK.setOnClickListener(this);
        this.zYD7SXW6.setOnClickListener(this);
        findViewById(R.id.qp_add_tv).setOnClickListener(this);
        this.aunfN.addTextChangedListener(this.yTL1Gt);
        this.gzG2nSGx.addTextChangedListener(this.yTL1Gt);
        this.nhkrxQ.addTextChangedListener(this.cYUiV);
        this.cOkM2.setOnClickListener(this);
    }

    private void z8FYmQ() {
        this.vo5p9AUA = (TextView) findViewById(R.id.qp_name_tv);
        this.vskcqLTQ = (ImageView) findViewById(R.id.qp_icon_iv);
        this.dNE3s = (ImageView) findViewById(R.id.qp_ifsc_verified_iv);
        this.i2VlO = (LinearLayout) findViewById(R.id.qp_bank_ll);
        this.zigsCJW = (RelativeLayout) findViewById(R.id.qp_wallet_ll);
        this.ca3iT = (RadioButton) findViewById(R.id.qp_account_rb);
        this.bBHqyf = (RadioButton) findViewById(R.id.qp_paytm_rb);
        this.jG3Kcwxd = (AutoCompleteTextView) findViewById(R.id.qp_account_number_et);
        this.xnFvJEz = (RelativeLayout) findViewById(R.id.qp_ifsc_layout);
        this.ytgMq = (TextInputLayout) findViewById(R.id.qp_account_vpa_til);
        this.gmzPK = (TextView) findViewById(R.id.qp_verify_vpa_tv);
        this.zYD7SXW6 = (TextView) findViewById(R.id.qp_ifsc_state_tv);
        AppCompatEditText appCompatEditText = (AppCompatEditText) findViewById(R.id.qp_ifsc_et);
        this.nhkrxQ = appCompatEditText;
        appCompatEditText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(11)});
        this.lw3QOa = (TextInputLayout) findViewById(R.id.qp_ifsc_til);
        this.qLTwSRg = (TextInputLayout) findViewById(R.id.qp_mobile_number_til);
        this.gzG2nSGx = (AppCompatEditText) findViewById(R.id.qp_mobile_number_et);
        this.sRtu3PUY = (TextInputLayout) findViewById(R.id.qp_amounnt_til);
        this.lxTJQA = (AppCompatEditText) findViewById(R.id.qp_amount_et);
        this.kEFka3 = (TextInputLayout) findViewById(R.id.qp_name_til);
        this.aunfN = (AppCompatEditText) findViewById(R.id.qp_name_et);
        this.c7YX1WU9 = (AppCompatEditText) findViewById(R.id.qp_account_name_et);
        this.pz7TsV = (ImageView) findViewById(R.id.qp_vpa_verified_iv);
        this.tsE7SX = (ProgressBar) findViewById(R.id.qp_ifsc_progress);
        this.cOkM2 = (RelativeLayout) findViewById(R.id.ifsc_value_rl);
        this.fdmP9GD = (TextView) findViewById(R.id.ifsc_verified_value);
        this.xINpNt2d = (TextView) findViewById(R.id.bank_verified_value);
    }

    public final void h8vFiYqL(boolean z10) {
        this.kEFka3.setVisibility(z10 ? 8 : 0);
    }

    public final void hbAvDA5(String str) {
        if (String.valueOf(p601tl.XbU7b.BUSINESS.getCategoryId()).equalsIgnoreCase(str)) {
            findViewById(R.id.qp_select_rg).setVisibility(8);
        } else {
            findViewById(R.id.qp_select_rg).setVisibility(0);
        }
    }

    public final void jpIDt(StandingInstructionList standingInstructionList, String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("addQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            HashMap map = new HashMap();
            map.put("Authorization", O0DWnU.oZ7qYn(this));
            try {
                JSONObject jSONObject = new JSONObject(new Gson().toJson(standingInstructionList));
                showProgressDialog(this, getResources().getString(R.string.loading));
                p601tl.LNd998w.aXYSYCVY(this, strMO2eijT, new LNd998w(standingInstructionList, str, "Error"), map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    public final void ngYtJ1cC(Context context, String str, String str2, String str3, String str4, p352le.AAnYcst aAnYcst) {
        Rn.MY3jR.zDWsfFRp(context).aXYSYCVY(new MY3jR(aAnYcst), str3, str4, str, str2);
    }

    public final void oXeC8(String str, long j10) {
        qg4zObi("frequent_payment_button_clicked", str, this.rNBr2J6);
        Intent intent = new Intent(this, (Class<?>) QuickPaymentResultActivity.class);
        intent.putExtra("pay_mode", str);
        intent.putExtra("si_id", j10);
        intent.putExtra("name", this.rNBr2J6);
        intent.putExtra(p497q7.SFMiYa.TAG_URL, this.mmRtg);
        if (!TextUtils.isEmpty(this.jjhZYMmG)) {
            intent.putExtra("amount", this.jjhZYMmG);
        }
        if ("bank_account".equalsIgnoreCase(str)) {
            intent.putExtra("holder_name", this.xDFeab8G);
            intent.putExtra("account_number", this.qfNLGfG);
            intent.putExtra("ifsc_code", this.iKLSkMU1);
            intent.putExtra("bannk_name", this.pl7gz);
        } else if ("wallet".equalsIgnoreCase(str)) {
            intent.putExtra(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, this.dUMDR3);
        } else if ("vpa".equalsIgnoreCase(str)) {
            intent.putExtra("vpa_address", this.kTQyJgB);
            intent.putExtra("holder_name", this.xDFeab8G);
        }
        startActivity(intent);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.qp_back_iv) {
            finish();
            return;
        }
        if (id2 == R.id.qp_verify_vpa_tv) {
            String string = this.jG3Kcwxd.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ut8kMkOs(string, false);
            return;
        }
        if (id2 == R.id.qp_ifsc_state_tv) {
            pWVfDNv();
            return;
        }
        if (id2 == R.id.qp_add_tv) {
            cVesuPTl();
        } else if (id2 == R.id.ifsc_value_rl) {
            this.cOkM2.setVisibility(8);
            this.lw3QOa.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_add_new_quick_payment);
        net.one97.paytm.gtm.LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_APPVIEW_PERSONAL_PAYMENT_CATEGORY, "homescreen", this);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        setStatusBarColor(getResources().getColor(R.color.white));
        z8FYmQ();
        ymaVJO();
        idA9qq();
        rezJjFJo(getIntent());
        qg4zObi("category_screen_loaded", this.rNBr2J6, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CJRVolley.getRequestQueue(this).cancelAll(this.rIHX3);
    }

    public final void qg4zObi(String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str3)) {
                net.one97.paytm.gtm.LNd998w.tLvuDX9(this, Ac.RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, str, str2, str3, null, Ac.RFQ3AA8.GTM_APPVIEW_PERSONAL_PAYMENT_CATEGORY, "homescreen");
            } else {
                net.one97.paytm.gtm.LNd998w.tV9jQB5(this, Ac.RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, str, str2, null, Ac.RFQ3AA8.GTM_APPVIEW_PERSONAL_PAYMENT_CATEGORY, "homescreen");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 101) {
            if (intent != null) {
                String str = jGfEYZZVjlBl.WrnSheNLxg;
                if (!TextUtils.isEmpty(intent.getStringExtra(str))) {
                    this.pl7gz = intent.getStringExtra("intent_extra_bank_name");
                    this.lw3QOa.setVisibility(8);
                    this.cOkM2.setVisibility(0);
                    this.xINpNt2d.setText(this.pl7gz);
                    this.fdmP9GD.setText(intent.getStringExtra(str));
                    bHQIPFRl(true);
                    return;
                }
            }
            bHQIPFRl(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements TextWatcher {
        public GU39Hcg() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            AddNewQuickPaymentActivity.this.jm5yZfKh();
            if (AddNewQuickPaymentActivity.this.hPPIn) {
                AddNewQuickPaymentActivity.this.hPPIn = false;
                AddNewQuickPaymentActivity.this.pz7TsV.setVisibility(8);
            }
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            if (p497q7.Lx1jI.yxejkub(charSequence.toString())) {
                AddNewQuickPaymentActivity.this.jac3rpKK = true;
                AddNewQuickPaymentActivity.this.a3NdtE(true);
            } else {
                AddNewQuickPaymentActivity.this.jac3rpKK = false;
                AddNewQuickPaymentActivity.this.a3NdtE(false);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements TextWatcher {
        public HicDZW() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            AddNewQuickPaymentActivity.this.jm5yZfKh();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements PaytmCommonApiListener {
        public N1vNRFSd() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRKYCBeneficiaryBase)) {
                return;
            }
            ArrayList<BeneficiaryEntity> beneficiariesList = ((CJRKYCBeneficiaryBase) iJRPaytmDataModel).getBeneficiariesList();
            if (beneficiariesList != null) {
                for (BeneficiaryEntity beneficiaryEntity : beneficiariesList) {
                    BeneficiaryEntity.InstrumentPreferences instrumentPreferences = beneficiaryEntity.instrumentPreferences;
                    if (instrumentPreferences.otherBank != null || instrumentPreferences.upi != null) {
                        AddNewQuickPaymentActivity.this.x7Pg0Y.add(beneficiaryEntity);
                    }
                }
            }
            if (AddNewQuickPaymentActivity.this.pLwVUFgf != null) {
                AddNewQuickPaymentActivity.this.pLwVUFgf.osx7Pl0E(AddNewQuickPaymentActivity.this.x7Pg0Y);
                return;
            }
            AddNewQuickPaymentActivity addNewQuickPaymentActivity = AddNewQuickPaymentActivity.this;
            AddNewQuickPaymentActivity addNewQuickPaymentActivity2 = AddNewQuickPaymentActivity.this;
            addNewQuickPaymentActivity.pLwVUFgf = new net.one97.paytm.quickpay.adapter.RFQ3AA8(addNewQuickPaymentActivity2, addNewQuickPaymentActivity2.x7Pg0Y);
            AddNewQuickPaymentActivity.this.jG3Kcwxd.setAdapter(AddNewQuickPaymentActivity.this.pLwVUFgf);
            AddNewQuickPaymentActivity.this.jG3Kcwxd.setOnItemClickListener(AddNewQuickPaymentActivity.this.gCEutX);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements TextWatcher {
        public JQAVH() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            AddNewQuickPaymentActivity.this.dNE3s.setVisibility(8);
            if (AddNewQuickPaymentActivity.this.tEbMphw) {
                AddNewQuickPaymentActivity.this.tEbMphw = false;
            }
            if (TextUtils.isEmpty(string)) {
                AddNewQuickPaymentActivity.this.zYD7SXW6.setText(R.string.find_ifsc);
                AddNewQuickPaymentActivity.this.zYD7SXW6.setVisibility(0);
            } else if (TextUtils.isEmpty(string) || string.length() != 11) {
                AddNewQuickPaymentActivity.this.zYD7SXW6.setText(AddNewQuickPaymentActivity.this.getString(R.string.verify));
            } else {
                AddNewQuickPaymentActivity.this.loUCr(string);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            AddNewQuickPaymentActivity.this.jm5yZfKh();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
