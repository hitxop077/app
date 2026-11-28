package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface VVpVRy extends IInterface {
    public static final String q1ORKN = "androidx$room$IMultiInstanceInvalidationService".replace(Typography.dollar, '.');

    void o8XBpFs(Bv3FS bv3FS, int i10);

    int p5ixf7A(Bv3FS bv3FS, String str);

    void tLvuDX9(int i10, String[] strArr);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements VVpVRy {

        /* JADX INFO: renamed from: androidx.room.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0694MY3jR implements VVpVRy {
            public IBinder njNibPNp;

            public C0694MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // androidx.room.VVpVRy
            public void o8XBpFs(Bv3FS bv3FS, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(VVpVRy.q1ORKN);
                    parcelObtain.writeStrongInterface(bv3FS);
                    parcelObtain.writeInt(i10);
                    this.njNibPNp.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.VVpVRy
            public int p5ixf7A(Bv3FS bv3FS, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(VVpVRy.q1ORKN);
                    parcelObtain.writeStrongInterface(bv3FS);
                    parcelObtain.writeString(str);
                    this.njNibPNp.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.VVpVRy
            public void tLvuDX9(int i10, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(VVpVRy.q1ORKN);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.njNibPNp.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public MY3jR() {
            attachInterface(this, VVpVRy.q1ORKN);
        }

        public static VVpVRy m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(VVpVRy.q1ORKN);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof VVpVRy)) ? new C0694MY3jR(iBinder) : (VVpVRy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = VVpVRy.q1ORKN;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 1) {
                int iP5ixf7A = p5ixf7A(Bv3FS.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iP5ixf7A);
            } else if (i10 == 2) {
                o8XBpFs(Bv3FS.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                tLvuDX9(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
