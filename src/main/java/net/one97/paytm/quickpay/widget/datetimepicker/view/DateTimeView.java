package net.one97.paytm.quickpay.widget.datetimepicker.view;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.ReminderItem;
import net.one97.paytm.utils.OhhnIqrf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class DateTimeView extends View implements View.OnClickListener {
    public RelativeLayout bBHqyf;
    public String ca3iT;
    public RadioButton dNE3s;
    public FragmentManager fdmP9GD;
    public String gmzPK;
    public RadioGroup i2VlO;
    public ArrayList njNibPNp;
    public RadioButton pz7TsV;
    public int vo5p9AUA;
    public p661vl.AAnYcst vskcqLTQ;
    public View xINpNt2d;
    public RelativeLayout xnFvJEz;
    public Context zYD7SXW6;
    public float zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RadioGroup.OnCheckedChangeListener {
        public AAnYcst() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            if (i10 == R.id.monthly_radio_button) {
                DateTimeView.this.vo5p9AUA = 0;
                DateTimeView dateTimeView = DateTimeView.this;
                dateTimeView.setSelectedDateDay(dateTimeView.vo5p9AUA);
                DateTimeView.this.zPJpxWz(true);
                return;
            }
            if (i10 == R.id.weekly_radio_button) {
                DateTimeView.this.vo5p9AUA = 1;
                DateTimeView dateTimeView2 = DateTimeView.this;
                dateTimeView2.setSelectedDateDay(dateTimeView2.vo5p9AUA);
                DateTimeView.this.zPJpxWz(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p661vl.MY3jR {
        public MY3jR() {
        }

        @Override // p661vl.MY3jR
        public void eszJ2B0a(String str) {
            DateTimeView.this.gmzPK = str;
            if (DateTimeView.this.vo5p9AUA == 0) {
                ((TextView) DateTimeView.this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(DateTimeView.this.getDateString()));
            } else if (DateTimeView.this.vo5p9AUA == 2) {
                ((TextView) DateTimeView.this.xINpNt2d.findViewById(R.id.txt_selected_date)).setText(Html.fromHtml(DateTimeView.this.getDateString()));
            } else {
                ((TextView) DateTimeView.this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(DateTimeView.this.getDayString());
            }
            DateTimeView.this.vskcqLTQ.leZeY(str, DateTimeView.this.vo5p9AUA);
        }
    }

    public DateTimeView(Context context) {
        super(context);
        this.njNibPNp = new ArrayList();
        this.gmzPK = "";
        this.zigsCJW = 0.0f;
        this.ca3iT = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDateString() {
        String str = this.gmzPK;
        str.getClass();
        switch (str) {
            case "1":
                return "1<sup><small>st</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            case "2":
                return "2<sup><small>nd</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            case "3":
                return "3<sup><small>rd</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            case "21":
                return "21<sup><small>st</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            case "22":
                return "22<sup><small>nd</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            case "23":
                return "23<sup><small>rd</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
            default:
                return this.gmzPK + "<sup><small>th</small></sup> " + this.zYD7SXW6.getString(R.string.every_month);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDayString() {
        return this.gmzPK + " " + this.zYD7SXW6.getString(R.string.every_week);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectedDateDay(int i10) {
        new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String strValueOf = (i10 == 0 || i10 == 2) ? String.valueOf(new Date().getDate()) : "MONDAY";
        this.gmzPK = strValueOf;
        p661vl.AAnYcst aAnYcst = this.vskcqLTQ;
        if (aAnYcst != null) {
            aAnYcst.leZeY(strValueOf, this.vo5p9AUA);
        }
    }

    public View getDateView() {
        return this.xINpNt2d;
    }

    public String getSelectedDateDay() {
        return this.gmzPK;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.picker || id2 == R.id.txt_change_date) {
            q1ORKN();
            p690wl.MY3jR mY3jRLF33E = p690wl.MY3jR.lF33E(new MY3jR(), this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            OhhnIqrf.eszJ2B0a(getClass(), getClass().getName());
            mY3jRLF33E.show(this.fdmP9GD.rtsRj(), (String) null);
            return;
        }
        if (id2 == R.id.monthly_container) {
            this.vo5p9AUA = 0;
            setSelectedDateDay(0);
            zPJpxWz(true);
            ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDateString()));
            return;
        }
        if (id2 == R.id.weekly_container) {
            this.vo5p9AUA = 1;
            setSelectedDateDay(1);
            zPJpxWz(false);
            ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDayString()));
        }
    }

    public final void q1ORKN() {
        ArrayList arrayList = new ArrayList();
        this.njNibPNp = arrayList;
        int i10 = this.vo5p9AUA;
        if (i10 != 0 && i10 != 2) {
            arrayList.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_monday), this.zYD7SXW6.getString(R.string.mon), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_tuesday), this.zYD7SXW6.getString(R.string.tue), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_wednesday), this.zYD7SXW6.getString(R.string.wed), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_thursday), this.zYD7SXW6.getString(R.string.thu), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_friday), this.zYD7SXW6.getString(R.string.fri), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_saturday), this.zYD7SXW6.getString(R.string.sat), false));
            this.njNibPNp.add(new ReminderItem(this.zYD7SXW6.getString(R.string.qp_sunday), this.zYD7SXW6.getString(R.string.sun), false));
            return;
        }
        for (int i11 = 1; i11 <= 31; i11++) {
            this.njNibPNp.add(new ReminderItem(i11 + "", false));
        }
    }

    public final void qLLw0g() {
        View viewInflate = ((LayoutInflater) this.zYD7SXW6.getSystemService("layout_inflater")).inflate(R.layout.remind_payment_main_lyt, (ViewGroup) null, false);
        this.xINpNt2d = viewInflate;
        viewInflate.findViewById(R.id.picker).setOnClickListener(this);
        this.xINpNt2d.findViewById(R.id.txt_change_date).setOnClickListener(this);
        this.bBHqyf = (RelativeLayout) this.xINpNt2d.findViewById(R.id.ll_reminder_v2);
        this.xnFvJEz = (RelativeLayout) this.xINpNt2d.findViewById(R.id.rl_reminder);
        if (this.vo5p9AUA == 2) {
            this.bBHqyf.setVisibility(0);
            this.xnFvJEz.setVisibility(8);
        } else {
            this.bBHqyf.setVisibility(8);
            this.xnFvJEz.setVisibility(0);
        }
        this.dNE3s = (RadioButton) this.xINpNt2d.findViewById(R.id.monthly_radio_button);
        this.pz7TsV = (RadioButton) this.xINpNt2d.findViewById(R.id.weekly_radio_button);
        this.i2VlO = (RadioGroup) this.xINpNt2d.findViewById(R.id.date_day_group);
        TextView textView = (TextView) this.xINpNt2d.findViewById(R.id.txt_remind_payment);
        float f10 = this.zigsCJW;
        if (f10 != 0.0f) {
            textView.setTextSize(0, f10);
        }
        if (TextUtils.isEmpty(this.ca3iT)) {
            return;
        }
        textView.setText(this.ca3iT);
    }

    public final void uTIfLNK0() {
        this.i2VlO.setOnCheckedChangeListener(new AAnYcst());
    }

    public final void zPJpxWz(boolean z10) {
        if (z10) {
            this.vo5p9AUA = 0;
            this.dNE3s.setChecked(true);
            this.dNE3s.setTypeface(null, 1);
            this.pz7TsV.setTypeface(null, 0);
            ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDateString()));
            return;
        }
        this.vo5p9AUA = 1;
        this.pz7TsV.setChecked(true);
        this.dNE3s.setTypeface(null, 0);
        this.pz7TsV.setTypeface(null, 1);
        ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDayString()));
    }

    public DateTimeView(Context context, FragmentManager fragmentManager, p661vl.AAnYcst aAnYcst) {
        super(context);
        this.njNibPNp = new ArrayList();
        this.gmzPK = "";
        this.zigsCJW = 0.0f;
        this.ca3iT = "";
        this.zYD7SXW6 = context;
        this.fdmP9GD = fragmentManager;
        this.vskcqLTQ = aAnYcst;
        this.vo5p9AUA = 2;
        qLLw0g();
        setSelectedDateDay(2);
        ((TextView) this.xINpNt2d.findViewById(R.id.txt_selected_date)).setText(Html.fromHtml(getDateString()));
        uTIfLNK0();
    }

    public DateTimeView(Context context, FragmentManager fragmentManager, p661vl.AAnYcst aAnYcst, int i10, String str, float f10, String str2) {
        super(context);
        this.njNibPNp = new ArrayList();
        this.zYD7SXW6 = context;
        this.fdmP9GD = fragmentManager;
        this.vskcqLTQ = aAnYcst;
        this.vo5p9AUA = i10;
        this.gmzPK = str;
        this.zigsCJW = f10;
        this.ca3iT = str2;
        qLLw0g();
        int i11 = 1;
        if (i10 == 0) {
            ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDateString()));
            zPJpxWz(true);
            i11 = 0;
        } else if (i10 == 2) {
            ((TextView) this.xINpNt2d.findViewById(R.id.txt_selected_date)).setText(Html.fromHtml(getDateString()));
            i11 = 2;
        } else {
            ((TextView) this.xINpNt2d.findViewById(R.id.day_moth_txt)).setText(Html.fromHtml(getDayString()));
            zPJpxWz(false);
        }
        if (aAnYcst != null) {
            aAnYcst.leZeY(str, i11);
        }
        if (i11 != 2) {
            uTIfLNK0();
        }
    }
}
