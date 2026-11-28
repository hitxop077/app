package com.paytmbank.walletnew.passbook.statementDownload;

import Ac.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class c implements View.OnClickListener {
    public MY3jR bBHqyf;
    public Locale cOkM2;
    public GridView dNE3s;
    public Activity fdmP9GD;
    public int gmzPK;
    public a i2VlO;
    public int njNibPNp;
    public RelativeLayout pz7TsV;
    public String sRtu3PUY;
    public int vo5p9AUA;
    public RelativeLayout vskcqLTQ;
    public int xINpNt2d;
    public TextView xnFvJEz;
    public boolean ytgMq;
    public int zYD7SXW6;
    public Calendar zigsCJW;
    public String ca3iT = "dd MMM yyyy";
    public final SimpleDateFormat lw3QOa = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean dq5uT66(String str, int i10);

        boolean e(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class a extends BaseAdapter implements View.OnClickListener {
        public TextView fdmP9GD;
        public final Context njNibPNp;
        public int xINpNt2d;
        public final String[] gmzPK = SFMiYa.MONTHS_ARRAY;
        public final int[] zYD7SXW6 = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        public final List vo5p9AUA = new ArrayList();

        /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.statementDownload.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1297a extends AppCompatTextView {
            public C1297a(Context context) {
                super(context);
            }

            @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
            public void onMeasure(int i10, int i11) {
                int size = View.MeasureSpec.getSize(i10);
                setMeasuredDimension(size, size);
            }
        }

        public a(int i10, int i11, int i12, Context context) {
            this.njNibPNp = context;
            ivfTYNl(i10, i11, i12);
        }

        public Calendar aXYSYCVY(String str) throws ParseException {
            Date date = c.this.lw3QOa.parse(str);
            String str2 = new SimpleDateFormat(!TextUtils.isEmpty(c.this.eszJ2B0a()) ? c.this.eszJ2B0a() : "dd MMM yy", c.this.cOkM2).format(date);
            Calendar calendar = Calendar.getInstance(c.this.cOkM2);
            calendar.setTime(date);
            c.this.vo5p9AUA = calendar.get(2) + 1;
            c.this.njNibPNp = calendar.get(1);
            c.this.gmzPK = calendar.get(5);
            c.this.bBHqyf.e(str2);
            return calendar;
        }

        public final void eLbhX59K(int i10, int i11, int i12) {
            int iOsx7Pl0E;
            int i13;
            int i14;
            int i15;
            try {
                List list = this.vo5p9AUA;
                if (list != null) {
                    list.clear();
                }
                int i16 = i11 - 1;
                try {
                    this.xINpNt2d = osx7Pl0E(i16);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(i12, i16, 1);
                int i17 = 11;
                int i18 = 0;
                if (i16 == 11) {
                    i17 = i11 - 2;
                    iOsx7Pl0E = osx7Pl0E(i17);
                    i13 = 0;
                    i15 = i12 + 1;
                    i14 = i12;
                } else if (i16 == 0) {
                    i14 = i12 - 1;
                    iOsx7Pl0E = osx7Pl0E(11);
                    i15 = i12;
                    i13 = 1;
                } else {
                    i17 = i11 - 2;
                    iOsx7Pl0E = osx7Pl0E(i17);
                    i13 = i11;
                    i14 = i12;
                    i15 = i14;
                }
                int i19 = gregorianCalendar.get(7) - 1;
                if (gregorianCalendar.isLeapYear(gregorianCalendar.get(1))) {
                    if (i11 == 2) {
                        this.xINpNt2d++;
                    } else if (i11 == 3) {
                        iOsx7Pl0E++;
                    }
                }
                for (int i20 = 0; i20 < i19; i20++) {
                    this.vo5p9AUA.add(String.valueOf((iOsx7Pl0E - i19) + 1 + i20) + "-ORANGE-" + zDWsfFRp(i17) + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i14);
                }
                for (int i21 = 1; i21 <= this.xINpNt2d; i21++) {
                    if (i21 == i10) {
                        this.vo5p9AUA.add(String.valueOf(i21) + "-RESETED_CHECKIN_DATE-" + zDWsfFRp(i16) + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12);
                    } else {
                        this.vo5p9AUA.add(String.valueOf(i21) + "-WHITE-" + zDWsfFRp(i16) + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12);
                    }
                }
                while (i18 < this.vo5p9AUA.size() % 7) {
                    List list2 = this.vo5p9AUA;
                    StringBuilder sb2 = new StringBuilder();
                    i18++;
                    sb2.append(String.valueOf(i18));
                    sb2.append("-LEADING_DAYS-");
                    sb2.append(zDWsfFRp(i13));
                    sb2.append(RFQ3AA8.GTM_CONSTANTS_SEPERATER);
                    sb2.append(i15);
                    list2.add(sb2.toString());
                }
            } catch (IndexOutOfBoundsException | Exception unused2) {
            }
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String getItem(int i10) {
            return (String) this.vo5p9AUA.get(i10);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.vo5p9AUA.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = view;
            if (view == null) {
                C1297a c1297a = new C1297a(c.this.fdmP9GD);
                c1297a.setGravity(17);
                c1297a.setTextSize(2, 16.0f);
                view2 = c1297a;
            }
            TextView textView = (TextView) view2;
            this.fdmP9GD = textView;
            textView.setTag(Integer.valueOf(i10));
            this.fdmP9GD.setOnClickListener(this);
            String[] strArrSplit = ((String) this.vo5p9AUA.get(i10)).split(RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            String str = strArrSplit[0];
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[3];
            this.fdmP9GD.setText(str);
            this.fdmP9GD.setTag(str + RFQ3AA8.GTM_CONSTANTS_SEPERATER + str2 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + str3);
            if (strArrSplit[1].equals("ORANGE")) {
                this.fdmP9GD.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
                this.fdmP9GD.setBackgroundColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
                return view2;
            }
            if (strArrSplit[1].equals("LEADING_DAYS")) {
                this.fdmP9GD.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
                this.fdmP9GD.setBackgroundColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
                return view2;
            }
            if (strArrSplit[1].equals("WHITE")) {
                this.fdmP9GD.setTextColor(Color.parseColor("#000000"));
                this.fdmP9GD.setBackgroundColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
                return view2;
            }
            if (strArrSplit[1].equals("RESETED_CHECKIN_DATE")) {
                this.fdmP9GD.setBackground(c.this.fdmP9GD.getResources().getDrawable(VxC6IxVA.wallet_pass_circle_filled));
                this.fdmP9GD.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            }
            return view2;
        }

        public void ivfTYNl(int i10, int i11, int i12) {
            c cVar = c.this;
            cVar.xINpNt2d = i11;
            cVar.zYD7SXW6 = i12;
            if (cVar.njNibPNp == i12 && cVar.vo5p9AUA == i11) {
                i10 = cVar.gmzPK;
            }
            eLbhX59K(i10, i11, i12);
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
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = (String) view.getTag();
            try {
                MY3jR mY3jR = c.this.bBHqyf;
                if (mY3jR == null || !mY3jR.dq5uT66(str.replace(RFQ3AA8.GTM_CONSTANTS_SEPERATER, " "), c.this.ytgMq ? 1 : 0)) {
                    return;
                }
                Calendar calendarAXYSYCVY = aXYSYCVY(str);
                c.this.oZ7qYn(calendarAXYSYCVY.get(1), calendarAXYSYCVY.get(2) + 1, calendarAXYSYCVY.get(5));
            } catch (ParseException unused) {
            }
        }

        public final int osx7Pl0E(int i10) {
            return this.zYD7SXW6[i10];
        }

        public final String zDWsfFRp(int i10) {
            return this.gmzPK[i10];
        }
    }

    public String aXYSYCVY(int i10) {
        return new DateFormatSymbols().getMonths()[i10 - 1];
    }

    public void dUI84() {
        this.fdmP9GD = null;
    }

    public void eLbhX59K(int i10, int i11, int i12) {
        if (i10 != 0) {
            try {
                this.xnFvJEz.setText(aXYSYCVY(i11) + " " + i10);
            } catch (IndexOutOfBoundsException | Exception unused) {
            }
        }
        this.vo5p9AUA = i11;
        this.njNibPNp = i10;
        this.gmzPK = i12;
        a aVar = new a(i12, i11, i10, this.fdmP9GD);
        this.i2VlO = aVar;
        this.dNE3s.setAdapter((ListAdapter) aVar);
        this.i2VlO.notifyDataSetChanged();
    }

    public String eszJ2B0a() {
        return this.sRtu3PUY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ivfTYNl(View view, boolean z10) {
        int iTF6en9aP = Lx1jI.tF6en9aP(this.fdmP9GD);
        this.ytgMq = z10;
        Activity activity = this.fdmP9GD;
        if (activity != 0) {
            this.bBHqyf = (MY3jR) activity;
        }
        Locale locale = activity.getResources().getConfiguration().locale;
        this.cOkM2 = locale;
        this.zigsCJW = Calendar.getInstance(locale);
        int i10 = iTF6en9aP + iTF6en9aP;
        view.findViewById(IN53Wicu.calendar_header).setPadding(0, i10, 0, i10);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(IN53Wicu.prevMonthlyt);
        this.vskcqLTQ = relativeLayout;
        relativeLayout.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(IN53Wicu.currentMonth);
        this.xnFvJEz = textView;
        textView.setText(DateFormat.format(this.ca3iT, this.zigsCJW.getTime()).toString());
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(IN53Wicu.nextMonthlyt);
        this.pz7TsV = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        this.dNE3s = (GridView) view.findViewById(IN53Wicu.calendar);
        if (z10) {
            this.pz7TsV.setVisibility(4);
        }
    }

    public final void oZ7qYn(int i10, int i11, int i12) {
        if (i10 != 0) {
            try {
                this.xnFvJEz.setText(aXYSYCVY(i11) + " " + i10);
            } catch (IndexOutOfBoundsException | Exception unused) {
                return;
            }
        }
        this.i2VlO.ivfTYNl(i12, i11, i10);
        this.i2VlO.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.vskcqLTQ) {
            this.pz7TsV.setVisibility(0);
            int i10 = this.xINpNt2d;
            if (i10 <= 1) {
                this.xINpNt2d = 12;
                this.zYD7SXW6--;
            } else {
                this.xINpNt2d = i10 - 1;
            }
            if (this.xINpNt2d == 1 && this.zYD7SXW6 == PassbookHelper.getImplListener().getIntFromGTM("pbMinWalletStatementDate", 2018)) {
                this.vskcqLTQ.setVisibility(4);
            } else {
                this.vskcqLTQ.setVisibility(0);
            }
            oZ7qYn(this.zYD7SXW6, this.xINpNt2d, 0);
        }
        if (view == this.pz7TsV) {
            this.vskcqLTQ.setVisibility(0);
            int i11 = this.xINpNt2d;
            if (i11 > 11) {
                this.xINpNt2d = 1;
                this.zYD7SXW6++;
            } else {
                this.xINpNt2d = i11 + 1;
            }
            if (this.zigsCJW.get(2) + 1 == this.xINpNt2d && this.zigsCJW.get(1) == this.zYD7SXW6) {
                this.pz7TsV.setVisibility(4);
            } else {
                this.pz7TsV.setVisibility(0);
            }
            oZ7qYn(this.zYD7SXW6, this.xINpNt2d, 0);
        }
    }

    public void osx7Pl0E(String str) {
        this.sRtu3PUY = str;
    }

    public void zDWsfFRp(Activity activity) {
        this.fdmP9GD = activity;
    }
}
