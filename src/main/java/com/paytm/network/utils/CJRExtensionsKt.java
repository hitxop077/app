package com.paytm.network.utils;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p090cr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcr/N1vNRFSd;", "", "isProbablyUtf8", "(Lcr/N1vNRFSd;)Z", "networkmodule_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CJRExtensionsKt {
    public static final boolean isProbablyUtf8(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        try {
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd.rjljd6i(n1vNRFSd2, 0L, RangesKt.coerceAtMost(n1vNRFSd.size(), 64L));
            for (int i10 = 0; i10 < 16 && !n1vNRFSd2.d3penA(); i10++) {
                int iGA0EO = n1vNRFSd2.gA0EO();
                if (Character.isISOControl(iGA0EO) && !Character.isWhitespace(iGA0EO)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
