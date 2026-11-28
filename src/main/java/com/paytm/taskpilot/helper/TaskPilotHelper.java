package com.paytm.taskpilot.helper;

import Ac.HicDZW;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.N1vNRFSd;
import androidx.work.QLaNltKD;
import androidx.work.YcaGN;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.taskpilot.helper.TaskPilotHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p136ed.XbU7b;
import p161f7.AAnYcst;
import p191g7.TaskConfig;
import p222h7.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class TaskPilotHelper {
    public static final TaskPilotHelper eszJ2B0a = new TaskPilotHelper();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: g7.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskPilotHelper.yxejkub();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: g7.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskPilotHelper.oyaOvpOs();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[f7.MY3jR.AAnYcst.values().length];
            try {
                iArr[f7.MY3jR.AAnYcst.ONETIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f7.MY3jR.AAnYcst.PERIODIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Map oyaOvpOs() {
        Map mapMTWLV = eszJ2B0a.mTWLV();
        return mapMTWLV == null ? AAnYcst.eszJ2B0a() : mapMTWLV;
    }

    public static final Map yxejkub() {
        RFQ3AA8 rfq3aa8AXYSYCVY = p222h7.MY3jR.eszJ2B0a.aXYSYCVY();
        if (rfq3aa8AXYSYCVY != null) {
            return rfq3aa8AXYSYCVY.eszJ2B0a();
        }
        return null;
    }

    public final Map dUI84() {
        return (Map) aXYSYCVY.getValue();
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p406n7.RFQ3AA8.eszJ2B0a.eszJ2B0a(context).rjljd6i();
    }

    public final UUID ivfTYNl(Context context, String jobUniqueName) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobUniqueName, "jobUniqueName");
        try {
            Object obj = YcaGN.eszJ2B0a.eszJ2B0a(context).jAM6dcNA(jobUniqueName).get(150L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Iterator it2 = ((Iterable) obj).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((QLaNltKD) next).eLbhX59K() != QLaNltKD.RFQ3AA8.RUNNING);
            QLaNltKD qLaNltKD = (QLaNltKD) next;
            if (qLaNltKD != null) {
                return qLaNltKD.eszJ2B0a();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void jAM6dcNA(Context context, String uniqueWorkName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        List listQLLw0g = qLLw0g(context, uniqueWorkName);
        Objects.toString(listQLLw0g);
        if (listQLLw0g != null) {
            Iterator it2 = listQLLw0g.iterator();
            while (it2.hasNext()) {
                eszJ2B0a.rJCQt16(context, (UUID) it2.next());
            }
        }
    }

    public final Map mTWLV() {
        String string;
        Pair pair;
        RFQ3AA8 rfq3aa8AXYSYCVY = p222h7.MY3jR.eszJ2B0a.aXYSYCVY();
        if (rfq3aa8AXYSYCVY == null || (string = rfq3aa8AXYSYCVY.getString("TP_whitelist_config")) == null) {
            return null;
        }
        try {
            Map map = (Map) new Gson().fromJson(string, new TypeToken<Map<String, ? extends TaskConfig>>() { // from class: com.paytm.taskpilot.helper.TaskPilotHelper$parseWhitelistingConfig$1$parsedConfig$1
            }.getType());
            Objects.toString(map);
            Set<Map.Entry> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                p376m7.MY3jR mY3jREszJ2B0a = p376m7.MY3jR.Companion.eszJ2B0a((String) entry.getKey());
                if (mY3jREszJ2B0a == null || (pair = TuplesKt.to(mY3jREszJ2B0a, entry.getValue())) == null) {
                    Objects.toString(entry.getKey());
                    HicDZW.eLbhX59K("Invalid job unique name in config: " + entry.getKey());
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return MapsKt.toMap(arrayList);
        } catch (Exception unused) {
            HicDZW.eLbhX59K("Error in parsing whiteListConfig: " + string);
            return null;
        }
    }

    public final Long oZ7qYn(Context context, String jobUniqueName, Long l10, long j10) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobUniqueName, "jobUniqueName");
        C6.AAnYcst aAnYcstEszJ2B0a = p406n7.RFQ3AA8.eszJ2B0a.eszJ2B0a(context);
        UUID uuidIvfTYNl = ivfTYNl(context, jobUniqueName);
        if (uuidIvfTYNl != null && (string = uuidIvfTYNl.toString()) != null) {
            if (aAnYcstEszJ2B0a.dUI84(string, true)) {
                long jLongValue = Long.valueOf(aAnYcstEszJ2B0a.rtsRj(string, -1L, true)).longValue();
                Long lValueOf = jLongValue == -1 ? null : Long.valueOf(jLongValue);
                aAnYcstEszJ2B0a.nyeBEo(string, j10, true);
                if (lValueOf != null) {
                    return Long.valueOf(j10 - lValueOf.longValue());
                }
                return null;
            }
            aAnYcstEszJ2B0a.nyeBEo(string, j10, true);
            if (l10 != null) {
                return Long.valueOf(j10 - l10.longValue());
            }
        }
        return null;
    }

    public final Long osx7Pl0E(Context context, String jobUniqueName, Long l10, long j10) {
        p376m7.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobUniqueName, "jobUniqueName");
        p376m7.MY3jR[] mY3jRArrValues = p376m7.MY3jR.values();
        int length = mY3jRArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                mY3jR = null;
                break;
            }
            mY3jR = mY3jRArrValues[i10];
            if (Intrinsics.areEqual(mY3jR.getUniqueName(), jobUniqueName)) {
                break;
            }
            i10++;
        }
        if (mY3jR == null) {
            return null;
        }
        int i11 = MY3jR.eszJ2B0a[mY3jR.getWorkerType().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return oZ7qYn(context, jobUniqueName, l10, j10);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (l10 != null) {
            return Long.valueOf(j10 - l10.longValue());
        }
        return null;
    }

    public final String q1ORKN(String workerClassName) {
        Map mapDUI84;
        String str;
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        return (p222h7.MY3jR.eszJ2B0a.aXYSYCVY() == null || (mapDUI84 = dUI84()) == null || (str = (String) mapDUI84.getOrDefault(workerClassName, workerClassName)) == null) ? workerClassName : str;
    }

    public final List qLLw0g(Context context, String uniqueWorkerName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueWorkerName, "uniqueWorkerName");
        try {
            List list = (List) YcaGN.eszJ2B0a.eszJ2B0a(context).jAM6dcNA(uniqueWorkerName).get(150L, TimeUnit.MILLISECONDS);
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((QLaNltKD) it2.next()).eszJ2B0a());
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void rJCQt16(Context context, UUID workerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerId, "workerId");
        n7.RFQ3AA8.MY3jR mY3jR = p406n7.RFQ3AA8.eszJ2B0a;
        C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(context);
        String string = workerId.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (aAnYcstEszJ2B0a.dUI84(string, true)) {
            workerId.toString();
            C6.AAnYcst aAnYcstEszJ2B0a2 = mY3jR.eszJ2B0a(context);
            String string2 = workerId.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            aAnYcstEszJ2B0a2.oZ7qYn(string2, true);
        }
    }

    public final String rjljd6i(N1vNRFSd constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return (((("idle:" + constraints.zPJpxWz()) + ",battery:" + constraints.oZ7qYn()) + ",charge:" + constraints.rjljd6i()) + ",storage:" + constraints.qLLw0g()) + ",network:" + constraints.osx7Pl0E();
    }

    public final void rtsRj(Context context, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        List listZPJpxWz = zPJpxWz(context, tag);
        Objects.toString(listZPJpxWz);
        if (listZPJpxWz != null) {
            Iterator it2 = listZPJpxWz.iterator();
            while (it2.hasNext()) {
                eszJ2B0a.rJCQt16(context, (UUID) it2.next());
            }
        }
    }

    public final Map uTIfLNK0() {
        return (Map) eLbhX59K.getValue();
    }

    public final boolean uYRSwDm(String jobIdentifier) {
        Intrinsics.checkNotNullParameter(jobIdentifier, "jobIdentifier");
        List listZDWsfFRp = zDWsfFRp();
        return !listZDWsfFRp.isEmpty() && listZDWsfFRp.contains(jobIdentifier);
    }

    public final List zDWsfFRp() {
        try {
            String string = XbU7b.zDWsfFRp().getString("blackListedJobs", SFMiYa.SMS_CONSENT_LIST_V2);
            try {
                if (!TextUtils.isEmpty(string) && !Intrinsics.areEqual(string, "")) {
                    String[] strArr = (String[]) new Gson().fromJson(string, String[].class);
                    return Arrays.asList(Arrays.copyOf(strArr, strArr.length));
                }
                return new ArrayList(0);
            } catch (Exception unused) {
                return new ArrayList(0);
            }
        } catch (Exception unused2) {
            return new ArrayList(0);
        }
    }

    public final List zPJpxWz(Context context, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            List list = (List) YcaGN.eszJ2B0a.eszJ2B0a(context).mTWLV(tag).get(150L, TimeUnit.MILLISECONDS);
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((QLaNltKD) it2.next()).eszJ2B0a());
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
