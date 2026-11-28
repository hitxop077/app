package C3;

import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import com.paytm.android.pd.tomobile.HicDZW;
import java.util.function.IntPredicate;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {
    public static final boolean aXYSYCVY(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return str.codePoints().anyMatch(new IntPredicate() { // from class: C3.AAnYcst
            @Override // java.util.function.IntPredicate
            public final boolean test(int i10) {
                return RFQ3AA8.eLbhX59K(i10);
            }
        });
    }

    public static final Throwable dUI84(Throwable th2, Throwable... error) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int lastIndex = ArraysKt.getLastIndex(error);
        while (lastIndex >= 0) {
            int i10 = lastIndex - 1;
            Throwable th3 = error[lastIndex];
            Intrinsics.checkNotNull(stackTrace);
            StackTraceElement[] stackTrace2 = th3.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
            stackTrace = (StackTraceElement[]) ArraysKt.plus((Object[]) stackTrace, (Object[]) stackTrace2);
            lastIndex = i10;
        }
        th2.setStackTrace(stackTrace);
        return th2;
    }

    public static final boolean eLbhX59K(int i10) {
        return osx7Pl0E(i10);
    }

    public static final CWlPQz9u ivfTYNl(CWlPQz9u oldTextField, CWlPQz9u newTextField) {
        Intrinsics.checkNotNullParameter(oldTextField, "oldTextField");
        Intrinsics.checkNotNullParameter(newTextField, "newTextField");
        String strOZ7qYn = oldTextField.oZ7qYn();
        String strOZ7qYn2 = newTextField.oZ7qYn();
        int length = oldTextField.oZ7qYn().length();
        int length2 = newTextField.oZ7qYn().length();
        if (Intrinsics.areEqual(strOZ7qYn, strOZ7qYn2) || length2 == length + 1 || length2 == length - 1) {
            return newTextField;
        }
        String strELbhX59K = HicDZW.eszJ2B0a.eLbhX59K(newTextField.oZ7qYn());
        return new CWlPQz9u(strELbhX59K, ECK8f.eszJ2B0a(strELbhX59K.length()), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
    }

    public static final String oZ7qYn(String str) {
        if (str == null || StringsKt.trim((CharSequence) str).toString().length() == 0) {
            return null;
        }
        return str;
    }

    public static final boolean osx7Pl0E(int i10) {
        if (128512 <= i10 && i10 < 128592) {
            return true;
        }
        if (127744 <= i10 && i10 < 128512) {
            return true;
        }
        if (128640 <= i10 && i10 < 128768) {
            return true;
        }
        if (128768 <= i10 && i10 < 128896) {
            return true;
        }
        if (9728 <= i10 && i10 < 9984) {
            return true;
        }
        if (9984 <= i10 && i10 < 10176) {
            return true;
        }
        if (65024 <= i10 && i10 < 65040) {
            return true;
        }
        if (129280 <= i10 && i10 < 129536) {
            return true;
        }
        if (129648 > i10 || i10 >= 129792) {
            return 8205 <= i10 && i10 < 8206;
        }
        return true;
    }

    public static final boolean zDWsfFRp(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@①#￥%……&*（）——+|{}【】‘；：”“’。，、？]").matcher(str).find();
    }
}
