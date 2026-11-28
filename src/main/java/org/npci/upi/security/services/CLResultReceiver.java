package org.npci.upi.security.services;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface CLResultReceiver extends IInterface {
    public static final String DESCRIPTOR = "org.npci.upi.security.services.CLResultReceiver";

    /* JADX INFO: compiled from: Obfuscated */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    void forgotUpiPIN(Bundle bundle);

    void sendCredential(Bundle bundle);

    void triggerAadhaarOtp(Bundle bundle);

    void triggerBankOtp(Bundle bundle);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Stub extends Binder implements CLResultReceiver {
        static final int TRANSACTION_forgotUpiPIN = 3;
        static final int TRANSACTION_sendCredential = 1;
        static final int TRANSACTION_triggerAadhaarOtp = 4;
        static final int TRANSACTION_triggerBankOtp = 2;

        /* JADX INFO: compiled from: Obfuscated */
        public static class Proxy implements CLResultReceiver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.npci.upi.security.services.CLResultReceiver
            public void forgotUpiPIN(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(CLResultReceiver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return CLResultReceiver.DESCRIPTOR;
            }

            @Override // org.npci.upi.security.services.CLResultReceiver
            public void sendCredential(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(CLResultReceiver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.npci.upi.security.services.CLResultReceiver
            public void triggerAadhaarOtp(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(CLResultReceiver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.npci.upi.security.services.CLResultReceiver
            public void triggerBankOtp(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(CLResultReceiver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, CLResultReceiver.DESCRIPTOR);
        }

        public static CLResultReceiver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(CLResultReceiver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof CLResultReceiver)) ? new Proxy(iBinder) : (CLResultReceiver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(CLResultReceiver.DESCRIPTOR);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(CLResultReceiver.DESCRIPTOR);
                return true;
            }
            if (i10 == 1) {
                sendCredential((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else if (i10 == 2) {
                triggerBankOtp((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else if (i10 == 3) {
                forgotUpiPIN((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i10 != 4) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                triggerAadhaarOtp((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Default implements CLResultReceiver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void forgotUpiPIN(Bundle bundle) {
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void sendCredential(Bundle bundle) {
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void triggerAadhaarOtp(Bundle bundle) {
        }

        @Override // org.npci.upi.security.services.CLResultReceiver
        public void triggerBankOtp(Bundle bundle) {
        }
    }
}
