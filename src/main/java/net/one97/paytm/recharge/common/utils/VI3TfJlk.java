package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.recharge.v2.CJRUtilityLocationModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class VI3TfJlk implements com.google.android.gms.common.api.N1vNRFSd.AAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8, com.google.android.gms.common.api.VVpVRy {
    public RFQ3AA8 cOkM2;
    public com.google.android.gms.common.api.N1vNRFSd fdmP9GD;
    public double gmzPK;
    public com.paytm.utility.permission.JQAVH i2VlO;
    public LocationRequest pz7TsV;
    public LocationSettingsRequest sRtu3PUY;
    public Context vo5p9AUA;
    public Activity vskcqLTQ;
    public double zYD7SXW6;
    public String zigsCJW;
    public final String njNibPNp = getClass().getSimpleName();
    public String xINpNt2d = null;
    public int ca3iT = 0;
    public boolean bBHqyf = false;
    public final g2e9ul.N1vNRFSd xnFvJEz = new MY3jR();
    public AAnYcst dNE3s = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public AAnYcst() {
        }

        public static /* synthetic */ Unit eszJ2B0a(AAnYcst aAnYcst, Bundle bundle) {
            String string;
            String string2;
            String string3;
            String string4;
            aAnYcst.getClass();
            if (bundle != null) {
                try {
                    string = bundle.getString(p497q7.SFMiYa.ADDRESS_CITY);
                    string2 = bundle.getString(p497q7.SFMiYa.ADDRESS_STATE);
                    string3 = bundle.getString("latitude");
                    string4 = bundle.getString("longitude");
                } catch (Exception e10) {
                    VI3TfJlk.rJCQt16(e10.getMessage());
                    return null;
                }
            } else {
                string4 = null;
                string = null;
                string2 = null;
                string3 = null;
            }
            CJRUtilityLocationModel cJRUtilityLocationModel = new CJRUtilityLocationModel();
            if (string == null && string2 == null) {
                if (VI3TfJlk.this.ca3iT < 4) {
                    VI3TfJlk.this.jAM6dcNA();
                    return null;
                }
                VI3TfJlk.this.ca3iT = 0;
                VI3TfJlk.this.cOkM2.eszJ2B0a(null);
                return null;
            }
            if (string != null) {
                cJRUtilityLocationModel.setCity(string);
            }
            if (string2 != null) {
                cJRUtilityLocationModel.setState(string2);
            }
            if (string3 != null) {
                cJRUtilityLocationModel.setLatitude(string3);
            }
            if (string4 != null) {
                cJRUtilityLocationModel.setLongitude(string4);
            }
            VI3TfJlk.this.ca3iT = 0;
            VI3TfJlk.this.cOkM2.eszJ2B0a(cJRUtilityLocationModel);
            return null;
        }

        public void aXYSYCVY(final Bundle bundle) {
            BgOcqi.eszJ2B0a.eLbhX59K(new Function0() { // from class: net.one97.paytm.recharge.common.utils.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VI3TfJlk.AAnYcst.eszJ2B0a(this.njNibPNp, bundle);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements g2e9ul.N1vNRFSd {
        public MY3jR() {
        }

        @Override // g2e9ul.N1vNRFSd
        public void onLocationChanged(Location location) {
            if (location != null) {
                VI3TfJlk.this.gmzPK = location.getLatitude();
                VI3TfJlk.this.zYD7SXW6 = location.getLongitude();
                VI3TfJlk.this.n84TFkA9();
                VI3TfJlk.this.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY();

        void eLbhX59K(String str, String str2);

        void eszJ2B0a(CJRUtilityLocationModel cJRUtilityLocationModel);
    }

    public VI3TfJlk(Context context, Activity activity, com.google.android.gms.common.api.N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, com.paytm.utility.permission.JQAVH jqavh, String str) {
        this.zigsCJW = "";
        this.vo5p9AUA = context;
        this.vskcqLTQ = activity;
        this.fdmP9GD = n1vNRFSd;
        this.cOkM2 = rfq3aa8;
        this.i2VlO = jqavh;
        if (str != null) {
            this.zigsCJW = str;
        }
        qLLw0g();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    public static /* synthetic */ Unit eszJ2B0a(VI3TfJlk vI3TfJlk, double d10, double d11) throws Throwable {
        String string;
        Bundle bundle;
        String string2;
        Bundle bundle2;
        vI3TfJlk.getClass();
        Bundle bundle3 = null;
        try {
            try {
                List<Address> fromLocation = new Geocoder(vI3TfJlk.vskcqLTQ, Locale.ENGLISH).getFromLocation(d10, d11, 1);
                if (fromLocation == null || fromLocation.isEmpty()) {
                    string2 = null;
                    string = null;
                } else {
                    Address address = fromLocation.get(0);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(address.getLocality());
                    string = sb2.toString();
                    try {
                        sb2.setLength(0);
                        sb2.append(address.getAdminArea());
                        string2 = sb2.toString();
                    } catch (IOException e10) {
                        e = e10;
                        e.getMessage();
                        if (string == null) {
                            bundle = null;
                        } else {
                            bundle = new Bundle();
                            bundle.putString(p497q7.SFMiYa.ADDRESS_CITY, string);
                            bundle.putString(p497q7.SFMiYa.ADDRESS_STATE, null);
                            bundle.putString("latitude", Double.toString(d10));
                            bundle.putString("longitude", Double.toString(d11));
                        }
                        vI3TfJlk.dNE3s.aXYSYCVY(bundle);
                        return null;
                    }
                }
                if (string == null && string2 == null) {
                    bundle2 = null;
                } else {
                    bundle2 = new Bundle();
                    bundle2.putString(p497q7.SFMiYa.ADDRESS_CITY, string);
                    bundle2.putString(p497q7.SFMiYa.ADDRESS_STATE, string2);
                    bundle2.putString("latitude", Double.toString(d10));
                    bundle2.putString("longitude", Double.toString(d11));
                }
                vI3TfJlk.dNE3s.aXYSYCVY(bundle2);
                return null;
            } catch (IOException e11) {
                e = e11;
                string = null;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(p497q7.SFMiYa.ADDRESS_CITY, null);
                    bundle4.putString(p497q7.SFMiYa.ADDRESS_STATE, null);
                    bundle4.putString("latitude", Double.toString(d10));
                    bundle4.putString("longitude", Double.toString(d11));
                    bundle3 = bundle4;
                }
                vI3TfJlk.dNE3s.aXYSYCVY(bundle3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                Bundle bundle5 = new Bundle();
                bundle5.putString(p497q7.SFMiYa.ADDRESS_CITY, null);
                bundle5.putString(p497q7.SFMiYa.ADDRESS_STATE, null);
                bundle5.putString("latitude", Double.toString(d10));
                bundle5.putString("longitude", Double.toString(d11));
                bundle3 = bundle5;
            }
            vI3TfJlk.dNE3s.aXYSYCVY(bundle3);
            throw th;
        }
    }

    private void uYRSwDm() {
        this.pz7TsV = LocationRequest.qLLw0g().rJf1uA1G(100).mam7B(10000L).c8t6q(1000L);
    }

    public final void jAM6dcNA() {
        this.ca3iT++;
        if (this.bBHqyf) {
            this.cOkM2.eLbhX59K(Double.toString(this.gmzPK), Double.toString(this.zYD7SXW6));
        } else {
            yxejkub(this.gmzPK, this.zYD7SXW6);
        }
    }

    public void mTWLV() {
        try {
            if (q1ORKN() && uTIfLNK0() && this.fdmP9GD != null) {
                if (fc6oya3h.RFQ3AA8.eszJ2B0a(this.vo5p9AUA, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(this.vo5p9AUA, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    Location locationELbhX59K = g2e9ul.XbU7b.aXYSYCVY.eLbhX59K(this.fdmP9GD);
                    if (locationELbhX59K == null) {
                        oyaOvpOs();
                        return;
                    }
                    this.gmzPK = locationELbhX59K.getLatitude();
                    this.zYD7SXW6 = locationELbhX59K.getLongitude();
                    jAM6dcNA();
                }
            }
        } catch (Exception e10) {
            rJCQt16(e10.getMessage());
        }
    }

    public final void n84TFkA9() {
        com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.fdmP9GD;
        if (n1vNRFSd == null || !n1vNRFSd.q1ORKN()) {
            return;
        }
        g2e9ul.XbU7b.aXYSYCVY.eszJ2B0a(this.fdmP9GD, this.xnFvJEz);
    }

    public final void oyaOvpOs() {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this.vo5p9AUA, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(this.vo5p9AUA, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            if (this.pz7TsV == null) {
                uYRSwDm();
            }
            g2e9ul.XbU7b.aXYSYCVY.aXYSYCVY(this.fdmP9GD, this.pz7TsV, this.xnFvJEz);
        }
    }

    public final boolean q1ORKN() {
        boolean zIsProviderEnabled;
        boolean zIsProviderEnabled2;
        try {
            LocationManager locationManager = (LocationManager) this.vo5p9AUA.getSystemService("location");
            try {
                zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            } catch (Exception e10) {
                rJCQt16(e10.getMessage());
                zIsProviderEnabled = false;
            }
            try {
                zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            } catch (Exception e11) {
                rJCQt16(e11.getMessage());
                zIsProviderEnabled2 = false;
            }
            if (zIsProviderEnabled || zIsProviderEnabled2) {
                return true;
            }
            this.cOkM2.aXYSYCVY();
            return false;
        } catch (Exception e12) {
            rJCQt16(e12.getMessage());
            return false;
        }
    }

    public void qLLw0g() {
        uYRSwDm();
        LocationSettingsRequest.MY3jR mY3jR = new LocationSettingsRequest.MY3jR();
        mY3jR.eszJ2B0a(this.pz7TsV);
        this.sRtu3PUY = mY3jR.aXYSYCVY();
    }

    @Override // com.google.android.gms.common.api.VVpVRy
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(LocationSettingsResult locationSettingsResult) {
        Status statusIvfTYNl = locationSettingsResult.ivfTYNl();
        int iYxejkub = statusIvfTYNl.yxejkub();
        if (iYxejkub == 0) {
            mTWLV();
        } else {
            if (iYxejkub != 6) {
                return;
            }
            this.cOkM2.aXYSYCVY();
            try {
                statusIvfTYNl.aB0u11(this.vskcqLTQ, 115);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    public final boolean uTIfLNK0() {
        if (p497q7.VX4rr.dUI84() && !p497q7.VX4rr.eszJ2B0a(this.vskcqLTQ)) {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this.vskcqLTQ, "android.permission.ACCESS_FINE_LOCATION", com.paytm.utility.permission.VVpVRy.MY3jR.LOCATION, p451om.XbU7b.RECHARGES.getValue(), this.zigsCJW, "", this.i2VlO);
            return false;
        }
        if (p497q7.VX4rr.dUI84() && p497q7.VX4rr.eszJ2B0a(this.vskcqLTQ)) {
            return true;
        }
        return !p497q7.VX4rr.dUI84();
    }

    public void yxejkub(final double d10, final double d11) {
        BgOcqi.eszJ2B0a.aXYSYCVY(new Function0() { // from class: net.one97.paytm.recharge.common.utils.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.eszJ2B0a(this.njNibPNp, d10, d11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rJCQt16(String str) {
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnected(Bundle bundle) {
    }

    @Override // jcwfs78.SFMiYa
    public void onConnectionFailed(ConnectionResult connectionResult) {
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnectionSuspended(int i10) {
    }
}
