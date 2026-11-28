package p254i8;

import android.content.Context;
import android.os.Build;
import com.google.gson.Gson;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import com.paytmbank.erroranalytics.models.events.request.PBHawkEyeEventRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LNd998w {
    public static PBHawkEyeEventRequest eszJ2B0a(Context context, List list, PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdk) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        BgOcqi bgOcqi = new BgOcqi();
        FsJiNjAN.eszJ2B0a = bgOcqi;
        bgOcqi.oZ7qYn();
        BgOcqi bgOcqi2 = FsJiNjAN.eszJ2B0a;
        String str = Build.MODEL;
        bgOcqi2.rjljd6i();
        BgOcqi bgOcqi3 = FsJiNjAN.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        String strAXYSYCVY = XR9Xco.eszJ2B0a.aXYSYCVY(context);
        Intrinsics.checkNotNull(strAXYSYCVY);
        bgOcqi3.aXYSYCVY(strAXYSYCVY);
        FsJiNjAN.eszJ2B0a.osx7Pl0E(String.valueOf(Build.VERSION.SDK_INT));
        FsJiNjAN.eszJ2B0a.zDWsfFRp(Build.MANUFACTURER);
        FsJiNjAN.eszJ2B0a.zPJpxWz();
        BgOcqi bgOcqi4 = FsJiNjAN.eszJ2B0a;
        for (int i10 = 0; i10 < size; i10++) {
            Object objFromJson = new Gson().fromJson(((VX4rr) list.get(i10)).ivfTYNl, (Class<Object>) Object.class);
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            Objects.toString(objFromJson);
            arrayList.add(objFromJson);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        PBHawkEyeEventRequest pBHawkEyeEventRequest = new PBHawkEyeEventRequest();
        pBHawkEyeEventRequest.setDeviceId(pBHawkEyeConfigErrorSdk.getDeviceId());
        pBHawkEyeEventRequest.setDeviceManufacturer(bgOcqi4.eszJ2B0a());
        pBHawkEyeEventRequest.setDeviceName(bgOcqi4.eLbhX59K());
        pBHawkEyeEventRequest.setOsType(bgOcqi4.dUI84());
        pBHawkEyeEventRequest.setOsVersion(bgOcqi4.ivfTYNl());
        pBHawkEyeEventRequest.setUserId(pBHawkEyeConfigErrorSdk.getCustomerId());
        pBHawkEyeEventRequest.setClientId(pBHawkEyeConfigErrorSdk.getClientName());
        pBHawkEyeEventRequest.setChannel(pBHawkEyeConfigErrorSdk.getChannel());
        pBHawkEyeEventRequest.setEvents(arrayList);
        PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
        pBHawkEyeEventRequest.toString();
        return pBHawkEyeEventRequest;
    }
}
