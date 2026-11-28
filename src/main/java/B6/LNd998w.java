package B6;

import C6.GU39Hcg;
import C6.HicDZW;
import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements N1vNRFSd {
    public static boolean mTWLV;
    public static final HandlerThread uTIfLNK0;
    public static final HicDZW uYRSwDm;
    public static boolean yxejkub;
    public final String aXYSYCVY;
    public final Lazy dUI84;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public JSONObject ivfTYNl;
    public final Lazy oZ7qYn;
    public final Object osx7Pl0E;
    public final Lazy rjljd6i;
    public boolean zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final int qLLw0g = 8;
    public static final String q1ORKN = "CJRPreferenceManager";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            LNd998w.yxejkub = false;
            Message messageObtain = Message.obtain(LNd998w.uYRSwDm);
            messageObtain.what = 3;
            LNd998w.uYRSwDm.sendMessageAtFrontOfQueue(messageObtain);
        }

        public MY3jR() {
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("PaytmSharedPrefHandler");
        uTIfLNK0 = handlerThread;
        yxejkub = true;
        mTWLV = true;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        uYRSwDm = new HicDZW(looper);
    }

    public LNd998w(Context context, String prefName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefName, "prefName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = prefName;
        this.zDWsfFRp = true;
        this.ivfTYNl = new JSONObject();
        this.osx7Pl0E = new Object();
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: B6.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.qLLw0g(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: B6.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.eImdmIyv(this.njNibPNp);
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: B6.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.mK94T(this.njNibPNp);
            }
        });
        ceTXybVl();
    }

    public static final LNd998w eImdmIyv(LNd998w lNd998w) {
        N1vNRFSd n1vNRFSdN84TFkA9 = C6.AAnYcst.aXYSYCVY.osx7Pl0E(lNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.HOME).n84TFkA9();
        Intrinsics.checkNotNull(n1vNRFSdN84TFkA9, "null cannot be cast to non-null type com.paytm.preference.CJRPreferenceManager");
        return (LNd998w) n1vNRFSdN84TFkA9;
    }

    public static /* synthetic */ void f4bPf(LNd998w lNd998w, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        lNd998w.d3penA(j10);
    }

    public static final LNd998w mK94T(LNd998w lNd998w) {
        N1vNRFSd n1vNRFSdN84TFkA9 = C6.AAnYcst.aXYSYCVY.dUI84(lNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).n84TFkA9();
        Intrinsics.checkNotNull(n1vNRFSdN84TFkA9, "null cannot be cast to non-null type com.paytm.preference.CJRPreferenceManager");
        return (LNd998w) n1vNRFSdN84TFkA9;
    }

    public static final String qLLw0g(LNd998w lNd998w) {
        String parent;
        File filesDir = lNd998w.eszJ2B0a.getFilesDir();
        return ((filesDir == null || (parent = filesDir.getParent()) == null) ? null : parent.toString()) + "/shared_jsons/";
    }

    public final void aNB31q(String str, String str2) throws IOException {
        String strIvfTYNl;
        if (str == null || (strIvfTYNl = C6.N1vNRFSd.eszJ2B0a.ivfTYNl(str)) == null) {
            return;
        }
        ydGaB1bU(strIvfTYNl, str2);
    }

    @Override // B6.N1vNRFSd
    public void aXYSYCVY(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        n84TFkA9(key, z10).yxejkub(key);
    }

    public final String bsO5Vo() {
        return (String) this.dUI84.getValue();
    }

    public final void c1pvtY(String str, String str2, String str3, String str4, NumberFormatException numberFormatException) {
        Ac.HicDZW.eLbhX59K("prefName: " + str);
        Ac.HicDZW.eLbhX59K("key: " + str2);
        Ac.HicDZW.eLbhX59K("value: " + str3);
        Ac.HicDZW.eLbhX59K("defaultValue: " + str4);
        Ac.HicDZW.zDWsfFRp(numberFormatException);
    }

    public final void ceTXybVl() {
        synchronized (this.osx7Pl0E) {
            try {
                HicDZW hicDZW = uYRSwDm;
                Message messageObtain = Message.obtain(hicDZW);
                messageObtain.what = 1;
                messageObtain.obj = this;
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    hicDZW.sendMessageAtFrontOfQueue(messageObtain);
                } else {
                    hicDZW.sendMessage(messageObtain);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d3penA(long j10) {
        synchronized (this.osx7Pl0E) {
            try {
                if (!this.eLbhX59K) {
                    this.eLbhX59K = true;
                    HicDZW hicDZW = uYRSwDm;
                    Message messageObtain = Message.obtain(hicDZW);
                    messageObtain.what = 2;
                    messageObtain.obj = this;
                    hicDZW.sendMessageDelayed(messageObtain, j10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // B6.N1vNRFSd
    public Object dUI84(String key, Object obj, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return n84TFkA9(key, z10).mTWLV(key, obj);
    }

    @Override // B6.N1vNRFSd
    public Set eLbhX59K(String key, Set set, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return n84TFkA9(key, z10).sMxPLer(key, set);
    }

    public final void eTQUrp(long j10, String str) {
        if (j10 > 300) {
            Ac.HicDZW.eLbhX59K("prefName: " + this.aXYSYCVY);
            Ac.HicDZW.eLbhX59K("threadName: " + Thread.currentThread().getName());
            Ac.HicDZW.zDWsfFRp(new IllegalStateException(str + ": " + j10 + " ms"));
        }
    }

    public final void egsKh() {
        Ac.HicDZW.eLbhX59K("prefName: " + this.aXYSYCVY);
        Ac.HicDZW.eLbhX59K("threadName: " + Thread.currentThread().getName());
        Ac.HicDZW.zDWsfFRp(new IllegalStateException("prefName: " + this.aXYSYCVY + " | waitForReady() timed out after 4000ms; self-healing"));
        this.zDWsfFRp = false;
        this.osx7Pl0E.notifyAll();
        ceTXybVl();
    }

    @Override // B6.N1vNRFSd
    public void eszJ2B0a() {
        synchronized (this.osx7Pl0E) {
            myMyVU();
            this.ivfTYNl = new JSONObject();
            f4bPf(this, 0L, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void fIz14cTt() throws IOException {
        if (!Intrinsics.areEqual(Looper.myLooper(), uYRSwDm.getLooper())) {
            throw new IllegalThreadStateException("WRITE_OPERATION: " + this.aXYSYCVY + " - Write-to-disk function should be called from internal background thread.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.osx7Pl0E) {
            if (!this.eLbhX59K || yxejkub) {
                return;
            }
            String string = this.ivfTYNl.toString();
            this.eLbhX59K = false;
            Unit unit = Unit.INSTANCE;
            aNB31q(string, this.aXYSYCVY + ".json");
            eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | Took more time in writeToDisk()");
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void fk0tr() throws Throwable {
        File file;
        boolean z10;
        boolean z11;
        if (!Intrinsics.areEqual(Looper.myLooper(), uYRSwDm.getLooper())) {
            throw new IllegalThreadStateException("READ_OPERATION: " + this.aXYSYCVY + " - Read-from-disk function should be called from internal background thread.");
        }
        if (this.zDWsfFRp) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectZ3luKc = null;
            boolean z12 = false;
            try {
                try {
                    try {
                        file = new File(bsO5Vo(), this.aXYSYCVY + ".json");
                        try {
                            z10 = true;
                            try {
                                if (file.exists() && file.canRead() && (jSONObjectZ3luKc = rtsRj(file)) != null) {
                                    z11 = true;
                                    z10 = false;
                                } else {
                                    jSONObjectZ3luKc = z3luKc();
                                    z11 = false;
                                }
                                synchronized (this.osx7Pl0E) {
                                    if (jSONObjectZ3luKc != null) {
                                        try {
                                            this.ivfTYNl = jSONObjectZ3luKc;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    this.zDWsfFRp = false;
                                    this.osx7Pl0E.notifyAll();
                                    eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | IsReadFromBackupFile: " + z10 + " | Took more time in readFromDisk()");
                                    Unit unit = Unit.INSTANCE;
                                }
                                z12 = z11;
                            } catch (Exception e10) {
                                e = e10;
                                Ac.HicDZW.zDWsfFRp(e);
                                synchronized (this.osx7Pl0E) {
                                    if (jSONObjectZ3luKc != null) {
                                        try {
                                            this.ivfTYNl = jSONObjectZ3luKc;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    this.zDWsfFRp = false;
                                    this.osx7Pl0E.notifyAll();
                                    eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | IsReadFromBackupFile: " + z10 + " | Took more time in readFromDisk()");
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            z10 = false;
                            Ac.HicDZW.zDWsfFRp(e);
                            synchronized (this.osx7Pl0E) {
                                if (jSONObjectZ3luKc != null) {
                                    this.ivfTYNl = jSONObjectZ3luKc;
                                }
                                this.zDWsfFRp = false;
                                this.osx7Pl0E.notifyAll();
                                eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | IsReadFromBackupFile: " + z10 + " | Took more time in readFromDisk()");
                                Unit unit3 = Unit.INSTANCE;
                            }
                            if (z12) {
                                return;
                            } else {
                                return;
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                        file = null;
                    }
                    if (z12 || file == null) {
                        return;
                    }
                    sgXstV(file);
                } catch (Throwable th4) {
                    th = th4;
                    synchronized (this.osx7Pl0E) {
                        if (0 != 0) {
                            try {
                                this.ivfTYNl = null;
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        this.zDWsfFRp = false;
                        this.osx7Pl0E.notifyAll();
                        eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | IsReadFromBackupFile: false | Took more time in readFromDisk()");
                        Unit unit4 = Unit.INSTANCE;
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                synchronized (this.osx7Pl0E) {
                    if (0 != 0) {
                        this.ivfTYNl = null;
                    }
                    this.zDWsfFRp = false;
                    this.osx7Pl0E.notifyAll();
                    eTQUrp(System.currentTimeMillis() - jCurrentTimeMillis, "prefName: " + this.aXYSYCVY + " | IsReadFromBackupFile: false | Took more time in readFromDisk()");
                    Unit unit5 = Unit.INSTANCE;
                }
                throw th;
            }
        }
    }

    public final void gA0EO(String str, Set set) {
        synchronized (this.osx7Pl0E) {
            myMyVU();
            this.ivfTYNl.put(str, new JSONArray((Collection) set));
            f4bPf(this, 0L, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // B6.N1vNRFSd
    public boolean ivfTYNl(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return n84TFkA9(key, z10).uTIfLNK0(key);
    }

    public final LNd998w jAM6dcNA() {
        return (LNd998w) this.oZ7qYn.getValue();
    }

    public final void jdF33N(String str, String str2) {
        synchronized (this.osx7Pl0E) {
            myMyVU();
            this.ivfTYNl.put(str, str2);
            f4bPf(this, 0L, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object mTWLV(String str, Object obj) {
        String string;
        Object objWtGiK9b;
        synchronized (this.osx7Pl0E) {
            myMyVU();
            if (this.ivfTYNl.has(str) && (string = this.ivfTYNl.getString(str)) != null && (objWtGiK9b = wtGiK9b(str, string, obj)) != null) {
                obj = objWtGiK9b;
            }
        }
        return obj;
    }

    public final void myMyVU() {
        boolean z10;
        synchronized (this.osx7Pl0E) {
            try {
                if (this.zDWsfFRp) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long jUptimeMillis2 = 0;
                    while (true) {
                        z10 = this.zDWsfFRp;
                        if (!z10 || jUptimeMillis2 >= 4000) {
                            break;
                        }
                        this.osx7Pl0E.wait(4000 - jUptimeMillis2);
                        jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    }
                    if (z10) {
                        egsKh();
                    }
                    eTQUrp(jUptimeMillis2, "prefName: " + this.aXYSYCVY + " | Took more time in waitForReady()");
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final LNd998w n84TFkA9(String str, boolean z10) {
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        if (gU39Hcg.osx7Pl0E().contains(str) && mTWLV) {
            return oyaOvpOs();
        }
        return (z10 || gU39Hcg.ivfTYNl().contains(str)) ? jAM6dcNA() : this;
    }

    public final void nyeBEo() {
        synchronized (this.osx7Pl0E) {
            try {
                if (this.eLbhX59K) {
                    HicDZW hicDZW = uYRSwDm;
                    Message messageObtain = Message.obtain(hicDZW);
                    messageObtain.what = 2;
                    messageObtain.obj = this;
                    hicDZW.sendMessage(messageObtain);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // B6.N1vNRFSd
    public void osx7Pl0E(String key, Set set, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        LNd998w lNd998wN84TFkA9 = n84TFkA9(key, z10);
        if (set == null) {
            aXYSYCVY(key, z10);
        } else {
            lNd998wN84TFkA9.gA0EO(key, set);
        }
    }

    public final LNd998w oyaOvpOs() {
        return (LNd998w) this.rjljd6i.getValue();
    }

    public final FileOutputStream rJCQt16(File file) {
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdir()) {
                file.toString();
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused2) {
                file.toString();
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x002b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:44), block:B:10:0x002b */
    public final JSONObject rtsRj(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream3 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    String strZDWsfFRp = C6.N1vNRFSd.eszJ2B0a.zDWsfFRp(new String(bArr, Charsets.UTF_8), this.aXYSYCVY);
                    if (strZDWsfFRp != null) {
                        JSONObject jSONObject = new JSONObject(strZDWsfFRp);
                        fileInputStream.close();
                        return jSONObject;
                    }
                } catch (Exception unused) {
                    file.getAbsolutePath();
                    if (fileInputStream != null) {
                    }
                    return null;
                }
            } catch (Exception unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
            fileInputStream.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream3 = fileInputStream2;
            if (fileInputStream3 != null) {
                fileInputStream3.close();
            }
            throw th;
        }
    }

    public final Set sMxPLer(String str, Set set) {
        JSONArray jSONArray;
        Set setUYRSwDm;
        synchronized (this.osx7Pl0E) {
            myMyVU();
            if (this.ivfTYNl.has(str) && (jSONArray = this.ivfTYNl.getJSONArray(str)) != null && (setUYRSwDm = uYRSwDm(jSONArray)) != null) {
                set = setUYRSwDm;
            }
        }
        return set;
    }

    public final void sgXstV(File file) {
        File file2 = new File(bsO5Vo(), this.aXYSYCVY + "_bak.json");
        try {
            FilesKt.copyTo$default(file, file2, !(file2.exists() ? file2.delete() : false), 0, 4, null);
        } catch (FileAlreadyExistsException e10) {
            Ac.HicDZW.eLbhX59K("Backup file already exists. source: " + file.getAbsolutePath() + " | target: " + file2.getAbsolutePath());
            Ac.HicDZW.zDWsfFRp(e10);
        } catch (Exception e11) {
            Ac.HicDZW.eLbhX59K("Backup file Could not be copied. source: " + file.getAbsolutePath() + " | target: " + file2.getAbsolutePath());
            Ac.HicDZW.zDWsfFRp(e11);
        }
    }

    public final boolean uTIfLNK0(String str) {
        boolean zHas;
        synchronized (this.osx7Pl0E) {
            myMyVU();
            zHas = this.ivfTYNl.has(str);
        }
        return zHas;
    }

    public final Set uYRSwDm(JSONArray jSONArray) throws JSONException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    public final Object wtGiK9b(String str, String str2, Object obj) {
        Object objValueOf;
        if (obj == null) {
            return str2;
        }
        try {
            if (obj instanceof Boolean) {
                objValueOf = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else if (obj instanceof String) {
                objValueOf = str2;
            } else if (obj instanceof Float) {
                objValueOf = Float.valueOf(Float.parseFloat(str2));
            } else if (obj instanceof Long) {
                objValueOf = Long.valueOf(Long.parseLong(str2));
            } else {
                if (!(obj instanceof Integer)) {
                    throw new RuntimeException(q1ORKN + " Cannot convert " + str2 + " to default value type.");
                }
                objValueOf = Integer.valueOf(Integer.parseInt(str2));
            }
            return objValueOf;
        } catch (NumberFormatException e10) {
            c1pvtY(this.aXYSYCVY, str, str2, obj.toString(), e10);
            zDWsfFRp(str, obj, false);
            return obj;
        }
    }

    public final void ydGaB1bU(String str, String str2) throws IOException {
        FileOutputStream fileOutputStreamRJCQt16 = null;
        try {
            File file = new File(bsO5Vo(), str2);
            file.getParentFile().mkdirs();
            fileOutputStreamRJCQt16 = rJCQt16(file);
            if (fileOutputStreamRJCQt16 != null) {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStreamRJCQt16.write(bytes);
            }
        } catch (Exception e10) {
            e10.getMessage();
        } finally {
            if (fileOutputStreamRJCQt16 != null) {
                fileOutputStreamRJCQt16.close();
            }
        }
    }

    public final void yxejkub(String str) {
        synchronized (this.osx7Pl0E) {
            myMyVU();
            this.ivfTYNl.remove(str);
            f4bPf(this, 0L, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final JSONObject z3luKc() {
        File file = new File(bsO5Vo(), this.aXYSYCVY + "_bak.json");
        if (file.exists() && file.canRead()) {
            return rtsRj(file);
        }
        return null;
    }

    @Override // B6.N1vNRFSd
    public void zDWsfFRp(String key, Object obj, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        LNd998w lNd998wN84TFkA9 = n84TFkA9(key, z10);
        if (obj == null) {
            aXYSYCVY(key, z10);
            return;
        }
        String string = obj.toString();
        if (StringsKt.equals(string, SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) {
            aXYSYCVY(key, z10);
        } else {
            lNd998wN84TFkA9.jdF33N(key, string);
        }
    }
}
