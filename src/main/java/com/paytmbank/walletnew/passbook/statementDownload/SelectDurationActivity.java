package com.paytmbank.walletnew.passbook.statementDownload;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.RFQ3AA8;
import com.paytmbank.walletnew.SMafy;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SelectDurationActivity extends BaseActivity implements c.MY3jR, View.OnClickListener {
    public boolean dNE3s;
    public TabPageIndicator fdmP9GD;
    public AAnYcst njNibPNp;
    public boolean pz7TsV;
    public CJRSmoothScrollViewPager vo5p9AUA;
    public SimpleDateFormat vskcqLTQ;
    public LayoutInflater xINpNt2d;
    public String gmzPK = "";
    public String zYD7SXW6 = "";

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            if (Lx1jI.eGN7m5(SelectDurationActivity.this)) {
                SelectDurationActivity.this.h();
            } else {
                SelectDurationActivity.this.showNetworkDialog();
            }
        }
    }

    public final void a(int i10, String str) {
        View viewELbhX59K = this.fdmP9GD.eLbhX59K(i10);
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length >= 3) {
            TextView textView = (TextView) viewELbhX59K.findViewById(IN53Wicu.datepicker_tab_date_tv);
            TextView textView2 = (TextView) viewELbhX59K.findViewById(IN53Wicu.datepicker_tab_month_tv);
            TextView textView3 = (TextView) viewELbhX59K.findViewById(IN53Wicu.datepicker_tab_year_tv);
            textView.setText(strArrSplit[0]);
            textView2.setText(strArrSplit[1]);
            textView3.setText(strArrSplit[2]);
            this.fdmP9GD.invalidate();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.statementDownload.c.MY3jR
    public boolean dq5uT66(String str, int i10) {
        try {
            Date date = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).parse(str);
            String strR = this.vskcqLTQ.format(date);
            String strT = i10 == 0 ? strR : t();
            if (i10 != 1) {
                strR = r();
            }
            Date date2 = new Date();
            Date date3 = !TextUtils.isEmpty(strT) ? this.vskcqLTQ.parse(strT) : null;
            Date date4 = TextUtils.isEmpty(strR) ? null : this.vskcqLTQ.parse(strR);
            if (date.compareTo(date2) > 0) {
                Toast.makeText(this, getString(KOcix7AQ.wallet_passbook_error_choose_date_g_today), 0).show();
                return false;
            }
            if (date3.compareTo(date4) <= 0) {
                return true;
            }
            Toast.makeText(this, getString(KOcix7AQ.wallet_passbook_error_to_g_from), 0).show();
            return false;
        } catch (ParseException unused) {
            return false;
        }
    }

    @Override // com.paytmbank.walletnew.passbook.statementDownload.c.MY3jR
    public boolean e(String str) {
        if (str != null) {
            if (this.vo5p9AUA.getCurrentItem() == 0 && this.fdmP9GD != null) {
                this.gmzPK = str;
                this.vo5p9AUA.setCurrentItem(1);
                a(0, str);
                return true;
            }
            a(1, str);
            this.zYD7SXW6 = str;
        }
        return true;
    }

    public final void h() {
        Intent intent = new Intent();
        intent.putExtra("from", this.gmzPK);
        intent.putExtra("to", this.zYD7SXW6);
        setResult(-1, intent);
        finish();
    }

    public final ArrayList kbvYIwF() {
        ArrayList arrayList = new ArrayList();
        SMafy sMafy = new SMafy();
        sMafy.aXYSYCVY("From");
        arrayList.add(sMafy);
        SMafy sMafy2 = new SMafy();
        sMafy2.aXYSYCVY("To");
        arrayList.add(sMafy2);
        return arrayList;
    }

    public final void ldrPnFf5() {
        Locale locale = getResources().getConfiguration().locale;
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", locale);
        this.vskcqLTQ = simpleDateFormat;
        this.zYD7SXW6 = simpleDateFormat.format(calendar.getTime());
        calendar.add(2, -1);
        String str = this.vskcqLTQ.format(calendar.getTime());
        this.gmzPK = str;
        a(0, str);
        a(1, this.zYD7SXW6);
        this.vo5p9AUA.setCurrentItem(0);
    }

    public LayoutInflater nimiGA() {
        return this.xINpNt2d;
    }

    public final void njNibPNp() {
        this.xINpNt2d = (LayoutInflater) getSystemService("layout_inflater");
        this.vo5p9AUA = (CJRSmoothScrollViewPager) findViewById(IN53Wicu.id_passbook_calender_view_pager);
        AAnYcst aAnYcst = new AAnYcst(this, getSupportFragmentManager(), kbvYIwF());
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA.setAdapter(aAnYcst);
        findViewById(IN53Wicu.id_passbook_calendar_cancel_tv).setOnClickListener(this);
        findViewById(IN53Wicu.id_passbook_calendar_proceed_tv).setOnClickListener(this);
        TabPageIndicator tabPageIndicator = (TabPageIndicator) findViewById(IN53Wicu.id_passbook_indicator);
        this.fdmP9GD = tabPageIndicator;
        tabPageIndicator.setViewPager(this.vo5p9AUA);
        ldrPnFf5();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == IN53Wicu.id_passbook_calendar_cancel_tv) {
            setResult(0);
            finish();
            return;
        }
        if (id2 == IN53Wicu.id_passbook_calendar_proceed_tv) {
            if (!Lx1jI.eGN7m5(this)) {
                showNetworkDialog();
                return;
            }
            if (TextUtils.isEmpty(this.gmzPK) || TextUtils.isEmpty(this.zYD7SXW6)) {
                h();
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy");
            try {
                int iKD6QDVn = Lx1jI.kD6QDVn(simpleDateFormat.parse(this.gmzPK), simpleDateFormat.parse(this.zYD7SXW6));
                if (!this.pz7TsV && iKD6QDVn > 12) {
                    Toast.makeText(this, getString(KOcix7AQ.wallet_passbook_error_to_date_range_merchant_from_v2), 0).show();
                } else if (!this.dNE3s || RFQ3AA8.rtsRj.yTRok27e(simpleDateFormat.parse(this.gmzPK), simpleDateFormat.parse(this.zYD7SXW6)) <= 44) {
                    h();
                } else {
                    Toast.makeText(this, getString(KOcix7AQ.wallet_passbook_fastag_45_days_error), 0).show();
                }
            } catch (ParseException unused) {
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(UpCEL.wallet_pass_w_passbook_module_calender);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.gray), true);
        this.pz7TsV = getIntent().getBooleanExtra("removeDurationLimit", false);
        this.dNE3s = getIntent().getBooleanExtra("45daysCheck", false);
        njNibPNp();
    }

    public String r() {
        return this.zYD7SXW6;
    }

    public void showNetworkDialog() {
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new MY3jR());
        mY3jR.uYRSwDm();
    }

    public String t() {
        return this.gmzPK;
    }

    public void z4RQA(int i10, View view) {
        TabPageIndicator tabPageIndicator = this.fdmP9GD;
        if (tabPageIndicator != null) {
            tabPageIndicator.setCurrentItem(i10);
        }
    }
}
