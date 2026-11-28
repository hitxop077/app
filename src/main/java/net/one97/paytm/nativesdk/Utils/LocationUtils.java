package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.InstrumentActivityViewModel;
import net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/LocationUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isLocationPermissionGranted", "(Landroid/content/Context;)Z", "isGPSLocationEnabled", "isLocationPermissionNotGiven", "", "askLocationPermission", "(Landroid/content/Context;)V", "askLocationPermissionForOrFlow", "Landroid/app/Activity;", "Lcom/google/android/gms/tasks/OnSuccessListener;", "Lg2e9ul/W7Cnq5;", "successListener", "Lcom/google/android/gms/tasks/OnFailureListener;", "failureListener", "displayLocationSettingsRequest", "(Landroid/app/Activity;Lcom/google/android/gms/tasks/OnSuccessListener;Lcom/google/android/gms/tasks/OnFailureListener;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationUtils {
    public static final int $stable = 0;
    public static final LocationUtils INSTANCE = new LocationUtils();

    private LocationUtils() {
    }

    @JvmStatic
    public static final void askLocationPermission(Context context) {
        if (!isLocationPermissionGranted(context)) {
            InstrumentActivityViewModel.INSTANCE.getInstance().askForLocationPermission(SDKConstants.PermissionType.LOCATION);
        } else {
            if (isGPSLocationEnabled(context)) {
                return;
            }
            InstrumentActivityViewModel.INSTANCE.getInstance().askForLocationPermission(SDKConstants.PermissionType.GPS);
        }
    }

    @JvmStatic
    public static final void askLocationPermissionForOrFlow(Context context) {
        if (!isLocationPermissionGranted(context)) {
            BankOfferTransactionModel.INSTANCE.getInstance().askForLocationPermission(SDKConstants.PermissionType.LOCATION);
        } else {
            if (isGPSLocationEnabled(context)) {
                return;
            }
            BankOfferTransactionModel.INSTANCE.getInstance().askForLocationPermission(SDKConstants.PermissionType.GPS);
        }
    }

    @JvmStatic
    public static final void displayLocationSettingsRequest(Activity context, OnSuccessListener<g2e9ul.W7Cnq5> successListener, OnFailureListener failureListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        Intrinsics.checkNotNullParameter(failureListener, "failureListener");
        LocationRequest locationRequestEszJ2B0a = new LocationRequest.MY3jR(2000L).zPJpxWz(100).zDWsfFRp(2000L).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(locationRequestEszJ2B0a, "build(...)");
        LocationSettingsRequest locationSettingsRequestAXYSYCVY = new LocationSettingsRequest.MY3jR().eszJ2B0a(locationRequestEszJ2B0a).aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(locationSettingsRequestAXYSYCVY, "build(...)");
        Task taskDUI84 = g2e9ul.XbU7b.eLbhX59K(context).dUI84(locationSettingsRequestAXYSYCVY);
        Intrinsics.checkNotNullExpressionValue(taskDUI84, "checkLocationSettings(...)");
        taskDUI84.dUI84(context, successListener);
        taskDUI84.zDWsfFRp(context, failureListener);
    }

    @JvmStatic
    public static final boolean isGPSLocationEnabled(Context context) {
        Object systemService = context != null ? context.getSystemService("location") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    @JvmStatic
    public static final boolean isLocationPermissionGranted(Context context) {
        return com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.ACCESS_FINE_LOCATION") && com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    @JvmStatic
    public static final boolean isLocationPermissionNotGiven(Context context) {
        return (isGPSLocationEnabled(context) && isLocationPermissionGranted(context)) ? false : true;
    }
}
