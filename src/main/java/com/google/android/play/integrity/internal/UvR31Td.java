package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td extends PGzD6265 implements O0DWnU {
    public static O0DWnU ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return iInterfaceQueryLocalInterface instanceof O0DWnU ? (O0DWnU) iInterfaceQueryLocalInterface : new QChIE25g(iBinder);
    }
}
