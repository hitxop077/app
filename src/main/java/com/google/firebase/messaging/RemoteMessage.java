package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new YcaGN();
    public Bundle njNibPNp;
    public Map vo5p9AUA;

    public RemoteMessage(Bundle bundle) {
        this.njNibPNp = bundle;
    }

    public long egsKh() {
        Object obj = this.njNibPNp.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0L;
        }
    }

    public String q1ORKN() {
        return this.njNibPNp.getString("from");
    }

    public Map qLLw0g() {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = N1vNRFSd.MY3jR.eszJ2B0a(this.njNibPNp);
        }
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        YcaGN.eLbhX59K(this, parcel, i10);
    }

    public String yxejkub() {
        String string = this.njNibPNp.getString("google.message_id");
        return string == null ? this.njNibPNp.getString("message_id") : string;
    }
}
