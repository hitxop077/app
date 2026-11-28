package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.IntentSender;
import android.location.Location;
import android.location.LocationManager;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IeqQhX extends net.one97.paytm.phoenix.core.AAnYcst {
    public boolean gmzPK;
    public g2e9ul.LNd998w njNibPNp;
    public g2e9ul.AAnYcst vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ IeqQhX eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ H5Event zDWsfFRp;

        public AAnYcst(Activity activity, String[] strArr, IeqQhX ieqQhX, H5Event h5Event) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = ieqQhX;
            this.zDWsfFRp = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ANY_ONE)) == 1) {
                this.eLbhX59K.jdF33N(this.zDWsfFRp, this.eszJ2B0a);
            } else {
                this.eLbhX59K.sendError(this.zDWsfFRp, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends g2e9ul.LNd998w {
        public final /* synthetic */ Activity gmzPK;
        public final /* synthetic */ PhoenixAppUtilityProvider vo5p9AUA;
        public final /* synthetic */ H5Event zYD7SXW6;

        public MY3jR(PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, H5Event h5Event) {
            this.vo5p9AUA = phoenixAppUtilityProvider;
            this.gmzPK = activity;
            this.zYD7SXW6 = h5Event;
        }

        @Override // g2e9ul.LNd998w
        public void onLocationResult(LocationResult lr2) throws JSONException {
            g2e9ul.LNd998w lNd998w;
            g2e9ul.AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(lr2, "lr");
            if (IeqQhX.this.vo5p9AUA != null && (lNd998w = IeqQhX.this.njNibPNp) != null && (aAnYcst = IeqQhX.this.vo5p9AUA) != null) {
                aAnYcst.zDWsfFRp(lNd998w);
            }
            IeqQhX.this.vo5p9AUA = null;
            Location locationQLLw0g = lr2.qLLw0g();
            if (locationQLLw0g != null) {
                PhoenixAppUtilityProvider phoenixAppUtilityProvider = this.vo5p9AUA;
                Activity activity = this.gmzPK;
                IeqQhX ieqQhX = IeqQhX.this;
                H5Event h5Event = this.zYD7SXW6;
                if (phoenixAppUtilityProvider != null) {
                    phoenixAppUtilityProvider.updateLocationInPref(activity, locationQLLw0g);
                }
                ieqQhX.addDataInResult(SDKConstants.LATITUDE, Double.valueOf(locationQLLw0g.getLatitude()));
                ieqQhX.addDataInResult("long", Double.valueOf(locationQLLw0g.getLongitude()));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ieqQhX, h5Event, null, false, 6, null);
            }
        }
    }

    public IeqQhX() {
        super("paytmGetLocation");
        this.zYD7SXW6 = "mandatory_permission";
    }

    public static final Unit ceTXybVl(IeqQhX ieqQhX, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, H5Event h5Event, Location location) throws JSONException {
        g2e9ul.AAnYcst aAnYcst;
        if (location != null) {
            ieqQhX.vo5p9AUA = null;
            if (phoenixAppUtilityProvider != null) {
                phoenixAppUtilityProvider.updateLocationInPref(activity, location);
            }
            ieqQhX.addDataInResult(SDKConstants.LATITUDE, Double.valueOf(location.getLatitude()));
            ieqQhX.addDataInResult("long", Double.valueOf(location.getLongitude()));
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ieqQhX, h5Event, null, false, 6, null);
        } else {
            ieqQhX.njNibPNp = ieqQhX.new MY3jR(phoenixAppUtilityProvider, activity, h5Event);
            LocationRequest locationRequestQLLw0g = LocationRequest.qLLw0g();
            locationRequestQLLw0g.c8t6q(1000L);
            locationRequestQLLw0g.mam7B(1000L);
            locationRequestQLLw0g.rJf1uA1G(100);
            locationRequestQLLw0g.b1ka9(0.0f);
            Intrinsics.checkNotNullExpressionValue(locationRequestQLLw0g, "apply(...)");
            g2e9ul.LNd998w lNd998w = ieqQhX.njNibPNp;
            if (lNd998w != null && (aAnYcst = ieqQhX.vo5p9AUA) != null) {
                aAnYcst.aXYSYCVY(locationRequestQLLw0g, lNd998w, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void egsKh(IeqQhX ieqQhX, H5Event h5Event) throws JSONException {
        ieqQhX.vo5p9AUA = null;
        ieqQhX.sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Request canceled");
    }

    public static final void f4bPf(IeqQhX ieqQhX, H5Event h5Event, Activity activity, Observable observable, Object obj) throws JSONException {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ieqQhX.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
        } else {
            ieqQhX.wtGiK9b(h5Event, activity);
        }
    }

    public static final void fIz14cTt(IeqQhX ieqQhX, H5Event h5Event, Activity activity, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object first = pair.getFirst();
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type kotlin.Array<*>");
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.IntArray");
            int[] iArr = (int[]) second;
            if ((iArr.length == 0) || !ieqQhX.sgXstV(iArr)) {
                ieqQhX.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
            } else if (!ieqQhX.gmzPK) {
                ieqQhX.gmzPK = true;
                ieqQhX.jdF33N(h5Event, activity);
            }
        } else {
            ieqQhX.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
        }
        Pi.MY3jR archServiceProviderImpl = ieqQhX.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) == null) {
            return;
        }
        observableRJCQt16.deleteObservers();
    }

    public static final void fk0tr(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void myMyVU(IeqQhX ieqQhX, Observable observable, Object obj) {
        g2e9ul.LNd998w lNd998w;
        g2e9ul.AAnYcst aAnYcst = ieqQhX.vo5p9AUA;
        if (aAnYcst == null || (lNd998w = ieqQhX.njNibPNp) == null || aAnYcst == null) {
            return;
        }
        aAnYcst.zDWsfFRp(lNd998w);
    }

    public static final void nyeBEo(IeqQhX ieqQhX, H5Event h5Event, Activity activity, Task it2) {
        Ni.MY3jR mY3jREszJ2B0a;
        Intrinsics.checkNotNullParameter(it2, "it");
        try {
            g2e9ul.W7Cnq5 w7Cnq5 = (g2e9ul.W7Cnq5) it2.yxejkub(ApiException.class);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "Location settings response. " + w7Cnq5);
        } catch (ApiException e10) {
            int statusCode = e10.getStatusCode();
            if (statusCode == 0) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "All location settings are satisfied.");
                return;
            }
            if (statusCode != 6) {
                if (statusCode != 8502) {
                    return;
                }
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "Location settings are inadequate, and cannot be fixed here. Dialog not created.");
                return;
            }
            try {
                Intrinsics.checkNotNull(e10, "null cannot be cast to non-null type com.google.android.gms.common.api.ResolvableApiException");
                com.google.android.gms.common.api.JQAVH jqavh = (com.google.android.gms.common.api.JQAVH) e10;
                Pi.MY3jR archServiceProviderImpl = ieqQhX.getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) != null) {
                    mY3jREszJ2B0a.eszJ2B0a(101, h5Event.getAction$phoenix_release());
                }
                jqavh.startResolutionForResult(activity, 101);
            } catch (ActivityNotFoundException e11) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "PendingIntent unable to start activity. " + e11.getMessage());
            } catch (IntentSender.SendIntentException e12) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "PendingIntent unable to execute request. " + e12.getMessage());
            } catch (ClassCastException e13) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PaytmH5Locationplugin", "PendingIntent unable to execute request class cast exceeption. " + e13.getMessage());
            }
        }
    }

    private final boolean ydGaB1bU(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.zYD7SXW6, false);
    }

    public static final void z3luKc(IeqQhX ieqQhX, H5Event h5Event, Exception e10) throws JSONException {
        Intrinsics.checkNotNullParameter(e10, "e");
        ieqQhX.vo5p9AUA = null;
        String message = e10.getMessage();
        if (message == null) {
            message = "Error";
        }
        ieqQhX.sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, message);
    }

    public final void aNB31q(final H5Event h5Event, final Activity activity, String[] strArr) {
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        this.gmzPK = false;
        PhoenixPermissionProvider phoenixPermissionProvider = (PhoenixPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixPermissionProvider.class.getName());
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN = null;
        if (phoenixPermissionProvider != null) {
            AAnYcst aAnYcst = new AAnYcst(activity, strArr, this, h5Event);
            boolean zYdGaB1bU = ydGaB1bU(h5Event);
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                mY3jRQ1ORKN = mY3jRDUI84.q1ORKN();
            }
            phoenixPermissionProvider.requestPermission(activity, strArr, zYdGaB1bU, phoenixCommonUtils.gOqrBax(h5Event, mY3jRQ1ORKN), "Bridge Analytics", aAnYcst);
            return;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) != null) {
            observableRJCQt16.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.LuF0Mbnr
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    IeqQhX.fIz14cTt(this.eszJ2B0a, h5Event, activity, observable, obj);
                }
            });
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 == null || (mY3jREszJ2B0a = archServiceProviderImpl3.eszJ2B0a()) == null) {
            return;
        }
        Ni.MY3jR.qLLw0g(mY3jREszJ2B0a, strArr, 0, 2, null);
    }

    public final void d3penA(final H5Event h5Event, final Activity activity) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableUTIfLNK0;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableUTIfLNK1;
        Oi.AAnYcst aAnYcstOZ7qYn3;
        Observable observableZPJpxWz;
        Oi.AAnYcst aAnYcstOZ7qYn4;
        Observable observableZPJpxWz2;
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        Object systemService = activity.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        if (((LocationManager) systemService).isProviderEnabled("gps")) {
            wtGiK9b(h5Event, activity);
        } else {
            eTQUrp(h5Event, activity);
        }
        if (action$phoenix_release != null && Intrinsics.areEqual(action$phoenix_release, "paytmGetLocation")) {
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (aAnYcstOZ7qYn4 = archServiceProviderImpl.oZ7qYn()) != null && (observableZPJpxWz2 = aAnYcstOZ7qYn4.zPJpxWz()) != null) {
                observableZPJpxWz2.deleteObservers();
            }
            Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
            if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn3 = archServiceProviderImpl2.oZ7qYn()) != null && (observableZPJpxWz = aAnYcstOZ7qYn3.zPJpxWz()) != null) {
                observableZPJpxWz.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.QKCGraM
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) throws JSONException {
                        IeqQhX.f4bPf(this.eszJ2B0a, h5Event, activity, observable, obj);
                    }
                });
            }
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl3.oZ7qYn()) != null && (observableUTIfLNK1 = aAnYcstOZ7qYn2.uTIfLNK0()) != null) {
            observableUTIfLNK1.deleteObservers();
        }
        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
        if (archServiceProviderImpl4 == null || (aAnYcstOZ7qYn = archServiceProviderImpl4.oZ7qYn()) == null || (observableUTIfLNK0 = aAnYcstOZ7qYn.uTIfLNK0()) == null) {
            return;
        }
        observableUTIfLNK0.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.WK4bFH
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                IeqQhX.myMyVU(this.eszJ2B0a, observable, obj);
            }
        });
    }

    public final void eTQUrp(final H5Event h5Event, final Activity activity) {
        com.google.android.gms.common.api.N1vNRFSd n1vNRFSdZDWsfFRp = new com.google.android.gms.common.api.N1vNRFSd.MY3jR(activity).eszJ2B0a(g2e9ul.XbU7b.eszJ2B0a).zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdZDWsfFRp, "build(...)");
        n1vNRFSdZDWsfFRp.zDWsfFRp();
        LocationRequest locationRequestQLLw0g = LocationRequest.qLLw0g();
        Intrinsics.checkNotNullExpressionValue(locationRequestQLLw0g, "create(...)");
        locationRequestQLLw0g.rJf1uA1G(100);
        locationRequestQLLw0g.mam7B(10000L);
        locationRequestQLLw0g.c8t6q(SprintConfig.DEFAULT_CACHE_TIMEOUT);
        LocationSettingsRequest.MY3jR mY3jREszJ2B0a = new LocationSettingsRequest.MY3jR().eszJ2B0a(locationRequestQLLw0g);
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "addLocationRequest(...)");
        mY3jREszJ2B0a.eLbhX59K(true);
        Task taskDUI84 = g2e9ul.XbU7b.eLbhX59K(activity).dUI84(mY3jREszJ2B0a.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(taskDUI84, "checkLocationSettings(...)");
        taskDUI84.addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.paytm.phoenix.plugin.ZzUok5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                IeqQhX.nyeBEo(this.njNibPNp, h5Event, activity, task);
            }
        });
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || !isValidUIContext(event)) {
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return true;
        }
        d3penA(event, containerActivity);
        return true;
    }

    public final void jdF33N(final H5Event h5Event, final Activity activity) {
        Task taskQLLw0g;
        Task taskIvfTYNl;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        g2e9ul.AAnYcst aAnYcstEszJ2B0a = g2e9ul.XbU7b.eszJ2B0a(activity);
        this.vo5p9AUA = aAnYcstEszJ2B0a;
        if (aAnYcstEszJ2B0a == null || (taskQLLw0g = aAnYcstEszJ2B0a.qLLw0g()) == null) {
            return;
        }
        final Function1 function1 = new Function1() { // from class: net.one97.paytm.phoenix.plugin.XyHtCm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IeqQhX.ceTXybVl(this.njNibPNp, phoenixAppUtilityProvider, activity, h5Event, (Location) obj);
            }
        };
        Task taskOZ7qYn = taskQLLw0g.oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.phoenix.plugin.NrgHOGN
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                IeqQhX.fk0tr(function1, obj);
            }
        });
        if (taskOZ7qYn == null || (taskIvfTYNl = taskOZ7qYn.ivfTYNl(new OnFailureListener() { // from class: net.one97.paytm.phoenix.plugin.IWl30kg
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) throws JSONException {
                IeqQhX.z3luKc(this.eszJ2B0a, h5Event, exc);
            }
        })) == null) {
            return;
        }
        taskIvfTYNl.eszJ2B0a(new a4dh7ol.N1vNRFSd() { // from class: net.one97.paytm.phoenix.plugin.TeLT1
            @Override // a4dh7ol.N1vNRFSd
            public final void aXYSYCVY() throws JSONException {
                IeqQhX.egsKh(this.eszJ2B0a, h5Event);
            }
        });
    }

    public final boolean sgXstV(int[] iArr) {
        for (int i10 : iArr) {
            if (i10 == 0) {
                return true;
            }
        }
        return false;
    }

    public final void wtGiK9b(H5Event h5Event, Activity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(activity, (String) it2.next()) == 0) {
                this.gmzPK = true;
            }
        }
        if (this.gmzPK) {
            jdF33N(h5Event, activity);
        } else {
            aNB31q(h5Event, activity, (String[]) arrayList.toArray(new String[0]));
        }
    }
}
