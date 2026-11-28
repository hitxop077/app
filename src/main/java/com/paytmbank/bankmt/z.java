package com.paytmbank.bankmt;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class z extends Q implements Parcelable {
    public final String bBHqyf;
    public final String cOkM2;
    public final String ca3iT;
    public String gzG2nSGx;
    public Boolean kEFka3;
    public String lw3QOa;
    public String nhkrxQ;
    public String qLTwSRg;
    public Uri sRtu3PUY;
    public final String xnFvJEz;
    public String ytgMq;
    public final Parcel zigsCJW;
    public static final MY3jR aunfN = new MY3jR(null);
    public static final Parcelable.Creator<z> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final z[] newArray(int i10) {
            return new z[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final z createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return z.aunfN.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(z zVar, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(zVar, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            zVar.rtsRj(parcel, i10);
        }

        public z eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new z(parcel);
        }

        public MY3jR() {
        }
    }

    public z(Parcel parcel) {
        String string;
        super(parcel);
        this.zigsCJW = parcel;
        this.ca3iT = "bank_name";
        this.bBHqyf = "account";
        this.xnFvJEz = "ifsc";
        this.cOkM2 = "receiver_profile_image";
        this.kEFka3 = Boolean.FALSE;
        String str = SDKConstants.FALSE;
        this.nhkrxQ = SDKConstants.FALSE;
        this.sRtu3PUY = parcel != null ? (Uri) parcel.readParcelable(Uri.class.getClassLoader()) : null;
        this.ytgMq = parcel != null ? parcel.readString() : null;
        this.lw3QOa = parcel != null ? parcel.readString() : null;
        this.qLTwSRg = parcel != null ? parcel.readString() : null;
        Object value = parcel != null ? parcel.readValue(Boolean.TYPE.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.kEFka3 = bool == null ? Boolean.TRUE : bool;
        if (parcel != null && (string = parcel.readString()) != null) {
            str = string;
        }
        this.nhkrxQ = str;
        this.gzG2nSGx = parcel != null ? parcel.readString() : null;
    }

    public final void bsO5Vo(Uri uri) {
        Uri uriSMxPLer;
        this.sRtu3PUY = uri;
        if (uri == null || (uriSMxPLer = sMxPLer(uri)) == null) {
            return;
        }
        mTWLV(uriSMxPLer);
    }

    @Override // com.paytmbank.bankmt.Q, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void jAM6dcNA(Uri uri) {
        Uri uriSMxPLer;
        if (uri == null || (uriSMxPLer = sMxPLer(uri)) == null) {
            return;
        }
        X xQLLw0g = qLLw0g();
        if (xQLLw0g != null) {
            xQLLw0g.osx7Pl0E(uriSMxPLer.getQueryParameter(this.ca3iT));
        }
        L lRjljd6i = rjljd6i();
        if (lRjljd6i != null) {
            lRjljd6i.oZ7qYn(uriSMxPLer.getQueryParameter(this.ca3iT));
        }
        L lRjljd6i2 = rjljd6i();
        if (lRjljd6i2 != null) {
            lRjljd6i2.ivfTYNl(uriSMxPLer.getQueryParameter(this.bBHqyf));
        }
        L lRjljd6i3 = rjljd6i();
        if (lRjljd6i3 != null) {
            lRjljd6i3.zPJpxWz(uriSMxPLer.getQueryParameter(this.xnFvJEz));
        }
        X xQLLw0g2 = qLLw0g();
        if (xQLLw0g2 != null) {
            xQLLw0g2.zPJpxWz(uriSMxPLer.getQueryParameter(this.cOkM2));
        }
    }

    public final void mTWLV(Uri uri) {
        osx7Pl0E(new X(uri.getQueryParameter("payee"), null, null, null, null, null, KPH7ZX6.eszJ2B0a.rtsRj(uri.getQueryParameter("payee")), null, null, null, null, null, null, null, null, null, null, null, null, 524192, null));
        ivfTYNl(new S(uri.getQueryParameter(p497q7.SFMiYa.EDC_TID), Double.valueOf(yxejkub(uri.getQueryParameter("am"))), rJCQt16(uri.getQueryParameter("am")), uri.getQueryParameter("tn"), null, uri.getQueryParameter("cu"), uri.getQueryParameter("purpose"), null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, 2097040, null));
        n84TFkA9(uri);
    }

    public final void n84TFkA9(Uri uri) {
        String queryParameter;
        X xQLLw0g = qLLw0g();
        if (xQLLw0g != null) {
            String strYxejkub = xQLLw0g.yxejkub();
            if (strYxejkub == null || StringsKt.isBlank(strYxejkub) || !((queryParameter = uri.getQueryParameter("pyPh")) == null || StringsKt.isBlank(queryParameter))) {
                xQLLw0g.mTWLV(uri.getQueryParameter("pyPh"));
            }
        }
    }

    public final z oyaOvpOs(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        bsO5Vo(uri);
        jAM6dcNA(uri);
        return this;
    }

    public final String rJCQt16(String str) {
        return String.valueOf(yxejkub(str));
    }

    public final void rtsRj(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        aXYSYCVY(parcel, i10);
        parcel.writeParcelable(this.sRtu3PUY, i10);
        parcel.writeString(this.ytgMq);
        parcel.writeString(this.lw3QOa);
        parcel.writeString(this.qLTwSRg);
        parcel.writeValue(this.kEFka3);
    }

    public final Uri sMxPLer(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return Uri.parse(KPH7ZX6.eszJ2B0a.oyaOvpOs(uri.toString()));
        } catch (Exception unused) {
            return uri;
        }
    }

    @Override // com.paytmbank.bankmt.Q, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        aunfN.aXYSYCVY(this, dest, i10);
    }

    public final double yxejkub(String str) {
        if (str != null) {
            return KPH7ZX6.eszJ2B0a.n84TFkA9(StringsKt.trim((CharSequence) str).toString());
        }
        return 0.0d;
    }

    public z() {
        this(null);
    }
}
