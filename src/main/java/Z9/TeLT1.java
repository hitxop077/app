package Z9;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TeLT1 extends Lambda implements Function0 {
    public static final TeLT1 ihueSqAL = new TeLT1();

    public TeLT1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int[][] iArr = (int[][]) BcXKTU.eszJ2B0a.getValue();
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int[] iArr2 : iArr) {
            StringBuilder sb2 = new StringBuilder(iArr2.length);
            for (int i10 : iArr2) {
                sb2.append((char) (i10 ^ 90));
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        return arrayList;
    }
}
