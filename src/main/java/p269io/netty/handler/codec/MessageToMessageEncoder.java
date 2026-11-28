package p269io.netty.handler.codec;

import Da.AAnYcst;
import Da.N1vNRFSd;
import java.util.List;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.Jg4Z0Io9;
import p269io.netty.channel.VVpVRy;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.AliKj1I;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MessageToMessageEncoder<I> extends Jg4Z0Io9 {
    public final AliKj1I vo5p9AUA = AliKj1I.aXYSYCVY(this, MessageToMessageEncoder.class, "I");

    public static void c1pvtY(VVpVRy vVpVRy, AAnYcst aAnYcst, IMpOqqn iMpOqqn) {
        Ia.AliKj1I aliKj1I = new Ia.AliKj1I(vVpVRy.aNB31q());
        for (int i10 = 0; i10 < aAnYcst.size(); i10++) {
            aliKj1I.rjljd6i(vVpVRy.write(aAnYcst.ivfTYNl(i10)));
        }
        aliKj1I.q1ORKN(iMpOqqn);
    }

    public static void eImdmIyv(VVpVRy vVpVRy, AAnYcst aAnYcst) {
        IMpOqqn iMpOqqnVoidPromise = vVpVRy.voidPromise();
        for (int i10 = 0; i10 < aAnYcst.size(); i10++) {
            vVpVRy.write(aAnYcst.ivfTYNl(i10), iMpOqqnVoidPromise);
        }
    }

    public abstract void bsO5Vo(VVpVRy vVpVRy, Object obj, List list);

    public boolean oyaOvpOs(Object obj) {
        return this.vo5p9AUA.ivfTYNl(obj);
    }

    @Override // p269io.netty.channel.Jg4Z0Io9, p269io.netty.channel.JmXmcSi
    public void rjljd6i(VVpVRy vVpVRy, Object obj, IMpOqqn iMpOqqn) {
        AAnYcst aAnYcstQ1ORKN = null;
        try {
            try {
                if (oyaOvpOs(obj)) {
                    aAnYcstQ1ORKN = AAnYcst.q1ORKN();
                    try {
                        bsO5Vo(vVpVRy, obj, aAnYcstQ1ORKN);
                    } catch (Throwable th2) {
                        ReferenceCountUtil.safeRelease(obj);
                        U080F.o2Yc6s8(th2);
                    }
                    ReferenceCountUtil.release(obj);
                    if (aAnYcstQ1ORKN.isEmpty()) {
                        throw new N1vNRFSd(H8UuVVi.rjljd6i(this) + " must produce at least one message.");
                    }
                } else {
                    vVpVRy.write(obj, iMpOqqn);
                }
                if (aAnYcstQ1ORKN != null) {
                    try {
                        int size = aAnYcstQ1ORKN.size() - 1;
                        if (size == 0) {
                            vVpVRy.write(aAnYcstQ1ORKN.ivfTYNl(0), iMpOqqn);
                        } else if (size > 0) {
                            if (iMpOqqn == vVpVRy.voidPromise()) {
                                eImdmIyv(vVpVRy, aAnYcstQ1ORKN);
                            } else {
                                c1pvtY(vVpVRy, aAnYcstQ1ORKN, iMpOqqn);
                            }
                        }
                    } finally {
                        aAnYcstQ1ORKN.yxejkub();
                    }
                }
            } catch (N1vNRFSd e10) {
                throw e10;
            } catch (Throwable th3) {
                throw new N1vNRFSd(th3);
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    int size2 = aAnYcstQ1ORKN.size() - 1;
                    if (size2 == 0) {
                        vVpVRy.write(aAnYcstQ1ORKN.ivfTYNl(0), iMpOqqn);
                    } else if (size2 > 0) {
                        if (iMpOqqn == vVpVRy.voidPromise()) {
                            eImdmIyv(vVpVRy, null);
                        } else {
                            c1pvtY(vVpVRy, null, iMpOqqn);
                        }
                    }
                } finally {
                    aAnYcstQ1ORKN.yxejkub();
                }
            }
            throw th4;
        }
    }
}
