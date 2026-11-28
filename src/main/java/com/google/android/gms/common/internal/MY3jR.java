package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR extends AAnYcst.MY3jR {
    public static Account jcL6PiUV(AAnYcst aAnYcst) {
        if (aAnYcst != null) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return aAnYcst.zzb();
            } catch (RemoteException unused) {
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return null;
    }
}
