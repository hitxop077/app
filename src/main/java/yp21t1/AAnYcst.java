package yp21t1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(Parcel parcel, int i10) {
        z3luKc(parcel, i10);
    }

    public static void bsO5Vo(Parcel parcel, int i10, Long l10, boolean z10) {
        if (l10 != null) {
            gA0EO(parcel, i10, 8);
            parcel.writeLong(l10.longValue());
        } else if (z10) {
            gA0EO(parcel, i10, 0);
        }
    }

    public static void c1pvtY(Parcel parcel, int i10, Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcelable.writeToParcel(parcel, i11);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void dUI84(Parcel parcel, int i10, byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeByteArray(bArr);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void eImdmIyv(Parcel parcel, int i10, short s10) {
        gA0EO(parcel, i10, 4);
        parcel.writeInt(s10);
    }

    public static void eLbhX59K(Parcel parcel, int i10, boolean z10) {
        gA0EO(parcel, i10, 4);
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static void eTQUrp(Parcel parcel, int i10, String[] strArr, boolean z10) {
        if (strArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeStringArray(strArr);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void egsKh(Parcel parcel, Parcelable parcelable, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int eszJ2B0a(Parcel parcel) {
        return fk0tr(parcel, 20293);
    }

    public static int fk0tr(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void gA0EO(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    public static void ivfTYNl(Parcel parcel, int i10, Bundle bundle, boolean z10) {
        if (bundle == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeBundle(bundle);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void jAM6dcNA(Parcel parcel, int i10, Integer num, boolean z10) {
        if (num != null) {
            gA0EO(parcel, i10, 4);
            parcel.writeInt(num.intValue());
        } else if (z10) {
            gA0EO(parcel, i10, 0);
        }
    }

    public static void jdF33N(Parcel parcel, int i10, List list, boolean z10) {
        if (list == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
                return;
            }
            return;
        }
        int iFk0tr = fk0tr(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcelable parcelable = (Parcelable) list.get(i11);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                egsKh(parcel, parcelable, 0);
            }
        }
        z3luKc(parcel, iFk0tr);
    }

    public static void mK94T(Parcel parcel, int i10, String str, boolean z10) {
        if (str == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeString(str);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void mTWLV(Parcel parcel, int i10, int[] iArr, boolean z10) {
        if (iArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeIntArray(iArr);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void n84TFkA9(Parcel parcel, int i10, long[] jArr, boolean z10) {
        if (jArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeLongArray(jArr);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void nyeBEo(Parcel parcel, int i10, List list, boolean z10) {
        if (list == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeStringList(list);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void oZ7qYn(Parcel parcel, int i10, byte[][] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
                return;
            }
            return;
        }
        int iFk0tr = fk0tr(parcel, i10);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        z3luKc(parcel, iFk0tr);
    }

    public static void osx7Pl0E(Parcel parcel, int i10, byte b10) {
        gA0EO(parcel, i10, 4);
        parcel.writeInt(b10);
    }

    public static void oyaOvpOs(Parcel parcel, int i10, long j10) {
        gA0EO(parcel, i10, 8);
        parcel.writeLong(j10);
    }

    public static void q1ORKN(Parcel parcel, int i10, float[] fArr, boolean z10) {
        if (fArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeFloatArray(fArr);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void qLLw0g(Parcel parcel, int i10, float f10) {
        gA0EO(parcel, i10, 4);
        parcel.writeFloat(f10);
    }

    public static void rJCQt16(Parcel parcel, int i10, List list, boolean z10) {
        if (list == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
                return;
            }
            return;
        }
        int iFk0tr = fk0tr(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(((Integer) list.get(i11)).intValue());
        }
        z3luKc(parcel, iFk0tr);
    }

    public static void rjljd6i(Parcel parcel, int i10, double d10) {
        gA0EO(parcel, i10, 8);
        parcel.writeDouble(d10);
    }

    public static void rtsRj(Parcel parcel, int i10, List list, boolean z10) {
        if (list == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeList(list);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void sMxPLer(Parcel parcel, int i10, Parcel parcel2, boolean z10) {
        if (parcel2 == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void uTIfLNK0(Parcel parcel, int i10, Float f10, boolean z10) {
        if (f10 != null) {
            gA0EO(parcel, i10, 4);
            parcel.writeFloat(f10.floatValue());
        } else if (z10) {
            gA0EO(parcel, i10, 0);
        }
    }

    public static void uYRSwDm(Parcel parcel, int i10, IBinder iBinder, boolean z10) {
        if (iBinder == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
            }
        } else {
            int iFk0tr = fk0tr(parcel, i10);
            parcel.writeStrongBinder(iBinder);
            z3luKc(parcel, iFk0tr);
        }
    }

    public static void wtGiK9b(Parcel parcel, int i10, Parcelable[] parcelableArr, int i11, boolean z10) {
        if (parcelableArr == null) {
            if (z10) {
                gA0EO(parcel, i10, 0);
                return;
            }
            return;
        }
        int iFk0tr = fk0tr(parcel, i10);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                egsKh(parcel, parcelable, i11);
            }
        }
        z3luKc(parcel, iFk0tr);
    }

    public static void yxejkub(Parcel parcel, int i10, int i11) {
        gA0EO(parcel, i10, 4);
        parcel.writeInt(i11);
    }

    public static void z3luKc(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    public static void zDWsfFRp(Parcel parcel, int i10, Boolean bool, boolean z10) {
        if (bool != null) {
            gA0EO(parcel, i10, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z10) {
            gA0EO(parcel, i10, 0);
        }
    }

    public static void zPJpxWz(Parcel parcel, int i10, Double d10, boolean z10) {
        if (d10 != null) {
            gA0EO(parcel, i10, 8);
            parcel.writeDouble(d10.doubleValue());
        } else if (z10) {
            gA0EO(parcel, i10, 0);
        }
    }
}
