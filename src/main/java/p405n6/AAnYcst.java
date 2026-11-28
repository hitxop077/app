package p405n6;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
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
public final class AAnYcst {
    public C1573AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: n6.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1573AAnYcst extends RFQ3AA8 {
        public final ArrayList aXYSYCVY = new ArrayList();
        public volatile RFQ3AA8[] eLbhX59K = new RFQ3AA8[0];

        @Override // n6.AAnYcst.RFQ3AA8
        public void aXYSYCVY(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.aXYSYCVY(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void eLbhX59K(Throwable th2) {
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.eLbhX59K(th2);
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void eszJ2B0a(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.eszJ2B0a(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void oZ7qYn(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.oZ7qYn(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void qLLw0g(int i10, String str, String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            throw new AssertionError();
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void uTIfLNK0(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.uTIfLNK0(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void uYRSwDm(Throwable th2, String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.uYRSwDm(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        public final void yxejkub(RFQ3AA8 tree) {
            Intrinsics.checkNotNullParameter(tree, "tree");
            if (tree == this) {
                throw new IllegalArgumentException("Cannot plant Timber into itself.");
            }
            synchronized (this.aXYSYCVY) {
                this.aXYSYCVY.add(tree);
                this.eLbhX59K = (RFQ3AA8[]) this.aXYSYCVY.toArray(new RFQ3AA8[0]);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // n6.AAnYcst.RFQ3AA8
        public void zDWsfFRp(Throwable th2, String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (RFQ3AA8 rfq3aa8 : this.eLbhX59K) {
                rfq3aa8.zDWsfFRp(th2, str, Arrays.copyOf(args, args.length));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static class MY3jR extends RFQ3AA8 {
        public final p496q6.MY3jR aXYSYCVY;
        public final List eLbhX59K = CollectionsKt.listOf((Object[]) new String[]{AAnYcst.class.getName(), C1573AAnYcst.class.getName(), RFQ3AA8.class.getName(), MY3jR.class.getName()});
        public static final C1574MY3jR zDWsfFRp = new C1574MY3jR(null);
        public static final Pattern ivfTYNl = Pattern.compile("(\\$\\d+)+$");

        /* JADX INFO: renamed from: n6.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1574MY3jR {
            public /* synthetic */ C1574MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C1574MY3jR() {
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
            if (i10 >= 6) {
                if (th2 != null) {
                    try {
                        p496q6.MY3jR mY3jR = this.aXYSYCVY;
                        if (mY3jR != null) {
                            mY3jR.onError(new Throwable("[" + str + "] " + message, th2));
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    try {
                        p496q6.MY3jR mY3jR2 = this.aXYSYCVY;
                        if (mY3jR2 != null) {
                            mY3jR2.onError(new Throwable("[" + str + "] " + message));
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } catch (Exception unused2) {
                        Unit unit4 = Unit.INSTANCE;
                    }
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

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public final ThreadLocal eszJ2B0a = new ThreadLocal();

        public void aXYSYCVY(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(6, null, str, Arrays.copyOf(args, args.length));
        }

        public /* synthetic */ String dUI84() {
            String str = (String) this.eszJ2B0a.get();
            if (str != null) {
                this.eszJ2B0a.remove();
            }
            return str;
        }

        public void eLbhX59K(Throwable th2) {
            q1ORKN(6, th2, null, new Object[0]);
        }

        public void eszJ2B0a(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(3, null, str, Arrays.copyOf(args, args.length));
        }

        public String ivfTYNl(String message, Object[] args) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(args, "args");
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public void oZ7qYn(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(4, null, str, Arrays.copyOf(args, args.length));
        }

        public final String osx7Pl0E(Throwable th2) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void q1ORKN(int i10, Throwable th2, String str, Object... objArr) {
            String strDUI84 = dUI84();
            if (zPJpxWz(strDUI84, i10)) {
                if (str != null && str.length() != 0) {
                    if (!(objArr.length == 0)) {
                        str = ivfTYNl(str, objArr);
                    }
                    if (th2 != null) {
                        str = str + "\n" + osx7Pl0E(th2);
                    }
                } else if (th2 == null) {
                    return;
                } else {
                    str = osx7Pl0E(th2);
                }
                qLLw0g(i10, strDUI84, str, th2);
            }
        }

        public abstract void qLLw0g(int i10, String str, String str2, Throwable th2);

        public boolean rjljd6i(int i10) {
            return true;
        }

        public void uTIfLNK0(String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(5, null, str, Arrays.copyOf(args, args.length));
        }

        public void uYRSwDm(Throwable th2, String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(5, th2, str, Arrays.copyOf(args, args.length));
        }

        public void zDWsfFRp(Throwable th2, String str, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            q1ORKN(6, th2, str, Arrays.copyOf(args, args.length));
        }

        public boolean zPJpxWz(String str, int i10) {
            return rjljd6i(i10);
        }
    }

    public AAnYcst() {
        aXYSYCVY(new C1573AAnYcst());
    }

    public final void aXYSYCVY(C1573AAnYcst c1573AAnYcst) {
        Intrinsics.checkNotNullParameter(c1573AAnYcst, "<set-?>");
        this.eszJ2B0a = c1573AAnYcst;
    }

    public final C1573AAnYcst eszJ2B0a() {
        C1573AAnYcst c1573AAnYcst = this.eszJ2B0a;
        if (c1573AAnYcst != null) {
            return c1573AAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("forest");
        return null;
    }
}
