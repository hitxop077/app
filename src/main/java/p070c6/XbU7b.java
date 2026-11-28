package p070c6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.ActivityLogData;
import com.paytm.notification.models.ActivityLogItem;
import com.paytm.paicommon.JmXmcSi;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b implements p070c6.MY3jR {
    public C6.AAnYcst aXYSYCVY;
    public final Gson eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Long.valueOf(((ActivityLogItem) obj).getDate()), Long.valueOf(((ActivityLogItem) obj2).getDate()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Long.valueOf(((ActivityLogItem) obj).getDate()), Long.valueOf(((ActivityLogItem) obj2).getDate()));
        }
    }

    public XbU7b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.eLbhX59K = new Gson();
        oyaOvpOs();
    }

    public static final void bsO5Vo(String str, XbU7b xbU7b) {
        synchronized (XbU7b.class) {
            try {
                try {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a(str, new Object[0]);
                    C6.AAnYcst aAnYcstRtsRj = xbU7b.rtsRj();
                    ActivityLogData activityLogDataJAM6dcNA = xbU7b.jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_push_log", null, false, 4, null), null);
                    if (activityLogDataJAM6dcNA.getList().size() > 20) {
                        int size = activityLogDataJAM6dcNA.getList().size() - 20;
                        for (int i10 = 0; i10 < size; i10++) {
                            activityLogDataJAM6dcNA.getList().remove(0);
                        }
                    }
                    String strMTWLV = xbU7b.mTWLV(activityLogDataJAM6dcNA, str);
                    aAnYcstRtsRj.wtGiK9b("PUSH_push_log", strMTWLV, false);
                    Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                    LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(ActivityLog) savePushLog() [PUSH_push_log] " + strMTWLV, new Object[0]);
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void c1pvtY(String str, XbU7b xbU7b) {
        synchronized (XbU7b.class) {
            try {
                try {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a(str, new Object[0]);
                    C6.AAnYcst aAnYcstRtsRj = xbU7b.rtsRj();
                    ActivityLogData activityLogDataJAM6dcNA = xbU7b.jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_log", null, false, 4, null), null);
                    if (activityLogDataJAM6dcNA.getList().size() > 10) {
                        int size = activityLogDataJAM6dcNA.getList().size() - 10;
                        for (int i10 = 0; i10 < size; i10++) {
                            activityLogDataJAM6dcNA.getList().remove(0);
                        }
                    }
                    String strMTWLV = xbU7b.mTWLV(activityLogDataJAM6dcNA, str);
                    aAnYcstRtsRj.wtGiK9b("PUSH_token_log", strMTWLV, false);
                    Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                    LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(ActivityLog) saveTokenLog() [PUSH_token_log] " + strMTWLV, new Object[0]);
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void n84TFkA9(String str, XbU7b xbU7b) {
        synchronized (XbU7b.class) {
            try {
                try {
                    Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                    LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a(str, new Object[0]);
                    if (str == null) {
                        str = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                    }
                    C6.AAnYcst aAnYcstRtsRj = xbU7b.rtsRj();
                    ActivityLogData activityLogDataJAM6dcNA = xbU7b.jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_channel_id", null, false, 4, null), null);
                    LinkedList<ActivityLogItem> list = activityLogDataJAM6dcNA.getList();
                    if (list == null || list.isEmpty() || !Intrinsics.areEqual(((ActivityLogItem) CollectionsKt.last((List) activityLogDataJAM6dcNA.getList())).getValue(), str)) {
                        String strMTWLV = xbU7b.mTWLV(activityLogDataJAM6dcNA, str);
                        aAnYcstRtsRj.wtGiK9b("PUSH_channel_id", strMTWLV, false);
                        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(ActivityLog) saveChannelId() [PUSH_channel_id] " + strMTWLV, new Object[0]);
                    }
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void sMxPLer(XbU7b xbU7b, String str) {
        synchronized (XbU7b.class) {
            try {
                try {
                    C6.AAnYcst aAnYcstRtsRj = xbU7b.rtsRj();
                    ActivityLogData activityLogDataJAM6dcNA = xbU7b.jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_first5_last5", null, false, 4, null), null);
                    String strZDWsfFRp = xbU7b.zDWsfFRp(str);
                    LinkedList<ActivityLogItem> list = activityLogDataJAM6dcNA.getList();
                    if (list == null || list.isEmpty() || !Intrinsics.areEqual(((ActivityLogItem) CollectionsKt.last((List) activityLogDataJAM6dcNA.getList())).getValue(), strZDWsfFRp)) {
                        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                        LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
                        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a(strZDWsfFRp, new Object[0]);
                        String strMTWLV = xbU7b.mTWLV(activityLogDataJAM6dcNA, strZDWsfFRp);
                        aAnYcstRtsRj.wtGiK9b("PUSH_token_first5_last5", strMTWLV, false);
                        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(ActivityLog) saveToken() [PUSH_token_first5_last5] " + strMTWLV, new Object[0]);
                    }
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p070c6.MY3jR
    public void aXYSYCVY(final String str) {
        JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: c6.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.n84TFkA9(str, this);
            }
        });
    }

    @Override // p070c6.MY3jR
    public void eLbhX59K(final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: c6.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.bsO5Vo(log, this);
            }
        });
    }

    @Override // p070c6.MY3jR
    public void eszJ2B0a(final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: c6.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.c1pvtY(log, this);
            }
        });
    }

    @Override // p070c6.MY3jR
    public void ivfTYNl(final String str) {
        JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: c6.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.sMxPLer(this.njNibPNp, str);
            }
        });
    }

    public ActivityLogData jAM6dcNA(String str, String str2) {
        if (str2 != null) {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(ActivityLog) getActivityLogData() [" + str2 + "] " + str, new Object[0]);
        }
        if (str == null || str.length() == 0) {
            return new ActivityLogData(new LinkedList());
        }
        ActivityLogData activityLogData = (ActivityLogData) this.eLbhX59K.fromJson(str, ActivityLogData.class);
        if (activityLogData.getList() == null) {
            activityLogData.setList(new LinkedList<>());
        }
        Intrinsics.checkNotNull(activityLogData);
        return activityLogData;
    }

    public String mTWLV(ActivityLogData logData, String value) {
        Intrinsics.checkNotNullParameter(logData, "logData");
        Intrinsics.checkNotNullParameter(value, "value");
        logData.getList().add(new ActivityLogItem(System.currentTimeMillis(), value));
        String json = this.eLbhX59K.toJson(logData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // p070c6.MY3jR
    public void osx7Pl0E() {
        GU39Hcg.aXYSYCVY.uYRSwDm().eszJ2B0a().zPJpxWz(q1ORKN());
        Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a(qLLw0g(), new Object[0]);
    }

    public void oyaOvpOs() {
        com.paytm.paicommon.MY3jR mY3jR = new com.paytm.paicommon.MY3jR(LNd998w.MY3jR.PUSH_SIGNAL);
        boolean z10 = false;
        SharedPreferences sharedPreferences = this.eszJ2B0a.getSharedPreferences("ActivityLog", 0);
        if ((sharedPreferences != null && sharedPreferences.contains(mY3jR.eszJ2B0a("PUSH_token_log", "PUSH_")) && sharedPreferences.getString(mY3jR.eszJ2B0a("PUSH_token_log", "PUSH_"), null) != null) || (sharedPreferences != null && sharedPreferences.contains(mY3jR.eszJ2B0a("PUSH_push_log", "PUSH_")) && sharedPreferences.getString(mY3jR.eszJ2B0a("PUSH_push_log", "PUSH_"), null) != null)) {
            z10 = true;
        }
        if (sharedPreferences == null || !z10) {
            return;
        }
        C6.AAnYcst aAnYcstRtsRj = rtsRj();
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstRtsRj, "PUSH_channel_id", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstRtsRj, "PUSH_token_first5_last5", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstRtsRj, "PUSH_token_log", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstRtsRj, "PUSH_push_log", "PUSH_");
    }

    public ArrayList q1ORKN() {
        ArrayList arrayList = new ArrayList();
        try {
            C6.AAnYcst aAnYcstRtsRj = rtsRj();
            ActivityLogData activityLogDataJAM6dcNA = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_channel_id", null, false, 4, null), "PUSH_channel_id");
            ActivityLogData activityLogDataJAM6dcNA2 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_first5_last5", null, false, 4, null), "PUSH_token_first5_last5");
            ActivityLogData activityLogDataJAM6dcNA3 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_log", null, false, 4, null), "PUSH_token_log");
            ActivityLogData activityLogDataJAM6dcNA4 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_push_log", null, false, 4, null), "PUSH_push_log");
            ArrayList arrayList2 = new ArrayList();
            uYRSwDm(arrayList2, activityLogDataJAM6dcNA.getList());
            yxejkub(arrayList2, activityLogDataJAM6dcNA2.getList());
            uTIfLNK0(arrayList2, activityLogDataJAM6dcNA3.getList());
            uTIfLNK0(arrayList2, activityLogDataJAM6dcNA4.getList());
            if (arrayList2.size() > 1) {
                CollectionsKt.sortWith(arrayList2, new AAnYcst());
            }
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ActivityLogItem activityLogItem = (ActivityLogItem) next;
                arrayList.add("[" + rJCQt16(activityLogItem.getDate()) + "] " + activityLogItem.getValue());
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
        return arrayList;
    }

    public String rJCQt16(long j10) {
        String str = new SimpleDateFormat("yyyy.MM.dd H:mm").format(new Date(j10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final C6.AAnYcst rtsRj() {
        if (this.aXYSYCVY == null) {
            synchronized (this) {
                try {
                    if (this.aXYSYCVY == null) {
                        if (this.eszJ2B0a == null) {
                            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("PaytmNotifications.appContext == null", new Object[0]);
                        }
                        this.aXYSYCVY = C6.AAnYcst.aXYSYCVY.osx7Pl0E(this.eszJ2B0a, CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6.AAnYcst aAnYcst = this.aXYSYCVY;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public void uTIfLNK0(ArrayList totalList, List addList) {
        Intrinsics.checkNotNullParameter(totalList, "totalList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Iterator it2 = addList.iterator();
        while (it2.hasNext()) {
            totalList.add((ActivityLogItem) it2.next());
        }
    }

    public void uYRSwDm(ArrayList totalList, List addList) {
        Intrinsics.checkNotNullParameter(totalList, "totalList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Iterator it2 = addList.iterator();
        while (it2.hasNext()) {
            ActivityLogItem activityLogItem = (ActivityLogItem) it2.next();
            activityLogItem.setValue("ChannelId: " + activityLogItem.getValue());
            totalList.add(activityLogItem);
        }
    }

    public void yxejkub(ArrayList totalList, List addList) {
        Intrinsics.checkNotNullParameter(totalList, "totalList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Iterator it2 = addList.iterator();
        while (it2.hasNext()) {
            ActivityLogItem activityLogItem = (ActivityLogItem) it2.next();
            activityLogItem.setValue("Token: " + activityLogItem.getValue());
            totalList.add(activityLogItem);
        }
    }

    @Override // p070c6.MY3jR
    public String zDWsfFRp(String str) {
        if (str == null) {
            return "token == null";
        }
        if (str.length() <= 10) {
            return str;
        }
        String strSubstring = str.substring(0, 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(str.length() - 5, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + "****" + strSubstring2;
    }

    public String qLLw0g() {
        String str = "";
        try {
            C6.AAnYcst aAnYcstRtsRj = rtsRj();
            ActivityLogData activityLogDataJAM6dcNA = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, meAnPBps.rMZTNNwmeDOBo, null, false, 4, null), meAnPBps.rMZTNNwmeDOBo);
            ActivityLogData activityLogDataJAM6dcNA2 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_first5_last5", null, false, 4, null), "PUSH_token_first5_last5");
            ActivityLogData activityLogDataJAM6dcNA3 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_token_log", null, false, 4, null), "PUSH_token_log");
            ActivityLogData activityLogDataJAM6dcNA4 = jAM6dcNA(C6.AAnYcst.sMxPLer(aAnYcstRtsRj, "PUSH_push_log", null, false, 4, null), "PUSH_push_log");
            ArrayList arrayList = new ArrayList();
            uYRSwDm(arrayList, activityLogDataJAM6dcNA.getList());
            yxejkub(arrayList, activityLogDataJAM6dcNA2.getList());
            uTIfLNK0(arrayList, activityLogDataJAM6dcNA3.getList());
            uTIfLNK0(arrayList, activityLogDataJAM6dcNA4.getList());
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new MY3jR());
            }
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ActivityLogItem activityLogItem = (ActivityLogItem) next;
                str = str + "[" + rJCQt16(activityLogItem.getDate()) + "] " + activityLogItem.getValue() + " \n";
            }
            return str;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return str;
        }
    }
}
