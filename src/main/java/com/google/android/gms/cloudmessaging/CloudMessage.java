package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import ap6shhu.AAnYcst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class CloudMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloudMessage> CREATOR = new AAnYcst();
    public final Intent njNibPNp;

    public CloudMessage(Intent intent) {
        this.njNibPNp = intent;
    }

    public Intent qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final Integer yxejkub() {
        if (this.njNibPNp.hasExtra("google.product_id")) {
            return Integer.valueOf(this.njNibPNp.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    public String q1ORKN() {
        String stringExtra = this.njNibPNp.getStringExtra(YiyAhAFssd.iancHCLDMdEYw);
        return stringExtra == null ? this.njNibPNp.getStringExtra("message_id") : stringExtra;
    }
}
