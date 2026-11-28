package com.google.android.exoplayer2.drm;

import android.net.Uri;
import ay2txtgj.PGzD6265;
import ay2txtgj.XR9Xco;
import com.google.android.exoplayer2.HUx1xD;
import com.google.common.collect.Acgsei;
import java.util.Map;
import t3jmd7k.YcaGN;
import zy642j.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements Gyx10a {
    public HUx1xD.XbU7b aXYSYCVY;
    public XbU7b eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public String ivfTYNl;
    public PGzD6265.AAnYcst zDWsfFRp;

    public final XbU7b aXYSYCVY(HUx1xD.XbU7b xbU7b) {
        PGzD6265.AAnYcst aAnYcstELbhX59K = this.zDWsfFRp;
        if (aAnYcstELbhX59K == null) {
            aAnYcstELbhX59K = new XR9Xco.AAnYcst().eLbhX59K(this.ivfTYNl);
        }
        Uri uri = xbU7b.eLbhX59K;
        Bv3FS bv3FS = new Bv3FS(uri == null ? null : uri.toString(), xbU7b.oZ7qYn, aAnYcstELbhX59K);
        Acgsei it2 = xbU7b.ivfTYNl.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            bv3FS.ivfTYNl((String) entry.getKey(), (String) entry.getValue());
        }
        AAnYcst aAnYcstEszJ2B0a = new AAnYcst.C0841AAnYcst().ivfTYNl(xbU7b.eszJ2B0a, Lx1jI.zDWsfFRp).aXYSYCVY(xbU7b.osx7Pl0E).eLbhX59K(xbU7b.dUI84).zDWsfFRp(com.google.common.primitives.LNd998w.zPJpxWz(xbU7b.zPJpxWz)).eszJ2B0a(bv3FS);
        aAnYcstEszJ2B0a.fk0tr(0, xbU7b.eLbhX59K());
        return aAnYcstEszJ2B0a;
    }

    @Override // zy642j.Gyx10a
    public XbU7b eszJ2B0a(HUx1xD hUx1xD) {
        XbU7b xbU7b;
        t3jmd7k.MY3jR.ivfTYNl(hUx1xD.vo5p9AUA);
        HUx1xD.XbU7b xbU7b2 = hUx1xD.vo5p9AUA.eLbhX59K;
        if (xbU7b2 == null || YcaGN.eszJ2B0a < 18) {
            return XbU7b.eszJ2B0a;
        }
        synchronized (this.eszJ2B0a) {
            try {
                if (!YcaGN.eLbhX59K(xbU7b2, this.aXYSYCVY)) {
                    this.aXYSYCVY = xbU7b2;
                    this.eLbhX59K = aXYSYCVY(xbU7b2);
                }
                xbU7b = (XbU7b) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xbU7b;
    }
}
