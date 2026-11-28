package net.one97.paytm.quickpay.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.quickpay.widget.datetimepicker.view.DateTimeView;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p601tl.LNd998w;
import p601tl.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class SetReminderActivity extends QuickPaymentActivity implements View.OnClickListener, p661vl.AAnYcst {
    public String bBHqyf;
    public String cOkM2;
    public String ca3iT;
    public LinearLayout dNE3s;
    public String fdmP9GD;
    public long gmzPK;
    public StandingInstructionList i2VlO;
    public String lw3QOa;
    public ImageView pz7TsV;
    public String qLTwSRg;
    public String sRtu3PUY;
    public int vo5p9AUA;
    public TextView vskcqLTQ;
    public String xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public boolean zigsCJW;
    public String zYD7SXW6 = "";
    public String kEFka3 = "Something went wrong";
    public String nhkrxQ = "Error";
    public String gzG2nSGx = "Authorization";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmCommonApiListener {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements QuickPaymentActivity.W7Cnq5 {
            public MY3jR() {
            }

            @Override // net.one97.paytm.quickpay.activity.QuickPaymentActivity.W7Cnq5
            public void eszJ2B0a() {
                SetReminderActivity.this.setResult(-1);
                SetReminderActivity.this.finish();
            }
        }

        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SetReminderActivity.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(SetReminderActivity.this, null, null, networkCustomError, false, false);
            } else {
                SetReminderActivity setReminderActivity = SetReminderActivity.this;
                setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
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
            SetReminderActivity.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                SetReminderActivity setReminderActivity = SetReminderActivity.this;
                setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() != 200) {
                String responseMessage = quickPayAddResponse.getResponseMessage();
                SetReminderActivity setReminderActivity2 = SetReminderActivity.this;
                setReminderActivity2.gmzPK(setReminderActivity2.nhkrxQ, responseMessage);
            } else {
                SetReminderActivity.this.i2VlO.setId(String.valueOf(quickPayAddResponse.getPayload().getSiId()));
                SetReminderActivity setReminderActivity3 = SetReminderActivity.this;
                p540rl.MY3jR.eszJ2B0a(setReminderActivity3, setReminderActivity3.i2VlO);
                net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().zPJpxWz(p540rl.MY3jR.zDWsfFRp(SetReminderActivity.this), SetReminderActivity.this);
                SetReminderActivity setReminderActivity4 = SetReminderActivity.this;
                setReminderActivity4.njNibPNp(setReminderActivity4, setReminderActivity4.getResources().getString(R.string.qp_saved_successfully), new MY3jR());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SetReminderActivity.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(SetReminderActivity.this, null, null, networkCustomError, false, false);
            } else {
                SetReminderActivity setReminderActivity = SetReminderActivity.this;
                setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                SetReminderActivity.this.removeProgressDialog();
                SetReminderActivity setReminderActivity = SetReminderActivity.this;
                setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() == 200) {
                SetReminderActivity setReminderActivity2 = SetReminderActivity.this;
                setReminderActivity2.c7YX1WU9(setReminderActivity2.i2VlO.getId());
                return;
            }
            SetReminderActivity.this.removeProgressDialog();
            String responseMessage = quickPayAddResponse.getResponseMessage();
            if (TextUtils.isEmpty(responseMessage)) {
                responseMessage = SetReminderActivity.this.kEFka3;
            }
            SetReminderActivity setReminderActivity3 = SetReminderActivity.this;
            setReminderActivity3.gmzPK(setReminderActivity3.nhkrxQ, responseMessage);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public RFQ3AA8() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SetReminderActivity.this.removeProgressDialog();
            SetReminderActivity setReminderActivity = SetReminderActivity.this;
            setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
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
            String str;
            SetReminderActivity.this.removeProgressDialog();
            if (iJRPaytmDataModel == null) {
                SetReminderActivity setReminderActivity = SetReminderActivity.this;
                setReminderActivity.gmzPK(setReminderActivity.nhkrxQ, SetReminderActivity.this.kEFka3);
                return;
            }
            QuickListResponse quickListResponse = (QuickListResponse) iJRPaytmDataModel;
            Payload payload = quickListResponse.getPayload();
            if (payload == null || payload.getStandingInstructionList() == null || payload.getStandingInstructionList().size() <= 0) {
                String responseMessage = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = SetReminderActivity.this.kEFka3;
                }
                SetReminderActivity setReminderActivity2 = SetReminderActivity.this;
                setReminderActivity2.gmzPK(setReminderActivity2.nhkrxQ, responseMessage);
                return;
            }
            StandingInstructionList standingInstructionList = payload.getStandingInstructionList().get(0);
            if (standingInstructionList == null) {
                String responseMessage2 = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage2)) {
                    responseMessage2 = SetReminderActivity.this.kEFka3;
                }
                SetReminderActivity setReminderActivity3 = SetReminderActivity.this;
                setReminderActivity3.gmzPK(setReminderActivity3.nhkrxQ, responseMessage2);
                return;
            }
            p540rl.MY3jR.eszJ2B0a(SetReminderActivity.this, standingInstructionList);
            if (SetReminderActivity.this.vo5p9AUA == 0 || SetReminderActivity.this.vo5p9AUA == 2) {
                str = SetReminderActivity.this.zYD7SXW6 + " " + SetReminderActivity.this.getString(R.string.every_month);
            } else {
                str = SetReminderActivity.this.zYD7SXW6 + " " + SetReminderActivity.this.getString(R.string.every_week);
            }
            String string = SetReminderActivity.this.getString(R.string.reminder_sucess_dialog_subtile, str);
            SetReminderActivity setReminderActivity4 = SetReminderActivity.this;
            setReminderActivity4.kbvYIwF(setReminderActivity4, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c7YX1WU9(String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(this.gzG2nSGx, O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = LNd998w.aXYSYCVY(this, strMO2eijT + "&siId=" + str, new RFQ3AA8(), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    private void jac3rpKK() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("updateQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            String str = strMO2eijT + "?siId=" + this.gmzPK + "&type=QUICK_PAYMENTS";
            HashMap map = new HashMap();
            map.put(this.gzG2nSGx, O0DWnU.oZ7qYn(this));
            try {
                this.i2VlO.setEnablePaymentsReminder(true);
                this.i2VlO.setReminderTimeRange("9-23");
                int i10 = this.vo5p9AUA;
                if (i10 == 0 || (i10 == 2 && !TextUtils.isEmpty(this.zYD7SXW6))) {
                    this.i2VlO.setReminderDayOfWeek(null);
                    this.i2VlO.setReminderDateIndex(this.zYD7SXW6);
                    this.i2VlO.setReminderFrequency("monthly");
                } else if (this.vo5p9AUA != 1 || TextUtils.isEmpty(this.zYD7SXW6)) {
                    gmzPK("", "Please select reminder");
                    return;
                } else {
                    this.i2VlO.setReminderDateIndex(null);
                    this.i2VlO.setReminderDayOfWeek(this.zYD7SXW6);
                    this.i2VlO.setReminderFrequency("weekly");
                }
                this.i2VlO.getStartDate();
                this.i2VlO.getNextReminderDate();
                this.i2VlO.setStartDate(null);
                this.i2VlO.setNextReminderDate(null);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(this.i2VlO));
                showProgressDialog(this, getResources().getString(R.string.loading));
                LNd998w.aXYSYCVY(this, str, new MY3jR(), map, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    private void unpHX(String str, ArrayList arrayList) {
        try {
            LNd998w.zPJpxWz(this, Ac.RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, str, arrayList, null, Ac.RFQ3AA8.GTM_APPVIEW_SUCCESS_SCREEN_LOADS, "homescreen");
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // p661vl.AAnYcst
    public void leZeY(String str, int i10) {
        this.zYD7SXW6 = str;
        this.vo5p9AUA = i10;
    }

    public final void nhkrxQ() {
        this.i2VlO = new StandingInstructionList();
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("addQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put(this.gzG2nSGx, O0DWnU.oZ7qYn(this));
            try {
                this.i2VlO.setEnablePaymentsReminder(true);
                this.i2VlO.setReminderTimeRange("9-23");
                int i10 = this.vo5p9AUA;
                if (i10 == 0 || (i10 == 2 && !TextUtils.isEmpty(this.zYD7SXW6))) {
                    this.i2VlO.setReminderDayOfWeek(null);
                    this.i2VlO.setReminderDateIndex(this.zYD7SXW6);
                    this.i2VlO.setReminderFrequency("monthly");
                } else if (this.vo5p9AUA != 1 || TextUtils.isEmpty(this.zYD7SXW6)) {
                    gmzPK("", "Please select reminder");
                    return;
                } else {
                    this.i2VlO.setReminderDateIndex(null);
                    this.i2VlO.setReminderDayOfWeek(this.zYD7SXW6);
                    this.i2VlO.setReminderFrequency("weekly");
                }
                this.i2VlO.setType("QUICK_PAYMENTS");
                this.i2VlO.setReminderDisplayName(this.fdmP9GD);
                this.i2VlO.setAmount(this.qLTwSRg);
                this.i2VlO.getStartDate();
                this.i2VlO.getNextReminderDate();
                this.i2VlO.setStartDate(null);
                this.i2VlO.setNextReminderDate(null);
                SupportingData supportingData = new SupportingData();
                supportingData.setTagName(this.fdmP9GD);
                supportingData.setTagUrl(this.xINpNt2d);
                supportingData.setTagId(null);
                supportingData.setPaymentType(SFConstants.PAYTM_CONSUMER);
                supportingData.setBeneficiaryMobileNumber(this.ca3iT);
                supportingData.setBeneficiaryAccountNumber(this.xnFvJEz);
                supportingData.setBeneficiaryIfscCode(this.cOkM2);
                supportingData.setBeneficiaryName(this.sRtu3PUY);
                supportingData.setBeneficiaryBankName(this.ytgMq);
                supportingData.setBeneficiaryUpiAddress(this.lw3QOa);
                supportingData.setStoreFrontTitle(this.fdmP9GD);
                this.i2VlO.setSupportingData(supportingData);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(this.i2VlO));
                showProgressDialog(this, getResources().getString(R.string.loading));
                LNd998w.aXYSYCVY(this, strMO2eijT, new AAnYcst(), map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.sra_back_iv) {
            finish();
            return;
        }
        if (id2 == R.id.qp_add_tv) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("success");
            arrayList.add(this.fdmP9GD);
            int i10 = this.vo5p9AUA;
            arrayList.add((i10 == 0 || i10 == 2) ? "Monthy" : "Weekly");
            unpHX("set_reminder_button_clicked", arrayList);
            if (this.zigsCJW) {
                nhkrxQ();
            } else {
                jac3rpKK();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.reminder_quick_payment_lyt);
        setStatusBarColor(getResources().getColor(R.color.white));
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("si_id")) {
                this.gmzPK = intent.getLongExtra("si_id", 0L);
                this.i2VlO = p540rl.MY3jR.ivfTYNl(this);
            }
            if (intent.hasExtra(SFMiYa.TAG_URL)) {
                this.xINpNt2d = intent.getStringExtra(SFMiYa.TAG_URL);
            }
            if (intent.hasExtra(SFMiYa.TAG_NAME)) {
                this.fdmP9GD = intent.getStringExtra(SFMiYa.TAG_NAME);
            }
            if (intent.hasExtra(SFMiYa.IS_CALLED_FROM_POSTTXN_SCREEN)) {
                this.zigsCJW = intent.getBooleanExtra(SFMiYa.IS_CALLED_FROM_POSTTXN_SCREEN, false);
            }
            if (intent.hasExtra(SFMiYa.QUICK_MOBILE_NUMBER)) {
                this.ca3iT = intent.getStringExtra(SFMiYa.QUICK_MOBILE_NUMBER);
            }
            if (intent.hasExtra(SFMiYa.QUICK_PAY_MODE)) {
                String stringExtra = intent.getStringExtra(SFMiYa.QUICK_PAY_MODE);
                this.bBHqyf = stringExtra;
                if (stringExtra.equalsIgnoreCase(W7Cnq5.WALLET.getPayMode())) {
                    this.ca3iT = intent.getStringExtra(SFMiYa.QUICK_MOBILE_NUMBER);
                } else if (this.bBHqyf.equalsIgnoreCase(W7Cnq5.IMPS.getPayMode())) {
                    this.xnFvJEz = intent.getStringExtra("account_number");
                    this.cOkM2 = intent.getStringExtra("ifsc_code");
                    this.sRtu3PUY = intent.getStringExtra(SFMiYa.ACCOUNT_HOLDER_NAME);
                    this.ytgMq = intent.getStringExtra("bank_name");
                } else if (this.bBHqyf.equalsIgnoreCase(W7Cnq5.UPI.getPayMode())) {
                    this.lw3QOa = intent.getStringExtra("vpa");
                    this.sRtu3PUY = intent.getStringExtra(SFMiYa.ACCOUNT_HOLDER_NAME);
                }
            }
            if (intent.hasExtra(SFMiYa.QUICK_AMOUNT)) {
                this.qLTwSRg = intent.getStringExtra(SFMiYa.QUICK_AMOUNT);
            }
        }
        this.vskcqLTQ = (TextView) findViewById(R.id.sra_name_tv);
        this.pz7TsV = (ImageView) findViewById(R.id.sra_icon_iv);
        if (!TextUtils.isEmpty(this.fdmP9GD)) {
            this.vskcqLTQ.setText(String.format(getString(R.string.sra_header_message), this.fdmP9GD));
        }
        if (TextUtils.isEmpty(this.xINpNt2d)) {
            this.pz7TsV.setImageResource(R.drawable.ic_other);
        } else {
            VVpVRy.zPJpxWz(this).pIeOLUO0(this.xINpNt2d).oFBLnx7(this.pz7TsV);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.date_tym_lyt);
        this.dNE3s = linearLayout;
        linearLayout.addView(new DateTimeView(this, getSupportFragmentManager(), this).getDateView());
        findViewById(R.id.qp_add_tv).setOnClickListener(this);
        findViewById(R.id.sra_back_iv).setOnClickListener(this);
        net.one97.paytm.gtm.LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_APPVIEW_REMINDER_SCREEN, "homescreen", this);
    }
}
