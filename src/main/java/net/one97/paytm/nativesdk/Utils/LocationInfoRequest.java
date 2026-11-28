package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0004*\u00015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00100\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010%R\u0014\u00101\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010%R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/LocationInfoRequest;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "getLastLocation", "getLocation", "fetchLocation", "returnResult", "requestNewLocationData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "finishWithData", "", "alreadyShown", "Z", "isDismissible", "Lg2e9ul/AAnYcst;", "mFusedLocationClient", "Lg2e9ul/AAnYcst;", "PERMISSION_ID", "I", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Runnable;", "isLocationFetched", SDKConstants.LATITUDE, "Ljava/lang/String;", "lng", "REQUEST_CHECK_SETTINGS", "postpaidLocationFetchTimeout", "", "previousLocationTime", "J", "net/one97/paytm/nativesdk/Utils/LocationInfoRequest$locationCallback$1", "locationCallback", "Lnet/one97/paytm/nativesdk/Utils/LocationInfoRequest$locationCallback$1;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationInfoRequest extends PaytmActivity {
    public static final int $stable = 8;
    private boolean alreadyShown;
    private Handler handler;
    private boolean isLocationFetched;
    private final LocationInfoRequest$locationCallback$1 locationCallback;
    private g2e9ul.AAnYcst mFusedLocationClient;
    private final int postpaidLocationFetchTimeout;
    private long previousLocationTime;
    private Runnable runnable;
    private boolean isDismissible = true;
    private final int PERMISSION_ID = 101;
    private String lat = "";
    private String lng = "";
    private final int REQUEST_CHECK_SETTINGS = 1;

    /* JADX WARN: Type inference failed for: r0v5, types: [net.one97.paytm.nativesdk.Utils.LocationInfoRequest$locationCallback$1] */
    public LocationInfoRequest() {
        Integer num = GTMLoader.getInt(SDKConstants.PG_GEOLOCATION_API_TIMEOUT);
        this.postpaidLocationFetchTimeout = num != null ? num.intValue() : 2000;
        this.locationCallback = new g2e9ul.LNd998w() { // from class: net.one97.paytm.nativesdk.Utils.LocationInfoRequest$locationCallback$1
            @Override // g2e9ul.LNd998w
            public void onLocationResult(LocationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onLocationResult(result);
                this.this$0.isLocationFetched = true;
                Location locationQLLw0g = result.qLLw0g();
                this.this$0.lat = String.valueOf(locationQLLw0g != null ? Double.valueOf(locationQLLw0g.getLatitude()) : null);
                this.this$0.lng = String.valueOf(locationQLLw0g != null ? Double.valueOf(locationQLLw0g.getLongitude()) : null);
                System.currentTimeMillis();
                long unused = this.this$0.previousLocationTime;
                String unused2 = this.this$0.lat;
                String unused3 = this.this$0.lng;
                this.this$0.returnResult();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchLocation() {
        if (LocationUtils.isLocationPermissionNotGiven(this)) {
            return;
        }
        requestNewLocationData();
        try {
            this.handler = new Handler();
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    LocationInfoRequest.fetchLocation$lambda$1(this.njNibPNp);
                }
            };
            this.runnable = runnable;
            Handler handler = this.handler;
            if (handler != null) {
                Intrinsics.checkNotNull(runnable);
                handler.postDelayed(runnable, this.postpaidLocationFetchTimeout);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLocation$lambda$1(LocationInfoRequest locationInfoRequest) {
        if (locationInfoRequest.isLocationFetched) {
            locationInfoRequest.returnResult();
        } else {
            locationInfoRequest.getLastLocation();
        }
    }

    private final void getLastLocation() {
        Task taskQLLw0g;
        try {
            g2e9ul.AAnYcst aAnYcst = this.mFusedLocationClient;
            if (aAnYcst == null || (taskQLLw0g = aAnYcst.qLLw0g()) == null) {
                return;
            }
            taskQLLw0g.addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.paytm.nativesdk.Utils.RFQ3AA8
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    LocationInfoRequest.getLastLocation$lambda$0(this.njNibPNp, task);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLastLocation$lambda$0(LocationInfoRequest locationInfoRequest, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Location location = (Location) task.uYRSwDm();
        if (location == null) {
            locationInfoRequest.finishWithData();
            return;
        }
        locationInfoRequest.lat = String.valueOf(location.getLatitude());
        locationInfoRequest.lng = String.valueOf(location.getLongitude());
        System.currentTimeMillis();
        locationInfoRequest.returnResult();
    }

    private final void getLocation() {
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.ACCESS_FINE_LOCATION", com.paytm.utility.permission.VVpVRy.MY3jR.LOCATION, "payment_gateway", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "payment_gateway", new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.nativesdk.Utils.LocationInfoRequest.getLocation.1
            @Override // com.paytm.utility.permission.JQAVH
            public void onCancelled() {
                super.onCancelled();
                LocationInfoRequest.this.finishWithData();
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onDenied(Context context, ArrayList<String> deniedPermissions) {
                LocationInfoRequest.this.finishWithData();
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onGranted(Context context, ArrayList<String> grantedPermissions) {
                LocationInfoRequest.this.fetchLocation();
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onReturnFromSettings(List<String> grantedPermissions, List<String> deniedPermissions) {
                super.onReturnFromSettings(grantedPermissions, deniedPermissions);
                if (grantedPermissions == null || grantedPermissions.isEmpty()) {
                    LocationInfoRequest.this.finishWithData();
                } else {
                    LocationInfoRequest.this.fetchLocation();
                }
            }
        });
    }

    private final void requestNewLocationData() {
        g2e9ul.AAnYcst aAnYcst;
        LocationRequest locationRequestEszJ2B0a = new LocationRequest.MY3jR(102, 1L).dUI84(1).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(locationRequestEszJ2B0a, "build(...)");
        if ((fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0) && (aAnYcst = this.mFusedLocationClient) != null) {
            aAnYcst.aXYSYCVY(locationRequestEszJ2B0a, this.locationCallback, Looper.getMainLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void returnResult() {
        Handler handler;
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.LATITUDE, this.lat);
        intent.putExtra("long", this.lng);
        setResult(-1, intent);
        Runnable runnable = this.runnable;
        if (runnable != null && (handler = this.handler) != null) {
            handler.removeCallbacks(runnable);
        }
        g2e9ul.AAnYcst aAnYcst = this.mFusedLocationClient;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp(this.locationCallback);
        }
        finish();
    }

    public final void finishWithData() {
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.LATITUDE, this.lat);
        intent.putExtra("long", this.lng);
        setResult(-1, intent);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CHECK_SETTINGS) {
            if (resultCode == -1) {
                getLocation();
            } else {
                if (resultCode != 0) {
                    return;
                }
                finishWithData();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(R.style.NativePayDialogTheme);
        super.onCreate(savedInstanceState);
        this.previousLocationTime = System.currentTimeMillis();
        g2e9ul.AAnYcst aAnYcstEszJ2B0a = g2e9ul.XbU7b.eszJ2B0a(this);
        Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "getFusedLocationProviderClient(...)");
        this.mFusedLocationClient = aAnYcstEszJ2B0a;
        getLocation();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.PERMISSION_ID) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                getLocation();
                return;
            }
            if (!ypmo8tp.AAnYcst.eTQUrp(this, "android.permission.ACCESS_FINE_LOCATION") && !ypmo8tp.AAnYcst.eTQUrp(this, "android.permission.ACCESS_COARSE_LOCATION")) {
                this.isDismissible = true;
            } else if (this.alreadyShown) {
                finishWithData();
            } else {
                this.alreadyShown = true;
                this.isDismissible = true;
            }
        }
    }
}
