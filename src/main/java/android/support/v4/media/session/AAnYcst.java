package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst extends IInterface {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements AAnYcst {

        /* JADX INFO: renamed from: android.support.v4.media.session.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0278MY3jR implements AAnYcst {
            public static AAnYcst vo5p9AUA;
            public IBinder njNibPNp;

            public C0278MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // android.support.v4.media.session.AAnYcst
            public void dhljW(android.support.v4.media.session.MY3jR mY3jR) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(mY3jR != null ? mY3jR.asBinder() : null);
                    if (this.njNibPNp.transact(3, parcelObtain, parcelObtain2, 0) || MY3jR.ouycaSm() == null) {
                        parcelObtain2.readException();
                    } else {
                        MY3jR.ouycaSm().dhljW(mY3jR);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.AAnYcst
            public PlaybackStateCompat oZ7qYn() {
                PlaybackStateCompat playbackStateCompatCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.njNibPNp.transact(28, parcelObtain, parcelObtain2, 0) || MY3jR.ouycaSm() == null) {
                        parcelObtain2.readException();
                        playbackStateCompatCreateFromParcel = parcelObtain2.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        playbackStateCompatCreateFromParcel = MY3jR.ouycaSm().oZ7qYn();
                    }
                    return playbackStateCompatCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.AAnYcst
            public void supclA(android.support.v4.media.session.MY3jR mY3jR) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(mY3jR != null ? mY3jR.asBinder() : null);
                    if (this.njNibPNp.transact(4, parcelObtain, parcelObtain2, 0) || MY3jR.ouycaSm() == null) {
                        parcelObtain2.readException();
                    } else {
                        MY3jR.ouycaSm().supclA(mY3jR);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static AAnYcst m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AAnYcst)) ? new C0278MY3jR(iBinder) : (AAnYcst) iInterfaceQueryLocalInterface;
        }

        public static AAnYcst ouycaSm() {
            return C0278MY3jR.vo5p9AUA;
        }
    }

    void dhljW(android.support.v4.media.session.MY3jR mY3jR);

    PlaybackStateCompat oZ7qYn();

    void supclA(android.support.v4.media.session.MY3jR mY3jR);
}
