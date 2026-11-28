package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.paytm.network.E2EEnvelopeEncryptor;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r {
    public final String aXYSYCVY;
    public final Context eLbhX59K;
    public final com.google.android.play.integrity.internal.FsJiNjAN eszJ2B0a;
    public final AjKBk ivfTYNl;
    public final com.google.android.play.integrity.internal.XbU7b osx7Pl0E;
    public final RkdvoZ zDWsfFRp;

    public AXWzg4r(Context context, com.google.android.play.integrity.internal.FsJiNjAN fsJiNjAN, RkdvoZ rkdvoZ, AjKBk ajKBk) {
        this.aXYSYCVY = context.getPackageName();
        this.eszJ2B0a = fsJiNjAN;
        this.zDWsfFRp = rkdvoZ;
        this.ivfTYNl = ajKBk;
        this.eLbhX59K = context;
        if (com.google.android.play.integrity.internal.JQAVH.aXYSYCVY(context)) {
            this.osx7Pl0E = new com.google.android.play.integrity.internal.XbU7b(context, fsJiNjAN, "IntegrityService", JmXmcSi.eszJ2B0a, new com.google.android.play.integrity.internal.ZnYtB8l() { // from class: com.google.android.play.core.integrity.VI3TfJlk
                @Override // com.google.android.play.integrity.internal.ZnYtB8l
                public final Object eszJ2B0a(IBinder iBinder) {
                    return com.google.android.play.integrity.internal.UvR31Td.ouycaSm(iBinder);
                }
            }, null);
        } else {
            fsJiNjAN.aXYSYCVY("Phonesky is not installed.", new Object[0]);
            this.osx7Pl0E = null;
        }
    }

    public static /* bridge */ /* synthetic */ Bundle eszJ2B0a(AXWzg4r aXWzg4r, byte[] bArr, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", aXWzg4r.aXYSYCVY);
        bundle.putByteArray(E2EEnvelopeEncryptor.INNER_NONCE_KEY, bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.GMtmhHQ.aXYSYCVY(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.GMtmhHQ.eszJ2B0a(arrayList)));
        return bundle;
    }

    public final Task aXYSYCVY(IntegrityTokenRequest integrityTokenRequest) {
        if (this.osx7Pl0E == null) {
            return a4dh7ol.Lx1jI.ivfTYNl(new MY3jR(-2, false, null));
        }
        if (com.google.android.play.integrity.internal.JQAVH.eszJ2B0a(this.eLbhX59K) < 82380000) {
            return a4dh7ol.Lx1jI.ivfTYNl(new MY3jR(-14, false, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.aXYSYCVY(), 10);
            Long lEszJ2B0a = integrityTokenRequest.eszJ2B0a();
            this.eszJ2B0a.zDWsfFRp("requestIntegrityToken(%s)", integrityTokenRequest);
            a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
            this.osx7Pl0E.n84TFkA9(new Gyx10a(this, hicDZW, bArrDecode, lEszJ2B0a, hicDZW, integrityTokenRequest), hicDZW);
            return hicDZW.eszJ2B0a();
        } catch (IllegalArgumentException e10) {
            return a4dh7ol.Lx1jI.ivfTYNl(new MY3jR(-13, false, e10));
        }
    }
}
