package Xq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final Integer aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final Integer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a(Headers responseHeaders) {
            Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
            int size = responseHeaders.size();
            boolean z10 = false;
            Integer intOrNull = null;
            boolean z11 = false;
            Integer intOrNull2 = null;
            boolean z12 = false;
            boolean z13 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.equals(responseHeaders.name(i10), "Sec-WebSocket-Extensions", true)) {
                    String strValue = responseHeaders.value(i10);
                    int i11 = 0;
                    while (i11 < strValue.length()) {
                        int i12 = i11;
                        int iQ1ORKN = Hq.GU39Hcg.q1ORKN(strValue, ',', i12, 0, 4, null);
                        int iZPJpxWz = Hq.GU39Hcg.zPJpxWz(strValue, ';', i12, iQ1ORKN);
                        String strGA0EO = Hq.GU39Hcg.gA0EO(strValue, i12, iZPJpxWz);
                        int i13 = iZPJpxWz + 1;
                        if (!StringsKt.equals(strGA0EO, "permessage-deflate", true)) {
                            i11 = i13;
                            z13 = true;
                        } else if (z10) {
                            z13 = true;
                        } else {
                            z13 = true;
                            while (i13 < iQ1ORKN) {
                                int iZPJpxWz2 = Hq.GU39Hcg.zPJpxWz(strValue, ';', i13, iQ1ORKN);
                                int iZPJpxWz3 = Hq.GU39Hcg.zPJpxWz(strValue, '=', i13, iZPJpxWz2);
                                String strGA0EO2 = Hq.GU39Hcg.gA0EO(strValue, i13, iZPJpxWz3);
                                String strRemoveSurrounding = iZPJpxWz3 < iZPJpxWz2 ? StringsKt.removeSurrounding(Hq.GU39Hcg.gA0EO(strValue, iZPJpxWz3 + 1, iZPJpxWz2), (CharSequence) "\"") : null;
                                i13 = iZPJpxWz2 + 1;
                                if (StringsKt.equals(strGA0EO2, "client_max_window_bits", true)) {
                                    if (intOrNull != null) {
                                        z13 = true;
                                    }
                                    intOrNull = strRemoveSurrounding != null ? StringsKt.toIntOrNull(strRemoveSurrounding) : null;
                                    if (intOrNull == null) {
                                        z13 = true;
                                    }
                                } else if (StringsKt.equals(strGA0EO2, "client_no_context_takeover", true)) {
                                    if (z11) {
                                        z13 = true;
                                    }
                                    if (strRemoveSurrounding != null) {
                                        z13 = true;
                                    }
                                    z11 = true;
                                } else {
                                    if (StringsKt.equals(strGA0EO2, "server_max_window_bits", true)) {
                                        if (intOrNull2 != null) {
                                            z13 = true;
                                        }
                                        intOrNull2 = strRemoveSurrounding != null ? StringsKt.toIntOrNull(strRemoveSurrounding) : null;
                                        if (intOrNull2 == null) {
                                        }
                                    } else if (StringsKt.equals(strGA0EO2, "server_no_context_takeover", true)) {
                                        if (z12) {
                                            z13 = true;
                                        }
                                        if (strRemoveSurrounding != null) {
                                            z13 = true;
                                        }
                                        z12 = true;
                                    }
                                    z13 = true;
                                }
                            }
                            i11 = i13;
                            z10 = true;
                        }
                    }
                }
            }
            return new HicDZW(z10, intOrNull, z11, intOrNull2, z12, z13);
        }

        public MY3jR() {
        }
    }

    public HicDZW(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = num;
        this.eLbhX59K = z11;
        this.zDWsfFRp = num2;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return this.eszJ2B0a == hicDZW.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && this.eLbhX59K == hicDZW.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp) && this.ivfTYNl == hicDZW.ivfTYNl && this.osx7Pl0E == hicDZW.osx7Pl0E;
    }

    public final boolean eszJ2B0a(boolean z10) {
        return z10 ? this.eLbhX59K : this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        Integer num2 = this.zDWsfFRp;
        return ((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.eszJ2B0a + ", clientMaxWindowBits=" + this.aXYSYCVY + ", clientNoContextTakeover=" + this.eLbhX59K + ", serverMaxWindowBits=" + this.zDWsfFRp + ", serverNoContextTakeover=" + this.ivfTYNl + ", unknownValues=" + this.osx7Pl0E + ')';
    }
}
