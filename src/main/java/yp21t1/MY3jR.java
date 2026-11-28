package yp21t1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: yp21t1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class C2365MY3jR extends RuntimeException {
        public C2365MY3jR(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    public static int aNB31q(Parcel parcel) {
        int iGA0EO = gA0EO(parcel);
        int iSgXstV = sgXstV(parcel, iGA0EO);
        int iSMxPLer = sMxPLer(iGA0EO);
        int iDataPosition = parcel.dataPosition();
        if (iSMxPLer != 20293) {
            throw new C2365MY3jR("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iGA0EO))), parcel);
        }
        int i10 = iSgXstV + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i10).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i10);
        throw new C2365MY3jR(sb2.toString(), parcel);
    }

    public static BigDecimal[] aXYSYCVY(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i12] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return bigDecimalArr;
    }

    public static void bsO5Vo(Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i10);
        throw new C2365MY3jR(sb2.toString(), parcel);
    }

    public static boolean c1pvtY(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static void ceTXybVl(Parcel parcel, int i10, List list, ClassLoader classLoader) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return;
        }
        parcel.readList(list, classLoader);
        parcel.setDataPosition(iDataPosition + iSgXstV);
    }

    public static long d3penA(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 8);
        return parcel.readLong();
    }

    public static byte[] dUI84(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return bArrCreateByteArray;
    }

    public static Boolean eImdmIyv(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == 0) {
            return null;
        }
        sVizei(parcel, i10, iSgXstV, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static BigInteger eLbhX59K(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return new BigInteger(bArrCreateByteArray);
    }

    public static double eTQUrp(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 8);
        return parcel.readDouble();
    }

    public static Integer egsKh(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == 0) {
            return null;
        }
        sVizei(parcel, i10, iSgXstV, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static BigDecimal eszJ2B0a(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i11 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i11);
    }

    public static Long f4bPf(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == 0) {
            return null;
        }
        sVizei(parcel, i10, iSgXstV, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static void fIz14cTt(Parcel parcel, int i10, int i11) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == i11) {
            return;
        }
        String hexString = Integer.toHexString(iSgXstV);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iSgXstV).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iSgXstV);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new C2365MY3jR(sb2.toString(), parcel);
    }

    public static IBinder fk0tr(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return strongBinder;
    }

    public static int gA0EO(Parcel parcel) {
        return parcel.readInt();
    }

    public static boolean[] ivfTYNl(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return zArrCreateBooleanArray;
    }

    public static String[] jAM6dcNA(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return strArrCreateStringArray;
    }

    public static Float jdF33N(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == 0) {
            return null;
        }
        sVizei(parcel, i10, iSgXstV, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static byte mK94T(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 4);
        return (byte) parcel.readInt();
    }

    public static Parcelable mTWLV(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return parcelable;
    }

    public static short myMyVU(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 4);
        return (short) parcel.readInt();
    }

    public static ArrayList n84TFkA9(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return arrayListCreateTypedArrayList;
    }

    public static Double nyeBEo(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        if (iSgXstV == 0) {
            return null;
        }
        sVizei(parcel, i10, iSgXstV, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static byte[][] oZ7qYn(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        byte[][] bArr = new byte[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return bArr;
    }

    public static Bundle osx7Pl0E(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return bundle;
    }

    public static Object[] oyaOvpOs(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return objArrCreateTypedArray;
    }

    public static ArrayList q1ORKN(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return arrayList;
    }

    public static int[] qLLw0g(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return iArrCreateIntArray;
    }

    public static String rJCQt16(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return string;
    }

    public static double[] rjljd6i(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return dArrCreateDoubleArray;
    }

    public static ArrayList rtsRj(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return arrayListCreateStringArrayList;
    }

    public static int sMxPLer(int i10) {
        return (char) i10;
    }

    public static void sVizei(Parcel parcel, int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        String hexString = Integer.toHexString(i11);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i11).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(i11);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new C2365MY3jR(sb2.toString(), parcel);
    }

    public static int sgXstV(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static long[] uTIfLNK0(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return jArrCreateLongArray;
    }

    public static Parcel uYRSwDm(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iSgXstV);
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return parcelObtain;
    }

    public static float wtGiK9b(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 4);
        return parcel.readFloat();
    }

    public static void ydGaB1bU(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + sgXstV(parcel, i10));
    }

    public static Parcel[] yxejkub(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = parcel.readInt();
            if (i13 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i13);
                parcelArr[i12] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i13);
            } else {
                parcelArr[i12] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return parcelArr;
    }

    public static int z3luKc(Parcel parcel, int i10) {
        fIz14cTt(parcel, i10, 4);
        return parcel.readInt();
    }

    public static BigInteger[] zDWsfFRp(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerArr[i12] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return bigIntegerArr;
    }

    public static float[] zPJpxWz(Parcel parcel, int i10) {
        int iSgXstV = sgXstV(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iSgXstV == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iSgXstV);
        return fArrCreateFloatArray;
    }
}
