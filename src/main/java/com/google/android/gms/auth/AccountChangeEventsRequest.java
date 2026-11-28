package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p497q7.SFMiYa;
import yerlmh.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new AAnYcst();
    public String gmzPK;
    public final int njNibPNp;
    public int vo5p9AUA;
    public Account zYD7SXW6;

    public AccountChangeEventsRequest(int i10, int i11, String str, Account account) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.zYD7SXW6 = account;
        } else {
            this.zYD7SXW6 = new Account(str, SFMiYa.PKG_NAME_GOGGLE);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
