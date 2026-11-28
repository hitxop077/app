package Z9;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Eu8HaRy {
    public static void aXYSYCVY(WLWkA wLWkA, long j10, byte[] buf, UWnL2i uWnL2i, IxACKa ixACKa) {
        long j11;
        boolean z10;
        int i10;
        int i11;
        long j12;
        int i12;
        long j13 = 0;
        int i13 = 0;
        while (j13 < j10) {
            long j14 = j10 - j13;
            int i14 = Long.compare(j14 ^ Long.MIN_VALUE, 1048576 ^ Long.MIN_VALUE) > 0 ? 1048576 : (int) j14;
            long j15 = wLWkA.eszJ2B0a + j13;
            boolean z11 = true;
            boolean z12 = true;
            int i15 = 0;
            while (true) {
                int selfMemory = -1;
                if (!z12 || i15 >= i14) {
                    break;
                }
                try {
                    i12 = i15;
                    try {
                        selfMemory = NativeInteractor.INSTANCE.readSelfMemory(((long) i15) + j15, buf, i13 + i15, i14 - i15);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i12 = i15;
                }
                if (selfMemory <= 0) {
                    i15 = i12;
                    z11 = true;
                    z12 = false;
                } else {
                    i15 = i12 + selfMemory;
                    z11 = true;
                }
            }
            int i16 = i15;
            if (i16 <= 0) {
                return;
            }
            int i17 = i13 + i16;
            long j16 = (wLWkA.eszJ2B0a + j13) - ((long) i13);
            ArrayList anchors = uWnL2i.aXYSYCVY;
            String str = "buf";
            Intrinsics.checkNotNullParameter(buf, "buf");
            Intrinsics.checkNotNullParameter(anchors, "anchors");
            int size = anchors.size();
            int i18 = 0;
            while (true) {
                if (i18 >= size) {
                    j11 = j16;
                    z10 = false;
                    break;
                }
                Object obj = anchors.get(i18);
                i18++;
                byte[] needle = (byte[]) obj;
                Intrinsics.checkNotNullParameter(buf, str);
                Intrinsics.checkNotNullParameter(needle, "needle");
                int length = needle.length;
                if (length == 0 || length > i17) {
                    j11 = j16;
                    i10 = -1;
                } else {
                    int i19 = i17 - length;
                    i10 = -1;
                    int i20 = 0;
                    while (i20 <= i19 && i10 < 0) {
                        int i21 = i19;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= length) {
                                i11 = i20;
                                j12 = j16;
                                break;
                            }
                            i11 = i20;
                            j12 = j16;
                            if (buf[i20 + i22] != needle[i22]) {
                                break;
                            }
                            i22++;
                            i20 = i11;
                            j16 = j12;
                        }
                        if (i22 == length) {
                            i10 = i11;
                        }
                        i20 = i11 + 1;
                        i19 = i21;
                        j16 = j12;
                    }
                    j11 = j16;
                }
                if (i10 >= 0) {
                    z10 = true;
                    break;
                } else {
                    anchors = anchors;
                    str = str;
                    j16 = j11;
                }
            }
            if (z10) {
                ixACKa.eLbhX59K = true;
                for (MatchResult matchResult : Regex.findAll$default(uWnL2i.eszJ2B0a, new String(buf, 0, i17, Charsets.ISO_8859_1), 0, 2, null)) {
                    String str2 = (String) CollectionsKt.getOrNull(matchResult.getGroupValues(), 1);
                    if (!(str2 == null || str2.length() == 0)) {
                        ixACKa.eszJ2B0a.add(str2);
                        ixACKa.aXYSYCVY.add(new IeqQhX(str2, matchResult.getValue(), j11 + ((long) matchResult.getRange().getFirst())));
                    }
                }
            }
            if (i17 > 1024) {
                System.arraycopy(buf, i17 - 1024, buf, 0, RedirectTrail.MAX_SERIALIZED_LEN);
                i13 = 1024;
            } else {
                i13 = i17;
            }
            j13 += (long) i16;
            if (i16 < i14) {
                return;
            }
        }
    }

    public static void eLbhX59K(WLWkA wLWkA, long j10, byte[] bArr, UWnL2i uWnL2i, IxACKa ixACKa) {
        try {
            aXYSYCVY(wLWkA, j10, bArr, uWnL2i, ixACKa);
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            if (wLWkA.zDWsfFRp.length() == 0) {
                List list = (List) RFQ3AA8.eszJ2B0a.getValue();
            }
            th2.toString();
            logUtil.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public static JQAVH eszJ2B0a(WLWkA r10, UWnL2i sig) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(r10, "r");
        Intrinsics.checkNotNullParameter(sig, "sig");
        long j10 = r10.aXYSYCVY - r10.eszJ2B0a;
        if (j10 <= 0) {
            bArr = null;
        } else {
            try {
                if (Long.compare(j10 ^ Long.MIN_VALUE, 134217728 ^ Long.MIN_VALUE) <= 0) {
                    bArr = new byte[1049600];
                } else {
                    bArr = null;
                }
            } catch (Throwable unused) {
            }
        }
        if (bArr == null) {
            return null;
        }
        IxACKa ixACKa = new IxACKa();
        eLbhX59K(r10, j10, bArr, sig, ixACKa);
        if (ixACKa.eLbhX59K) {
            return new JQAVH(ixACKa.eszJ2B0a, ixACKa.aXYSYCVY);
        }
        return null;
    }
}
