package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends Binder {
    public static final int vo5p9AUA;
    public final com.google.common.collect.UhFXwfhx njNibPNp;

    static {
        vo5p9AUA = t3jmd7k.YcaGN.eszJ2B0a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public Gyx10a(List list) {
        this.njNibPNp = com.google.common.collect.UhFXwfhx.copyOf((Collection) list);
    }

    public static com.google.common.collect.UhFXwfhx eszJ2B0a(IBinder iBinder) {
        int i10;
        com.google.common.collect.UhFXwfhx.MY3jR mY3jRBuilder = com.google.common.collect.UhFXwfhx.builder();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            mY3jRBuilder.eszJ2B0a((Bundle) t3jmd7k.MY3jR.ivfTYNl(parcelObtain2.readBundle()));
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
        return mY3jRBuilder.ivfTYNl();
    }

    @Override // android.os.Binder
    public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.njNibPNp.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < vo5p9AUA) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.njNibPNp.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
