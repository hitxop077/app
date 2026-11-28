package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst extends IInterface {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends SFMiYa implements AAnYcst {
        public static AAnYcst ouycaSm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof AAnYcst ? (AAnYcst) iInterfaceQueryLocalInterface : new RFQ3AA8(iBinder);
        }
    }

    Account zzb();
}
