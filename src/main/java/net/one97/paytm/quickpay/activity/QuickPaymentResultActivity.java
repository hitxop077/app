package net.one97.paytm.quickpay.activity;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.quickpay.widget.datetimepicker.view.DateTimeView;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p601tl.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickPaymentResultActivity extends QuickPaymentActivity implements View.OnClickListener, p661vl.AAnYcst {
    public String aunfN;
    public String bBHqyf;
    public String cOkM2;
    public LinearLayout ca3iT;
    public TextView dNE3s;
    public int egwiL;
    public TextView fdmP9GD;
    public String gzG2nSGx;
    public TextView i2VlO;
    public LinearLayout jac3rpKK;
    public String kEFka3;
    public String lw3QOa;
    public long lxTJQA;
    public String nhkrxQ;
    public TextView pz7TsV;
    public String qLTwSRg;
    public String sRtu3PUY;
    public StandingInstructionList tEbMphw;
    public p321ke.MY3jR[] vo5p9AUA;
    public TextView vskcqLTQ;
    public TextView xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public ImageView zYD7SXW6;
    public TextView zigsCJW;
    public HashMap gmzPK = new HashMap();
    public String c7YX1WU9 = "Something went wrong";
    public String unpHX = "Error";
    public String hPPIn = "";
    public View.OnClickListener vzUOf = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickPaymentResultActivity.this.removeProgressDialog();
            QuickPaymentResultActivity quickPaymentResultActivity = QuickPaymentResultActivity.this;
            quickPaymentResultActivity.gmzPK(quickPaymentResultActivity.unpHX, QuickPaymentResultActivity.this.c7YX1WU9);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                QuickPaymentResultActivity.this.removeProgressDialog();
                QuickPaymentResultActivity quickPaymentResultActivity = QuickPaymentResultActivity.this;
                quickPaymentResultActivity.gmzPK(quickPaymentResultActivity.unpHX, QuickPaymentResultActivity.this.c7YX1WU9);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() == 200) {
                QuickPaymentResultActivity quickPaymentResultActivity2 = QuickPaymentResultActivity.this;
                quickPaymentResultActivity2.unpHX(quickPaymentResultActivity2.tEbMphw.getId());
                return;
            }
            QuickPaymentResultActivity.this.removeProgressDialog();
            String responseMessage = quickPayAddResponse.getResponseMessage();
            if (TextUtils.isEmpty(responseMessage)) {
                responseMessage = QuickPaymentResultActivity.this.c7YX1WU9;
            }
            QuickPaymentResultActivity quickPaymentResultActivity3 = QuickPaymentResultActivity.this;
            quickPaymentResultActivity3.gmzPK(quickPaymentResultActivity3.unpHX, responseMessage);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isSelected()) {
                return;
            }
            Object tag = view.getTag();
            if (tag instanceof p321ke.MY3jR) {
                QuickPaymentResultActivity.this.vzUOf(null, ((p321ke.MY3jR) tag).getUrlType());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public RFQ3AA8() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickPaymentResultActivity.this.removeProgressDialog();
            QuickPaymentResultActivity quickPaymentResultActivity = QuickPaymentResultActivity.this;
            quickPaymentResultActivity.gmzPK(quickPaymentResultActivity.unpHX, QuickPaymentResultActivity.this.c7YX1WU9);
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
            QuickPaymentResultActivity.this.removeProgressDialog();
            if (iJRPaytmDataModel == null) {
                QuickPaymentResultActivity quickPaymentResultActivity = QuickPaymentResultActivity.this;
                quickPaymentResultActivity.gmzPK(quickPaymentResultActivity.unpHX, QuickPaymentResultActivity.this.c7YX1WU9);
                return;
            }
            QuickListResponse quickListResponse = (QuickListResponse) iJRPaytmDataModel;
            Payload payload = quickListResponse.getPayload();
            if (payload == null || payload.getStandingInstructionList() == null || payload.getStandingInstructionList().size() <= 0) {
                String responseMessage = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = QuickPaymentResultActivity.this.c7YX1WU9;
                }
                QuickPaymentResultActivity quickPaymentResultActivity2 = QuickPaymentResultActivity.this;
                quickPaymentResultActivity2.gmzPK(quickPaymentResultActivity2.unpHX, responseMessage);
                return;
            }
            StandingInstructionList standingInstructionList = payload.getStandingInstructionList().get(0);
            if (standingInstructionList == null) {
                String responseMessage2 = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage2)) {
                    responseMessage2 = QuickPaymentResultActivity.this.c7YX1WU9;
                }
                QuickPaymentResultActivity quickPaymentResultActivity3 = QuickPaymentResultActivity.this;
                quickPaymentResultActivity3.gmzPK(quickPaymentResultActivity3.unpHX, responseMessage2);
                return;
            }
            p540rl.MY3jR.eszJ2B0a(QuickPaymentResultActivity.this, standingInstructionList);
            if (QuickPaymentResultActivity.this.egwiL == 0 || QuickPaymentResultActivity.this.egwiL == 2) {
                str = QuickPaymentResultActivity.this.hPPIn + " " + QuickPaymentResultActivity.this.getString(R.string.every_month);
            } else {
                str = QuickPaymentResultActivity.this.hPPIn + " " + QuickPaymentResultActivity.this.getString(R.string.every_week);
            }
            QuickPaymentResultActivity quickPaymentResultActivity4 = QuickPaymentResultActivity.this;
            quickPaymentResultActivity4.ldrPnFf5(quickPaymentResultActivity4, str);
        }
    }

    private void rNBr2J6() {
        findViewById(R.id.qp_back_iv).setOnClickListener(this);
        findViewById(R.id.qpr_pay_now_ll).setOnClickListener(this);
        findViewById(R.id.qp_add_tv).setOnClickListener(this);
    }

    private void tEbMphw() {
        this.xINpNt2d = (TextView) findViewById(R.id.account_header_tv);
        this.fdmP9GD = (TextView) findViewById(R.id.qpr_account_holder_name_tv);
        this.vskcqLTQ = (TextView) findViewById(R.id.qpr_account_no_tv);
        this.pz7TsV = (TextView) findViewById(R.id.qpr_ifsc_tv);
        this.dNE3s = (TextView) findViewById(R.id.qpr_amount_tv);
        this.zYD7SXW6 = (ImageView) findViewById(R.id.qpr_bank_icon_iv);
        this.i2VlO = (TextView) findViewById(R.id.qpr_bank_name_tv);
        this.ca3iT = (LinearLayout) findViewById(R.id.qpr_pay_now_ll);
        this.zigsCJW = (TextView) findViewById(R.id.qpr_pay_now_message_tv);
        this.jac3rpKK = (LinearLayout) findViewById(R.id.date_tym_lyt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unpHX(String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Authorization", O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = LNd998w.aXYSYCVY(this, strMO2eijT + "&siId=" + str, new RFQ3AA8(), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final String c7YX1WU9(Context context, String str) {
        Cursor cursorQuery;
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") != 0 || (cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null)) == null) {
            return null;
        }
        String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("display_name")) : null;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return string;
    }

    public final void gWHlGdCk() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("updateQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            String str = strMO2eijT + "?siId=" + this.lxTJQA + "&type=QUICK_PAYMENTS";
            HashMap map = new HashMap();
            map.put("Authorization", O0DWnU.oZ7qYn(this));
            try {
                this.tEbMphw.setEnablePaymentsReminder(true);
                this.tEbMphw.setReminderTimeRange("9-23");
                int i10 = this.egwiL;
                if (i10 == 0 || (i10 == 2 && !TextUtils.isEmpty(this.hPPIn))) {
                    this.tEbMphw.setReminderDayOfWeek(null);
                    this.tEbMphw.setReminderDateIndex(this.hPPIn);
                    this.tEbMphw.setReminderFrequency("monthly");
                } else if (this.egwiL != 1 || TextUtils.isEmpty(this.hPPIn)) {
                    gmzPK("", "Please select reminder");
                    return;
                } else {
                    this.tEbMphw.setReminderDateIndex(null);
                    this.tEbMphw.setReminderDayOfWeek(this.hPPIn);
                    this.tEbMphw.setReminderFrequency("weekly");
                }
                this.tEbMphw.getStartDate();
                this.tEbMphw.getNextReminderDate();
                this.tEbMphw.setStartDate(null);
                this.tEbMphw.setNextReminderDate(null);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(this.tEbMphw));
                showProgressDialog(this, getResources().getString(R.string.loading));
                LNd998w.aXYSYCVY(this, str, new AAnYcst(), map, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    public final void jac3rpKK() {
        this.vo5p9AUA = p321ke.AAnYcst.aXYSYCVY().eszJ2B0a();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.parent_layout_bottom);
        int i10 = 0;
        while (true) {
            p321ke.MY3jR[] mY3jRArr = this.vo5p9AUA;
            if (i10 >= mY3jRArr.length) {
                linearLayout.setVisibility(8);
                return;
            }
            p321ke.MY3jR mY3jR = mY3jRArr[i10];
            View viewInflate = getLayoutInflater().inflate(R.layout.home_tab_item_layout, (ViewGroup) null, false);
            viewInflate.setTag(mY3jR);
            viewInflate.setOnClickListener(this.vzUOf);
            ((ImageView) viewInflate.findViewById(R.id.tab_img)).setImageDrawable(mY3jR.getIcon());
            TextView textView = (TextView) viewInflate.findViewById(R.id.tab_txt);
            textView.setText(mY3jR.getText());
            textView.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(this, mY3jR.getTextColorResource()));
            this.gmzPK.put(mY3jR.getUrlType(), viewInflate);
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            linearLayout.addView(viewInflate, i10);
            i10++;
        }
    }

    @Override // p661vl.AAnYcst
    public void leZeY(String str, int i10) {
        this.hPPIn = str;
        this.egwiL = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.qp_back_iv) {
            onBackPressed();
            return;
        }
        if (id2 != R.id.qpr_pay_now_ll) {
            if (id2 == R.id.qp_add_tv) {
                if (TextUtils.isEmpty(this.hPPIn)) {
                    Toast.makeText(this, "Please select Month/Week to set reminder", 1).show();
                    return;
                } else {
                    gWHlGdCk();
                    return;
                }
            }
            return;
        }
        if ("bank_account".equalsIgnoreCase(this.bBHqyf)) {
            String strZ4RQA = z4RQA(true, this.ytgMq, this.cOkM2, this.sRtu3PUY, this.aunfN, this.xnFvJEz);
            if (TextUtils.isEmpty(strZ4RQA)) {
                return;
            }
            p745yi.MY3jR.eszJ2B0a(this, strZ4RQA);
            return;
        }
        if ("vpa".equalsIgnoreCase(this.bBHqyf)) {
            String strZ4RQA2 = z4RQA(false, this.lw3QOa, this.qLTwSRg, null, null, this.xnFvJEz);
            if (TextUtils.isEmpty(strZ4RQA2)) {
                return;
            }
            p745yi.MY3jR.eszJ2B0a(this, strZ4RQA2);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("PHONE_NUMBER", this.gzG2nSGx);
        intent.putExtra("NAME", this.kEFka3);
        if (!TextUtils.isEmpty(this.xnFvJEz)) {
            intent.putExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT, this.xnFvJEz);
        }
        LNd998w.rjljd6i(intent, this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_quick_pay_result);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        setStatusBarColor(getResources().getColor(R.color.white));
        tEbMphw();
        this.jac3rpKK.addView(new DateTimeView(this, getSupportFragmentManager(), this).getDateView());
        jac3rpKK();
        rNBr2J6();
        tsE7SX(getIntent());
        net.one97.paytm.gtm.LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_APPVIEW_SUCCESS_SCREEN_LOADS, "homescreen", this);
    }

    public final void vzUOf(Bundle bundle, String str) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(this);
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra(SFMiYa.CLEAR_MOBILE_DATA, true);
        if (str.isEmpty()) {
            intentELbhX59K.putExtra("resultant fragment type", SFMiYa.URL_TYPE_MAIN);
        } else {
            intentELbhX59K.putExtra("resultant fragment type", str);
        }
        intentELbhX59K.putExtra(SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, true);
        startActivity(intentELbhX59K);
        finish();
    }

    public final void tsE7SX(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra("si_id")) {
                this.lxTJQA = intent.getLongExtra("si_id", 0L);
            }
            if (intent.hasExtra("pay_mode")) {
                this.bBHqyf = intent.getStringExtra("pay_mode");
                if (intent.hasExtra("name")) {
                    this.kEFka3 = intent.getStringExtra("name");
                }
                if (intent.hasExtra(SFMiYa.TAG_URL)) {
                    this.nhkrxQ = intent.getStringExtra(SFMiYa.TAG_URL);
                }
                if (intent.hasExtra("amount")) {
                    this.xnFvJEz = intent.getStringExtra("amount");
                    this.dNE3s.setText(String.format(getString(R.string.qpr_amount), this.xnFvJEz));
                    this.zigsCJW.setVisibility(0);
                    this.zigsCJW.setText(String.format(getString(R.string.qpr_pay_now_message), this.xnFvJEz));
                } else {
                    this.zigsCJW.setVisibility(8);
                }
                if ("bank_account".equalsIgnoreCase(this.bBHqyf)) {
                    if (intent.hasExtra("holder_name")) {
                        String stringExtra = intent.getStringExtra("holder_name");
                        this.cOkM2 = stringExtra;
                        this.fdmP9GD.setText(stringExtra);
                        this.xINpNt2d.setText(String.format(getString(R.string.quick_pay_header_success_screen), this.kEFka3));
                    }
                    if (intent.hasExtra("account_number")) {
                        this.ytgMq = intent.getStringExtra("account_number");
                        this.vskcqLTQ.setText(String.format(getString(R.string.qpr_account_number), this.ytgMq));
                    }
                    if (intent.hasExtra("ifsc_code")) {
                        this.sRtu3PUY = intent.getStringExtra("ifsc_code");
                        this.pz7TsV.setText(String.format(getString(R.string.qpr_ifsc_code), this.sRtu3PUY));
                        vo5p9AUA(this.zYD7SXW6, this.sRtu3PUY);
                    }
                    String str = UMYqOM.vQDcZicn;
                    if (intent.hasExtra(str)) {
                        String stringExtra2 = intent.getStringExtra(str);
                        this.aunfN = stringExtra2;
                        this.i2VlO.setText(stringExtra2);
                    }
                } else if ("wallet".equalsIgnoreCase(this.bBHqyf)) {
                    this.zYD7SXW6.setImageResource(R.drawable.ic_wallet);
                    if (!TextUtils.isEmpty(this.kEFka3)) {
                        this.xINpNt2d.setText(String.format(getString(R.string.quick_pay_header_success_screen), this.kEFka3));
                    }
                    if (intent.hasExtra(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)) {
                        String stringExtra3 = intent.getStringExtra(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                        this.gzG2nSGx = stringExtra3;
                        String strC7YX1WU9 = c7YX1WU9(this, stringExtra3);
                        if (TextUtils.isEmpty(strC7YX1WU9)) {
                            this.fdmP9GD.setVisibility(8);
                        } else {
                            this.fdmP9GD.setVisibility(0);
                            this.fdmP9GD.setText(strC7YX1WU9);
                        }
                        this.vskcqLTQ.setText(String.format(getString(R.string.qpr_mobile_number), this.gzG2nSGx));
                        this.pz7TsV.setVisibility(8);
                    }
                } else if ("vpa".equalsIgnoreCase(this.bBHqyf)) {
                    this.zYD7SXW6.setImageResource(R.drawable.ic_bhim_upi1);
                    if (intent.hasExtra("vpa_address")) {
                        this.lw3QOa = intent.getStringExtra("vpa_address");
                        this.vskcqLTQ.setText(String.format(getString(R.string.qpr_upi_address), this.lw3QOa));
                        this.pz7TsV.setVisibility(8);
                    }
                    if (intent.hasExtra("holder_name")) {
                        String stringExtra4 = intent.getStringExtra("holder_name");
                        this.qLTwSRg = stringExtra4;
                        this.fdmP9GD.setText(stringExtra4);
                        this.xINpNt2d.setText(String.format(getString(R.string.quick_pay_header_success_screen), this.kEFka3));
                    }
                }
            }
            this.tEbMphw = p540rl.MY3jR.ivfTYNl(this);
        }
    }
}
