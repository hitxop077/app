package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.models.QrData;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(String str, boolean z10, long j10, String str2, String str3) {
        QrData qrData = new QrData();
        if (Sm.W7Cnq5.qLLw0g()) {
            qrData.setViewVersion(QrData.UiMode.CORE_MODULE_REVAMP);
        }
        qrData.setEventName("qrScanCode");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10);
        qrData.setIsWinner(sb2.toString());
        qrData.setIsMultiQREnabled("true");
        qrData.setScanDuration(Long.valueOf(j10));
        qrData.setQrPayload(str);
        qrData.setCorrectionLevel("L");
        qrData.setScanSessionId(str2);
        qrData.setTrigger_point(str3);
        Ec.MY3jR.eszJ2B0a().pushScanCodeHawkeyeEvent(eszJ2B0a(), qrData);
    }

    public final void dUI84(String eventCategory, String event_action, ArrayList event_labels, long j10, Context context, String screenName) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(event_labels, "event_labels");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            Ec.MY3jR.eszJ2B0a().sendNewCustomGTMEventsWithMultipleLabel(context, eventCategory, event_action, event_labels, String.valueOf(j10), screenName, Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void eLbhX59K(boolean z10, String str, Long l10, long j10, int i10, String str2) {
        QrData qrData = new QrData();
        if (Sm.W7Cnq5.qLLw0g()) {
            qrData.setViewVersion(QrData.UiMode.CORE_MODULE_REVAMP);
        }
        qrData.setEventName("qrScanSession");
        qrData.setIsMultiQREnabled("true");
        qrData.setScanDuration(Long.valueOf(j10));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        qrData.setScannedCount(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(z10);
        qrData.setIsSuccess(sb3.toString());
        qrData.setScanSessionId(str2);
        if (z10) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(l10);
            qrData.setFirstQrDetectedTime(sb4.toString());
            qrData.setQrPayload(str);
        } else {
            qrData.setFailReason("Back Button Pressed");
        }
        if (z10 && !TextUtils.isEmpty(str)) {
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(eszJ2B0a(), qrData);
        } else {
            if (z10) {
                return;
            }
            Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(eszJ2B0a(), qrData);
        }
    }

    public final Context eszJ2B0a() {
        Context context = Ec.MY3jR.eszJ2B0a().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void ivfTYNl(String eventCategory, String event_action, String event_label, String str, Context context, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        try {
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvents(context, eventCategory, event_action, event_label, str, screenName, verticalId);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void oZ7qYn(String eventCategory, String event_action, ArrayList event_labels, String event_value, Context context, String screenName) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(event_labels, "event_labels");
        Intrinsics.checkNotNullParameter(event_value, "event_value");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            Ec.MY3jR.eszJ2B0a().sendNewCustomGTMEventsWithMultipleLabel(context, eventCategory, event_action, event_labels, event_value, screenName, Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void osx7Pl0E(String eventCategory, String event_action, String event_label, long j10, Context context, String screenName) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvents(eventCategory, event_action, event_label, String.valueOf(j10), context, screenName, Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void zDWsfFRp(boolean z10, String qrType, long j10, String handler) {
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        arrayList.add(qrType);
        map.put("qr_type", qrType);
        if (z10) {
            arrayList.add(0, "gallery_photo");
            map.put("source", "gallery_photo");
        } else {
            arrayList.add(0, "camera");
            map.put("source", "camera");
        }
        arrayList.add(handler);
        map.put("handler", handler);
        Mm.RFQ3AA8.eszJ2B0a.aXYSYCVY(map);
        oZ7qYn("offline_payments_1", "All_in_one_QR_detected", arrayList, p454op.AAnYcst.eszJ2B0a(j10), eszJ2B0a(), "scanning_QR");
    }
}
