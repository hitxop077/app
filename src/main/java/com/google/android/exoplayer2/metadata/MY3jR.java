package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.U080F;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import t3jmd7k.YcaGN;
import zo31g.AAnYcst;
import zo31g.LNd998w;
import zo31g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends U080F implements Handler.Callback {
    public Metadata aunfN;
    public final LNd998w cOkM2;
    public long gzG2nSGx;
    public boolean kEFka3;
    public zo31g.MY3jR lw3QOa;
    public long nhkrxQ;
    public boolean qLTwSRg;
    public final Handler sRtu3PUY;
    public final AAnYcst xnFvJEz;
    public final RFQ3AA8 ytgMq;

    public MY3jR(LNd998w lNd998w, Looper looper) {
        this(lNd998w, looper, AAnYcst.eszJ2B0a);
    }

    @Override // com.google.android.exoplayer2.U080F
    public void aNB31q() {
        this.aunfN = null;
        this.gzG2nSGx = -9223372036854775807L;
        this.lw3QOa = null;
    }

    @Override // com.google.android.exoplayer2.GAJbYy
    public int aXYSYCVY(LzHtV lzHtV) {
        if (this.xnFvJEz.aXYSYCVY(lzHtV)) {
            return GAJbYy.oZ7qYn(lzHtV.vzUOf == 0 ? 4 : 2);
        }
        return GAJbYy.oZ7qYn(0);
    }

    public final void akPTh9t(Metadata metadata) {
        this.cOkM2.onMetadata(metadata);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eLbhX59K() {
        return this.kEFka3;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        akPTh9t((Metadata) message.obj);
        return true;
    }

    public final void htsFy() {
        if (this.qLTwSRg || this.aunfN != null) {
            return;
        }
        this.ytgMq.zPJpxWz();
        ANa7XE aNa7XED3penA = d3penA();
        int iGOqrBax = gOqrBax(aNa7XED3penA, this.ytgMq, 0);
        if (iGOqrBax != -4) {
            if (iGOqrBax == -5) {
                this.nhkrxQ = ((LzHtV) t3jmd7k.MY3jR.ivfTYNl(aNa7XED3penA.aXYSYCVY)).sRtu3PUY;
                return;
            }
            return;
        }
        if (this.ytgMq.yxejkub()) {
            this.qLTwSRg = true;
            return;
        }
        RFQ3AA8 rfq3aa8 = this.ytgMq;
        rfq3aa8.dNE3s = this.nhkrxQ;
        rfq3aa8.n84TFkA9();
        Metadata metadataEszJ2B0a = ((zo31g.MY3jR) YcaGN.zPJpxWz(this.lw3QOa)).eszJ2B0a(this.ytgMq);
        if (metadataEszJ2B0a != null) {
            ArrayList arrayList = new ArrayList(metadataEszJ2B0a.zDWsfFRp());
            kOOHmYh(metadataEszJ2B0a, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.aunfN = new Metadata(arrayList);
            this.gzG2nSGx = this.ytgMq.xINpNt2d;
        }
    }

    public final void kOOHmYh(Metadata metadata, List list) {
        for (int i10 = 0; i10 < metadata.zDWsfFRp(); i10++) {
            LzHtV lzHtVJAMNa31d = metadata.eLbhX59K(i10).jAMNa31d();
            if (lzHtVJAMNa31d == null || !this.xnFvJEz.aXYSYCVY(lzHtVJAMNa31d)) {
                list.add(metadata.eLbhX59K(i10));
            } else {
                zo31g.MY3jR mY3jRELbhX59K = this.xnFvJEz.eLbhX59K(lzHtVJAMNa31d);
                byte[] bArr = (byte[]) t3jmd7k.MY3jR.ivfTYNl(metadata.eLbhX59K(i10).k3b39g5());
                this.ytgMq.zPJpxWz();
                this.ytgMq.oyaOvpOs(bArr.length);
                ((ByteBuffer) YcaGN.zPJpxWz(this.ytgMq.gmzPK)).put(bArr);
                this.ytgMq.n84TFkA9();
                Metadata metadataEszJ2B0a = mY3jRELbhX59K.eszJ2B0a(this.ytgMq);
                if (metadataEszJ2B0a != null) {
                    kOOHmYh(metadataEszJ2B0a, list);
                }
            }
        }
    }

    public final boolean oqgjooY(long j10) {
        boolean z10;
        Metadata metadata = this.aunfN;
        if (metadata == null || this.gzG2nSGx > j10) {
            z10 = false;
        } else {
            wZvYQ(metadata);
            this.aunfN = null;
            this.gzG2nSGx = -9223372036854775807L;
            z10 = true;
        }
        if (this.qLTwSRg && this.aunfN == null) {
            this.kEFka3 = true;
        }
        return z10;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public void rJCQt16(long j10, long j11) {
        boolean zOqgjooY = true;
        while (zOqgjooY) {
            htsFy();
            zOqgjooY = oqgjooY(j10);
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) {
        this.aunfN = null;
        this.gzG2nSGx = -9223372036854775807L;
        this.qLTwSRg = false;
        this.kEFka3 = false;
    }

    public final void wZvYQ(Metadata metadata) {
        Handler handler = this.sRtu3PUY;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            akPTh9t(metadata);
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void yiLiUsMh(LzHtV[] lzHtVArr, long j10, long j11) {
        this.lw3QOa = this.xnFvJEz.eLbhX59K(lzHtVArr[0]);
    }

    public MY3jR(LNd998w lNd998w, Looper looper, AAnYcst aAnYcst) {
        super(5);
        this.cOkM2 = (LNd998w) t3jmd7k.MY3jR.ivfTYNl(lNd998w);
        this.sRtu3PUY = looper == null ? null : YcaGN.oyaOvpOs(looper, this);
        this.xnFvJEz = (AAnYcst) t3jmd7k.MY3jR.ivfTYNl(aAnYcst);
        this.ytgMq = new RFQ3AA8();
        this.gzG2nSGx = -9223372036854775807L;
    }
}
