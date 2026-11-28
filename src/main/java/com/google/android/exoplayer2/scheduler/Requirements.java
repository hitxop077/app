package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new MY3jR();
    public final int njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i10) {
            return new Requirements[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }
    }

    public Requirements(int i10) {
        this.njNibPNp = (i10 & 2) != 0 ? i10 | 1 : i10;
    }

    public static boolean dUI84(ConnectivityManager connectivityManager) {
        if (YcaGN.eszJ2B0a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException unused) {
            return true;
        }
    }

    public int aXYSYCVY(Context context) {
        int iEszJ2B0a = eszJ2B0a(context);
        if (eLbhX59K() && !zDWsfFRp(context)) {
            iEszJ2B0a |= 8;
        }
        if (osx7Pl0E() && !ivfTYNl(context)) {
            iEszJ2B0a |= 4;
        }
        return (!zPJpxWz() || rjljd6i(context)) ? iEszJ2B0a : iEszJ2B0a | 16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean eLbhX59K() {
        return (this.njNibPNp & 8) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.njNibPNp == ((Requirements) obj).njNibPNp;
    }

    public final int eszJ2B0a(Context context) {
        if (!oZ7qYn()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) t3jmd7k.MY3jR.ivfTYNl(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && dUI84(connectivityManager)) {
            return (qLLw0g() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0;
        }
        return this.njNibPNp & 3;
    }

    public int hashCode() {
        return this.njNibPNp;
    }

    public final boolean ivfTYNl(Context context) {
        PowerManager powerManager = (PowerManager) t3jmd7k.MY3jR.ivfTYNl(context.getSystemService("power"));
        int i10 = YcaGN.eszJ2B0a;
        if (i10 >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        if (i10 >= 20) {
            return !powerManager.isInteractive();
        }
        return !powerManager.isScreenOn();
    }

    public boolean oZ7qYn() {
        return (this.njNibPNp & 1) != 0;
    }

    public boolean osx7Pl0E() {
        return (this.njNibPNp & 4) != 0;
    }

    public boolean qLLw0g() {
        return (this.njNibPNp & 2) != 0;
    }

    public final boolean rjljd6i(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
    }

    public final boolean zDWsfFRp(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public boolean zPJpxWz() {
        return (this.njNibPNp & 16) != 0;
    }
}
