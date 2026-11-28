package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Bv3FS extends IInterface {
    public static final String qLLw0g = "androidx$room$IMultiInstanceInvalidationCallback".replace(Typography.dollar, '.');

    void eTQUrp(String[] strArr);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements Bv3FS {

        /* JADX INFO: renamed from: androidx.room.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0685MY3jR implements Bv3FS {
            public IBinder njNibPNp;

            public C0685MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // androidx.room.Bv3FS
            public void eTQUrp(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Bv3FS.qLLw0g);
                    parcelObtain.writeStringArray(strArr);
                    this.njNibPNp.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public MY3jR() {
            attachInterface(this, Bv3FS.qLLw0g);
        }

        public static Bv3FS m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(Bv3FS.qLLw0g);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Bv3FS)) ? new C0685MY3jR(iBinder) : (Bv3FS) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = Bv3FS.qLLw0g;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            eTQUrp(parcel.createStringArray());
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
