package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import kwqcqmk.AAnYcst;
import r0kc3.MY3jR;
import r0kc3.RFQ3AA8;
import r0kc3.XbU7b;
import rm5okpa.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FlagProviderImpl extends AAnYcst {
    public boolean njNibPNp = false;
    public SharedPreferences vo5p9AUA;

    @Override // kwqcqmk.RFQ3AA8
    public boolean getBooleanFlagValue(String str, boolean z10, int i10) {
        if (!this.njNibPNp) {
            return z10;
        }
        SharedPreferences sharedPreferences = this.vo5p9AUA;
        Boolean boolValueOf = Boolean.valueOf(z10);
        try {
            boolValueOf = (Boolean) LNd998w.eszJ2B0a(new MY3jR(sharedPreferences, str, boolValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // kwqcqmk.RFQ3AA8
    public int getIntFlagValue(String str, int i10, int i11) {
        if (!this.njNibPNp) {
            return i10;
        }
        SharedPreferences sharedPreferences = this.vo5p9AUA;
        Integer numValueOf = Integer.valueOf(i10);
        try {
            numValueOf = (Integer) LNd998w.eszJ2B0a(new r0kc3.AAnYcst(sharedPreferences, str, numValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return numValueOf.intValue();
    }

    @Override // kwqcqmk.RFQ3AA8
    public long getLongFlagValue(String str, long j10, int i10) {
        if (!this.njNibPNp) {
            return j10;
        }
        SharedPreferences sharedPreferences = this.vo5p9AUA;
        Long lValueOf = Long.valueOf(j10);
        try {
            lValueOf = (Long) LNd998w.eszJ2B0a(new RFQ3AA8(sharedPreferences, str, lValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return lValueOf.longValue();
    }

    @Override // kwqcqmk.RFQ3AA8
    public String getStringFlagValue(String str, String str2, int i10) {
        if (this.njNibPNp) {
            try {
                return (String) LNd998w.eszJ2B0a(new r0kc3.LNd998w(this.vo5p9AUA, str, str2));
            } catch (Exception e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                if (strValueOf.length() != 0) {
                    "Flag value not available, returning default: ".concat(strValueOf);
                }
            }
        }
        return str2;
    }

    @Override // kwqcqmk.RFQ3AA8
    public void init(i19vi2zz.AAnYcst aAnYcst) {
        Context context = (Context) i19vi2zz.RFQ3AA8.jcL6PiUV(aAnYcst);
        if (this.njNibPNp) {
            return;
        }
        try {
            this.vo5p9AUA = XbU7b.eszJ2B0a(context.createPackageContext("com.google.android.gms", 0));
            this.njNibPNp = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf);
            }
        }
    }
}
