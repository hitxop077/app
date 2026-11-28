package p257ib;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class RNKsLmd {
    public static final long aXYSYCVY(String str, long j10, long j11, long j12) {
        String strZDWsfFRp = Qq2TyU2J.zDWsfFRp(str);
        if (strZDWsfFRp == null) {
            return j10;
        }
        Long longOrNull = StringsKt.toLongOrNull(strZDWsfFRp);
        if (longOrNull == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strZDWsfFRp + '\'').toString());
        }
        long jLongValue = longOrNull.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final String eLbhX59K(String str, String str2) {
        String strZDWsfFRp = Qq2TyU2J.zDWsfFRp(str);
        return strZDWsfFRp == null ? str2 : strZDWsfFRp;
    }

    public static final int eszJ2B0a(String str, int i10, int i11, int i12) {
        return (int) Qq2TyU2J.eLbhX59K(str, i10, i11, i12);
    }

    public static /* synthetic */ int ivfTYNl(String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = IntCompanionObject.MAX_VALUE;
        }
        return Qq2TyU2J.aXYSYCVY(str, i10, i11, i12);
    }

    public static /* synthetic */ long osx7Pl0E(String str, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = 1;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            j12 = LongCompanionObject.MAX_VALUE;
        }
        return Qq2TyU2J.eLbhX59K(str, j10, j13, j12);
    }

    public static final boolean zDWsfFRp(String str, boolean z10) {
        String strZDWsfFRp = Qq2TyU2J.zDWsfFRp(str);
        return strZDWsfFRp != null ? Boolean.parseBoolean(strZDWsfFRp) : z10;
    }
}
