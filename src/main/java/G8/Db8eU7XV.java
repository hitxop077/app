package G8;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.paymentsBank.utils.PBUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Db8eU7XV extends g2e9ul.LNd998w implements g2e9ul.N1vNRFSd {
    public boolean bBHqyf;
    public final long cOkM2;
    public Handler ca3iT;
    public final long dNE3s;
    public LocationRequest fdmP9GD;
    public String gmzPK;
    public final long i2VlO;
    public Context njNibPNp;
    public final long pz7TsV;
    public Boolean vo5p9AUA;
    public g2e9ul.LNd998w vskcqLTQ;
    public g2e9ul.AAnYcst xINpNt2d;
    public final long xnFvJEz;
    public final String zYD7SXW6;
    public LocationManager zigsCJW;
    public static final MY3jR sRtu3PUY = new MY3jR(null);
    public static String ytgMq = "location_fragment";
    public static final String lw3QOa = "location_setting";
    public static final String qLTwSRg = "location_grant";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
        }

        public final String eLbhX59K() {
            return Db8eU7XV.qLTwSRg;
        }

        public final String eszJ2B0a() {
            return Db8eU7XV.ytgMq;
        }

        public final String ivfTYNl() {
            return Db8eU7XV.lw3QOa;
        }

        public final boolean zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("location");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            LocationManager locationManager = (LocationManager) systemService;
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        }

        public MY3jR() {
        }
    }

    public Db8eU7XV(Context context, Boolean bool) {
        this.njNibPNp = context;
        this.vo5p9AUA = bool;
        this.gmzPK = "";
        this.zYD7SXW6 = "Location Utility";
        this.pz7TsV = 10000L;
        this.dNE3s = 12000L;
        this.i2VlO = 10000 / ((long) 2);
        if (context != null) {
            this.xINpNt2d = g2e9ul.XbU7b.aXYSYCVY(context);
            Looper looperMyLooper = Looper.myLooper();
            Intrinsics.checkNotNull(looperMyLooper);
            this.ca3iT = new Handler(looperMyLooper);
            rjljd6i(context);
            oyaOvpOs();
            c1pvtY();
        }
        this.xnFvJEz = 10L;
        this.cOkM2 = 60000L;
    }

    public static final Unit aXYSYCVY(Db8eU7XV db8eU7XV, Location location) {
        PBUtils.INSTANCE.setEventsOnly("task_location_success" + location, "LocationUtil");
        if (location != null) {
            db8eU7XV.qLLw0g(String.valueOf(location.getLatitude()), String.valueOf(location.getLongitude()));
        } else {
            db8eU7XV.rtsRj();
        }
        return Unit.INSTANCE;
    }

    public static final void dUI84(Db8eU7XV db8eU7XV, Context context, Exception it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        boolean z10 = it2 instanceof com.google.android.gms.common.api.JQAVH;
        int statusCode = ((ApiException) it2).getStatusCode();
        if (statusCode != 6) {
            if (statusCode != 8502) {
                String string = context.getString(YcaGN.loc_settings_other_case);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (db8eU7XV.jAM6dcNA()) {
                    return;
                }
                db8eU7XV.zPJpxWz(string);
                return;
            }
            String string2 = context.getString(YcaGN.loc_settings_inadequate);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = db8eU7XV.zYD7SXW6;
            if (db8eU7XV.jAM6dcNA()) {
                return;
            }
            db8eU7XV.zPJpxWz(string2);
            return;
        }
        String str2 = db8eU7XV.zYD7SXW6;
        if (db8eU7XV.n84TFkA9() == null || TextUtils.isEmpty(db8eU7XV.n84TFkA9()) || !StringsKt.equals(db8eU7XV.n84TFkA9(), lw3QOa, true)) {
            if (db8eU7XV.n84TFkA9() == null || TextUtils.isEmpty(db8eU7XV.n84TFkA9()) || !StringsKt.equals(db8eU7XV.n84TFkA9(), qLTwSRg, true)) {
                db8eU7XV.wtGiK9b();
                return;
            } else {
                db8eU7XV.nyeBEo();
                return;
            }
        }
        try {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((com.google.android.gms.common.api.JQAVH) it2).startResolutionForResult((Activity) context, 1);
        } catch (IntentSender.SendIntentException unused) {
            String string3 = context.getString(YcaGN.loc_settings_inadequate);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (db8eU7XV.jAM6dcNA()) {
                return;
            }
            db8eU7XV.zPJpxWz(string3);
        }
    }

    public static final Unit eLbhX59K(Db8eU7XV db8eU7XV, g2e9ul.W7Cnq5 w7Cnq5) {
        db8eU7XV.mK94T();
        return Unit.INSTANCE;
    }

    public static final void mTWLV(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void oZ7qYn(Db8eU7XV db8eU7XV, Exception excep) {
        Intrinsics.checkNotNullParameter(excep, "excep");
        db8eU7XV.rtsRj();
    }

    public static final void osx7Pl0E(Db8eU7XV db8eU7XV) {
        db8eU7XV.rtsRj();
    }

    public static final void q1ORKN(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void uYRSwDm(Db8eU7XV db8eU7XV) {
        PBUtils.INSTANCE.setEventsOnly("handler_location_update" + db8eU7XV.bBHqyf, "LocationUtil");
        if (!db8eU7XV.bBHqyf && !db8eU7XV.jAM6dcNA()) {
            Context context = db8eU7XV.njNibPNp;
            db8eU7XV.zPJpxWz(context != null ? context.getString(YcaGN.loc_unable_to_fetch) : null);
        }
        db8eU7XV.eImdmIyv();
    }

    public final String bsO5Vo() {
        return this.gmzPK;
    }

    public final void c1pvtY() {
        Context context = this.njNibPNp;
        this.zigsCJW = (LocationManager) (context != null ? context.getSystemService("location") : null);
    }

    public final void eImdmIyv() {
        this.bBHqyf = true;
        Handler handler = this.ca3iT;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
    }

    public final void eTQUrp() {
        this.bBHqyf = false;
        Handler handler = this.ca3iT;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        handler.postDelayed(new Runnable() { // from class: G8.ECK8f
            @Override // java.lang.Runnable
            public final void run() {
                Db8eU7XV.uYRSwDm(this.njNibPNp);
            }
        }, this.dNE3s);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public final void ivfTYNl(int i10, String[] permissions, int[] grantResults) {
        boolean z10;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        boolean z11 = false;
        if (grantResults.length == 1) {
            if (grantResults[0] == 0) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (grantResults.length == 2) {
            boolean z12 = grantResults[0] == 0;
            if (grantResults[1] == 0) {
                z11 = z12;
                z10 = true;
            } else {
                z11 = z12;
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (i10 == 1 && (z11 || z10)) {
            sMxPLer();
        } else {
            Context context = this.njNibPNp;
            zPJpxWz(context != null ? context.getString(YcaGN.loc_grant_permission) : null);
        }
    }

    public final boolean jAM6dcNA() {
        Context context = this.njNibPNp;
        if (context == null) {
            return false;
        }
        String strH50zL1N = p497q7.Lx1jI.h50zL1N(context);
        String strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(this.njNibPNp);
        if (TextUtils.isEmpty(strH50zL1N) || TextUtils.isEmpty(strSxIF4R1)) {
            return false;
        }
        Object obj = this.njNibPNp;
        boolean z10 = obj instanceof I1KGSb0S;
        if (!z10) {
            return true;
        }
        I1KGSb0S i1KGSb0S = z10 ? (I1KGSb0S) obj : null;
        if (i1KGSb0S == null) {
            return true;
        }
        i1KGSb0S.b();
        return true;
    }

    public final void mK94T() {
        Context context = this.njNibPNp;
        if (context != null) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                Boolean bool = this.vo5p9AUA;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    ypmo8tp.AAnYcst.c1pvtY((Activity) context, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1);
                    return;
                }
                Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(ytgMq);
                Intrinsics.checkNotNull(fragmentIQPti);
                fragmentIQPti.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1);
                return;
            }
            PBUtils.INSTANCE.setEventsOnly("requesting_location_update", "LocationUtil");
            BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
            Context context2 = this.njNibPNp;
            Intrinsics.checkNotNull(context2);
            int locationCount = bankSharedPrefs.getLocationCount(context2);
            Context context3 = this.njNibPNp;
            Intrinsics.checkNotNull(context3);
            bankSharedPrefs.setLocationCount(context3, locationCount + 1);
            Object obj = this.njNibPNp;
            boolean z10 = obj instanceof I1KGSb0S;
            LocationRequest locationRequest = null;
            if (z10) {
                I1KGSb0S i1KGSb0S = z10 ? (I1KGSb0S) obj : null;
                if (i1KGSb0S != null) {
                    i1KGSb0S.c();
                }
            }
            eTQUrp();
            g2e9ul.AAnYcst aAnYcst = this.xINpNt2d;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFusedLocationClient");
                aAnYcst = null;
            }
            LocationRequest locationRequest2 = this.fdmP9GD;
            if (locationRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLocationRequest");
            } else {
                locationRequest = locationRequest2;
            }
            g2e9ul.LNd998w lNd998w = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNd998w);
            aAnYcst.aXYSYCVY(locationRequest, lNd998w, Looper.getMainLooper());
        }
    }

    public final String n84TFkA9() {
        Context context = this.njNibPNp;
        if (context == null) {
            return "";
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(ytgMq);
        if (fragmentIQPti == null || !(fragmentIQPti instanceof RNKsLmd)) {
            return null;
        }
        return ((RNKsLmd) fragmentIQPti).ekiPo();
    }

    public final void nyeBEo() {
        Context context = this.njNibPNp;
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(ytgMq);
        if (fragmentIQPti != null && (fragmentIQPti instanceof RNKsLmd)) {
            ((RNKsLmd) fragmentIQPti).d();
            return;
        }
        Object obj = this.njNibPNp;
        boolean z10 = obj instanceof I1KGSb0S;
        if (z10) {
            I1KGSb0S i1KGSb0S = z10 ? (I1KGSb0S) obj : null;
            if (i1KGSb0S != null) {
                i1KGSb0S.ivfTYNl(false, true);
            }
        }
    }

    @Override // g2e9ul.LNd998w
    public void onLocationAvailability(LocationAvailability availability) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        super.onLocationAvailability(availability);
        PBUtils.INSTANCE.setEventsOnly("on_location_availability" + availability.qLLw0g(), "LocationUtil");
        if (availability.qLLw0g() || jAM6dcNA()) {
            return;
        }
        Context context = this.njNibPNp;
        zPJpxWz(context != null ? context.getString(YcaGN.loc_unable_to_fetch) : null);
    }

    @Override // g2e9ul.N1vNRFSd
    public void onLocationChanged(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // g2e9ul.LNd998w
    public void onLocationResult(LocationResult locationResult) {
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        super.onLocationResult(locationResult);
        PBUtils.INSTANCE.setEventsOnly("on_location_result" + locationResult.q1ORKN(), "LocationUtil");
        List listQ1ORKN = locationResult.q1ORKN();
        g2e9ul.AAnYcst aAnYcst = null;
        if (listQ1ORKN == null || listQ1ORKN.isEmpty()) {
            if (jAM6dcNA()) {
                return;
            }
            Context context = this.njNibPNp;
            zPJpxWz(context != null ? context.getString(YcaGN.loc_retrieve_error) : null);
            return;
        }
        String strValueOf = String.valueOf(((Location) locationResult.q1ORKN().get(locationResult.q1ORKN().size() - 1)).getLatitude());
        String strValueOf2 = String.valueOf(((Location) locationResult.q1ORKN().get(locationResult.q1ORKN().size() - 1)).getLongitude());
        g2e9ul.AAnYcst aAnYcst2 = this.xINpNt2d;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFusedLocationClient");
        } else {
            aAnYcst = aAnYcst2;
        }
        g2e9ul.LNd998w lNd998w = this.vskcqLTQ;
        Intrinsics.checkNotNull(lNd998w);
        aAnYcst.zDWsfFRp(lNd998w);
        qLLw0g(strValueOf, strValueOf2);
    }

    public final void oyaOvpOs() {
        this.vskcqLTQ = this;
    }

    public final void qLLw0g(String str, String str2) {
        if (this.njNibPNp != null) {
            if (!TextUtils.isEmpty(str) && str != null) {
                LzHtV lzHtV = LzHtV.eszJ2B0a;
                Context context = this.njNibPNp;
                lzHtV.oZ7qYn(context != null ? context.getApplicationContext() : null, p497q7.SFMiYa.PREF_KEY_LATITUDE, str, true);
            }
            if (!TextUtils.isEmpty(str2) && str2 != null) {
                LzHtV lzHtV2 = LzHtV.eszJ2B0a;
                Context context2 = this.njNibPNp;
                lzHtV2.oZ7qYn(context2 != null ? context2.getApplicationContext() : null, p497q7.SFMiYa.PREF_KEY_LONGITUDE, str2, true);
            }
            if (this.njNibPNp instanceof I1KGSb0S) {
                this.bBHqyf = true;
                eImdmIyv();
                Object obj = this.njNibPNp;
                I1KGSb0S i1KGSb0S = obj instanceof I1KGSb0S ? (I1KGSb0S) obj : null;
                if (i1KGSb0S != null) {
                    i1KGSb0S.b();
                }
            }
        }
    }

    public final void rjljd6i(Context context) {
        int locationCount = BankSharedPrefs.INSTANCE.getLocationCount(context);
        boolean zMTWLV = ZIAa4n.uTIfLNK0().mTWLV();
        LocationRequest.MY3jR mY3jR = new LocationRequest.MY3jR(locationCount == 1 ? 100 : 102, this.pz7TsV);
        mY3jR.rjljd6i(this.i2VlO);
        mY3jR.eLbhX59K(0);
        mY3jR.qLLw0g(zMTWLV);
        this.fdmP9GD = mY3jR.eszJ2B0a();
    }

    public final void rtsRj() {
        PBUtils.INSTANCE.setEventsOnly("create_check_location_request", "LocationUtil");
        final Context context = this.njNibPNp;
        if (context != null) {
            LocationSettingsRequest.MY3jR mY3jR = new LocationSettingsRequest.MY3jR();
            LocationRequest locationRequest = this.fdmP9GD;
            if (locationRequest == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLocationRequest");
                locationRequest = null;
            }
            LocationSettingsRequest.MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a(locationRequest);
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "addLocationRequest(...)");
            g2e9ul.HicDZW hicDZWZDWsfFRp = g2e9ul.XbU7b.zDWsfFRp(context);
            Intrinsics.checkNotNullExpressionValue(hicDZWZDWsfFRp, "getSettingsClient(...)");
            Task taskDUI84 = hicDZWZDWsfFRp.dUI84(mY3jREszJ2B0a.aXYSYCVY());
            Intrinsics.checkNotNullExpressionValue(taskDUI84, "checkLocationSettings(...)");
            final Function1 function1 = new Function1() { // from class: G8.ZnYtB8l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.eLbhX59K(this.njNibPNp, (g2e9ul.W7Cnq5) obj);
                }
            };
            taskDUI84.oZ7qYn(new OnSuccessListener() { // from class: G8.DrXCNOo9
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    Db8eU7XV.q1ORKN(function1, obj);
                }
            });
            taskDUI84.ivfTYNl(new OnFailureListener() { // from class: G8.B7egvu
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    Db8eU7XV.dUI84(this.eszJ2B0a, context, exc);
                }
            });
        }
    }

    public final void sMxPLer() {
        Context context = this.njNibPNp;
        if (context != null) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                Boolean bool = this.vo5p9AUA;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    ypmo8tp.AAnYcst.c1pvtY((Activity) context, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1);
                    return;
                }
                Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(ytgMq);
                Intrinsics.checkNotNull(fragmentIQPti);
                fragmentIQPti.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1);
                return;
            }
            g2e9ul.AAnYcst aAnYcst = this.xINpNt2d;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFusedLocationClient");
                aAnYcst = null;
            }
            Task taskQLLw0g = aAnYcst != null ? aAnYcst.qLLw0g() : null;
            if (taskQLLw0g == null) {
                rtsRj();
                return;
            }
            final Function1 function1 = new Function1() { // from class: G8.ZTkvew3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.aXYSYCVY(this.njNibPNp, (Location) obj);
                }
            };
            taskQLLw0g.oZ7qYn(new OnSuccessListener() { // from class: G8.ZQB7k
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    Db8eU7XV.mTWLV(function1, obj);
                }
            });
            taskQLLw0g.ivfTYNl(new OnFailureListener() { // from class: G8.AL02fFI
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    Db8eU7XV.oZ7qYn(this.eszJ2B0a, exc);
                }
            });
            Intrinsics.checkNotNull(taskQLLw0g.eszJ2B0a(new a4dh7ol.N1vNRFSd() { // from class: G8.VX4rr
                @Override // a4dh7ol.N1vNRFSd
                public final void aXYSYCVY() {
                    Db8eU7XV.osx7Pl0E(this.eszJ2B0a);
                }
            }));
        }
    }

    public final void wtGiK9b() {
        Object obj = this.njNibPNp;
        boolean z10 = obj instanceof I1KGSb0S;
        if (z10) {
            I1KGSb0S i1KGSb0S = z10 ? (I1KGSb0S) obj : null;
            if (i1KGSb0S != null) {
                i1KGSb0S.ivfTYNl(false, true);
            }
        }
    }

    public final void yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gmzPK = str;
    }

    public final void zDWsfFRp(int i10, int i11, Intent intent) {
        if (i11 == -1) {
            mK94T();
        } else {
            Context context = this.njNibPNp;
            zPJpxWz(context != null ? context.getString(YcaGN.loc_enable_settings) : null);
        }
    }

    public final void zPJpxWz(String str) {
        if (!TextUtils.isEmpty(str)) {
            Toast.makeText(this.njNibPNp, str, 0).show();
        }
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(ytgMq);
        if (fragmentIQPti != null && (fragmentIQPti instanceof RNKsLmd)) {
            ((RNKsLmd) fragmentIQPti).a(true);
            return;
        }
        Context context2 = this.njNibPNp;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) context2).finish();
    }

    public /* synthetic */ Db8eU7XV(Context context, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? Boolean.FALSE : bool);
    }
}
