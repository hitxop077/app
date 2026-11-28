package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import ap6shhu.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzd implements Parcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new GU39Hcg();
    public Messenger njNibPNp;

    public zzd(IBinder iBinder) {
        this.njNibPNp = new Messenger(iBinder);
    }

    public final void aXYSYCVY(Message message) throws RemoteException {
        Messenger messenger = this.njNibPNp;
        messenger.getClass();
        messenger.send(message);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return eszJ2B0a().equals(((zzd) obj).eszJ2B0a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final IBinder eszJ2B0a() {
        Messenger messenger = this.njNibPNp;
        messenger.getClass();
        return messenger.getBinder();
    }

    public final int hashCode() {
        return eszJ2B0a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Messenger messenger = this.njNibPNp;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
