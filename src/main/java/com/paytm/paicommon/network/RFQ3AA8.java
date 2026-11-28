package com.paytm.paicommon.network;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public Gson eszJ2B0a;

    public RFQ3AA8(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.eszJ2B0a = gson;
    }

    public final Object eszJ2B0a(String str, Class cls, p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        try {
            if (Intrinsics.areEqual(cls, String.class)) {
                return str;
            }
            if (str != null && cls != null) {
                return this.eszJ2B0a.fromJson(str, (Type) cls);
            }
            return null;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).uYRSwDm(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
            return null;
        }
    }
}
