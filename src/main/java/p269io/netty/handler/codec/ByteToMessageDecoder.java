package p269io.netty.handler.codec;

import Aa.Bv3FS;
import Aa.QLaNltKD;
import Aa.VI3TfJlk;
import Aa.VVpVRy;
import Da.LNd998w;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.IntCompanionObject;
import p269io.netty.channel.Gyx10a;
import p269io.netty.util.internal.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ByteToMessageDecoder extends Gyx10a {
    public boolean fdmP9GD;
    public Bv3FS gmzPK;
    public boolean pz7TsV;
    public Queue vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public int zigsCJW;
    public static final RFQ3AA8 ca3iT = new MY3jR();
    public static final RFQ3AA8 bBHqyf = new AAnYcst();
    public RFQ3AA8 zYD7SXW6 = ca3iT;
    public byte dNE3s = 0;
    public int i2VlO = 16;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        @Override // io.netty.handler.codec.ByteToMessageDecoder.RFQ3AA8
        public Bv3FS eszJ2B0a(VVpVRy vVpVRy, Bv3FS bv3FS, Bv3FS bv3FS2) throws Throwable {
            Throwable th2;
            VI3TfJlk vI3TfJlkIxFdeR;
            if (bv3FS == bv3FS2) {
                bv3FS2.release();
                return bv3FS;
            }
            if (!bv3FS.isReadable()) {
                bv3FS.release();
                return bv3FS2;
            }
            VI3TfJlk vI3TfJlk = null;
            try {
                if ((bv3FS instanceof VI3TfJlk) && bv3FS.refCnt() == 1) {
                    vI3TfJlkIxFdeR = (VI3TfJlk) bv3FS;
                    try {
                        if (vI3TfJlkIxFdeR.writerIndex() != vI3TfJlkIxFdeR.capacity()) {
                            vI3TfJlkIxFdeR.capacity(vI3TfJlkIxFdeR.writerIndex());
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (bv3FS2 != null) {
                            bv3FS2.release();
                            if (vI3TfJlkIxFdeR != null && vI3TfJlkIxFdeR != bv3FS) {
                                vI3TfJlkIxFdeR.release();
                            }
                        }
                        throw th2;
                    }
                } else {
                    vI3TfJlkIxFdeR = vVpVRy.compositeBuffer(IntCompanionObject.MAX_VALUE).ixFdeR(true, bv3FS);
                }
                vI3TfJlk = vI3TfJlkIxFdeR;
                vI3TfJlk.ixFdeR(true, bv3FS2);
                return vI3TfJlk;
            } catch (Throwable th4) {
                VI3TfJlk vI3TfJlk2 = vI3TfJlk;
                th2 = th4;
                vI3TfJlkIxFdeR = vI3TfJlk2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        @Override // io.netty.handler.codec.ByteToMessageDecoder.RFQ3AA8
        public Bv3FS eszJ2B0a(VVpVRy vVpVRy, Bv3FS bv3FS, Bv3FS bv3FS2) {
            if (bv3FS == bv3FS2) {
                bv3FS2.release();
                return bv3FS;
            }
            if (!bv3FS.isReadable() && bv3FS2.isContiguous()) {
                bv3FS.release();
                return bv3FS2;
            }
            try {
                int i10 = bv3FS2.readableBytes();
                if (i10 <= bv3FS.maxWritableBytes() && (i10 <= bv3FS.maxFastWritableBytes() || bv3FS.refCnt() <= 1)) {
                    if (!bv3FS.isReadOnly()) {
                        bv3FS.writeBytes(bv3FS2, bv3FS2.readerIndex(), i10);
                        bv3FS2.readerIndex(bv3FS2.writerIndex());
                        return bv3FS;
                    }
                }
                return ByteToMessageDecoder.wtGiK9b(vVpVRy, bv3FS, bv3FS2);
            } finally {
                bv3FS2.release();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        Bv3FS eszJ2B0a(VVpVRy vVpVRy, Bv3FS bv3FS, Bv3FS bv3FS2);
    }

    public ByteToMessageDecoder() {
        eLbhX59K();
    }

    public static void gA0EO(p269io.netty.channel.VVpVRy vVpVRy, List list, int i10) {
        if (list instanceof Da.AAnYcst) {
            jdF33N(vVpVRy, (Da.AAnYcst) list, i10);
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            vVpVRy.bsO5Vo(list.get(i11));
        }
    }

    public static void jdF33N(p269io.netty.channel.VVpVRy vVpVRy, Da.AAnYcst aAnYcst, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            vVpVRy.bsO5Vo(aAnYcst.ivfTYNl(i11));
        }
    }

    public static Bv3FS wtGiK9b(VVpVRy vVpVRy, Bv3FS bv3FS, Bv3FS bv3FS2) {
        int i10 = bv3FS.readableBytes();
        int i11 = bv3FS2.readableBytes();
        int i12 = i10 + i11;
        Bv3FS bv3FSBuffer = vVpVRy.buffer(vVpVRy.calculateNewCapacity(i12, IntCompanionObject.MAX_VALUE));
        try {
            bv3FSBuffer.setBytes(0, bv3FS, bv3FS.readerIndex(), i10).setBytes(i10, bv3FS2, bv3FS2.readerIndex(), i11).writerIndex(i12);
            bv3FS2.readerIndex(bv3FS2.writerIndex());
            bv3FS.release();
            return bv3FSBuffer;
        } catch (Throwable th2) {
            bv3FSBuffer.release();
            throw th2;
        }
    }

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public void aXYSYCVY(p269io.netty.channel.VVpVRy vVpVRy) {
        this.zigsCJW = 0;
        nyeBEo();
        if (this.pz7TsV && !this.vskcqLTQ && !vVpVRy.dUI84().config().dUI84()) {
            vVpVRy.read();
        }
        this.vskcqLTQ = false;
        this.pz7TsV = false;
        vVpVRy.gA0EO();
    }

    public void bsO5Vo(p269io.netty.channel.VVpVRy vVpVRy, List list) {
        Bv3FS bv3FS = this.gmzPK;
        if (bv3FS == null) {
            mK94T(vVpVRy, QLaNltKD.zDWsfFRp, list);
            return;
        }
        oyaOvpOs(vVpVRy, bv3FS, list);
        if (vVpVRy.ydGaB1bU()) {
            return;
        }
        Bv3FS bv3FS2 = this.gmzPK;
        if (bv3FS2 == null) {
            bv3FS2 = QLaNltKD.zDWsfFRp;
        }
        mK94T(vVpVRy, bv3FS2, list);
    }

    public final void c1pvtY(p269io.netty.channel.VVpVRy vVpVRy, boolean z10) {
        Da.AAnYcst aAnYcstQ1ORKN = Da.AAnYcst.q1ORKN();
        try {
            try {
                bsO5Vo(vVpVRy, aAnYcstQ1ORKN);
                try {
                    Bv3FS bv3FS = this.gmzPK;
                    if (bv3FS != null) {
                        bv3FS.release();
                        this.gmzPK = null;
                    }
                    int size = aAnYcstQ1ORKN.size();
                    jdF33N(vVpVRy, aAnYcstQ1ORKN, size);
                    if (size > 0) {
                        vVpVRy.gA0EO();
                    }
                    if (z10) {
                        vVpVRy.fIz14cTt();
                    }
                } finally {
                    aAnYcstQ1ORKN.yxejkub();
                }
            } catch (LNd998w e10) {
                throw e10;
            } catch (Exception e11) {
                throw new LNd998w(e11);
            }
        } catch (Throwable th2) {
            try {
                Bv3FS bv3FS2 = this.gmzPK;
                if (bv3FS2 != null) {
                    bv3FS2.release();
                    this.gmzPK = null;
                }
                int size2 = aAnYcstQ1ORKN.size();
                jdF33N(vVpVRy, aAnYcstQ1ORKN, size2);
                if (size2 > 0) {
                    vVpVRy.gA0EO();
                }
                if (z10) {
                    vVpVRy.fIz14cTt();
                }
                throw th2;
            } finally {
                aAnYcstQ1ORKN.yxejkub();
            }
        }
    }

    public abstract void eImdmIyv(p269io.netty.channel.VVpVRy vVpVRy, Bv3FS bv3FS, List list);

    public final void eTQUrp(p269io.netty.channel.VVpVRy vVpVRy, Bv3FS bv3FS, List list) {
        boolean zIsEmpty;
        byte b10 = 1;
        this.dNE3s = (byte) 1;
        try {
            eImdmIyv(vVpVRy, bv3FS, list);
            if (this.vo5p9AUA != null) {
                if (!zIsEmpty) {
                    return;
                }
            }
        } finally {
            if (this.vo5p9AUA == null || this.vo5p9AUA.isEmpty()) {
                b10 = this.dNE3s != 2 ? (byte) 0 : (byte) 1;
                this.dNE3s = (byte) 0;
                if (b10 != 0) {
                    gA0EO(vVpVRy, list, list.size());
                    list.clear();
                    q1ORKN(vVpVRy);
                }
            }
        }
    }

    public void mK94T(p269io.netty.channel.VVpVRy vVpVRy, Bv3FS bv3FS, List list) {
        if (bv3FS.isReadable()) {
            eTQUrp(vVpVRy, bv3FS, list);
        }
    }

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public void mTWLV(p269io.netty.channel.VVpVRy vVpVRy) {
        c1pvtY(vVpVRy, true);
    }

    public final void nyeBEo() {
        Bv3FS bv3FS = this.gmzPK;
        if (bv3FS == null || this.fdmP9GD || bv3FS.refCnt() != 1) {
            return;
        }
        this.gmzPK.discardSomeReadBytes();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0051 */
    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void osx7Pl0E(p269io.netty.channel.VVpVRy r9, java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.netty.handler.codec.ByteToMessageDecoder.osx7Pl0E(io.netty.channel.VVpVRy, java.lang.Object):void");
    }

    public void oyaOvpOs(p269io.netty.channel.VVpVRy vVpVRy, Bv3FS bv3FS, List list) {
        while (bv3FS.isReadable()) {
            try {
                int size = list.size();
                if (size > 0) {
                    gA0EO(vVpVRy, list, size);
                    list.clear();
                    if (vVpVRy.ydGaB1bU()) {
                        return;
                    }
                }
                int i10 = bv3FS.readableBytes();
                eTQUrp(vVpVRy, bv3FS, list);
                if (vVpVRy.ydGaB1bU()) {
                    return;
                }
                if (list.isEmpty()) {
                    if (i10 == bv3FS.readableBytes()) {
                        return;
                    }
                } else {
                    if (i10 == bv3FS.readableBytes()) {
                        throw new LNd998w(H8UuVVi.oZ7qYn(getClass()) + ".decode() did not read anything but decoded a message.");
                    }
                    if (z3luKc()) {
                        return;
                    }
                }
            } catch (LNd998w e10) {
                throw e10;
            } catch (Exception e11) {
                throw new LNd998w(e11);
            }
        }
    }

    @Override // p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
    public final void q1ORKN(p269io.netty.channel.VVpVRy vVpVRy) {
        if (this.dNE3s == 1) {
            this.dNE3s = (byte) 2;
            return;
        }
        Bv3FS bv3FS = this.gmzPK;
        if (bv3FS != null) {
            this.gmzPK = null;
            this.zigsCJW = 0;
            if (bv3FS.readableBytes() > 0) {
                vVpVRy.bsO5Vo(bv3FS);
                vVpVRy.gA0EO();
            } else {
                bv3FS.release();
            }
        }
        fk0tr(vVpVRy);
    }

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public void sMxPLer(p269io.netty.channel.VVpVRy vVpVRy, Object obj) {
        super.sMxPLer(vVpVRy, obj);
    }

    public boolean z3luKc() {
        return this.xINpNt2d;
    }

    public void fk0tr(p269io.netty.channel.VVpVRy vVpVRy) {
    }
}
