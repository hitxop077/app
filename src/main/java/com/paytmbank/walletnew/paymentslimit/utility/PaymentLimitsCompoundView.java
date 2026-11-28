package com.paytmbank.walletnew.paymentslimit.utility;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PaymentLimitsCompoundView extends LinearLayout implements View.OnClickListener {
    public ProgressBar aunfN;
    public TextView bBHqyf;
    public ProgressBar c7YX1WU9;
    public TextView cOkM2;
    public TextView ca3iT;
    public TextView dNE3s;
    public TextView fdmP9GD;
    public ConstraintLayout gmzPK;
    public EditText gzG2nSGx;
    public TextView i2VlO;
    public Context jac3rpKK;
    public EditText kEFka3;
    public Button lw3QOa;
    public ProgressBar lxTJQA;
    public EditText nhkrxQ;
    public RelativeLayout njNibPNp;
    public TextView pz7TsV;
    public EditText qLTwSRg;
    public TextView sRtu3PUY;
    public ProgressBar unpHX;
    public ConstraintLayout vo5p9AUA;
    public TextView vskcqLTQ;
    public TextView xINpNt2d;
    public TextView xnFvJEz;
    public TextView ytgMq;
    public TextView zYD7SXW6;
    public TextView zigsCJW;

    public PaymentLimitsCompoundView(Context context) {
        this(context, null);
        this.jac3rpKK = context;
    }

    public final void aXYSYCVY() {
        this.njNibPNp = (RelativeLayout) findViewById(IN53Wicu.rl_default);
        this.vo5p9AUA = (ConstraintLayout) findViewById(IN53Wicu.cl_layout2);
        this.gmzPK = (ConstraintLayout) findViewById(IN53Wicu.cl_layout_3);
        this.zYD7SXW6 = (TextView) findViewById(IN53Wicu.tv_add_limits);
        this.xINpNt2d = (TextView) findViewById(IN53Wicu.tv_remove);
        this.fdmP9GD = (TextView) findViewById(IN53Wicu.tv_edit_layout_3);
        this.vskcqLTQ = (TextView) findViewById(IN53Wicu.tv_layout_top);
        this.pz7TsV = (TextView) findViewById(IN53Wicu.tv_layout_remove_edit);
        this.dNE3s = (TextView) findViewById(IN53Wicu.tv_layout3_header);
        this.i2VlO = (TextView) findViewById(IN53Wicu.tv_daily_limit_payment_complete);
        this.zigsCJW = (TextView) findViewById(IN53Wicu.tv_daily_limit_remaining);
        this.ca3iT = (TextView) findViewById(IN53Wicu.tv_daily_limit_spent);
        this.bBHqyf = (TextView) findViewById(IN53Wicu.tv_daily_limit_available);
        this.xnFvJEz = (TextView) findViewById(IN53Wicu.tv_monthly_limit_payment_complete);
        this.cOkM2 = (TextView) findViewById(IN53Wicu.tv_monthly_limit_remaining);
        this.sRtu3PUY = (TextView) findViewById(IN53Wicu.tv_monthly_limit_spent);
        this.ytgMq = (TextView) findViewById(IN53Wicu.tv_monthly_limit_available);
        this.lw3QOa = (Button) findViewById(IN53Wicu.btn_save);
        this.qLTwSRg = (EditText) findViewById(IN53Wicu.et_daily_limit_number_of_payments);
        this.kEFka3 = (EditText) findViewById(IN53Wicu.et_daily_limit_amount_to_be_spent);
        this.nhkrxQ = (EditText) findViewById(IN53Wicu.et_monthly_limit_number_of_payments);
        this.gzG2nSGx = (EditText) findViewById(IN53Wicu.et_monthly_limit_amount_to_be_spent);
        this.aunfN = (ProgressBar) findViewById(IN53Wicu.pb_daily_limit_payment_complete);
        this.lxTJQA = (ProgressBar) findViewById(IN53Wicu.pb_daily_limit_spent);
        this.c7YX1WU9 = (ProgressBar) findViewById(IN53Wicu.pb_monthly_limit_payment_complete);
        this.unpHX = (ProgressBar) findViewById(IN53Wicu.pb_monthly_limit_spent);
    }

    public final void eLbhX59K() {
        View.inflate(getContext(), UpCEL.payment_limits_compound_view_v2, this);
        aXYSYCVY();
        zDWsfFRp();
        this.zYD7SXW6.setOnClickListener(this);
        this.xINpNt2d.setOnClickListener(this);
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        this.qLTwSRg.addTextChangedListener(new MY3jR());
        this.kEFka3.addTextChangedListener(new MY3jR());
        this.nhkrxQ.addTextChangedListener(new MY3jR());
        this.gzG2nSGx.addTextChangedListener(new MY3jR());
    }

    public Map<String, EditText> getData() {
        HashMap map = new HashMap();
        map.put("etDailyLimitAmountToBeSpent", this.kEFka3);
        map.put("etDailyLimitNumberOfPayments", this.qLTwSRg);
        map.put("etMonthlyLimitAmountToBeSpent", this.gzG2nSGx);
        map.put("etMonthlyLimitNumberOfPayments", this.nhkrxQ);
        return map;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == IN53Wicu.tv_add_limits) {
            this.njNibPNp.setVisibility(8);
            this.vo5p9AUA.setVisibility(0);
        } else if (view.getId() == IN53Wicu.tv_remove) {
            this.qLTwSRg.setText("");
            this.kEFka3.setText("");
            this.nhkrxQ.setText("");
            this.gzG2nSGx.setText("");
        }
    }

    public final void zDWsfFRp() {
        this.njNibPNp.setVisibility(0);
        this.vo5p9AUA.setVisibility(8);
        this.gmzPK.setVisibility(8);
    }

    public PaymentLimitsCompoundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.jac3rpKK = context;
    }

    public PaymentLimitsCompoundView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.jac3rpKK = context;
        eLbhX59K();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (eszJ2B0a()) {
                PaymentLimitsCompoundView.this.xINpNt2d.setVisibility(4);
            } else {
                PaymentLimitsCompoundView.this.xINpNt2d.setVisibility(0);
            }
        }

        public final boolean eszJ2B0a() {
            return PaymentLimitsCompoundView.this.qLTwSRg.getVisibility() == 0 && PaymentLimitsCompoundView.this.qLTwSRg.getText().toString().equals("") && PaymentLimitsCompoundView.this.kEFka3.getText().toString().equals("") && PaymentLimitsCompoundView.this.nhkrxQ.getText().toString().equals("") && PaymentLimitsCompoundView.this.gzG2nSGx.getText().toString().equals("");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
