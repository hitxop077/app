package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XR9Xco implements KPH7ZX6 {
    public boolean dUI84;
    public final Context eszJ2B0a;
    public boolean ivfTYNl;
    public boolean oZ7qYn;
    public boolean rjljd6i;
    public final caylqlz.JQAVH aXYSYCVY = new caylqlz.JQAVH();
    public int eLbhX59K = 0;
    public long zDWsfFRp = SprintConfig.DEFAULT_CACHE_TIMEOUT;
    public caylqlz.NUIvmoc osx7Pl0E = caylqlz.NUIvmoc.eszJ2B0a;

    public XR9Xco(Context context) {
        this.eszJ2B0a = context;
    }

    public void aXYSYCVY(Context context, int i10, caylqlz.NUIvmoc nUIvmoc, boolean z10, q57uv07c.JmXmcSi jmXmcSi, Handler handler, q57uv07c.AXWzg4r aXWzg4r, ArrayList arrayList) {
        int i11;
        int i12;
        arrayList.add(new q57uv07c.O0DWnU(context, rjljd6i(), nUIvmoc, z10, handler, aXWzg4r, jmXmcSi));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (LV4CzgpJ) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, q57uv07c.AXWzg4r.class, q57uv07c.JmXmcSi.class).newInstance(handler, aXWzg4r, jmXmcSi));
                    t3jmd7k.O5Z56VT6.osx7Pl0E("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating Opus extension", e10);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i12 = i11 + 1;
                try {
                    arrayList.add(i11, (LV4CzgpJ) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, q57uv07c.AXWzg4r.class, q57uv07c.JmXmcSi.class).newInstance(handler, aXWzg4r, jmXmcSi));
                    t3jmd7k.O5Z56VT6.osx7Pl0E("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (ClassNotFoundException unused3) {
                    i11 = i12;
                    i12 = i11;
                }
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating FLAC extension", e11);
            }
        } catch (ClassNotFoundException unused4) {
        }
        try {
            arrayList.add(i12, (LV4CzgpJ) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, q57uv07c.AXWzg4r.class, q57uv07c.JmXmcSi.class).newInstance(handler, aXWzg4r, jmXmcSi));
            t3jmd7k.O5Z56VT6.osx7Pl0E("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
        } catch (ClassNotFoundException unused5) {
        } catch (Exception e12) {
            throw new RuntimeException("Error instantiating FFmpeg extension", e12);
        }
    }

    public void dUI84(Context context, ce98vs.SFMiYa sFMiYa, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new ce98vs.U080F(sFMiYa, looper));
    }

    public q57uv07c.JmXmcSi eLbhX59K(Context context, boolean z10, boolean z11, boolean z12) {
        return new q57uv07c.ZKBAd.N1vNRFSd().dUI84(q57uv07c.GU39Hcg.eLbhX59K(context)).rjljd6i(z10).oZ7qYn(z11).zPJpxWz(z12 ? 1 : 0).osx7Pl0E();
    }

    @Override // com.google.android.exoplayer2.KPH7ZX6
    public LV4CzgpJ[] eszJ2B0a(Handler handler, tbabm.H8UuVVi h8UuVVi, q57uv07c.AXWzg4r aXWzg4r, ce98vs.SFMiYa sFMiYa, zo31g.LNd998w lNd998w) {
        Handler handler2;
        ArrayList arrayList = new ArrayList();
        oZ7qYn(this.eszJ2B0a, this.eLbhX59K, this.osx7Pl0E, this.ivfTYNl, handler, h8UuVVi, this.zDWsfFRp, arrayList);
        q57uv07c.JmXmcSi jmXmcSiELbhX59K = eLbhX59K(this.eszJ2B0a, this.dUI84, this.oZ7qYn, this.rjljd6i);
        if (jmXmcSiELbhX59K != null) {
            handler2 = handler;
            aXYSYCVY(this.eszJ2B0a, this.eLbhX59K, this.osx7Pl0E, this.ivfTYNl, jmXmcSiELbhX59K, handler2, aXWzg4r, arrayList);
        } else {
            handler2 = handler;
        }
        dUI84(this.eszJ2B0a, sFMiYa, handler2.getLooper(), this.eLbhX59K, arrayList);
        ivfTYNl(this.eszJ2B0a, lNd998w, handler2.getLooper(), this.eLbhX59K, arrayList);
        zDWsfFRp(this.eszJ2B0a, this.eLbhX59K, arrayList);
        osx7Pl0E(this.eszJ2B0a, handler2, this.eLbhX59K, arrayList);
        return (LV4CzgpJ[]) arrayList.toArray(new LV4CzgpJ[0]);
    }

    public void ivfTYNl(Context context, zo31g.LNd998w lNd998w, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.MY3jR(lNd998w, looper));
    }

    public void oZ7qYn(Context context, int i10, caylqlz.NUIvmoc nUIvmoc, boolean z10, Handler handler, tbabm.H8UuVVi h8UuVVi, long j10, ArrayList arrayList) {
        String str;
        int i11;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new tbabm.GU39Hcg(context, rjljd6i(), nUIvmoc, j10, z10, handler, h8UuVVi, 50));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (LV4CzgpJ) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, tbabm.H8UuVVi.class, cls).newInstance(Long.valueOf(j10), handler, h8UuVVi, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        t3jmd7k.O5Z56VT6.osx7Pl0E(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i11;
                        i11 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (ClassNotFoundException unused3) {
                str = "DefaultRenderersFactory";
            }
            try {
                arrayList.add(i11, (LV4CzgpJ) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, tbabm.H8UuVVi.class, cls).newInstance(Long.valueOf(j10), handler, h8UuVVi, 50));
                t3jmd7k.O5Z56VT6.osx7Pl0E(str, "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused4) {
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating AV1 extension", e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Error instantiating VP9 extension", e11);
        }
    }

    public caylqlz.Bv3FS.AAnYcst rjljd6i() {
        return this.aXYSYCVY;
    }

    public void zDWsfFRp(Context context, int i10, ArrayList arrayList) {
        arrayList.add(new qukrtz9r.AAnYcst());
    }

    public void osx7Pl0E(Context context, Handler handler, int i10, ArrayList arrayList) {
    }
}
