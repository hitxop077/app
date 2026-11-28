package com.paytmbank.walletnew;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Xn3EJLX extends androidx.fragment.app.UjGBKKw implements CJRConstants {
    public ArrayList njNibPNp;

    public Xn3EJLX(FragmentManager fragmentManager, ArrayList arrayList, Context context) {
        super(fragmentManager);
        this.njNibPNp = arrayList;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int i10) {
        CJRConstants.RFQ3AA8 rfq3aa8 = CJRConstants.RFQ3AA8.values()[i10];
        if (rfq3aa8 == CJRConstants.RFQ3AA8.TAB_AUTHORISED) {
            return new M2QI6();
        }
        Bundle bundleIvfTYNl = ivfTYNl(new Bundle(), rfq3aa8);
        KVttp kVttp = new KVttp();
        kVttp.setArguments(bundleIvfTYNl);
        return kVttp;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        return (CharSequence) this.njNibPNp.get(i10);
    }

    public final Bundle ivfTYNl(Bundle bundle, CJRConstants.RFQ3AA8 rfq3aa8) {
        if (CJRConstants.RFQ3AA8.TAB_PAID == rfq3aa8) {
            bundle.putString(CJRConstants.PASSBOOK_ENTRY_TYPE, "DR");
            return bundle;
        }
        if (CJRConstants.RFQ3AA8.TAB_ADDED == rfq3aa8) {
            bundle.putString(CJRConstants.PASSBOOK_ENTRY_TYPE, CJRConstants.CREDIT_ADDED);
            return bundle;
        }
        if (CJRConstants.RFQ3AA8.TAB_RECEIVED == rfq3aa8) {
            bundle.putString(CJRConstants.PASSBOOK_ENTRY_TYPE, "CR");
            return bundle;
        }
        bundle.putString(CJRConstants.PASSBOOK_ENTRY_TYPE, "all");
        return bundle;
    }
}
