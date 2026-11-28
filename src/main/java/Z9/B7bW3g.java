package Z9;

import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B7bW3g extends Lambda implements Function1 {
    public static final B7bW3g ihueSqAL = new B7bW3g();

    public B7bW3g() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String line = (String) obj;
        Intrinsics.checkNotNullParameter(line, "line");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) line, '=', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        String strSubstring = line.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = line.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }
}
