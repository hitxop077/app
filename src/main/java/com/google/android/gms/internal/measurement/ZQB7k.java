package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZQB7k implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA;

    public ZQB7k(IBinder iBinder, String str) {
        this.njNibPNp = iBinder;
        this.vo5p9AUA = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.njNibPNp;
    }

    public final void jcL6PiUV(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.njNibPNp.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public final Parcel m8rcW6() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.vo5p9AUA);
        return parcelObtain;
    }

    public final Parcel ouycaSm(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.njNibPNp.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }
}
