package com.paytm.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.models.callback.ErrorReportCallback;
import com.paytm.notification.models.callback.testing.AnalyticsStatusCallback;
import com.paytm.notification.models.db.NotificationData;
import com.paytm.notification.models.db.PushData;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco implements HicDZW {
    public final p190g6.MY3jR aXYSYCVY;
    public final com.paytm.notification.ui.MY3jR dUI84;
    public final Z5.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public final Z5.N1vNRFSd ivfTYNl;
    public final Y5.MY3jR oZ7qYn;
    public final X5.MY3jR osx7Pl0E;
    public final ExecutorService rjljd6i;
    public final Z5.LNd998w zDWsfFRp;
    public volatile CopyOnWriteArrayList zPJpxWz;

    public XR9Xco(Context context, p190g6.MY3jR jobScheduler, Z5.AAnYcst analyticsRepo, Z5.LNd998w pushConfigRepo, Z5.N1vNRFSd pushRepo, X5.MY3jR notificationIdRepo, com.paytm.notification.ui.MY3jR notificationDisplayAdapter, Y5.MY3jR notificationDao) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        Intrinsics.checkNotNullParameter(analyticsRepo, "analyticsRepo");
        Intrinsics.checkNotNullParameter(pushConfigRepo, "pushConfigRepo");
        Intrinsics.checkNotNullParameter(pushRepo, "pushRepo");
        Intrinsics.checkNotNullParameter(notificationIdRepo, "notificationIdRepo");
        Intrinsics.checkNotNullParameter(notificationDisplayAdapter, "notificationDisplayAdapter");
        Intrinsics.checkNotNullParameter(notificationDao, "notificationDao");
        this.eszJ2B0a = context;
        this.aXYSYCVY = jobScheduler;
        this.eLbhX59K = analyticsRepo;
        this.zDWsfFRp = pushConfigRepo;
        this.ivfTYNl = pushRepo;
        this.osx7Pl0E = notificationIdRepo;
        this.dUI84 = notificationDisplayAdapter;
        this.oZ7qYn = notificationDao;
        this.rjljd6i = Executors.newCachedThreadPool();
        com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                XR9Xco.yxejkub(this.njNibPNp);
            }
        });
    }

    public static final void c1pvtY(XR9Xco xR9Xco, PushData pushData) {
        xR9Xco.ivfTYNl.eLbhX59K(pushData);
    }

    public static final void eImdmIyv(XR9Xco xR9Xco, PushData pushData) {
        xR9Xco.ivfTYNl.zDWsfFRp(pushData);
    }

    public static final void eTQUrp(XR9Xco xR9Xco, PushMessage pushMessage) {
        xR9Xco.eLbhX59K.uTIfLNK0(pushMessage, "Config server turned off Push service");
    }

    public static final void fk0tr(XR9Xco xR9Xco, PushMessage pushMessage) {
        xR9Xco.eLbhX59K.q1ORKN(pushMessage);
    }

    public static final void gA0EO(XR9Xco xR9Xco, PushMessage pushMessage, NotificationData notificationData) {
        xR9Xco.eLbhX59K.sMxPLer(pushMessage, notificationData.getPushId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m7KrVcu(XR9Xco xR9Xco, PushMessage pushMessage, Ref.ObjectRef objectRef) {
        Z5.AAnYcst aAnYcst = xR9Xco.eLbhX59K;
        T t10 = objectRef.element;
        Intrinsics.checkNotNull(t10);
        aAnYcst.uTIfLNK0(pushMessage, (String) t10);
    }

    public static final void mK94T(XR9Xco xR9Xco, PushMessage pushMessage, PaytmNotificationService.AAnYcst aAnYcst) {
        synchronized (XR9Xco.class) {
            xR9Xco.jdF33N(pushMessage, aAnYcst);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void nyeBEo(String str) {
        try {
            ErrorReportCallback errorReportCallbackZPJpxWz = GU39Hcg.aXYSYCVY.zPJpxWz();
            if (errorReportCallbackZPJpxWz != null) {
                errorReportCallbackZPJpxWz.onErrorLog("[PushSDK] Push received: " + str);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void sMxPLer(XR9Xco xR9Xco, PushMessage pushMessage) {
        xR9Xco.eLbhX59K.eTQUrp(pushMessage);
    }

    public static final void sgXstV(XR9Xco xR9Xco, int i10, String str, String str2, String str3, String str4) {
        xR9Xco.eLbhX59K.dUI84(i10, str, str2, str3, str4);
    }

    public static final void wtGiK9b(XR9Xco xR9Xco, long j10) {
        xR9Xco.ivfTYNl.eszJ2B0a(j10);
    }

    public static final void yxejkub(XR9Xco xR9Xco) {
        try {
            synchronized (xR9Xco) {
                xR9Xco.zPJpxWz = new CopyOnWriteArrayList(xR9Xco.ivfTYNl.aXYSYCVY());
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public static final void z3luKc(XR9Xco xR9Xco, PushMessage pushMessage) {
        xR9Xco.eLbhX59K.uYRSwDm();
        AnalyticsStatusCallback analyticsStatusCallbackOZ7qYn = GU39Hcg.aXYSYCVY.oZ7qYn();
        if (analyticsStatusCallbackOZ7qYn != null) {
            analyticsStatusCallbackOZ7qYn.onEventUploadAttempt("pushNotificationReceived");
        }
        xR9Xco.eLbhX59K.c1pvtY(pushMessage);
    }

    public final PushMessage aNB31q(Map map) {
        PaytmNotificationConfig config;
        try {
            PushMessage pushMessageEszJ2B0a = p100d6.LNd998w.eszJ2B0a.eszJ2B0a(map);
            if (pushMessageEszJ2B0a == null) {
                return null;
            }
            Z5.LNd998w lNd998w = this.zDWsfFRp;
            if (d3penA(pushMessageEszJ2B0a, (lNd998w == null || (config = lNd998w.getConfig()) == null) ? null : config.getCustomerId())) {
                return pushMessageEszJ2B0a;
            }
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("Discarding notification .. either user is logged out or not a valid user for this notification", new Object[0]);
            return null;
        } catch (Exception e10) {
            String str = (String) map.get("isCompressionEnabled");
            Ac.HicDZW.ivfTYNl("isCompressionEnabled", String.valueOf(str != null ? Boolean.parseBoolean(str) : false));
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            return null;
        }
    }

    public final void bsO5Vo(final PushMessage pushMessage, final PaytmNotificationService.AAnYcst aAnYcst) {
        PaytmNotificationConfig config;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        String json = new Gson().toJson(pushMessage);
        p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        boolean zAreEqual = false;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("PushMessage: " + json, new Object[0]);
        String pushId = pushMessage.getPushId();
        Notification notification = pushMessage.getNotification();
        final String str = pushId + "_" + ((notification == null || (content = notification.getContent()) == null) ? null : content.getType());
        com.paytm.paicommon.JmXmcSi jmXmcSi = com.paytm.paicommon.JmXmcSi.eszJ2B0a;
        jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                XR9Xco.nyeBEo(str);
            }
        });
        final PushData pushData = new PushData(str, pushMessage.getExpiry() != 0 ? pushMessage.getExpiry() : new Date().getTime() + TimeUnit.MILLISECONDS.convert(7L, TimeUnit.DAYS));
        final long time = new Date().getTime();
        if (jAM6dcNA(time)) {
            jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    XR9Xco.wtGiK9b(this.njNibPNp, time);
                }
            });
        }
        synchronized (this) {
            if (f4bPf(pushData) && !com.paytm.notification.utils.LNd998w.eszJ2B0a.oyaOvpOs(pushMessage)) {
                jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        XR9Xco.sMxPLer(this.njNibPNp, pushMessage);
                    }
                });
                bv3FS.zDWsfFRp(mY3jR).aXYSYCVY("Duplicate Push ID received. Ignoring the push: " + str, new Object[0]);
                return;
            }
            if (f4bPf(pushData) && com.paytm.notification.utils.LNd998w.eszJ2B0a.oyaOvpOs(pushMessage)) {
                jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        XR9Xco.c1pvtY(this.njNibPNp, pushData);
                    }
                });
            } else {
                oyaOvpOs().add(pushData);
                jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.NUIvmoc
                    @Override // java.lang.Runnable
                    public final void run() {
                        XR9Xco.eImdmIyv(this.njNibPNp, pushData);
                    }
                });
            }
            Unit unit = Unit.INSTANCE;
            if (sVizei(pushMessage)) {
                Z5.LNd998w lNd998w = this.zDWsfFRp;
                if (lNd998w != null && (config = lNd998w.getConfig()) != null) {
                    zAreEqual = Intrinsics.areEqual(config.getIsPushEnabled(), Boolean.TRUE);
                }
                if (zAreEqual) {
                    jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.O5Z56VT6
                        @Override // java.lang.Runnable
                        public final void run() {
                            XR9Xco.mK94T(this.njNibPNp, pushMessage, aAnYcst);
                        }
                    });
                } else {
                    jmXmcSi.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.AXWzg4r
                        @Override // java.lang.Runnable
                        public final void run() {
                            XR9Xco.eTQUrp(this.njNibPNp, pushMessage);
                        }
                    });
                }
            }
        }
    }

    public final void ceTXybVl(PushMessage pushMessage) {
        if (pushMessage.getBadge() == null) {
            try {
                Intent intent = new Intent("com.paytm.notification.SILENT").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).addCategory(this.eszJ2B0a.getPackageName()).setPackage(this.eszJ2B0a.getPackageName());
                Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
                this.eszJ2B0a.sendOrderedBroadcast(intent, null);
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }
    }

    public final boolean d3penA(PushMessage pushMessage, String str) {
        try {
            if (pushMessage.getUserId() == null) {
                return true;
            }
            return str != null && Intrinsics.areEqual(str, pushMessage.getUserId());
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return false;
        }
    }

    public final void egsKh(PushMessage pushMessage, PaytmNotificationService.AAnYcst aAnYcst) {
        Integer notificationId = pushMessage.getNotificationId();
        Boolean boolValueOf = null;
        if (notificationId != null) {
            int iIntValue = notificationId.intValue();
            if (aAnYcst != null) {
                boolValueOf = Boolean.valueOf(aAnYcst.eszJ2B0a(pushMessage, iIntValue));
            }
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Ignored: Client-side returned interceptNotificationAndDisplay()==true. Will not display notification from the SDK-side.", new Object[0]);
        } else {
            rtsRj(pushMessage);
        }
    }

    @Override // com.paytm.notification.HicDZW
    public void eszJ2B0a(Integer num, boolean z10, Integer num2) {
        if (num != null) {
            this.eLbhX59K.oyaOvpOs(num.intValue(), z10, num2);
            this.eLbhX59K.yxejkub(num.intValue(), 3);
        }
    }

    public final boolean f4bPf(PushData pushData) {
        return oyaOvpOs().contains(pushData);
    }

    public final void fIz14cTt(PushMessage pushMessage) {
        try {
            Intent intentAddFlags = new Intent("com.paytm.notification.RECEIVED").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).addCategory(this.eszJ2B0a.getPackageName()).setPackage(this.eszJ2B0a.getPackageName()).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            this.eszJ2B0a.sendBroadcast(intentAddFlags, null);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public final boolean jAM6dcNA(long j10) {
        CopyOnWriteArrayList<PushData> copyOnWriteArrayListOyaOvpOs = oyaOvpOs();
        boolean z10 = false;
        for (PushData pushData : copyOnWriteArrayListOyaOvpOs) {
            if (pushData.getExpiry() <= j10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("push [" + pushData.getPushIdentifier() + "] is EXPIRED and DELETED", new Object[0]);
                copyOnWriteArrayListOyaOvpOs.remove(pushData);
                z10 = true;
            }
        }
        return z10;
    }

    public final void jdF33N(final PushMessage pushMessage, PaytmNotificationService.AAnYcst aAnYcst) {
        int iEszJ2B0a;
        String pushId;
        PaytmNotificationConfig config;
        Integer msgIcon;
        try {
            fIz14cTt(pushMessage);
            if (pushMessage.isLiveActivityNotification()) {
                final NotificationData notificationDataEszJ2B0a = this.oZ7qYn.eszJ2B0a(com.paytm.notification.utils.LNd998w.eszJ2B0a.yxejkub(pushMessage));
                if (notificationDataEszJ2B0a != null) {
                    com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            XR9Xco.gA0EO(this.njNibPNp, pushMessage, notificationDataEszJ2B0a);
                        }
                    });
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("notification id : " + notificationDataEszJ2B0a.getNotificationId(), new Object[0]);
                    iEszJ2B0a = notificationDataEszJ2B0a.getNotificationId();
                } else {
                    iEszJ2B0a = this.osx7Pl0E.eszJ2B0a();
                }
            } else if (com.paytm.notification.utils.LNd998w.eszJ2B0a.oyaOvpOs(pushMessage)) {
                try {
                    com.paytm.notification.models.Context context = pushMessage.getContext();
                    iEszJ2B0a = (context == null || (pushId = context.getPushId()) == null) ? this.osx7Pl0E.eszJ2B0a() : Integer.parseInt(pushId);
                } catch (NumberFormatException e10) {
                    e10.getMessage();
                    Ac.HicDZW.zDWsfFRp(e10);
                    return;
                }
            } else {
                iEszJ2B0a = this.osx7Pl0E.eszJ2B0a();
            }
            pushMessage.setNotificationId(Integer.valueOf(iEszJ2B0a));
            Z5.LNd998w lNd998w = this.zDWsfFRp;
            pushMessage.setNotificationIcon((lNd998w == null || (config = lNd998w.getConfig()) == null || (msgIcon = config.getMsgIcon()) == null) ? -1 : msgIcon.intValue());
            if (pushMessage.isSilent()) {
                com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        XR9Xco.fk0tr(this.njNibPNp, pushMessage);
                    }
                });
            } else if (pushMessage.isPush() || pushMessage.isLiveActivityNotification()) {
                NotificationData notificationDataEszJ2B0a2 = p100d6.RFQ3AA8.eszJ2B0a.eszJ2B0a(pushMessage, GU39Hcg.aXYSYCVY.uYRSwDm());
                notificationDataEszJ2B0a2.setStatusPush(1);
                notificationDataEszJ2B0a2.setStatusFlash(1);
                notificationDataEszJ2B0a2.getNotificationId();
                this.eLbhX59K.bsO5Vo(notificationDataEszJ2B0a2);
                com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        XR9Xco.z3luKc(this.njNibPNp, pushMessage);
                    }
                });
            } else if (pushMessage.isFlash()) {
                GU39Hcg.aXYSYCVY.uYRSwDm().aXYSYCVY().ivfTYNl(pushMessage);
            }
            pushMessage.isPush();
            if (pushMessage.isSilent()) {
                ceTXybVl(pushMessage);
                return;
            }
            if (!pushMessage.isPush() && !pushMessage.isLiveActivityNotification()) {
                if (pushMessage.isFlash()) {
                    GU39Hcg.aXYSYCVY.uYRSwDm().aXYSYCVY().zDWsfFRp();
                    return;
                }
                return;
            }
            pushMessage.isPush();
            egsKh(pushMessage, aAnYcst);
        } catch (Exception e11) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e11);
        }
    }

    public void mTWLV() {
        ypmo8tp.Jg4Z0Io9 jg4Z0Io9Osx7Pl0E = ypmo8tp.Jg4Z0Io9.osx7Pl0E(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(jg4Z0Io9Osx7Pl0E, "from(...)");
        Iterator it2 = this.eLbhX59K.gA0EO().iterator();
        while (it2.hasNext()) {
            jg4Z0Io9Osx7Pl0E.aXYSYCVY(((NotificationData) it2.next()).getNotificationId());
        }
    }

    public void myMyVU(final int i10, final String groupId, final String label, final String deepLinkType, final String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(deepLinkType, "deepLinkType");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                XR9Xco.sgXstV(this.njNibPNp, i10, groupId, label, deepLinkType, deeplinkUrl);
            }
        });
    }

    public void n84TFkA9(RemoteMessage remoteMessage, PaytmNotificationService.AAnYcst notificationInterceptor) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        Intrinsics.checkNotNullParameter(notificationInterceptor, "notificationInterceptor");
        Map mapQLLw0g = remoteMessage.qLLw0g();
        Intrinsics.checkNotNullExpressionValue(mapQLLw0g, "getData(...)");
        PushMessage pushMessageANB31q = aNB31q(mapQLLw0g);
        if (pushMessageANB31q == null) {
            return;
        }
        pushMessageANB31q.setMessageId(remoteMessage.yxejkub());
        pushMessageANB31q.setSendTime(Long.valueOf(remoteMessage.egsKh()));
        pushMessageANB31q.setSenderId(remoteMessage.q1ORKN());
        CharSequence charSequence = (CharSequence) remoteMessage.qLLw0g().get("notificationClient");
        if (charSequence != null && charSequence.length() != 0) {
            pushMessageANB31q.setNotificationClient((String) remoteMessage.qLLw0g().get("notificationClient"));
        }
        bsO5Vo(pushMessageANB31q, notificationInterceptor);
    }

    public final CopyOnWriteArrayList oyaOvpOs() {
        if (this.zPJpxWz == null) {
            synchronized (this) {
                try {
                    if (this.zPJpxWz == null) {
                        this.zPJpxWz = new CopyOnWriteArrayList(this.ivfTYNl.aXYSYCVY());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.zPJpxWz;
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    public void rJCQt16(int i10, int i11, boolean z10) {
        this.eLbhX59K.mTWLV(i10, i11, z10);
    }

    public final void rtsRj(PushMessage pushMessage) {
        try {
            com.paytm.notification.ui.MY3jR mY3jR = this.dUI84;
            Context context = this.eszJ2B0a;
            Integer notificationId = pushMessage.getNotificationId();
            com.paytm.notification.ui.N1vNRFSd n1vNRFSdEszJ2B0a = mY3jR.eszJ2B0a(context, pushMessage, notificationId != null ? notificationId.intValue() : -1, this.zDWsfFRp);
            boolean z10 = false;
            if (n1vNRFSdEszJ2B0a.getNotificationDisabled()) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification disabled on the channel. Discarding notification ...", new Object[0]);
                Z5.AAnYcst aAnYcst = this.eLbhX59K;
                Integer notificationId2 = pushMessage.getNotificationId();
                aAnYcst.yxejkub(notificationId2 != null ? notificationId2.intValue() : -1, 5);
                String notificationDisabledReason = n1vNRFSdEszJ2B0a.getNotificationDisabledReason();
                if (notificationDisabledReason != null) {
                    this.eLbhX59K.mK94T(pushMessage, notificationDisabledReason);
                }
            } else if (!n1vNRFSdEszJ2B0a.getPushNotificationDiscard() || !Intrinsics.areEqual(this.zDWsfFRp.getConfig().getIsStickyPushEnable(), "true") || !Intrinsics.areEqual(this.zDWsfFRp.getConfig().getIsStickyTimerPush(), "true")) {
                if (n1vNRFSdEszJ2B0a.getIsCustomSound()) {
                    this.eLbhX59K.rtsRj(pushMessage, n1vNRFSdEszJ2B0a.getIsCustomSoundFound());
                }
                if (n1vNRFSdEszJ2B0a.getIsCustomSoundDisabled()) {
                    this.eLbhX59K.jdF33N(pushMessage);
                }
                if (n1vNRFSdEszJ2B0a.getNotificationBigPicDisplayedRequired() && !n1vNRFSdEszJ2B0a.getNotificationBigPicDisplayed()) {
                    this.eLbhX59K.aXYSYCVY(pushMessage);
                }
                if (n1vNRFSdEszJ2B0a.getNotificationIconDisplayedRequired() && !n1vNRFSdEszJ2B0a.getNotificationIconDisplayed()) {
                    this.eLbhX59K.nyeBEo(pushMessage);
                }
                if (Intrinsics.areEqual(this.zDWsfFRp.getConfig().getIsStickyPushEnable(), "true") && Intrinsics.areEqual(this.zDWsfFRp.getConfig().getIsStickyTimerPush(), "true")) {
                    z10 = true;
                }
                Integer notificationId3 = pushMessage.getNotificationId();
                if (notificationId3 != null) {
                    int iIntValue = notificationId3.intValue();
                    if (z10) {
                        if (n1vNRFSdEszJ2B0a.getPushNotificationSticky()) {
                            this.eLbhX59K.jAM6dcNA(iIntValue);
                        }
                        if (n1vNRFSdEszJ2B0a.getPushNotificationTimer()) {
                            this.eLbhX59K.rjljd6i(iIntValue);
                        }
                        if (n1vNRFSdEszJ2B0a.getPushNotificationCarousel()) {
                            this.eLbhX59K.zDWsfFRp(iIntValue);
                        }
                        if (n1vNRFSdEszJ2B0a.getPushNotificationProgressBar()) {
                            this.eLbhX59K.osx7Pl0E(iIntValue);
                        }
                        if (n1vNRFSdEszJ2B0a.getPushTimerToNormal()) {
                            if (n1vNRFSdEszJ2B0a.getPushNotificationTimerFailure()) {
                                this.eLbhX59K.ivfTYNl(iIntValue);
                            }
                            this.eLbhX59K.qLLw0g(iIntValue);
                        }
                    }
                }
                Z5.AAnYcst aAnYcst2 = this.eLbhX59K;
                Integer notificationId4 = pushMessage.getNotificationId();
                aAnYcst2.yxejkub(notificationId4 != null ? notificationId4.intValue() : -1, 2);
                if (z10 && Intrinsics.areEqual(n1vNRFSdEszJ2B0a.getStickyNotificationDisplayed(), SDKConstants.FALSE)) {
                    Integer notificationId5 = pushMessage.getNotificationId();
                    if (notificationId5 != null) {
                        this.eLbhX59K.eImdmIyv(notificationId5.intValue());
                    }
                } else {
                    this.eLbhX59K.n84TFkA9(pushMessage);
                }
            }
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            Z5.AAnYcst aAnYcst3 = this.eLbhX59K;
            String message = e10.getMessage();
            if (message == null) {
                message = "handlePushMessage() error";
            }
            aAnYcst3.rJCQt16(pushMessage, message);
        } finally {
            this.eLbhX59K.eLbhX59K();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String] */
    public final boolean sVizei(final PushMessage pushMessage) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        com.paytm.notification.models.Context context = pushMessage.getContext();
        boolean z10 = false;
        if ((context != null ? context.getPushId() : null) == null) {
            objectRef.element = "pushMessage.context?.pushId == null";
        } else if (pushMessage.isExpired$paytmnotification_paytmRelease()) {
            objectRef.element = "pushMessage.isExpired() Expiry: " + pushMessage.getExpiry();
        } else {
            z10 = true;
        }
        if (!z10) {
            com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    XR9Xco.m7KrVcu(this.njNibPNp, pushMessage, objectRef);
                }
            });
        }
        return z10;
    }

    public void ydGaB1bU(Integer num) {
        if (num != null) {
            this.eLbhX59K.eszJ2B0a(num.intValue());
            this.eLbhX59K.yxejkub(num.intValue(), 4);
        }
    }
}
