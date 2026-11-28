package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class COSEAlgorithmIdentifier implements Parcelable {
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new W7Cnq5();
    public final com.google.android.gms.fido.fido2.api.common.MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public MY3jR(int i10) {
            super("Algorithm with COSE value " + i10 + " not supported");
        }
    }

    public COSEAlgorithmIdentifier(com.google.android.gms.fido.fido2.api.common.MY3jR mY3jR) {
        this.njNibPNp = (com.google.android.gms.fido.fido2.api.common.MY3jR) VVpVRy.uTIfLNK0(mY3jR);
    }

    public static COSEAlgorithmIdentifier eszJ2B0a(int i10) throws MY3jR {
        com.google.android.gms.fido.fido2.api.common.MY3jR mY3jR;
        if (i10 != yyn8q.AAnYcst.LEGACY_RS1.getAlgoValue()) {
            for (yyn8q.AAnYcst aAnYcst : yyn8q.AAnYcst.values()) {
                if (aAnYcst.getAlgoValue() == i10) {
                    mY3jR = aAnYcst;
                }
            }
            for (yyn8q.MY3jR mY3jR2 : yyn8q.MY3jR.values()) {
                if (mY3jR2.getAlgoValue() == i10) {
                    mY3jR = mY3jR2;
                }
            }
            throw new MY3jR(i10);
        }
        mY3jR = yyn8q.AAnYcst.RS1;
        return new COSEAlgorithmIdentifier(mY3jR);
    }

    public int aXYSYCVY() {
        return this.njNibPNp.getAlgoValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.njNibPNp.getAlgoValue() == ((COSEAlgorithmIdentifier) obj).njNibPNp.getAlgoValue();
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp.getAlgoValue());
    }
}
