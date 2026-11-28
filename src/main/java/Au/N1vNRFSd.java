package Au;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import klo.yui.bnm.SEService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import p021ai.protectt.app.security.Fo9J;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd {
    public static final ExecutorService rjljd6i;
    public Fo9J aXYSYCVY;
    public final Runnable dUI84;
    public Lx1jI eLbhX59K;
    public final Context eszJ2B0a;
    public volatile boolean ivfTYNl;
    public final HicDZW oZ7qYn;
    public final Handler osx7Pl0E;
    public volatile boolean zDWsfFRp;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: Au.AAnYcst
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return N1vNRFSd.aXYSYCVY(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        rjljd6i = executorServiceNewSingleThreadExecutor;
    }

    public N1vNRFSd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.osx7Pl0E = new Handler(Looper.getMainLooper());
        this.dUI84 = new Runnable() { // from class: Au.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.rjljd6i(this.njNibPNp);
            }
        };
        this.oZ7qYn = new HicDZW(this);
    }

    public static final Thread aXYSYCVY(Runnable runnable) {
        Thread thread = new Thread(runnable, "SELinuxPolicyChecker");
        thread.setDaemon(true);
        return thread;
    }

    public static final void dUI84(Function1 function1, JQAVH result) {
        Intrinsics.checkNotNullParameter(result, "$result");
        function1.invoke(result);
    }

    public static JQAVH eszJ2B0a(String str) {
        String str2;
        boolean z10;
        try {
            if (StringsKt.isBlank(str)) {
                Boolean bool = Boolean.FALSE;
                try {
                    return new JQAVH(false, bool, bool, bool, bool, bool, bool, bool, str);
                } catch (Exception e10) {
                    e = e10;
                    str2 = str;
                }
            } else {
                str2 = str;
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<String> it2 = StringsKt.lineSequence(str2).iterator();
                    while (true) {
                        z10 = false;
                        if (!it2.hasNext()) {
                            break;
                        }
                        String next = it2.next();
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) next, '=', 0, false, 6, (Object) null);
                        if (iIndexOf$default > 0) {
                            String strSubstring = next.substring(0, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            String string = StringsKt.trim((CharSequence) strSubstring).toString();
                            String strSubstring2 = next.substring(iIndexOf$default + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            linkedHashMap.put(string, StringsKt.trim((CharSequence) strSubstring2).toString());
                        }
                    }
                    String str3 = (String) linkedHashMap.get("DOMAIN_VALID");
                    Boolean boolOZ7qYn = str3 != null ? oZ7qYn(str3) : null;
                    String str4 = (String) linkedHashMap.get("FILE_VALID");
                    Boolean boolOZ7qYn2 = str4 != null ? oZ7qYn(str4) : null;
                    String str5 = (String) linkedHashMap.get("M_DOMAIN_VALID");
                    Boolean boolOZ7qYn3 = str5 != null ? oZ7qYn(str5) : null;
                    String str6 = (String) linkedHashMap.get("M_FILE_VALID");
                    Boolean boolOZ7qYn4 = str6 != null ? oZ7qYn(str6) : null;
                    String str7 = (String) linkedHashMap.get("L_FILE_VALID");
                    Boolean boolOZ7qYn5 = str7 != null ? oZ7qYn(str7) : null;
                    String str8 = (String) linkedHashMap.get("X_FILE_VALID");
                    Boolean boolOZ7qYn6 = str8 != null ? oZ7qYn(str8) : null;
                    String str9 = (String) linkedHashMap.get("X_DATA_VALID");
                    Boolean boolOZ7qYn7 = str9 != null ? oZ7qYn(str9) : null;
                    boolean zAreEqual = Intrinsics.areEqual(linkedHashMap.get("CONTROLS_PASSED"), "1");
                    boolean zAreEqual2 = Intrinsics.areEqual(linkedHashMap.get("RESULTS_STABLE"), "1");
                    if (zAreEqual && zAreEqual2) {
                        Boolean bool2 = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolOZ7qYn, bool2) || Intrinsics.areEqual(boolOZ7qYn2, bool2) || Intrinsics.areEqual(boolOZ7qYn3, bool2) || Intrinsics.areEqual(boolOZ7qYn4, bool2) || Intrinsics.areEqual(boolOZ7qYn5, bool2) || Intrinsics.areEqual(boolOZ7qYn6, bool2) || Intrinsics.areEqual(boolOZ7qYn7, bool2)) {
                            z10 = true;
                        }
                    }
                    return new JQAVH(z10, boolOZ7qYn, boolOZ7qYn2, boolOZ7qYn3, boolOZ7qYn4, boolOZ7qYn5, boolOZ7qYn6, boolOZ7qYn7, str2);
                } catch (Exception e11) {
                    e = e11;
                }
            }
        } catch (Exception e12) {
            e = e12;
            str2 = str;
        }
        Exception exc = e;
        LogUtil.error$default(LogUtil.INSTANCE, "SELinuxPolicyChecker", "e:" + exc.getLocalizedMessage(), null, 4, null);
        Boolean bool3 = Boolean.FALSE;
        return new JQAVH(false, bool3, bool3, bool3, bool3, bool3, bool3, bool3, str2);
    }

    public static final void rjljd6i(N1vNRFSd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.zDWsfFRp) {
            return;
        }
        LogUtil.INSTANCE.getClass();
        Boolean bool = Boolean.FALSE;
        this$0.ivfTYNl(new JQAVH(false, bool, bool, bool, bool, bool, bool, bool, "TIMEOUT"));
        this$0.eLbhX59K();
    }

    public static final void zDWsfFRp(N1vNRFSd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.eszJ2B0a.bindService(new Intent(this$0.eszJ2B0a, (Class<?>) SEService.class), 1, rjljd6i, this$0.oZ7qYn)) {
                this$0.ivfTYNl = true;
                this$0.osx7Pl0E.postDelayed(this$0.dUI84, 15000L);
            } else {
                LogUtil.INSTANCE.getClass();
                Boolean bool = Boolean.FALSE;
                this$0.ivfTYNl(new JQAVH(false, bool, bool, bool, bool, bool, bool, bool, "BIND_FAILED"));
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.getLocalizedMessage();
            logUtil.getClass();
            Boolean bool2 = Boolean.FALSE;
            this$0.ivfTYNl(new JQAVH(false, bool2, bool2, bool2, bool2, bool2, bool2, bool2, "BIND_EXCEPTION"));
        }
    }

    public final void eLbhX59K() {
        this.osx7Pl0E.removeCallbacks(this.dUI84);
        if (this.ivfTYNl) {
            this.ivfTYNl = false;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.eszJ2B0a.unbindService(this.oZ7qYn);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.aXYSYCVY = null;
    }

    public final void ivfTYNl(final JQAVH jqavh) {
        if (this.zDWsfFRp) {
            return;
        }
        this.zDWsfFRp = true;
        final Lx1jI lx1jI = this.eLbhX59K;
        this.eLbhX59K = null;
        if (lx1jI != null) {
            this.osx7Pl0E.post(new Runnable() { // from class: Au.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.dUI84(lx1jI, jqavh);
                }
            });
        }
    }

    public final void osx7Pl0E(Lx1jI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.zDWsfFRp && this.eLbhX59K != null) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        this.zDWsfFRp = false;
        this.eLbhX59K = listener;
        this.osx7Pl0E.post(new Runnable() { // from class: Au.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.zDWsfFRp(this.njNibPNp);
            }
        });
    }

    public static Boolean oZ7qYn(String str) {
        if (Intrinsics.areEqual(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(str, gVZkz.bKYwalG)) {
            return Boolean.FALSE;
        }
        return null;
    }
}
