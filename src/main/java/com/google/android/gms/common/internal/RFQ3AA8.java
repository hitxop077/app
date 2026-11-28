package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends com.google.android.gms.internal.common.MY3jR implements AAnYcst {
    public RFQ3AA8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.AAnYcst
    public final Account zzb() {
        Parcel parcelM8rcW6 = m8rcW6(2, ouycaSm());
        Account account = (Account) U080F.aXYSYCVY(parcelM8rcW6, Account.CREATOR);
        parcelM8rcW6.recycle();
        return account;
    }
}
