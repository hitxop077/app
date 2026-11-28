package com.paytmbank.commontools.utils;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/commontools/utils/PBLogs;", "", "<init>", "()V", "MAX_LOG_LENGTH", "", "i", "", Item.KEY_TAG, "", "msg", "e", "", "d", "v", "w", "longLogD", "longLogI", "longLogE", "log", "priority", "message", "getStackTraceString", "t", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBLogs {
    public static final PBLogs INSTANCE = new PBLogs();
    private static final int MAX_LOG_LENGTH = 3000;

    private PBLogs() {
    }

    private final void log(int priority, String tag, String message) {
        int iMin;
        if (message.length() < MAX_LOG_LENGTH) {
            if (priority == 7) {
                return;
            }
            Log.println(priority, tag, message);
            return;
        }
        int length = message.length();
        int i10 = 0;
        while (i10 < length) {
            String str = message;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '\n', i10, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            while (true) {
                iMin = (int) Math.min(iIndexOf$default, i10 + MAX_LOG_LENGTH);
                String strSubstring = str.substring(i10, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (priority != 7) {
                    Log.println(priority, tag, strSubstring);
                }
                if (iMin >= iIndexOf$default) {
                    break;
                } else {
                    i10 = iMin;
                }
            }
            i10 = iMin + 1;
            message = str;
        }
    }

    private final void longLogD(String tag, String msg) {
        if (msg != null) {
            int i10 = 0;
            while (i10 < msg.length()) {
                int i11 = i10 + MAX_LOG_LENGTH;
                if (i11 < msg.length()) {
                    PBLogs pBLogs = INSTANCE;
                    String strSubstring = msg.substring(i10, i11);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    pBLogs.d(tag, strSubstring);
                } else {
                    PBLogs pBLogs2 = INSTANCE;
                    String strSubstring2 = msg.substring(i10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    pBLogs2.d(tag, strSubstring2);
                }
                i10 = i11;
            }
        }
    }

    private final void longLogE(String tag, String msg) {
        if (msg == null || msg.length() <= MAX_LOG_LENGTH) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(msg.substring(0, MAX_LOG_LENGTH), "substring(...)");
        String strSubstring = msg.substring(MAX_LOG_LENGTH);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        longLogD(tag, strSubstring);
    }

    private final void longLogI(String tag, String msg) {
        if (msg == null || msg.length() <= MAX_LOG_LENGTH) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(msg.substring(0, MAX_LOG_LENGTH), "substring(...)");
        String strSubstring = msg.substring(MAX_LOG_LENGTH);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        longLogD(tag, strSubstring);
    }

    public final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final String getStackTraceString(Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        try {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            t10.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e10) {
            return "Issue in printing log: " + e10.getMessage();
        }
    }

    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void d(String tag, String msg, Throwable e10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void e(String tag, String msg, Throwable e10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void i(String tag, String msg, Throwable e10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void v(String tag, String msg, Throwable e10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void w(String tag, String msg, Throwable e10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
