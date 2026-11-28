package xxi6q;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface RFQ3AA8 extends IInterface {
    public static final String pdXyh7Bq = "android$support$customtabs$ICustomTabsService".replace(Typography.dollar, '.');

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static void aXYSYCVY(Parcel parcel, List list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                parcel.writeTypedObject((Parcelable) list.get(i11), i10);
            }
        }
    }

    boolean c1pvtY(xxi6q.AAnYcst aAnYcst);

    boolean cSo0B(xxi6q.MY3jR mY3jR, Bundle bundle);

    boolean elpzZmY(xxi6q.AAnYcst aAnYcst, Uri uri, int i10, Bundle bundle);

    boolean g6RGH0(xxi6q.AAnYcst aAnYcst, int i10, Uri uri, Bundle bundle);

    boolean hykDcAq(xxi6q.AAnYcst aAnYcst, Uri uri, Bundle bundle, List list);

    Bundle ixFdeR(String str, Bundle bundle);

    void kOOHmYh(xxi6q.AAnYcst aAnYcst, Uri uri, Bundle bundle);

    boolean nyeBEo(xxi6q.AAnYcst aAnYcst, Uri uri, Bundle bundle);

    int osx7Pl0E();

    boolean owktvLvb(xxi6q.AAnYcst aAnYcst, Bundle bundle);

    boolean oyaOvpOs(xxi6q.AAnYcst aAnYcst, Uri uri);

    void pjLCAo(xxi6q.AAnYcst aAnYcst, List list, Bundle bundle);

    boolean rE2D9ww(xxi6q.AAnYcst aAnYcst, IBinder iBinder, Bundle bundle);

    boolean t6NhO2(xxi6q.AAnYcst aAnYcst, Bundle bundle);

    int tV9jQB5(xxi6q.AAnYcst aAnYcst, String str, Bundle bundle);

    boolean vBYu1(xxi6q.AAnYcst aAnYcst, Bundle bundle);

    boolean yRhi0ouT(long j10);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements RFQ3AA8 {

        /* JADX INFO: renamed from: xxi6q.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2350MY3jR implements RFQ3AA8 {
            public IBinder njNibPNp;
            public int vo5p9AUA = -1;

            public C2350MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // xxi6q.RFQ3AA8
            public boolean c1pvtY(xxi6q.AAnYcst aAnYcst) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeStrongInterface(aAnYcst);
                    if (!this.njNibPNp.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method newSession is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.RFQ3AA8
            public boolean elpzZmY(xxi6q.AAnYcst aAnYcst, Uri uri, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeStrongInterface(aAnYcst);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(12, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method receiveFile is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.RFQ3AA8
            public boolean g6RGH0(xxi6q.AAnYcst aAnYcst, int i10, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeStrongInterface(aAnYcst);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(9, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method validateRelationship is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.RFQ3AA8
            public boolean hykDcAq(xxi6q.AAnYcst aAnYcst, Uri uri, Bundle bundle, List list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeStrongInterface(aAnYcst);
                    parcelObtain.writeTypedObject(uri, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    AAnYcst.aXYSYCVY(parcelObtain, list, 0);
                    if (!this.njNibPNp.transact(4, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method mayLaunchUrl is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.RFQ3AA8
            public boolean owktvLvb(xxi6q.AAnYcst aAnYcst, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeStrongInterface(aAnYcst);
                    parcelObtain.writeTypedObject(bundle, 0);
                    if (!this.njNibPNp.transact(10, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method newSessionWithExtras is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // xxi6q.RFQ3AA8
            public boolean yRhi0ouT(long j10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RFQ3AA8.pdXyh7Bq);
                    parcelObtain.writeLong(j10);
                    if (!this.njNibPNp.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method warmup is unimplemented.");
                    }
                    parcelObtain2.readException();
                    boolean z10 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z10;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public MY3jR() {
            attachInterface(this, RFQ3AA8.pdXyh7Bq);
        }

        public static RFQ3AA8 m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(RFQ3AA8.pdXyh7Bq);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof RFQ3AA8)) ? new C2350MY3jR(iBinder) : (RFQ3AA8) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = RFQ3AA8.pdXyh7Bq;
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
                    boolean zYRhi0ouT = yRhi0ouT(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zYRhi0ouT ? 1 : 0);
                    return true;
                case 3:
                    boolean zC1pvtY = c1pvtY(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zC1pvtY ? 1 : 0);
                    return true;
                case 4:
                    xxi6q.AAnYcst aAnYcstM8rcW6 = xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder());
                    Uri uri = (Uri) parcel.readTypedObject(Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zHykDcAq = hykDcAq(aAnYcstM8rcW6, uri, (Bundle) parcel.readTypedObject(creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zHykDcAq ? 1 : 0);
                    return true;
                case 5:
                    Bundle bundleIxFdeR = ixFdeR(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleIxFdeR, 1);
                    return true;
                case 6:
                    boolean zT6NhO2 = t6NhO2(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zT6NhO2 ? 1 : 0);
                    return true;
                case 7:
                    boolean zOyaOvpOs = oyaOvpOs(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Uri) parcel.readTypedObject(Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zOyaOvpOs ? 1 : 0);
                    return true;
                case 8:
                    int iTV9jQB5 = tV9jQB5(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iTV9jQB5);
                    return true;
                case 9:
                    boolean zG6RGH0 = g6RGH0(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readInt(), (Uri) parcel.readTypedObject(Uri.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zG6RGH0 ? 1 : 0);
                    return true;
                case 10:
                    boolean zOwktvLvb = owktvLvb(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zOwktvLvb ? 1 : 0);
                    return true;
                case 11:
                    boolean zNyeBEo = nyeBEo(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Uri) parcel.readTypedObject(Uri.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zNyeBEo ? 1 : 0);
                    return true;
                case 12:
                    boolean zElpzZmY = elpzZmY(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Uri) parcel.readTypedObject(Uri.CREATOR), parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zElpzZmY ? 1 : 0);
                    return true;
                case 13:
                    boolean zVBYu1 = vBYu1(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zVBYu1 ? 1 : 0);
                    return true;
                case 14:
                    boolean zRE2D9ww = rE2D9ww(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRE2D9ww ? 1 : 0);
                    return true;
                case 15:
                    kOOHmYh(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Uri) parcel.readTypedObject(Uri.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    pjLCAo(xxi6q.AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.createTypedArrayList(Uri.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 17:
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
                case 18:
                    boolean zCSo0B = cSo0B(xxi6q.MY3jR.AbstractBinderC2348MY3jR.m8rcW6(parcel.readStrongBinder()), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zCSo0B ? 1 : 0);
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
