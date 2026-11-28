package xxi6q;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst extends IInterface {
    public static final String nimiGA = "android$support$customtabs$ICustomTabsCallback".replace(Typography.dollar, '.');

    void eImdmIyv(int i10, int i11, int i12, int i13, int i14, Bundle bundle);

    void eeGvX4e(int i10, Uri uri, boolean z10, Bundle bundle);

    Bundle f4bPf(String str, Bundle bundle);

    void gUh8W(String str, Bundle bundle);

    void iQJlO(String str, Bundle bundle);

    void kYt7w(Bundle bundle);

    void lAA5v0F(Bundle bundle);

    void oG3PNj(int i10, Bundle bundle);

    int osx7Pl0E();

    void xaBTL6e(Bundle bundle);

    void yRR2N(Bundle bundle);

    void zgyCN88q(int i10, int i11, Bundle bundle);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements AAnYcst {

        /* JADX INFO: renamed from: xxi6q.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2346MY3jR implements AAnYcst {
            public IBinder njNibPNp;
            public int vo5p9AUA = -1;

            public C2346MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // xxi6q.AAnYcst
            public void eImdmIyv(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    parcelObtain.writeInt(i14);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(10, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onActivityLayout is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void eeGvX4e(int i10, Uri uri, boolean z10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(6, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onRelationshipValidationResult is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public Bundle f4bPf(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(7, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method extraCallbackWithResult is unimplemented.");
                    }
                    parcelObtain2.readException();
                    Bundle bundle2 = (Bundle) parcelObtain2.readTypedObject(Bundle.CREATOR);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return bundle2;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void gUh8W(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(5, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onPostMessage is unimplemented.");
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void iQJlO(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(3, parcelObtain, null, 1)) {
                        throw new RemoteException("Method extraCallback is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void kYt7w(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(4, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onMessageChannelReady is unimplemented.");
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void lAA5v0F(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(12, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onUnminimized is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void oG3PNj(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(2, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onNavigationEvent is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void xaBTL6e(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(11, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onMinimized is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void yRR2N(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(9, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onWarmupCompleted is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.AAnYcst
            public void zgyCN88q(int i10, int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AAnYcst.nimiGA);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(8, parcelObtain, null, 1)) {
                        throw new RemoteException("Method onActivityResized is unimplemented.");
                    }
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public MY3jR() {
            attachInterface(this, AAnYcst.nimiGA);
        }

        public static AAnYcst m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(AAnYcst.nimiGA);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AAnYcst)) ? new C2346MY3jR(iBinder) : (AAnYcst) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = AAnYcst.nimiGA;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 16777215) {
                parcel2.writeNoException();
                parcel2.writeInt(osx7Pl0E());
                return true;
            }
            switch (i10) {
                case 2:
                    oG3PNj(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 3:
                    iQJlO(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 4:
                    kYt7w((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    gUh8W(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    eeGvX4e(parcel.readInt(), (Uri) parcel.readTypedObject(Uri.CREATOR), parcel.readInt() != 0, (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleF4bPf = f4bPf(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleF4bPf, 1);
                    return true;
                case 8:
                    zgyCN88q(parcel.readInt(), parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 9:
                    yRR2N((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 10:
                    eImdmIyv(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 11:
                    xaBTL6e((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                case 12:
                    lAA5v0F((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
