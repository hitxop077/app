package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.Task;
import com.paytm.network.E2EEnvelopeEncryptor;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kuh1mAB7 {
    public final String aXYSYCVY;
    public final a4dh7ol.HicDZW eLbhX59K;
    public final com.google.android.play.integrity.internal.FsJiNjAN eszJ2B0a;
    public final AjKBk ivfTYNl;
    public final com.google.android.play.integrity.internal.XbU7b osx7Pl0E;
    public final RkdvoZ zDWsfFRp;

    public Kuh1mAB7(Context context, com.google.android.play.integrity.internal.FsJiNjAN fsJiNjAN, RkdvoZ rkdvoZ, AjKBk ajKBk) {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.eLbhX59K = hicDZW;
        this.aXYSYCVY = context.getPackageName();
        this.eszJ2B0a = fsJiNjAN;
        this.zDWsfFRp = rkdvoZ;
        this.ivfTYNl = ajKBk;
        com.google.android.play.integrity.internal.XbU7b xbU7b = new com.google.android.play.integrity.internal.XbU7b(context, fsJiNjAN, "ExpressIntegrityService", ECK8f.eszJ2B0a, new com.google.android.play.integrity.internal.ZnYtB8l() { // from class: com.google.android.play.core.integrity.I1KGSb0S
            @Override // com.google.android.play.integrity.internal.ZnYtB8l
            public final Object eszJ2B0a(IBinder iBinder) {
                return com.google.android.play.integrity.internal.AfGFIA.ouycaSm(iBinder);
            }
        }, null);
        this.osx7Pl0E = xbU7b;
        xbU7b.eLbhX59K().post(new UjGBKKw(this, hicDZW, context));
    }

    public static /* bridge */ /* synthetic */ Bundle aXYSYCVY(Kuh1mAB7 kuh1mAB7, long j10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", kuh1mAB7.aXYSYCVY);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i10);
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.GMtmhHQ.aXYSYCVY(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.GMtmhHQ.eszJ2B0a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Bundle eszJ2B0a(Kuh1mAB7 kuh1mAB7, RFQ3AA8.N1vNRFSd n1vNRFSd, long j10, long j11, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", kuh1mAB7.aXYSYCVY);
        bundle.putLong("cloud.prj", j10);
        bundle.putString(E2EEnvelopeEncryptor.INNER_NONCE_KEY, n1vNRFSd.aXYSYCVY());
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i10);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(n1vNRFSd.eLbhX59K()));
        ArrayList arrayList = new ArrayList();
        com.google.android.play.integrity.internal.GMtmhHQ.aXYSYCVY(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(com.google.android.play.integrity.internal.GMtmhHQ.eszJ2B0a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean q1ORKN(Kuh1mAB7 kuh1mAB7, int i10) {
        a4dh7ol.HicDZW hicDZW = kuh1mAB7.eLbhX59K;
        if (hicDZW.eszJ2B0a().jAM6dcNA()) {
            return ((Integer) hicDZW.eszJ2B0a().uYRSwDm()).intValue() < (i10 == 0 ? 83420000 : 83830000);
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean uTIfLNK0(Kuh1mAB7 kuh1mAB7) {
        a4dh7ol.HicDZW hicDZW = kuh1mAB7.eLbhX59K;
        return hicDZW.eszJ2B0a().jAM6dcNA() && ((Integer) hicDZW.eszJ2B0a().uYRSwDm()).intValue() == 0;
    }

    public final Task eLbhX59K(Activity activity, Bundle bundle) {
        int i10 = bundle.getInt("dialog.intent.type");
        this.eszJ2B0a.zDWsfFRp("requestAndShowDialog(%s)", Integer.valueOf(i10));
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.osx7Pl0E.n84TFkA9(new O0DWnU(this, hicDZW, bundle, activity, hicDZW, i10), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task ivfTYNl(RFQ3AA8.AAnYcst aAnYcst) {
        if (!aAnYcst.eLbhX59K().aXYSYCVY(aAnYcst.zDWsfFRp())) {
            return a4dh7ol.Lx1jI.osx7Pl0E(0);
        }
        aAnYcst.eLbhX59K().eszJ2B0a(true);
        Activity activityEszJ2B0a = aAnYcst.eszJ2B0a();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", aAnYcst.zDWsfFRp());
        bundle.putString("package.name", this.aXYSYCVY);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        aAnYcst.eLbhX59K();
        RFQ3AA8.AAnYcst.AbstractC0861AAnYcst abstractC0861AAnYcstELbhX59K = aAnYcst.eLbhX59K();
        if (abstractC0861AAnYcstELbhX59K instanceof RFQ3AA8.AAnYcst.AbstractC0861AAnYcst.MY3jR) {
            bundle.putInt("error.to.remediate", ((RFQ3AA8.AAnYcst.AbstractC0861AAnYcst.MY3jR) abstractC0861AAnYcstELbhX59K).eLbhX59K().getErrorCode());
        }
        return eLbhX59K(activityEszJ2B0a, bundle);
    }

    public final Task osx7Pl0E(long j10, int i10) {
        this.eszJ2B0a.zDWsfFRp("warmUpIntegrityToken(%s)", Long.valueOf(j10));
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.osx7Pl0E.n84TFkA9(new QChIE25g(this, hicDZW, i10, j10, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task zDWsfFRp(RFQ3AA8.N1vNRFSd n1vNRFSd, long j10, long j11, int i10) {
        this.eszJ2B0a.zDWsfFRp("requestExpressIntegrityToken(%s)", Long.valueOf(j11));
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.osx7Pl0E.n84TFkA9(new UvR31Td(this, hicDZW, i10, n1vNRFSd, j10, j11, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }
}
