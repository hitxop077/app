package y4gxcc7c;

import com.facebook.GraphRequest;
import dwu4u.RkdvoZ;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p012a8.QSF.unxpZGuGQEiNMG;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public static final String dUI84(Thread thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            StackTraceElement stackTraceElement = stackTrace[i10];
            i10++;
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }

    public static final String ivfTYNl(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        return th2.getCause() == null ? th2.toString() : String.valueOf(th2.getCause());
    }

    public static final JSONObject jAM6dcNA(String str, boolean z10) {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E != null && str != null) {
            try {
                return new JSONObject(RkdvoZ.pXVfQS(new FileInputStream(new File(fileOsx7Pl0E, str))));
            } catch (Exception unused) {
                if (z10) {
                    zDWsfFRp(str);
                }
            }
        }
        return null;
    }

    public static final File[] mTWLV() {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileOsx7Pl0E.listFiles(new FilenameFilter() { // from class: y4gxcc7c.GU39Hcg
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return Lx1jI.rJCQt16(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    public static final String oZ7qYn(Throwable th2) {
        Throwable th3 = null;
        if (th2 == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        while (th2 != null && th2 != th3) {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i10 = 0;
            while (i10 < length) {
                StackTraceElement stackTraceElement = stackTrace[i10];
                i10++;
                jSONArray.put(stackTraceElement.toString());
            }
            th3 = th2;
            th2 = th2.getCause();
        }
        return jSONArray.toString();
    }

    public static final File osx7Pl0E() {
        File file = new File(O5Z56VT6.q1ORKN().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final void oyaOvpOs(String str, String str2) {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileOsx7Pl0E, str));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static final File[] q1ORKN() {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileOsx7Pl0E.listFiles(new FilenameFilter() { // from class: y4gxcc7c.HicDZW
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return Lx1jI.uTIfLNK0(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    public static final boolean qLLw0g(Thread thread) {
        StackTraceElement[] stackTrace;
        if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
            for (StackTraceElement element : stackTrace) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (rjljd6i(element)) {
                    String className = element.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "element.className");
                    if (!StringsKt.startsWith$default(className, "com.facebook.appevents.codeless", false, 2, (Object) null)) {
                        String className2 = element.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className2, "element.className");
                        if (!StringsKt.startsWith$default(className2, "com.facebook.appevents.suggestedevents", false, 2, (Object) null)) {
                            return true;
                        }
                    }
                    String methodName = element.getMethodName();
                    Intrinsics.checkNotNullExpressionValue(methodName, "element.methodName");
                    if (StringsKt.startsWith$default(methodName, "onClick", false, 2, (Object) null)) {
                        continue;
                    } else {
                        String methodName2 = element.getMethodName();
                        Intrinsics.checkNotNullExpressionValue(methodName2, "element.methodName");
                        if (StringsKt.startsWith$default(methodName2, "onItemClick", false, 2, (Object) null)) {
                            continue;
                        } else {
                            String methodName3 = element.getMethodName();
                            Intrinsics.checkNotNullExpressionValue(methodName3, "element.methodName");
                            if (!StringsKt.startsWith$default(methodName3, "onTouch", false, 2, (Object) null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean rjljd6i(StackTraceElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        String className = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "element.className");
        if (StringsKt.startsWith$default(className, "com.facebook", false, 2, (Object) null)) {
            return true;
        }
        String className2 = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "element.className");
        return StringsKt.startsWith$default(className2, "com.meta", false, 2, (Object) null);
    }

    public static final void rtsRj(String str, JSONArray reports, GraphRequest.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        if (reports.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, reports.toString());
            JSONObject jSONObjectETQUrp = RkdvoZ.eTQUrp();
            if (jSONObjectETQUrp != null) {
                Iterator<String> itKeys = jSONObjectETQUrp.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectETQUrp.get(next));
                }
            }
            GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s/instruments", Arrays.copyOf(new Object[]{O5Z56VT6.uTIfLNK0()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
            rfq3aa8.eTQUrp(null, str2, jSONObject, aAnYcst).q1ORKN();
        } catch (JSONException unused) {
        }
    }

    public static final boolean uTIfLNK0(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).matches(name);
    }

    public static final File[] uYRSwDm() {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileOsx7Pl0E.listFiles(new FilenameFilter() { // from class: y4gxcc7c.JQAVH
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return Lx1jI.yxejkub(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    public static final boolean yxejkub(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).matches(name);
    }

    public static final boolean zDWsfFRp(String str) {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E == null || str == null) {
            return false;
        }
        return new File(fileOsx7Pl0E, str).delete();
    }

    public static final boolean zPJpxWz(Throwable th2) {
        if (th2 == null) {
            return false;
        }
        Throwable th3 = null;
        while (th2 != null && th2 != th3) {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i10 = 0;
            while (i10 < length) {
                StackTraceElement element = stackTrace[i10];
                i10++;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (rjljd6i(element)) {
                    return true;
                }
            }
            th3 = th2;
            th2 = th2.getCause();
        }
        return false;
    }

    public static final boolean rJCQt16(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(unxpZGuGQEiNMG.ceRFbmDttP, Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).matches(name);
    }
}
