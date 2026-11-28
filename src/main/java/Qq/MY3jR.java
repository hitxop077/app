package Qq;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p090cr.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public MY3jR(String sections, String ranges, String mappings) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(mappings, "mappings");
        this.eszJ2B0a = sections;
        this.aXYSYCVY = ranges;
        this.eLbhX59K = mappings;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public final int aXYSYCVY(int i10) {
        int i11;
        int i12 = (i10 & 2097024) >> 7;
        int length = (this.eszJ2B0a.length() / 4) - 1;
        int i13 = 0;
        while (i13 <= length) {
            i11 = (i13 + length) / 2;
            int iCompare = Intrinsics.compare(i12, RFQ3AA8.eszJ2B0a(this.eszJ2B0a, i11 * 4));
            if (iCompare < 0) {
                length = i11 - 1;
            } else {
                if (iCompare <= 0) {
                    return i11 >= 0 ? i11 * 4 : ((-i11) - 2) * 4;
                }
                i13 = i11 + 1;
            }
        }
        i11 = (-i13) - 1;
        if (i11 >= 0) {
        }
    }

    public final boolean eLbhX59K(int i10, XbU7b sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int iAXYSYCVY = aXYSYCVY(i10);
        int iEszJ2B0a = eszJ2B0a(i10, RFQ3AA8.eszJ2B0a(this.eszJ2B0a, iAXYSYCVY + 2), iAXYSYCVY + 4 < this.eszJ2B0a.length() ? RFQ3AA8.eszJ2B0a(this.eszJ2B0a, iAXYSYCVY + 6) : this.aXYSYCVY.length() / 4);
        char cCharAt = this.aXYSYCVY.charAt(iEszJ2B0a + 1);
        if (cCharAt >= 0 && cCharAt < '@') {
            int iEszJ2B0a2 = RFQ3AA8.eszJ2B0a(this.aXYSYCVY, iEszJ2B0a + 2);
            sink.supclA(this.eLbhX59K, iEszJ2B0a2, cCharAt + iEszJ2B0a2);
        } else if ('@' <= cCharAt && cCharAt < 'P') {
            sink.tLvuDX9(i10 - (this.aXYSYCVY.charAt(iEszJ2B0a + 3) | (((cCharAt & 15) << 14) | (this.aXYSYCVY.charAt(iEszJ2B0a + 2) << 7))));
        } else if ('P' <= cCharAt && cCharAt < '`') {
            sink.tLvuDX9(i10 + (this.aXYSYCVY.charAt(iEszJ2B0a + 3) | ((cCharAt & 15) << 14) | (this.aXYSYCVY.charAt(iEszJ2B0a + 2) << 7)));
        } else if (cCharAt == 'w') {
            Unit unit = Unit.INSTANCE;
        } else if (cCharAt == 'x') {
            sink.tLvuDX9(i10);
        } else {
            if (cCharAt == 'y') {
                sink.tLvuDX9(i10);
                return false;
            }
            if (cCharAt == 'z') {
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2));
            } else if (cCharAt == '{') {
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2) | 128);
            } else if (cCharAt == '|') {
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2));
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 3));
            } else if (cCharAt == '}') {
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2) | 128);
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 3));
            } else if (cCharAt == '~') {
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2));
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 3) | 128);
            } else {
                if (cCharAt != 127) {
                    throw new IllegalStateException(("unexpected rangesIndex for " + i10).toString());
                }
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 2) | 128);
                sink.bJd1xA(this.aXYSYCVY.charAt(iEszJ2B0a + 3) | 128);
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final int eszJ2B0a(int i10, int i11, int i12) {
        int i13;
        int i14 = i10 & 127;
        int i15 = i12 - 1;
        while (i11 <= i15) {
            i13 = (i11 + i15) / 2;
            int iCompare = Intrinsics.compare(i14, (int) this.aXYSYCVY.charAt(i13 * 4));
            if (iCompare < 0) {
                i15 = i13 - 1;
            } else {
                if (iCompare <= 0) {
                    return i13 >= 0 ? i13 * 4 : ((-i13) - 2) * 4;
                }
                i11 = i13 + 1;
            }
        }
        i13 = (-i11) - 1;
        if (i13 >= 0) {
        }
    }
}
