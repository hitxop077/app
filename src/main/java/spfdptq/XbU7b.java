package spfdptq;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.GraphRequest;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import dwu4u.RkdvoZ;
import hby71.Bv3FS;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Map aXYSYCVY = new ConcurrentHashMap();
    public static final List eLbhX59K = CollectionsKt.listOf((Object[]) new String[]{StateTabSnapshotBuilder.GROUP_OTHER, "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});
    public static final List zDWsfFRp = CollectionsKt.listOf((Object[]) new String[]{"none", "address", "health"});

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
        public static final MY3jR rjljd6i = new MY3jR(null);
        public String aXYSYCVY;
        public spfdptq.AAnYcst dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public float[] ivfTYNl;
        public Runnable oZ7qYn;
        public File osx7Pl0E;
        public int zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static final void dUI84(List slaves, File file) {
                Intrinsics.checkNotNullParameter(slaves, "$slaves");
                Intrinsics.checkNotNullParameter(file, "file");
                final spfdptq.AAnYcst aAnYcstEszJ2B0a = spfdptq.AAnYcst.uTIfLNK0.eszJ2B0a(file);
                if (aAnYcstEszJ2B0a != null) {
                    Iterator it2 = slaves.iterator();
                    while (it2.hasNext()) {
                        final AAnYcst aAnYcst = (AAnYcst) it2.next();
                        AAnYcst.rjljd6i.ivfTYNl(aAnYcst.ivfTYNl(), aAnYcst.dUI84() + '_' + aAnYcst.oZ7qYn() + "_rule", new Bv3FS.MY3jR() { // from class: spfdptq.GU39Hcg
                            @Override // hby71.Bv3FS.MY3jR
                            public final void eszJ2B0a(File file2) {
                                XbU7b.AAnYcst.MY3jR.oZ7qYn(aAnYcst, aAnYcstEszJ2B0a, file2);
                            }
                        });
                    }
                }
            }

            public static final void oZ7qYn(AAnYcst slave, spfdptq.AAnYcst aAnYcst, File file) {
                Intrinsics.checkNotNullParameter(slave, "$slave");
                Intrinsics.checkNotNullParameter(file, "file");
                slave.rjljd6i(aAnYcst);
                slave.qLLw0g(file);
                Runnable runnable = slave.oZ7qYn;
                if (runnable == null) {
                    return;
                }
                runnable.run();
            }

            public final AAnYcst eLbhX59K(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String useCase = jSONObject.getString("use_case");
                    String assetUri = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i10 = jSONObject.getInt("version_id");
                    float[] fArrZDWsfFRp = XbU7b.zDWsfFRp(XbU7b.eszJ2B0a, jSONObject.getJSONArray("thresholds"));
                    Intrinsics.checkNotNullExpressionValue(useCase, "useCase");
                    Intrinsics.checkNotNullExpressionValue(assetUri, "assetUri");
                    return new AAnYcst(useCase, assetUri, strOptString, i10, fArrZDWsfFRp);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void ivfTYNl(String str, String str2, Bv3FS.MY3jR mY3jR) {
                File file = new File(JQAVH.eszJ2B0a(), str2);
                if (str == null || file.exists()) {
                    mY3jR.eszJ2B0a(file);
                } else {
                    new Bv3FS(str, file, mY3jR).execute(new String[0]);
                }
            }

            public final void osx7Pl0E(AAnYcst master, final List slaves) {
                Intrinsics.checkNotNullParameter(master, "master");
                Intrinsics.checkNotNullParameter(slaves, "slaves");
                zDWsfFRp(master.dUI84(), master.oZ7qYn());
                ivfTYNl(master.aXYSYCVY(), master.dUI84() + '_' + master.oZ7qYn(), new Bv3FS.MY3jR() { // from class: spfdptq.W7Cnq5
                    @Override // hby71.Bv3FS.MY3jR
                    public final void eszJ2B0a(File file) {
                        XbU7b.AAnYcst.MY3jR.dUI84(slaves, file);
                    }
                });
            }

            public final void zDWsfFRp(String str, int i10) {
                File[] fileArrListFiles;
                File fileEszJ2B0a = JQAVH.eszJ2B0a();
                if (fileEszJ2B0a == null || (fileArrListFiles = fileEszJ2B0a.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                String str2 = str + '_' + i10;
                int length = fileArrListFiles.length;
                int i11 = 0;
                while (i11 < length) {
                    File file = fileArrListFiles[i11];
                    i11++;
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    if (StringsKt.startsWith$default(name, str, false, 2, (Object) null) && !StringsKt.startsWith$default(name, str2, false, 2, (Object) null)) {
                        file.delete();
                    }
                }
            }

            public MY3jR() {
            }
        }

        public AAnYcst(String useCase, String assetUri, String str, int i10, float[] fArr) {
            Intrinsics.checkNotNullParameter(useCase, "useCase");
            Intrinsics.checkNotNullParameter(assetUri, "assetUri");
            this.eszJ2B0a = useCase;
            this.aXYSYCVY = assetUri;
            this.eLbhX59K = str;
            this.zDWsfFRp = i10;
            this.ivfTYNl = fArr;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String dUI84() {
            return this.eszJ2B0a;
        }

        public final spfdptq.AAnYcst eLbhX59K() {
            return this.dUI84;
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final int oZ7qYn() {
            return this.zDWsfFRp;
        }

        public final float[] osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final void qLLw0g(File file) {
            this.osx7Pl0E = file;
        }

        public final void rjljd6i(spfdptq.AAnYcst aAnYcst) {
            this.dUI84 = aAnYcst;
        }

        public final File zDWsfFRp() {
            return this.osx7Pl0E;
        }

        public final AAnYcst zPJpxWz(Runnable runnable) {
            this.oZ7qYn = runnable;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum MY3jR {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* JADX INFO: renamed from: spfdptq.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C2249MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MY3jR.valuesCustom().length];
                iArr[MY3jR.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                iArr[MY3jR.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }

        public final String toKey() {
            int i10 = C2249MY3jR.eszJ2B0a[ordinal()];
            if (i10 == 1) {
                return "integrity_detect";
            }
            if (i10 == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final String toUseCase() {
            int i10 = C2249MY3jR.eszJ2B0a[ordinal()];
            if (i10 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i10 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.valuesCustom().length];
            iArr[MY3jR.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            iArr[MY3jR.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            eszJ2B0a = iArr;
        }
    }

    public static final void dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j10 = sharedPreferences.getLong("model_request_timestamp", 0L);
            dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
            if (!dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.ModelRequest) || jSONObject.length() == 0 || !eszJ2B0a.uYRSwDm(j10)) {
                jSONObject = eszJ2B0a.qLLw0g();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            XbU7b xbU7b = eszJ2B0a;
            xbU7b.ivfTYNl(jSONObject);
            xbU7b.oZ7qYn();
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final void osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            RkdvoZ.e13FQ6(new Runnable() { // from class: spfdptq.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.dUI84();
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final File q1ORKN(MY3jR task) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            AAnYcst aAnYcst = (AAnYcst) aXYSYCVY.get(task.toUseCase());
            if (aAnYcst == null) {
                return null;
            }
            return aAnYcst.zDWsfFRp();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final String[] rJCQt16(MY3jR task, float[][] denses, String[] texts) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(denses, "denses");
            Intrinsics.checkNotNullParameter(texts, "texts");
            AAnYcst aAnYcst = (AAnYcst) aXYSYCVY.get(task.toUseCase());
            spfdptq.AAnYcst aAnYcstELbhX59K = aAnYcst == null ? null : aAnYcst.eLbhX59K();
            if (aAnYcstELbhX59K == null) {
                return null;
            }
            float[] fArrOsx7Pl0E = aAnYcst.osx7Pl0E();
            int length = texts.length;
            int length2 = denses[0].length;
            spfdptq.MY3jR mY3jR = new spfdptq.MY3jR(new int[]{length, length2});
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    System.arraycopy(denses[i10], 0, mY3jR.eszJ2B0a(), i10 * length2, length2);
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            spfdptq.MY3jR mY3jRAXYSYCVY = aAnYcstELbhX59K.aXYSYCVY(mY3jR, texts, task.toKey());
            if (mY3jRAXYSYCVY != null && fArrOsx7Pl0E != null && mY3jRAXYSYCVY.eszJ2B0a().length != 0 && fArrOsx7Pl0E.length != 0) {
                int i12 = RFQ3AA8.eszJ2B0a[task.ordinal()];
                if (i12 == 1) {
                    return eszJ2B0a.rtsRj(mY3jRAXYSYCVY, fArrOsx7Pl0E);
                }
                if (i12 == 2) {
                    return eszJ2B0a.jAM6dcNA(mY3jRAXYSYCVY, fArrOsx7Pl0E);
                }
                throw new NoWhenBranchMatchedException();
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final void rjljd6i() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            mhwsu0.N1vNRFSd.aXYSYCVY();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final /* synthetic */ float[] zDWsfFRp(XbU7b xbU7b, JSONArray jSONArray) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            return xbU7b.yxejkub(jSONArray);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final void zPJpxWz() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            ufqbs2.AAnYcst.eszJ2B0a();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public final void ivfTYNl(JSONObject jSONObject) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    AAnYcst aAnYcstELbhX59K = AAnYcst.rjljd6i.eLbhX59K(jSONObject.getJSONObject(itKeys.next()));
                    if (aAnYcstELbhX59K != null) {
                        aXYSYCVY.put(aAnYcstELbhX59K.dUI84(), aAnYcstELbhX59K);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final String[] jAM6dcNA(spfdptq.MY3jR mY3jR, float[] fArr) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            int iAXYSYCVY = mY3jR.aXYSYCVY(0);
            int iAXYSYCVY2 = mY3jR.aXYSYCVY(1);
            float[] fArrEszJ2B0a = mY3jR.eszJ2B0a();
            if (iAXYSYCVY2 != fArr.length) {
                return null;
            }
            IntRange intRangeUntil = RangesKt.until(0, iAXYSYCVY);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                Object obj = "none";
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrEszJ2B0a[(iNextInt * iAXYSYCVY2) + i11] >= fArr[i10]) {
                        obj = zDWsfFRp.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final JSONObject mTWLV(JSONObject jSONObject) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                if (length > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                        jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                        jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                        jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                        if (jSONObject3.has("rules_uri")) {
                            jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                        }
                        jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                        if (i11 >= length) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strAXYSYCVY = null;
            int iMax = 0;
            for (Map.Entry entry : aXYSYCVY.entrySet()) {
                String str = (String) entry.getKey();
                AAnYcst aAnYcst = (AAnYcst) entry.getValue();
                if (Intrinsics.areEqual(str, MY3jR.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    String strAXYSYCVY2 = aAnYcst.aXYSYCVY();
                    int iMax2 = Math.max(iMax, aAnYcst.oZ7qYn());
                    dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
                    if (dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.SuggestedEvents) && uTIfLNK0()) {
                        arrayList.add(aAnYcst.zPJpxWz(new Runnable() { // from class: spfdptq.LNd998w
                            @Override // java.lang.Runnable
                            public final void run() {
                                XbU7b.rjljd6i();
                            }
                        }));
                    }
                    strAXYSYCVY = strAXYSYCVY2;
                    iMax = iMax2;
                }
                if (Intrinsics.areEqual(str, MY3jR.MTML_INTEGRITY_DETECT.toUseCase())) {
                    strAXYSYCVY = aAnYcst.aXYSYCVY();
                    iMax = Math.max(iMax, aAnYcst.oZ7qYn());
                    dwu4u.LNd998w lNd998w2 = dwu4u.LNd998w.eszJ2B0a;
                    if (dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.IntelligentIntegrity)) {
                        arrayList.add(aAnYcst.zPJpxWz(new Runnable() { // from class: spfdptq.N1vNRFSd
                            @Override // java.lang.Runnable
                            public final void run() {
                                XbU7b.zPJpxWz();
                            }
                        }));
                    }
                }
            }
            if (strAXYSYCVY == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            AAnYcst.rjljd6i.osx7Pl0E(new AAnYcst("MTML", strAXYSYCVY, null, iMax, null), arrayList);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final JSONObject qLLw0g() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            GraphRequest graphRequestC1pvtY = GraphRequest.uYRSwDm.c1pvtY(null, "app/model_asset", null);
            graphRequestC1pvtY.egsKh(bundle);
            JSONObject jSONObjectELbhX59K = graphRequestC1pvtY.qLLw0g().eLbhX59K();
            if (jSONObjectELbhX59K == null) {
                return null;
            }
            return mTWLV(jSONObjectELbhX59K);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final String[] rtsRj(spfdptq.MY3jR mY3jR, float[] fArr) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            int iAXYSYCVY = mY3jR.aXYSYCVY(0);
            int iAXYSYCVY2 = mY3jR.aXYSYCVY(1);
            float[] fArrEszJ2B0a = mY3jR.eszJ2B0a();
            if (iAXYSYCVY2 != fArr.length) {
                return null;
            }
            IntRange intRangeUntil = RangesKt.until(0, iAXYSYCVY);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                Object obj = StateTabSnapshotBuilder.GROUP_OTHER;
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrEszJ2B0a[(iNextInt * iAXYSYCVY2) + i11] >= fArr[i10]) {
                        obj = eLbhX59K.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean uTIfLNK0() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Locale localeMyMyVU = RkdvoZ.myMyVU();
            if (localeMyMyVU == null) {
                return true;
            }
            String language = localeMyMyVU.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "locale.language");
            return StringsKt.contains$default((CharSequence) language, (CharSequence) "en", false, 2, (Object) null);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean uYRSwDm(long j10) {
        if (btgy23u.MY3jR.zDWsfFRp(this) || j10 == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - j10 < 259200000;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final float[] yxejkub(JSONArray jSONArray) {
        if (btgy23u.MY3jR.zDWsfFRp(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    try {
                        String string = jSONArray.getString(i10);
                        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                        fArr[i10] = Float.parseFloat(string);
                    } catch (JSONException unused) {
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return fArr;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }
}
