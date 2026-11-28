package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.util.HashSet;
import java.util.Set;
import p273is.AAnYcst;
import p486pr.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class DESUtil {
    private static final Set<String> des;

    static {
        HashSet hashSet = new HashSet();
        des = hashSet;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(AAnYcst.ivfTYNl.d3penA());
        hashSet.add(SFMiYa.oFBLnx7.d3penA());
        hashSet.add(SFMiYa.r1Qlf.d3penA());
    }

    public static boolean isDES(String str) {
        return des.contains(AXWzg4r.q1ORKN(str));
    }

    public static void setOddParity(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
        }
    }
}
