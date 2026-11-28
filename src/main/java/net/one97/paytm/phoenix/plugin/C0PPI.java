package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.location.Address;
import android.location.Geocoder;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class C0PPI extends net.one97.paytm.phoenix.core.AAnYcst {
    public C0PPI() {
        super("paytmGetAddress");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        return yxejkub(event, containerActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [net.one97.paytm.phoenix.core.AAnYcst, net.one97.paytm.phoenix.plugin.C0PPI] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.location.Geocoder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [double] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [net.one97.paytm.phoenix.api.H5Event] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final boolean yxejkub(H5Event h5Event, Activity activity) throws JSONException {
        ?? r10;
        JSONObject params = h5Event.getParams();
        if (params != null) {
            try {
                r10 = params.getDouble("latitude");
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixLocationAddressPlugin", String.valueOf(e10.getMessage()));
                sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "invalid parameter!");
                return false;
            }
        } else {
            r10 = 0;
        }
        double d10 = params != null ? params.getDouble("longitude") : 0.0d;
        if (r10 == 0.0d || d10 == 0.0d) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "latitude or longitude cannot be null or 0");
            return false;
        }
        try {
            try {
                if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(activity)) {
                    sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Network Not available");
                    return false;
                }
                List<Address> fromLocation = new Geocoder(activity, Locale.getDefault()).getFromLocation(r10, d10, 1);
                if (fromLocation != null) {
                    Iterator it2 = fromLocation.iterator();
                    if (it2.hasNext()) {
                        Address address = (Address) it2.next();
                        String addressLine = address.getAddressLine(0);
                        String str = "";
                        if (addressLine == null) {
                            addressLine = "";
                        }
                        addDataInResult("address", addressLine);
                        String locality = address.getLocality();
                        if (locality == null) {
                            locality = "";
                        }
                        addDataInResult("locality", locality);
                        String subLocality = address.getSubLocality();
                        if (subLocality == null) {
                            subLocality = "";
                        }
                        addDataInResult("subLocality", subLocality);
                        String adminArea = address.getAdminArea();
                        if (adminArea == null) {
                            adminArea = "";
                        }
                        addDataInResult("admin", adminArea);
                        String subAdminArea = address.getSubAdminArea();
                        if (subAdminArea == null) {
                            subAdminArea = "";
                        }
                        addDataInResult("subAdmin", subAdminArea);
                        String postalCode = address.getPostalCode();
                        if (postalCode == null) {
                            postalCode = "";
                        }
                        addDataInResult("postalCode", postalCode);
                        String countryCode = address.getCountryCode();
                        if (countryCode == null) {
                            countryCode = "";
                        }
                        addDataInResult("countryCode", countryCode);
                        String countryName = address.getCountryName();
                        if (countryName != null) {
                            str = countryName;
                        }
                        addDataInResult("countryName", str);
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                        return true;
                    }
                }
                return false;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            r10 = h5Event;
        }
        sendError(r10, Fi.AAnYcst.FORBIDDEN, "Service not Available");
        return false;
    }
}
