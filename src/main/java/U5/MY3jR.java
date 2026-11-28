package U5;

import android.text.TextUtils;
import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final C0198MY3jR eszJ2B0a = new C0198MY3jR(null);
    public static final int aXYSYCVY = 1000;

    /* JADX INFO: renamed from: U5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0198MY3jR {
        public /* synthetic */ C0198MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(int i10, String str, String str2) {
            int iMin;
            Intrinsics.checkNotNull(str2);
            if (str2.length() < MY3jR.aXYSYCVY) {
                if (i10 == 7) {
                    return;
                }
                Log.println(i10, str, str2);
                return;
            }
            int length = str2.length();
            int i11 = 0;
            while (i11 < length) {
                String str3 = str2;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '\n', i11, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf$default, MY3jR.aXYSYCVY + i11);
                    String strSubstring = str3.substring(i11, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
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
                str2 = str3;
            }
        }

        public final void eszJ2B0a(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!P1.MY3jR.eszJ2B0a.eszJ2B0a() || TextUtils.isEmpty(str)) {
                return;
            }
            aXYSYCVY(3, tag, str);
        }

        public C0198MY3jR() {
        }
    }
}
