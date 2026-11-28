package p269io.netty.handler.codec;

import Aa.Bv3FS;
import Aa.QLaNltKD;
import Da.N1vNRFSd;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.Jg4Z0Io9;
import p269io.netty.channel.VVpVRy;
import p269io.netty.util.JmXmcSi;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MessageToByteEncoder<I> extends Jg4Z0Io9 {
    public final boolean gmzPK;
    public final AliKj1I vo5p9AUA;

    public MessageToByteEncoder() {
        this(true);
    }

    public abstract Bv3FS bsO5Vo(VVpVRy vVpVRy, Object obj, boolean z10);

    public abstract void c1pvtY(VVpVRy vVpVRy, Object obj, Bv3FS bv3FS);

    public boolean oyaOvpOs(Object obj) {
        return this.vo5p9AUA.ivfTYNl(obj);
    }

    @Override // p269io.netty.channel.Jg4Z0Io9, p269io.netty.channel.JmXmcSi
    public void rjljd6i(VVpVRy vVpVRy, Object obj, IMpOqqn iMpOqqn) {
        JmXmcSi jmXmcSi = null;
        try {
            try {
                try {
                    if (!oyaOvpOs(obj)) {
                        vVpVRy.write(obj, iMpOqqn);
                        return;
                    }
                    Bv3FS bv3FSBsO5Vo = bsO5Vo(vVpVRy, obj, this.gmzPK);
                    try {
                        c1pvtY(vVpVRy, obj, bv3FSBsO5Vo);
                        ReferenceCountUtil.release(obj);
                        if (bv3FSBsO5Vo.isReadable()) {
                            vVpVRy.write(bv3FSBsO5Vo, iMpOqqn);
                        } else {
                            bv3FSBsO5Vo.release();
                            vVpVRy.write(QLaNltKD.zDWsfFRp, iMpOqqn);
                        }
                    } catch (Throwable th2) {
                        ReferenceCountUtil.release(obj);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw new N1vNRFSd(th3);
                }
            } catch (N1vNRFSd e10) {
                throw e10;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                jmXmcSi.release();
            }
            throw th4;
        }
    }

    public MessageToByteEncoder(boolean z10) {
        this.vo5p9AUA = AliKj1I.aXYSYCVY(this, MessageToByteEncoder.class, "I");
        this.gmzPK = z10;
    }
}
