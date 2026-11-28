package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new MY3jR();
    public android.support.v4.os.MY3jR gmzPK;
    public final boolean njNibPNp = false;
    public final Handler vo5p9AUA = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends android.support.v4.os.MY3jR.AbstractBinderC0281MY3jR {
        public AAnYcst() {
        }

        @Override // android.support.v4.os.MY3jR
        public void akPTh9t(int i10, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.vo5p9AUA;
            if (handler != null) {
                handler.post(resultReceiver.new RFQ3AA8(i10, bundle));
            } else {
                resultReceiver.eszJ2B0a(i10, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i10) {
            return new ResultReceiver[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final int njNibPNp;
        public final Bundle vo5p9AUA;

        public RFQ3AA8(int i10, Bundle bundle) {
            this.njNibPNp = i10;
            this.vo5p9AUA = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.eszJ2B0a(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.gmzPK = android.support.v4.os.MY3jR.AbstractBinderC0281MY3jR.m8rcW6(parcel.readStrongBinder());
    }

    public void aXYSYCVY(int i10, Bundle bundle) {
        if (this.njNibPNp) {
            Handler handler = this.vo5p9AUA;
            if (handler != null) {
                handler.post(new RFQ3AA8(i10, bundle));
                return;
            } else {
                eszJ2B0a(i10, bundle);
                return;
            }
        }
        android.support.v4.os.MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            try {
                mY3jR.akPTh9t(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.gmzPK == null) {
                    this.gmzPK = new AAnYcst();
                }
                parcel.writeStrongBinder(this.gmzPK.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eszJ2B0a(int i10, Bundle bundle) {
    }
}
