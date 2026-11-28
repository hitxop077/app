package com.paytmbank.walletnew.passbook.statementDownload;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AfGFIA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.SMafy;
import com.paytmbank.walletnew.UpCEL;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends AfGFIA implements TabPageIndicator.RFQ3AA8, View.OnClickListener {
    public SelectDurationActivity gmzPK;
    public final SparseArray njNibPNp;
    public ArrayList vo5p9AUA;

    public AAnYcst(Context context, FragmentManager fragmentManager, ArrayList arrayList) {
        super(fragmentManager);
        this.njNibPNp = new SparseArray();
        this.vo5p9AUA = arrayList;
        if (context instanceof SelectDurationActivity) {
            this.gmzPK = (SelectDurationActivity) context;
        }
    }

    @Override // androidx.fragment.app.AfGFIA, androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        try {
            this.njNibPNp.remove(i10);
            viewGroup.removeView(((Fragment) obj).getView());
        } catch (Exception unused) {
        }
        super.destroyItem(viewGroup, i10, obj);
    }

    @Override // com.paytmbank.walletnew.passbook.statementDownload.TabPageIndicator.RFQ3AA8
    public void eLbhX59K(ViewGroup viewGroup, int i10) {
        ArrayList arrayList;
        if (this.gmzPK == null || (arrayList = this.vo5p9AUA) == null || arrayList.size() <= 0) {
            return;
        }
        try {
            SMafy sMafy = (SMafy) this.vo5p9AUA.get(i10);
            View viewInflate = this.gmzPK.nimiGA().inflate(UpCEL.wallet_pass_datepicker_tab_row, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.datepicker_tab_from_to_tv);
            TextView textView2 = (TextView) viewInflate.findViewById(IN53Wicu.datepicker_tab_date_tv);
            TextView textView3 = (TextView) viewInflate.findViewById(IN53Wicu.datepicker_tab_month_tv);
            TextView textView4 = (TextView) viewInflate.findViewById(IN53Wicu.datepicker_tab_year_tv);
            textView.setText(sMafy.zDWsfFRp());
            textView2.setText(sMafy.eszJ2B0a());
            textView3.setText(sMafy.eLbhX59K());
            textView4.setText(sMafy.ivfTYNl());
            viewInflate.setTag(Integer.valueOf(i10));
            viewGroup.addView(viewInflate, new LinearLayout.LayoutParams(-1, -1, 1.0f));
            viewInflate.setOnClickListener(this);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.fragment.app.AfGFIA
    public Fragment getItem(int i10) {
        MY3jR mY3jR = new MY3jR();
        Bundle bundle = new Bundle();
        bundle.putInt("key_index", i10);
        mY3jR.setArguments(bundle);
        this.njNibPNp.put(i10, mY3jR);
        return mY3jR;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        return ((SMafy) this.vo5p9AUA.get(i10)).zDWsfFRp();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.gmzPK != null) {
            try {
                this.gmzPK.z4RQA(Integer.parseInt(view.getTag().toString()), view);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.statementDownload.TabPageIndicator.RFQ3AA8
    public void zDWsfFRp(ViewGroup viewGroup, boolean z10) {
        try {
            viewGroup.findViewById(IN53Wicu.viewpageIndicator_marker).setVisibility(z10 ? 0 : 4);
        } catch (Exception unused) {
        }
    }
}
