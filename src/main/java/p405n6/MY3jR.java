package p405n6;

import android.util.Log;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends AAnYcst.RFQ3AA8 {
    public final p496q6.MY3jR aXYSYCVY;
    public final List eLbhX59K = CollectionsKt.listOf((Object[]) new String[]{AAnYcst.class.getName(), AAnYcst.class.getName(), AAnYcst.RFQ3AA8.class.getName(), MY3jR.class.getName()});
    public static final C1575MY3jR zDWsfFRp = new C1575MY3jR(null);
    public static final Pattern ivfTYNl = Pattern.compile("(\\$\\d+)+$");

    /* JADX INFO: renamed from: n6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1575MY3jR {
        public /* synthetic */ C1575MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1575MY3jR() {
        }
    }

    public MY3jR(p496q6.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    @Override // n6.AAnYcst.RFQ3AA8
    public String dUI84() {
        String strDUI84 = super.dUI84();
        if (strDUI84 != null) {
            return strDUI84;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!this.eLbhX59K.contains(stackTraceElement.getClassName())) {
                return yxejkub(stackTraceElement);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // n6.AAnYcst.RFQ3AA8
    public void qLLw0g(int i10, String str, String message, Throwable th2) {
        int iMin;
        Intrinsics.checkNotNullParameter(message, "message");
        if (i10 < 6) {
            return;
        }
        if (th2 != null) {
            try {
                p496q6.MY3jR mY3jR = this.aXYSYCVY;
                if (mY3jR != null) {
                    mY3jR.onError(new Throwable("[" + str + "] " + message, th2));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e10) {
                String message2 = e10.getMessage();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ErrorReportCallback.onError() threw — suppressing to avoid recursion: ");
                sb2.append(message2);
            }
        } else {
            try {
                p496q6.MY3jR mY3jR2 = this.aXYSYCVY;
                if (mY3jR2 != null) {
                    mY3jR2.onError(new Throwable("[" + str + "] " + message));
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Exception e11) {
                String message3 = e11.getMessage();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ErrorReportCallback.onError() threw — suppressing to avoid recursion: ");
                sb3.append(message3);
            }
        }
        if (message.length() < 4000) {
            if (i10 == 7) {
                return;
            }
            Log.println(i10, str, message);
            return;
        }
        int length = message.length();
        int i11 = 0;
        while (i11 < length) {
            String str2 = message;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, '\n', i11, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf$default, i11 + 4000);
                String strSubstring = str2.substring(i11, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (i10 != 7) {
                    Log.println(i10, str, strSubstring);
                }
                if (iMin >= iIndexOf$default) {
                    break;
                } else {
                    i11 = iMin;
                }
            }
            i11 = iMin + 1;
            message = str2;
        }
    }

    public String yxejkub(StackTraceElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        String className = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null);
        Matcher matcher = ivfTYNl.matcher(strSubstringAfterLast$default);
        if (matcher.find()) {
            strSubstringAfterLast$default = matcher.replaceAll("");
        }
        strSubstringAfterLast$default.length();
        return strSubstringAfterLast$default;
    }
}
