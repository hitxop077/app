package Z9;

import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class BcXKTU {
    public static volatile Process zDWsfFRp;
    public static final Lazy eszJ2B0a = LazyKt.lazy(ITxD9.ihueSqAL);
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static volatile String eLbhX59K = "";
    public static final Lazy ivfTYNl = LazyKt.lazy(TeLT1.ihueSqAL);

    public static void aXYSYCVY() {
        if (aXYSYCVY.compareAndSet(false, true)) {
            try {
                List list = (List) ivfTYNl.getValue();
                final ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    aXYSYCVY.set(false);
                    return;
                }
                final List listEszJ2B0a = eszJ2B0a(Process.myPid(), arrayList);
                Thread thread = new Thread(new Runnable() { // from class: Z9.ROakya
                    @Override // java.lang.Runnable
                    public final void run() {
                        BcXKTU.osx7Pl0E(listEszJ2B0a, arrayList);
                    }
                }, "LogStream");
                thread.setDaemon(true);
                thread.setPriority(1);
                thread.start();
            } catch (Throwable unused) {
                aXYSYCVY.set(false);
            }
        }
    }

    public static void eLbhX59K(final Process process) {
        if (Build.VERSION.SDK_INT >= 26) {
            Thread thread = new Thread(new Runnable() { // from class: Z9.CPitRVD
                @Override // java.lang.Runnable
                public final void run() {
                    BcXKTU.ivfTYNl(process);
                }
            }, "LogStream-wd");
            thread.setDaemon(true);
            thread.setPriority(1);
            thread.start();
        }
    }

    public static List eszJ2B0a(int i10, ArrayList arrayList) {
        List listMutableListOf = CollectionsKt.mutableListOf("logcat", "-d", "-v", "threadtime", "--pid", String.valueOf(i10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            listMutableListOf.add(((String) obj) + ":V");
        }
        listMutableListOf.add("*:S");
        return listMutableListOf;
    }

    public static final void ivfTYNl(Process proc) {
        Intrinsics.checkNotNullParameter(proc, "$proc");
        try {
            try {
                if (proc.waitFor(5L, TimeUnit.SECONDS)) {
                    return;
                }
                proc.destroyForcibly();
                return;
            } catch (Throwable th2) {
                Result.Companion companion = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        } catch (Throwable unused) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(proc.destroyForcibly());
            return;
        }
        Result.Companion companion3 = Result.INSTANCE;
        Result.m429constructorimpl(ResultKt.createFailure(th2));
    }

    public static final void osx7Pl0E(List cmd, List tags) {
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(cmd, "$cmd");
        Intrinsics.checkNotNullParameter(tags, "$tags");
        try {
            try {
                zDWsfFRp(cmd, tags);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Process process = zDWsfFRp;
                    if (process != null) {
                        process.destroy();
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    Result.m429constructorimpl(unit2);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
            } catch (Throwable unused) {
                Result.Companion companion3 = Result.INSTANCE;
                Process process2 = zDWsfFRp;
                if (process2 != null) {
                    process2.destroy();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m429constructorimpl(unit);
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        zDWsfFRp = null;
    }

    public static void zDWsfFRp(List list, List list2) {
        try {
            Process processStart = new ProcessBuilder((List<String>) list).start();
            zDWsfFRp = processStart;
            Intrinsics.checkNotNull(processStart);
            eLbhX59K(processStart);
            InputStream inputStream = processStart.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            try {
                for (String str : TextStreamsKt.lineSequence(bufferedReader)) {
                    if (str.length() != 0 && !StringsKt.startsWith$default(str, "---------", false, 2, (Object) null)) {
                        if (!StringsKt.contains((CharSequence) str, (CharSequence) "permission denied", true) && !StringsKt.contains((CharSequence) str, (CharSequence) "eacces", true) && !StringsKt.contains((CharSequence) str, (CharSequence) "not allowed to read logs", true) && !StringsKt.contains((CharSequence) str, (CharSequence) "read_logs", true)) {
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf((String) it2.next()), false, 2, (Object) null)) {
                                        eLbhX59K = str;
                                        CloseableKt.closeFinally(bufferedReader, null);
                                        return;
                                    }
                                }
                            }
                        }
                        CloseableKt.closeFinally(bufferedReader, null);
                        return;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
