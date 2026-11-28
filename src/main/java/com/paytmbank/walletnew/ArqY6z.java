package com.paytmbank.walletnew;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.LocationManager;
import android.net.Uri;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ArqY6z {
    public static volatile ArqY6z eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        public MY3jR(Context context, RFQ3AA8 rfq3aa8) {
            this.njNibPNp = context;
            this.vo5p9AUA = rfq3aa8;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            try {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms")));
            } catch (ActivityNotFoundException unused) {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.gms")));
            }
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            if (rfq3aa8 != null) {
                rfq3aa8.isPlayStoreLaunched(true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void isPlayStoreLaunched(boolean z10);
    }

    public static ArqY6z eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (ArqY6z.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new ArqY6z();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public String aXYSYCVY(double d10, double d11, Context context) {
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(d10, d11, 1);
            if (fromLocation == null) {
                return "";
            }
            Address address = fromLocation.get(0);
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < address.getMaxAddressLineIndex(); i10++) {
                sb2.append(address.getAddressLine(i10));
                sb2.append(",");
            }
            return sb2.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public boolean eLbhX59K(Context context, RFQ3AA8 rfq3aa8) {
        if (uchv3v.N1vNRFSd.jAM6dcNA().rjljd6i(context) == 0) {
            return true;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.osx7Pl0E(context.getString(KOcix7AQ.no_play_service_msg_addmoney)).setTitle(context.getString(KOcix7AQ.no_play_service_title));
        mY3jR.setPositiveButton(KOcix7AQ.f2581ok, new MY3jR(context, rfq3aa8));
        mY3jR.setNegativeButton(KOcix7AQ.cancel, new AAnYcst());
        mY3jR.aXYSYCVY(false);
        mY3jR.uYRSwDm();
        return false;
    }

    public boolean zDWsfFRp(LocationManager locationManager) {
        try {
            return locationManager.isProviderEnabled("gps");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }
}
