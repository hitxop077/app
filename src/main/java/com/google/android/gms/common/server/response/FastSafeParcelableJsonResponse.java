package com.google.android.gms.common.server.response;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Object eLbhX59K(String str) {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        FastJsonResponse fastJsonResponse = (FastJsonResponse) obj;
        for (FastJsonResponse.Field field : eszJ2B0a().values()) {
            if (zDWsfFRp(field)) {
                if (!fastJsonResponse.zDWsfFRp(field) || !Lx1jI.eszJ2B0a(aXYSYCVY(field), fastJsonResponse.aXYSYCVY(field))) {
                    return false;
                }
            } else if (fastJsonResponse.zDWsfFRp(field)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (FastJsonResponse.Field field : eszJ2B0a().values()) {
            if (zDWsfFRp(field)) {
                iHashCode = (iHashCode * 31) + VVpVRy.uTIfLNK0(aXYSYCVY(field)).hashCode();
            }
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean ivfTYNl(String str) {
        return false;
    }
}
