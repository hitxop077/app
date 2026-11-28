package Cb;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Q5YIo {
    public static final void eszJ2B0a(int i10, int i11, Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.osx7Pl0E(i13));
            }
            i12 >>>= 1;
        }
        throw new p739yb.RFQ3AA8(arrayList, descriptor.oZ7qYn());
    }
}
