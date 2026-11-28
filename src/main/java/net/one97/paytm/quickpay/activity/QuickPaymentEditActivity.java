package net.one97.paytm.quickpay.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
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
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.common.entity.beneficiaryModels.CJRKYCBeneficiaryBase;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.wallet.CJRBankDetails;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.quickpay.widget.datetimepicker.view.DateTimeView;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickPaymentEditActivity extends QuickPaymentActivity implements View.OnClickListener, p661vl.AAnYcst {
    public ImageView aunfN;
    public int bBHqyf;
    public TextView c7YX1WU9;
    public StandingInstructionList cOkM2;
    public AppCompatEditText ca3iT;
    public AppCompatEditText dNE3s;
    public boolean egwiL;
    public TextInputLayout fdmP9GD;
    public boolean gWHlGdCk;
    public TextInputLayout gmzPK;
    public ImageView gzG2nSGx;
    public boolean hPPIn;
    public AppCompatEditText i2VlO;
    public RelativeLayout iAc5tE;
    public AutoCompleteTextView iKLSkMU1;
    public U080F jG3Kcwxd;
    public TextView jac3rpKK;
    public SupportingData jjhZYMmG;
    public LinearLayout kEFka3;
    public RelativeLayout kTQyJgB;
    public RadioButton lw3QOa;
    public TextView lxTJQA;
    public boolean mmRtg;
    public ImageView nhkrxQ;
    public LinearLayout pLwVUFgf;
    public net.one97.paytm.quickpay.adapter.RFQ3AA8 pl7gz;
    public AppCompatEditText pz7TsV;
    public TextView qIFPdAS;
    public RelativeLayout qLTwSRg;
    public RelativeLayout qfNLGfG;
    public TextView rIHX3;
    public TextView rVVCuD;
    public String tsE7SX;
    public TextView unpHX;
    public LinearLayout utI2b6;
    public TextInputLayout vo5p9AUA;
    public AppCompatEditText vskcqLTQ;
    public ProgressBar vzUOf;
    public TextInputLayout xINpNt2d;
    public String xnFvJEz;
    public RadioButton ytgMq;
    public TextInputLayout zYD7SXW6;
    public AppCompatEditText zigsCJW;
    public final int sRtu3PUY = 301;
    public String tEbMphw = "";
    public boolean rNBr2J6 = true;
    public final int xDFeab8G = 201;
    public ArrayList dUMDR3 = new ArrayList();
    public final int x7Pg0Y = 202;
    public final char lMYBjm1Z = ' ';
    public String fhDfH = "Something went wrong";
    public String xKNXp = "Error";
    public String w8CBmK = "You have entered an incorrect UPI ID";
    public TextWatcher yTL1Gt = new XbU7b();
    public TextWatcher cYUiV = new JQAVH();
    public RadioGroup.OnCheckedChangeListener v89owQ = new MY3jR();
    public TextWatcher pJRO5 = new AAnYcst();
    public TextView.OnEditorActionListener t6vEnjR = new RFQ3AA8();
    public AdapterView.OnItemClickListener gCEutX = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public Bv3FS(JmXmcSi jmXmcSi, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
            quickPaymentEditActivity.pShAnnp(quickPaymentEditActivity.iKLSkMU1.getText().toString(), p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements PaytmCommonApiListener {
        public GU39Hcg() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickPaymentEditActivity.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(QuickPaymentEditActivity.this, null, null, networkCustomError, false, false);
            } else {
                QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                quickPaymentEditActivity.gmzPK(quickPaymentEditActivity.xKNXp, QuickPaymentEditActivity.this.fhDfH);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                QuickPaymentEditActivity.this.removeProgressDialog();
                QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                quickPaymentEditActivity.gmzPK(quickPaymentEditActivity.xKNXp, QuickPaymentEditActivity.this.fhDfH);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() == 200) {
                QuickPaymentEditActivity quickPaymentEditActivity2 = QuickPaymentEditActivity.this;
                quickPaymentEditActivity2.dJso1(quickPaymentEditActivity2.cOkM2.getId());
                return;
            }
            QuickPaymentEditActivity.this.removeProgressDialog();
            String responseMessage = quickPayAddResponse.getResponseMessage();
            if (TextUtils.isEmpty(responseMessage)) {
                responseMessage = QuickPaymentEditActivity.this.fhDfH;
            }
            QuickPaymentEditActivity quickPaymentEditActivity3 = QuickPaymentEditActivity.this;
            quickPaymentEditActivity3.gmzPK(quickPaymentEditActivity3.xKNXp, responseMessage);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements PaytmCommonApiListener {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements QuickPaymentActivity.W7Cnq5 {
            public MY3jR() {
            }

            @Override // net.one97.paytm.quickpay.activity.QuickPaymentActivity.W7Cnq5
            public void eszJ2B0a() {
                Intent intent = new Intent();
                intent.putExtra("instruction_entity", QuickPaymentEditActivity.this.cOkM2);
                QuickPaymentEditActivity.this.setResult(-1, intent);
                QuickPaymentEditActivity.this.finish();
            }
        }

        public HicDZW() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickPaymentEditActivity.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(QuickPaymentEditActivity.this, null, null, networkCustomError, false, false);
            } else {
                QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                quickPaymentEditActivity.gmzPK(quickPaymentEditActivity.xKNXp, QuickPaymentEditActivity.this.fhDfH);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickPaymentEditActivity.this.removeProgressDialog();
            if (iJRPaytmDataModel == null) {
                QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                quickPaymentEditActivity.gmzPK(quickPaymentEditActivity.xKNXp, QuickPaymentEditActivity.this.fhDfH);
                return;
            }
            QuickListResponse quickListResponse = (QuickListResponse) iJRPaytmDataModel;
            Payload payload = quickListResponse.getPayload();
            if (payload == null || payload.getStandingInstructionList() == null || payload.getStandingInstructionList().size() <= 0) {
                String responseMessage = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = QuickPaymentEditActivity.this.fhDfH;
                }
                QuickPaymentEditActivity quickPaymentEditActivity2 = QuickPaymentEditActivity.this;
                quickPaymentEditActivity2.gmzPK(quickPaymentEditActivity2.xKNXp, responseMessage);
                return;
            }
            StandingInstructionList standingInstructionList = payload.getStandingInstructionList().get(0);
            if (standingInstructionList != null) {
                p540rl.MY3jR.eszJ2B0a(QuickPaymentEditActivity.this, standingInstructionList);
                net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().jAM6dcNA(standingInstructionList);
                QuickPaymentEditActivity quickPaymentEditActivity3 = QuickPaymentEditActivity.this;
                quickPaymentEditActivity3.nimiGA(quickPaymentEditActivity3, quickPaymentEditActivity3.getResources().getString(R.string.qp_edited_successfully), new MY3jR());
                return;
            }
            String responseMessage2 = quickListResponse.getResponseMessage();
            if (TextUtils.isEmpty(responseMessage2)) {
                responseMessage2 = QuickPaymentEditActivity.this.fhDfH;
            }
            QuickPaymentEditActivity quickPaymentEditActivity4 = QuickPaymentEditActivity.this;
            quickPaymentEditActivity4.gmzPK(quickPaymentEditActivity4.xKNXp, responseMessage2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PaytmCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (networkCustomError != null) {
                if (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403) {
                    UvR31Td.wtGiK9b(QuickPaymentEditActivity.this, null, null, networkCustomError, false, false);
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRKYCBeneficiaryBase) {
                ArrayList<BeneficiaryEntity> beneficiariesList = ((CJRKYCBeneficiaryBase) iJRPaytmDataModel).getBeneficiariesList();
                if (beneficiariesList != null) {
                    for (BeneficiaryEntity beneficiaryEntity : beneficiariesList) {
                        BeneficiaryEntity.InstrumentPreferences instrumentPreferences = beneficiaryEntity.instrumentPreferences;
                        if (instrumentPreferences.otherBank != null || instrumentPreferences.upi != null) {
                            QuickPaymentEditActivity.this.dUMDR3.add(beneficiaryEntity);
                        }
                    }
                }
                if (QuickPaymentEditActivity.this.pl7gz != null) {
                    QuickPaymentEditActivity.this.pl7gz.osx7Pl0E(QuickPaymentEditActivity.this.dUMDR3);
                    return;
                }
                QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                QuickPaymentEditActivity quickPaymentEditActivity2 = QuickPaymentEditActivity.this;
                quickPaymentEditActivity.pl7gz = new net.one97.paytm.quickpay.adapter.RFQ3AA8(quickPaymentEditActivity2, quickPaymentEditActivity2.dUMDR3);
                QuickPaymentEditActivity.this.iKLSkMU1.setAdapter(QuickPaymentEditActivity.this.pl7gz);
                QuickPaymentEditActivity.this.iKLSkMU1.setOnItemClickListener(QuickPaymentEditActivity.this.gCEutX);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements View.OnClickListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public Lx1jI(JmXmcSi jmXmcSi, String str, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = str;
            this.gmzPK = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            QuickPaymentEditActivity.this.iKLSkMU1.setText(this.vo5p9AUA);
            QuickPaymentEditActivity.this.pShAnnp(this.vo5p9AUA, p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RadioGroup.OnCheckedChangeListener {
        public MY3jR() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            QuickPaymentEditActivity.this.utI2b6.setVisibility(8);
            if (i10 == R.id.qp_paytm_rb) {
                if (QuickPaymentEditActivity.this.jG3Kcwxd == null || QuickPaymentEditActivity.this.jG3Kcwxd.getType() != U080F.WALLET.type) {
                    QuickPaymentEditActivity.this.idA9qq(true, true);
                    QuickPaymentEditActivity.this.utI2b6.setVisibility(8);
                    return;
                } else {
                    QuickPaymentEditActivity.this.utI2b6.setVisibility(0);
                    QuickPaymentEditActivity.this.idA9qq(true, false);
                    return;
                }
            }
            if ((QuickPaymentEditActivity.this.jG3Kcwxd == null || QuickPaymentEditActivity.this.jG3Kcwxd.getType() != U080F.UPI.type) && ((QuickPaymentEditActivity.this.jG3Kcwxd == null || QuickPaymentEditActivity.this.jG3Kcwxd.getType() != U080F.BANK.type) && (QuickPaymentEditActivity.this.jG3Kcwxd == null || QuickPaymentEditActivity.this.jG3Kcwxd.getType() != U080F.BANKWITHIFSCVERIFIED.type))) {
                QuickPaymentEditActivity.this.idA9qq(false, true);
                QuickPaymentEditActivity.this.utI2b6.setVisibility(8);
            } else {
                QuickPaymentEditActivity.this.utI2b6.setVisibility(0);
                QuickPaymentEditActivity.this.idA9qq(false, false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements AdapterView.OnItemClickListener {
        public N1vNRFSd() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            IJRPaytmDataModel item = ((net.one97.paytm.quickpay.adapter.RFQ3AA8) adapterView.getAdapter()).getItem(i10);
            if (item instanceof BeneficiaryEntity) {
                BeneficiaryEntity.InstrumentPreferences instrumentPreferences = ((BeneficiaryEntity) item).instrumentPreferences;
                BeneficiaryEntity.OtherBank otherBank = instrumentPreferences.otherBank;
                if (otherBank != null) {
                    BeneficiaryEntity.OtherBankAccountDetail otherBankAccountDetail = otherBank.accounts.get(0).accountDetail;
                    QuickPaymentEditActivity.this.tsE7SX = otherBankAccountDetail.bankName;
                    QuickPaymentEditActivity.this.fdmP9GD.setVisibility(8);
                    QuickPaymentEditActivity.this.kTQyJgB.setVisibility(0);
                    QuickPaymentEditActivity.this.rNBr2J6 = true;
                    QuickPaymentEditActivity.this.jac3rpKK.setText(QuickPaymentEditActivity.this.tsE7SX);
                    QuickPaymentEditActivity.this.unpHX.setText(otherBankAccountDetail.ifscCode);
                    QuickPaymentEditActivity.this.iKLSkMU1.setText(otherBankAccountDetail.accountNumber);
                    QuickPaymentEditActivity.this.i2VlO.setText(otherBankAccountDetail.ifscCode);
                    QuickPaymentEditActivity.this.zigsCJW.setText(otherBankAccountDetail.accountHolderName);
                    QuickPaymentEditActivity.this.fl0uGCpi(true);
                    QuickPaymentEditActivity.this.iKLSkMU1.setSelection(QuickPaymentEditActivity.this.iKLSkMU1.getText().length());
                    return;
                }
                BeneficiaryEntity.UPI upi = instrumentPreferences.upi;
                if (upi != null) {
                    BeneficiaryEntity.UPIAccountDetail uPIAccountDetail = upi.accounts.get(0).accountDetail;
                    QuickPaymentEditActivity.this.fdmP9GD.setVisibility(8);
                    QuickPaymentEditActivity.this.iKLSkMU1.setText(uPIAccountDetail.vpa);
                    QuickPaymentEditActivity.this.i2VlO.setText((CharSequence) null);
                    QuickPaymentEditActivity.this.zigsCJW.setText(uPIAccountDetail.accountHolderName);
                    QuickPaymentEditActivity.this.gWHlGdCk = true;
                    QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                    quickPaymentEditActivity.hPPIn = true;
                    quickPaymentEditActivity.gzG2nSGx.setVisibility(0);
                    QuickPaymentEditActivity.this.lxTJQA.setVisibility(8);
                    QuickPaymentEditActivity.this.iKLSkMU1.setSelection(QuickPaymentEditActivity.this.iKLSkMU1.getText().length());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements TextView.OnEditorActionListener {
        public RFQ3AA8() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return true;
            }
            if (!QuickPaymentEditActivity.this.gWHlGdCk) {
                p497q7.Lx1jI.mO2eijT(QuickPaymentEditActivity.this);
                return true;
            }
            String string = QuickPaymentEditActivity.this.iKLSkMU1.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            QuickPaymentEditActivity.this.jm5yZfKh(string, false);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements p352le.MY3jR {
        public SFMiYa() {
        }

        @Override // p352le.MY3jR
        public void mTWLV(NetworkCustomError networkCustomError) {
            QuickPaymentEditActivity.this.z8FYmQ(false);
            QuickPaymentEditActivity.this.fl0uGCpi(false);
            if (networkCustomError != null) {
                if (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403) {
                    UvR31Td.wtGiK9b(QuickPaymentEditActivity.this, null, null, networkCustomError, false, false);
                }
            }
        }

        @Override // p352le.MY3jR
        public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickPaymentEditActivity.this.z8FYmQ(false);
            QuickPaymentEditActivity.this.sKXAQ1t((CJRBankDetails) iJRPaytmDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum U080F {
        WALLET(0),
        BANK(1),
        BANKWITHIFSCVERIFIED(2),
        UPI(3);

        private int type;

        U080F(int i10) {
            this.type = i10;
        }

        public int getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements p148ep.MY3jR.InterfaceC1351MY3jR {
        public final /* synthetic */ boolean eszJ2B0a;

        public VVpVRy(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            QuickPaymentEditActivity.this.removeProgressDialog();
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (!aAnYcst.isSuccess() || !"0".equalsIgnoreCase(aAnYcst.getResponse())) {
                    QuickPaymentEditActivity.this.zYD7SXW6.setError(QuickPaymentEditActivity.this.w8CBmK);
                    return;
                }
                String str = (String) aAnYcst.getMobileAppData();
                if (str.toLowerCase().contains("success")) {
                    String strSubstring = str.substring(str.indexOf(p497q7.SFMiYa.EQUAL_TO) + 1);
                    if (TextUtils.isEmpty(strSubstring)) {
                        QuickPaymentEditActivity.this.zYD7SXW6.setError(QuickPaymentEditActivity.this.w8CBmK);
                        return;
                    }
                    QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
                    quickPaymentEditActivity.hPPIn = true;
                    quickPaymentEditActivity.gzG2nSGx.setVisibility(0);
                    QuickPaymentEditActivity.this.lxTJQA.setVisibility(8);
                    QuickPaymentEditActivity.this.zigsCJW.setText(strSubstring);
                    if (this.eszJ2B0a) {
                        QuickPaymentEditActivity.this.lCjgB6Qn();
                    }
                }
            }
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            QuickPaymentEditActivity.this.removeProgressDialog();
            QuickPaymentEditActivity.this.zYD7SXW6.setError(QuickPaymentEditActivity.this.w8CBmK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements B7.RFQ3AA8 {
        public W7Cnq5() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            QuickPaymentEditActivity.this.qfNLGfG.setBackground(QuickPaymentEditActivity.this.getResources().getDrawable(R.drawable.circle_grey));
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            QuickPaymentEditActivity.this.qfNLGfG.setBackground(QuickPaymentEditActivity.this.getResources().getDrawable(R.drawable.placeholder_quick_default));
        }
    }

    private void cVesuPTl() {
        findViewById(R.id.qpe_save_tv).setOnClickListener(this);
        findViewById(R.id.p2p_cp_contact_iv).setOnClickListener(this);
        this.vskcqLTQ.addTextChangedListener(this.yTL1Gt);
        this.pz7TsV.addTextChangedListener(this.yTL1Gt);
        findViewById(R.id.qp_verify_vpa_tv).setOnClickListener(this);
        findViewById(R.id.qp_ifsc_state_tv).setOnClickListener(this);
        ((RadioGroup) findViewById(R.id.qp_select_rg)).setOnCheckedChangeListener(this.v89owQ);
        this.i2VlO.addTextChangedListener(this.cYUiV);
        this.iKLSkMU1.addTextChangedListener(this.pJRO5);
        this.iKLSkMU1.setOnEditorActionListener(this.t6vEnjR);
        this.kTQyJgB.setOnClickListener(this);
        findViewById(R.id.qp_back_iv).setOnClickListener(this);
        this.qIFPdAS.setOnClickListener(this);
    }

    private void contactPicked(Intent intent) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = getContentResolver().query(intent.getData(), null, null, null, null);
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex("data1");
                int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                String string = cursorQuery.getString(columnIndex);
                cursorQuery.getString(columnIndex2);
                String strEgsKh = p454op.MY3jR.egsKh(string);
                if (strEgsKh.length() > 10) {
                    strEgsKh = p454op.MY3jR.zDWsfFRp(this, strEgsKh);
                }
                if (!isValidMobile(strEgsKh)) {
                    if (strEgsKh.length() > 5) {
                        strEgsKh = strEgsKh.replace(" ", "");
                    }
                    this.dNE3s.setText(strEgsKh);
                    AppCompatEditText appCompatEditText = this.dNE3s;
                    appCompatEditText.setSelection(appCompatEditText.getText().length());
                } else if (strEgsKh.length() > 5) {
                    String strReplace = strEgsKh.replace(" ", "");
                    this.dNE3s.setText(strReplace);
                    this.dNE3s.setSelection(strReplace.length());
                } else {
                    this.dNE3s.setText(strEgsKh.replace(" ", ""));
                    this.dNE3s.setSelection(strEgsKh.length());
                }
                if (cursorQuery.isClosed()) {
                    return;
                }
                cursorQuery.close();
            } catch (Exception e10) {
                e10.getMessage();
                if (0 == 0 || cursor.isClosed()) {
                    return;
                }
                cursor.close();
            }
        } catch (Throwable th2) {
            if (0 == 0 || cursor.isClosed()) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dJso1(String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Authorization", O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strMO2eijT + "&siId=" + str, new HicDZW(), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    private void gYrer6() {
        this.vo5p9AUA = (TextInputLayout) findViewById(R.id.qpe_amount_til);
        this.vskcqLTQ = (AppCompatEditText) findViewById(R.id.qpe_amount_et);
        this.gmzPK = (TextInputLayout) findViewById(R.id.qpe_name_til);
        this.pz7TsV = (AppCompatEditText) findViewById(R.id.qpe_name_et);
        this.ytgMq = (RadioButton) findViewById(R.id.qp_paytm_rb);
        this.lw3QOa = (RadioButton) findViewById(R.id.qp_account_rb);
        this.qLTwSRg = (RelativeLayout) findViewById(R.id.qp_wallet_ll);
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) findViewById(R.id.qp_account_number_et);
        this.iKLSkMU1 = autoCompleteTextView;
        autoCompleteTextView.setThreshold(1);
        this.zYD7SXW6 = (TextInputLayout) findViewById(R.id.qp_account_vpa_til);
        this.xINpNt2d = (TextInputLayout) findViewById(R.id.qp_mobile_number_til);
        this.dNE3s = (AppCompatEditText) findViewById(R.id.qp_mobile_number_et);
        this.i2VlO = (AppCompatEditText) findViewById(R.id.qp_ifsc_et);
        this.fdmP9GD = (TextInputLayout) findViewById(R.id.qp_ifsc_til);
        this.kEFka3 = (LinearLayout) findViewById(R.id.qp_bank_ll);
        this.gzG2nSGx = (ImageView) findViewById(R.id.qp_vpa_verified_iv);
        this.aunfN = (ImageView) findViewById(R.id.qp_ifsc_verified_iv);
        this.vzUOf = (ProgressBar) findViewById(R.id.qp_ifsc_progress);
        this.iAc5tE = (RelativeLayout) findViewById(R.id.qp_ifsc_layout);
        this.gzG2nSGx = (ImageView) findViewById(R.id.qp_vpa_verified_iv);
        this.lxTJQA = (TextView) findViewById(R.id.qp_verify_vpa_tv);
        this.kTQyJgB = (RelativeLayout) findViewById(R.id.ifsc_value_rl);
        this.unpHX = (TextView) findViewById(R.id.ifsc_verified_value);
        this.jac3rpKK = (TextView) findViewById(R.id.bank_verified_value);
        this.aunfN = (ImageView) findViewById(R.id.qp_ifsc_verified_iv);
        this.c7YX1WU9 = (TextView) findViewById(R.id.qp_ifsc_state_tv);
        this.qfNLGfG = (RelativeLayout) findViewById(R.id.rel_img_container);
        this.nhkrxQ = (ImageView) findViewById(R.id.qp_icon_iv);
        this.zigsCJW = (AppCompatEditText) findViewById(R.id.qp_account_name_et);
        this.utI2b6 = (LinearLayout) findViewById(R.id.ll_mode_selected);
        this.qIFPdAS = (TextView) findViewById(R.id.txt_change_mode);
        this.rIHX3 = (TextView) findViewById(R.id.txt_bank_wallet);
        this.rVVCuD = (TextView) findViewById(R.id.txt_bank_upi_heading);
        this.ca3iT = (AppCompatEditText) findViewById(R.id.qpe_tag_et);
        this.pLwVUFgf = (LinearLayout) findViewById(R.id.ll_circle);
    }

    private boolean isValidMobile(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (Integer.parseInt(String.valueOf(str.charAt(0))) > 4 && str.length() == 10) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pnM8H() {
        this.xINpNt2d.setError(null);
        this.fdmP9GD.setError(null);
        this.zYD7SXW6.setError(null);
    }

    public final void aYNvW() {
        String reminderFrequency = this.cOkM2.getReminderFrequency();
        if (TextUtils.isEmpty(reminderFrequency)) {
            ((LinearLayout) findViewById(R.id.qpe_date_tym_ll)).addView(new DateTimeView(this, getSupportFragmentManager(), this).getDateView());
        } else if ("monthly".equalsIgnoreCase(reminderFrequency)) {
            ((LinearLayout) findViewById(R.id.qpe_date_tym_ll)).addView(new DateTimeView(this, getSupportFragmentManager(), this, 2, this.cOkM2.getReminderDateIndex(), getResources().getDimension(R.dimen.dimen_15dp), getString(R.string.qp_when_to_pay)).getDateView());
        } else {
            ((LinearLayout) findViewById(R.id.qpe_date_tym_ll)).addView(new DateTimeView(this, getSupportFragmentManager(), this, 1, this.cOkM2.getReminderDayOfWeek(), getResources().getDimension(R.dimen.dimen_15dp), getString(R.string.qp_when_to_pay)).getDateView());
        }
        if (!TextUtils.isEmpty(this.cOkM2.getAmount())) {
            String amount = this.cOkM2.getAmount();
            double d10 = Double.parseDouble(amount);
            Double dValueOf = Double.valueOf(d10);
            if (d10 % 1.0d == 0.0d) {
                this.vskcqLTQ.setText(jMJwZ(String.valueOf(dValueOf)));
            } else {
                String str = new DecimalFormat("#.00").format(Double.parseDouble(amount));
                this.vskcqLTQ.setText(jMJwZ(str.substring(0, str.indexOf("."))));
            }
            AppCompatEditText appCompatEditText = this.vskcqLTQ;
            appCompatEditText.setSelection(appCompatEditText.getText().length());
        }
        if (!TextUtils.isEmpty(this.cOkM2.getReminderDisplayName())) {
            this.pz7TsV.setText(this.cOkM2.getReminderDisplayName());
        }
        this.pz7TsV.setKeyListener(null);
        this.pz7TsV.setEnabled(false);
        SupportingData supportingData = this.cOkM2.getSupportingData();
        if (supportingData != null) {
            if (TextUtils.isEmpty(supportingData.getTagName())) {
                this.ca3iT.setVisibility(8);
            } else {
                this.ca3iT.setVisibility(0);
                this.ca3iT.setText(supportingData.getTagName());
                this.ca3iT.setKeyListener(null);
                this.ca3iT.setEnabled(false);
            }
            if (TextUtils.isEmpty(supportingData.getTagUrl())) {
                this.nhkrxQ.setImageResource(R.drawable.ic_other);
            } else {
                this.qfNLGfG.setBackground(getResources().getDrawable(R.drawable.placeholder_quick_default));
                com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).pIeOLUO0(supportingData.getTagUrl()).oZ7qYn().gbFHS2(this.nhkrxQ, new W7Cnq5());
            }
            String beneficiaryAccountNumber = supportingData.getBeneficiaryAccountNumber();
            String beneficiaryMobileNumber = supportingData.getBeneficiaryMobileNumber();
            String beneficiaryUpiAddress = supportingData.getBeneficiaryUpiAddress();
            if (TextUtils.isEmpty(beneficiaryAccountNumber)) {
                if (!TextUtils.isEmpty(beneficiaryMobileNumber)) {
                    this.utI2b6.setVisibility(0);
                    this.jG3Kcwxd = U080F.WALLET;
                    this.rVVCuD.setText(getString(R.string.qp_paytm_mode));
                    this.rIHX3.setText(beneficiaryMobileNumber);
                    this.dNE3s.setText(beneficiaryMobileNumber);
                    this.ytgMq.setChecked(true);
                    this.pLwVUFgf.setVisibility(8);
                    this.mmRtg = true;
                    return;
                }
                if (TextUtils.isEmpty(beneficiaryUpiAddress)) {
                    return;
                }
                this.utI2b6.setVisibility(0);
                this.jG3Kcwxd = U080F.UPI;
                this.rVVCuD.setText(getString(R.string.qp_upi_mode));
                this.rIHX3.setText(beneficiaryUpiAddress);
                this.iKLSkMU1.setText(beneficiaryUpiAddress);
                this.lw3QOa.setChecked(true);
                this.iAc5tE.setVisibility(8);
                this.pLwVUFgf.setVisibility(8);
                this.gWHlGdCk = true;
                this.hPPIn = true;
                return;
            }
            this.jG3Kcwxd = U080F.BANK;
            this.pLwVUFgf.setVisibility(0);
            this.utI2b6.setVisibility(0);
            this.rVVCuD.setText(getString(R.string.qp_bank_mode));
            TextView textView = this.rIHX3;
            if (beneficiaryAccountNumber.length() > 3) {
                beneficiaryAccountNumber = beneficiaryAccountNumber.substring(0, 4);
            }
            textView.setText(beneficiaryAccountNumber);
            this.iKLSkMU1.setText(supportingData.getBeneficiaryAccountNumber());
            this.lw3QOa.setChecked(true);
            if (!TextUtils.isEmpty(supportingData.getBeneficiaryBankName())) {
                this.fdmP9GD.setVisibility(8);
                this.kTQyJgB.setVisibility(0);
                this.jac3rpKK.setText(supportingData.getBeneficiaryBankName());
            }
            if (TextUtils.isEmpty(supportingData.getBeneficiaryIfscCode())) {
                return;
            }
            this.i2VlO.setText(supportingData.getBeneficiaryIfscCode());
            this.unpHX.setText(supportingData.getBeneficiaryIfscCode());
            this.aunfN.setVisibility(8);
            this.egwiL = true;
            fl0uGCpi(true);
            this.jG3Kcwxd = U080F.BANKWITHIFSCVERIFIED;
        }
    }

    public final void fl0uGCpi(boolean z10) {
        if (z10) {
            this.c7YX1WU9.setText(R.string.verified);
            this.aunfN.setVisibility(0);
            this.egwiL = true;
        } else {
            this.c7YX1WU9.setText(R.string.find_ifsc);
            this.aunfN.setVisibility(8);
            this.egwiL = false;
            this.fdmP9GD.setError(getString(R.string.enter_valid_ifsc));
        }
    }

    public final void idA9qq(boolean z10, boolean z11) {
        if (z10) {
            this.mmRtg = true;
            this.rNBr2J6 = false;
            if (!z11) {
                this.lw3QOa.setTypeface(Typeface.DEFAULT);
                this.kEFka3.setVisibility(8);
                return;
            }
            AppCompatEditText appCompatEditText = this.dNE3s;
            appCompatEditText.setSelection(appCompatEditText.getText().length());
            this.dNE3s.requestFocus();
            this.ytgMq.setTypeface(Typeface.DEFAULT_BOLD);
            this.lw3QOa.setTypeface(Typeface.DEFAULT);
            this.kEFka3.setVisibility(8);
            this.qLTwSRg.setVisibility(0);
            return;
        }
        this.mmRtg = false;
        this.rNBr2J6 = true;
        if (!z11) {
            this.ytgMq.setTypeface(Typeface.DEFAULT);
            this.qLTwSRg.setVisibility(8);
            return;
        }
        AutoCompleteTextView autoCompleteTextView = this.iKLSkMU1;
        autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
        this.iKLSkMU1.requestFocus();
        this.ytgMq.setTypeface(Typeface.DEFAULT);
        this.lw3QOa.setTypeface(Typeface.DEFAULT_BOLD);
        this.qLTwSRg.setVisibility(8);
        this.kEFka3.setVisibility(0);
    }

    public final String jMJwZ(String str) {
        return xcLzV(str);
    }

    public final void jbJcSKo(String str, ArrayList arrayList) {
        try {
            p601tl.LNd998w.zPJpxWz(this, Ac.RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, str, arrayList, null, Ac.RFQ3AA8.GTM_APPVIEW_SUCCESS_SCREEN_LOADS, "homescreen");
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void jm5yZfKh(String str, boolean z10) {
        if (!p497q7.LNd998w.dhljW(this)) {
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
            return;
        }
        this.zYD7SXW6.setError(null);
        p497q7.Lx1jI.mO2eijT(this);
        if (oXeC8(str)) {
            if (!str.toLowerCase().contains(".com")) {
                pShAnnp(str, p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE, z10);
                return;
            }
            String strEszJ2B0a = p395mq.MY3jR.eszJ2B0a(str);
            JmXmcSi jmXmcSi = new JmXmcSi(this);
            jmXmcSi.zDWsfFRp(String.format(getString(R.string.did_you_mean_to_enter_quick), strEszJ2B0a));
            jmXmcSi.eLbhX59K(-1, SDKConstants.GA_YES, new Lx1jI(jmXmcSi, strEszJ2B0a, z10));
            jmXmcSi.eLbhX59K(-2, SDKConstants.GA_NO, new Bv3FS(jmXmcSi, z10));
            jmXmcSi.show();
        }
    }

    public final void jpIDt(String str) {
        if (TextUtils.isEmpty(str) || !p497q7.LNd998w.dhljW(this)) {
            return;
        }
        z8FYmQ(true);
        p601tl.LNd998w.eLbhX59K(this, str, new SFMiYa());
    }

    public final void lCjgB6Qn() {
        new Intent();
        if (this.mmRtg) {
            String string = this.dNE3s.getText().toString();
            if (!p497q7.Lx1jI.xh7Miikf(string, this, false)) {
                this.xINpNt2d.setError(getString(R.string.enter_valid_mobile_number));
                this.dNE3s.requestFocus();
                return;
            }
            this.jjhZYMmG.setBeneficiaryMobileNumber(string);
            this.jjhZYMmG.setBeneficiaryAccountNumber(null);
            this.jjhZYMmG.setBeneficiaryIfscCode(null);
            this.jjhZYMmG.setBeneficiaryName(null);
            this.jjhZYMmG.setBeneficiaryUpiAddress(null);
            this.jjhZYMmG.setBeneficiaryBankName(null);
            String string2 = this.pz7TsV.getText().toString();
            if (TextUtils.isEmpty(string2)) {
                this.cOkM2.setReminderDisplayName(string);
            } else {
                this.cOkM2.setReminderDisplayName(string2);
            }
            v8p4FNN();
            return;
        }
        if (this.gWHlGdCk) {
            if (!this.hPPIn) {
                String string3 = this.iKLSkMU1.getText().toString();
                if (!TextUtils.isEmpty(string3)) {
                    jm5yZfKh(string3, true);
                    return;
                } else {
                    this.zYD7SXW6.setError("Please verify UPI ID");
                    this.iKLSkMU1.requestFocus();
                    return;
                }
            }
            String string4 = this.iKLSkMU1.getText().toString();
            if (TextUtils.isEmpty(string4)) {
                this.zYD7SXW6.setError(getString(R.string.wallet_account_name_error));
                return;
            }
            this.jjhZYMmG.setBeneficiaryUpiAddress(this.iKLSkMU1.getText().toString());
            this.jjhZYMmG.setBeneficiaryName(string4);
            this.jjhZYMmG.setBeneficiaryMobileNumber(null);
            this.jjhZYMmG.setBeneficiaryAccountNumber(null);
            this.jjhZYMmG.setBeneficiaryIfscCode(null);
            this.jjhZYMmG.setBeneficiaryBankName(null);
            v8p4FNN();
            return;
        }
        String string5 = this.iKLSkMU1.getText().toString();
        String string6 = this.kTQyJgB.getVisibility() == 0 ? this.unpHX.getText().toString() : this.i2VlO.getText().toString();
        String string7 = this.zigsCJW.getText().toString();
        if (!p601tl.LNd998w.ivfTYNl(string5)) {
            this.zYD7SXW6.setError(getString(R.string.wallet_account_number_error));
            this.iKLSkMU1.requestFocus();
            return;
        }
        if (!this.egwiL) {
            this.fdmP9GD.setError(getString(R.string.wallet_ifsc_code_error));
            this.i2VlO.requestFocus();
            return;
        }
        this.jjhZYMmG.setBeneficiaryAccountNumber(string5);
        this.jjhZYMmG.setBeneficiaryIfscCode(string6);
        this.jjhZYMmG.setBeneficiaryName(string7);
        this.jjhZYMmG.setBeneficiaryBankName(this.tsE7SX);
        this.jjhZYMmG.setBeneficiaryMobileNumber(null);
        this.jjhZYMmG.setBeneficiaryUpiAddress(null);
        if (!TextUtils.isEmpty(string7)) {
            this.cOkM2.setReminderDisplayName(string7);
        }
        v8p4FNN();
    }

    @Override // p661vl.AAnYcst
    public void leZeY(String str, int i10) {
        this.xnFvJEz = str;
        this.bBHqyf = i10;
    }

    public final void mOqPmzTu(boolean z10) {
        if (z10) {
            this.iAc5tE.setVisibility(8);
            this.lxTJQA.setVisibility(0);
        } else {
            this.iAc5tE.setVisibility(0);
            this.lxTJQA.setVisibility(8);
        }
    }

    public final void nQhc4EwB() {
        this.fdmP9GD.setError(null);
        p497q7.Lx1jI.mO2eijT(this);
        if (this.c7YX1WU9.getText().toString().equalsIgnoreCase(getResources().getString(R.string.verify))) {
            if (p497q7.LNd998w.dhljW(this)) {
                jpIDt(this.i2VlO.getText().toString());
                return;
            } else {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
                return;
            }
        }
        if (this.c7YX1WU9.getText().toString().equalsIgnoreCase(getResources().getString(R.string.find_ifsc))) {
            Intent intent = new Intent(this, (Class<?>) AJRConfirmIFSCActivity.class);
            intent.putExtra(p497q7.SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
            startActivityForResult(intent, 201);
        }
    }

    public final boolean oXeC8(String str) {
        if (TextUtils.isEmpty(str)) {
            this.zYD7SXW6.setError(getString(R.string.upi_empty_vpa_error));
            return false;
        }
        if (str.length() > 255) {
            this.zYD7SXW6.setError(getString(R.string.upi_vpa_length_breach));
            return false;
        }
        if (str.matches("[a-zA-Z0-9.-]+@[a-zA-Z0-9.-]+")) {
            return true;
        }
        this.zYD7SXW6.setError(getString(R.string.upi_invalid_upi));
        return false;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 201) {
            if (intent == null || TextUtils.isEmpty(intent.getStringExtra("intent_extra_ifsc_code"))) {
                fl0uGCpi(false);
            } else {
                this.fdmP9GD.setVisibility(8);
                this.kTQyJgB.setVisibility(0);
                this.tsE7SX = intent.getStringExtra("intent_extra_bank_name");
                this.unpHX.setText(intent.getStringExtra("intent_extra_ifsc_code"));
                this.jac3rpKK.setText(this.tsE7SX);
                fl0uGCpi(true);
            }
        }
        if (i11 == -1 && i10 == 202) {
            contactPicked(intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.qp_back_iv) {
            onBackPressed();
            return;
        }
        if (id2 == R.id.qpe_change_tv) {
            Intent intent = new Intent(this, (Class<?>) QuickPayEditAccountActivity.class);
            intent.putExtra("support_entity", this.cOkM2.getSupportingData());
            startActivityForResult(intent, 301);
            return;
        }
        if (id2 == R.id.qpe_save_tv) {
            String string = this.vskcqLTQ.getText().toString();
            if (TextUtils.isEmpty(this.pz7TsV.getText().toString())) {
                this.gmzPK.setError("Please enter name");
                this.pz7TsV.requestFocus();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("edit");
            StandingInstructionList standingInstructionList = this.cOkM2;
            if (standingInstructionList != null && standingInstructionList.getSupportingData() != null) {
                arrayList.add(this.cOkM2.getSupportingData().getTagName());
            }
            int i10 = this.bBHqyf;
            arrayList.add((i10 == 0 || i10 == 2) ? "Monthy" : "Weekly");
            jbJcSKo("set_reminder_button_clicked", arrayList);
            this.cOkM2.setAmount(string);
            lCjgB6Qn();
            return;
        }
        if (id2 == R.id.qp_verify_vpa_tv) {
            String string2 = this.iKLSkMU1.getText().toString();
            if (TextUtils.isEmpty(string2)) {
                return;
            }
            jm5yZfKh(string2, false);
            return;
        }
        if (id2 == R.id.qp_ifsc_state_tv) {
            nQhc4EwB();
            return;
        }
        if (id2 == R.id.ifsc_value_rl) {
            this.kTQyJgB.setVisibility(8);
            this.fdmP9GD.setVisibility(0);
            return;
        }
        if (id2 != R.id.txt_change_mode) {
            if (id2 == R.id.p2p_cp_contact_iv) {
                try {
                    startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 202);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            return;
        }
        this.utI2b6.setVisibility(8);
        U080F u080f = this.jG3Kcwxd;
        if (u080f != null) {
            pWVfDNv(u080f);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_edit_quick_payment);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        setStatusBarColor(getResources().getColor(R.color.white));
        Intent intent = getIntent();
        if (intent != null) {
            StandingInstructionList standingInstructionList = (StandingInstructionList) intent.getSerializableExtra("entity");
            this.cOkM2 = standingInstructionList;
            this.jjhZYMmG = standingInstructionList.getSupportingData();
        }
        gYrer6();
        aYNvW();
        cVesuPTl();
        uvpAZ();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        if (!clipboardManager.hasPrimaryClip() || clipboardManager.getPrimaryClip().getItemCount() <= 0) {
            return;
        }
        String strReplaceAll = clipboardManager.getPrimaryClip().getItemAt(0).getText().toString().replaceAll("\\s+", "");
        if (strReplaceAll.length() >= 10) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("text", strReplaceAll.substring(strReplaceAll.length() - 10, strReplaceAll.length())));
        }
    }

    public final void pShAnnp(String str, String str2, boolean z10) {
        showProgressDialog(this, getResources().getString(R.string.verifying));
        p148ep.AAnYcst aAnYcstZDWsfFRp = Rn.MY3jR.zDWsfFRp(this);
        VVpVRy vVpVRy = new VVpVRy(z10);
        String str3 = this.tEbMphw;
        aAnYcstZDWsfFRp.aXYSYCVY(vVpVRy, str3, str, str2, str3);
    }

    public final void pWVfDNv(U080F u080f) {
        int iOrdinal = u080f.ordinal();
        if (iOrdinal == 0) {
            this.qLTwSRg.setVisibility(0);
            this.kEFka3.setVisibility(8);
            return;
        }
        if (iOrdinal == 1) {
            this.qLTwSRg.setVisibility(8);
            this.kEFka3.setVisibility(0);
        } else if (iOrdinal == 2) {
            this.qLTwSRg.setVisibility(8);
            this.kEFka3.setVisibility(0);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            this.qLTwSRg.setVisibility(8);
            this.kEFka3.setVisibility(0);
        }
    }

    public final void sKXAQ1t(CJRBankDetails cJRBankDetails) {
        if (cJRBankDetails.getStatusCode() == null || !cJRBankDetails.getStatusCode().equalsIgnoreCase("SUCCESS") || cJRBankDetails.getResponse() == null) {
            fl0uGCpi(false);
            return;
        }
        this.fdmP9GD.setVisibility(8);
        this.kTQyJgB.setVisibility(0);
        fl0uGCpi(true);
        String bankName = cJRBankDetails.getResponse().getBankName();
        this.tsE7SX = bankName;
        this.jac3rpKK.setText(bankName);
        this.unpHX.setText(cJRBankDetails.getResponse().getIfscCode());
    }

    public final void uvpAZ() {
        if (p497q7.LNd998w.dhljW(this)) {
            p601tl.LNd998w.zDWsfFRp(this, new LNd998w());
        }
    }

    public final void v8p4FNN() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("updateQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            String str = strMO2eijT + "?siId=" + this.cOkM2.getId() + "&type=QUICK_PAYMENTS";
            HashMap map = new HashMap();
            map.put("Authorization", O0DWnU.oZ7qYn(this));
            map.put("Content-Type", "application/json");
            try {
                if (!TextUtils.isEmpty(this.xnFvJEz)) {
                    this.cOkM2.setEnablePaymentsReminder(true);
                    this.cOkM2.setReminderTimeRange("9-23");
                    int i10 = this.bBHqyf;
                    if (i10 == 0 || (i10 == 2 && !TextUtils.isEmpty(this.xnFvJEz))) {
                        this.cOkM2.setReminderDayOfWeek(null);
                        this.cOkM2.setReminderDateIndex(this.xnFvJEz);
                        this.cOkM2.setReminderFrequency("monthly");
                    } else if (this.bBHqyf == 1 && !TextUtils.isEmpty(this.xnFvJEz)) {
                        this.cOkM2.setReminderDateIndex(null);
                        this.cOkM2.setReminderDayOfWeek(this.xnFvJEz);
                        this.cOkM2.setReminderFrequency("weekly");
                    }
                }
                this.cOkM2.getStartDate();
                this.cOkM2.getNextReminderDate();
                this.cOkM2.setStartDate(null);
                this.cOkM2.setNextReminderDate(null);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(this.cOkM2));
                showProgressDialog(this, getResources().getString(R.string.loading));
                p601tl.LNd998w.aXYSYCVY(this, str, new GU39Hcg(), map, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    public final String xcLzV(String str) {
        return new DecimalFormat("##,##,##,##,###").format(new BigDecimal(str));
    }

    public final void z8FYmQ(boolean z10) {
        if (!z10) {
            this.vzUOf.setVisibility(8);
            this.c7YX1WU9.setVisibility(0);
        } else {
            this.vzUOf.setVisibility(0);
            this.c7YX1WU9.setVisibility(8);
            this.aunfN.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QuickPaymentEditActivity.this.pnM8H();
            QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
            if (quickPaymentEditActivity.hPPIn) {
                quickPaymentEditActivity.hPPIn = false;
                quickPaymentEditActivity.gzG2nSGx.setVisibility(8);
            }
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            if (p497q7.Lx1jI.yxejkub(charSequence.toString())) {
                QuickPaymentEditActivity.this.gWHlGdCk = true;
                QuickPaymentEditActivity.this.mOqPmzTu(true);
            } else {
                QuickPaymentEditActivity.this.gWHlGdCk = false;
                QuickPaymentEditActivity.this.mOqPmzTu(false);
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
    public class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QuickPaymentEditActivity.this.vo5p9AUA.setError(null);
            QuickPaymentEditActivity.this.gmzPK.setError(null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements TextWatcher {
        public JQAVH() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            QuickPaymentEditActivity.this.aunfN.setVisibility(8);
            QuickPaymentEditActivity quickPaymentEditActivity = QuickPaymentEditActivity.this;
            if (quickPaymentEditActivity.egwiL) {
                quickPaymentEditActivity.egwiL = false;
            }
            if (TextUtils.isEmpty(string)) {
                QuickPaymentEditActivity.this.c7YX1WU9.setText(R.string.find_ifsc);
            } else if (TextUtils.isEmpty(string) || string.length() != 11) {
                QuickPaymentEditActivity.this.c7YX1WU9.setText(QuickPaymentEditActivity.this.getString(R.string.verify));
            } else {
                QuickPaymentEditActivity.this.jpIDt(string);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QuickPaymentEditActivity.this.pnM8H();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
