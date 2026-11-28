package p269io.netty.handler.codec;

import Da.AAnYcst;
import Da.LNd998w;
import java.util.List;
import p269io.netty.channel.Gyx10a;
import p269io.netty.channel.VVpVRy;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MessageToMessageDecoder<I> extends Gyx10a {
    public boolean gmzPK;
    public final AliKj1I vo5p9AUA = AliKj1I.aXYSYCVY(this, MessageToMessageDecoder.class, "I");
    public boolean zYD7SXW6;

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public void aXYSYCVY(VVpVRy vVpVRy) {
        if (!dUI84()) {
            if (this.gmzPK && !this.zYD7SXW6 && !vVpVRy.dUI84().config().dUI84()) {
                vVpVRy.read();
            }
            this.gmzPK = false;
            this.zYD7SXW6 = false;
        }
        vVpVRy.gA0EO();
    }

    public abstract void bsO5Vo(VVpVRy vVpVRy, Object obj, List list);

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public void osx7Pl0E(VVpVRy vVpVRy, Object obj) {
        boolean z10 = true;
        this.gmzPK = true;
        AAnYcst aAnYcstQ1ORKN = AAnYcst.q1ORKN();
        int i10 = 0;
        try {
            try {
                try {
                    if (oyaOvpOs(obj)) {
                        try {
                            bsO5Vo(vVpVRy, obj, aAnYcstQ1ORKN);
                            ReferenceCountUtil.release(obj);
                        } catch (Throwable th2) {
                            ReferenceCountUtil.release(obj);
                            throw th2;
                        }
                    } else {
                        aAnYcstQ1ORKN.add(obj);
                    }
                    try {
                        int size = aAnYcstQ1ORKN.size();
                        boolean z11 = this.zYD7SXW6;
                        if (size <= 0) {
                            z10 = false;
                        }
                        this.zYD7SXW6 = z10 | z11;
                        while (i10 < size) {
                            vVpVRy.bsO5Vo(aAnYcstQ1ORKN.ivfTYNl(i10));
                            i10++;
                        }
                        aAnYcstQ1ORKN.yxejkub();
                    } catch (Throwable th3) {
                        aAnYcstQ1ORKN.yxejkub();
                        throw th3;
                    }
                } catch (LNd998w e10) {
                    throw e10;
                }
            } catch (Exception e11) {
                throw new LNd998w(e11);
            }
        } catch (Throwable th4) {
            try {
                int size2 = aAnYcstQ1ORKN.size();
                boolean z12 = this.zYD7SXW6;
                if (size2 <= 0) {
                    z10 = false;
                }
                this.zYD7SXW6 = z10 | z12;
                while (i10 < size2) {
                    vVpVRy.bsO5Vo(aAnYcstQ1ORKN.ivfTYNl(i10));
                    i10++;
                }
                aAnYcstQ1ORKN.yxejkub();
                throw th4;
            } catch (Throwable th5) {
                aAnYcstQ1ORKN.yxejkub();
                throw th5;
            }
        }
    }

    public boolean oyaOvpOs(Object obj) {
        return this.vo5p9AUA.ivfTYNl(obj);
    }
}
