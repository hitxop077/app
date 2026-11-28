package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 extends MY3jR {
    public RFQ3AA8(int i10) {
        super(i10);
    }

    public boolean elpzZmY(int i10) {
        return unwrap().release(i10);
    }

    public boolean h50zL1N() {
        return unwrap().isAccessible();
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    @Override // Aa.Bv3FS
    public final boolean isAccessible() {
        return h50zL1N();
    }

    @Override // Aa.Bv3FS
    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    public Bv3FS jQ1un5PA(int i10) {
        unwrap().retain(i10);
        return this;
    }

    public Bv3FS k85yoboL() {
        unwrap().touch();
        return this;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        return unwrap().nioBuffer(i10, i11);
    }

    public Bv3FS pjLCAo(Object obj) {
        unwrap().touch(obj);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public final int refCnt() {
        return xAepMXB();
    }

    @Override // p269io.netty.util.JmXmcSi
    public final boolean release() {
        return tV9jQB5();
    }

    public Bv3FS rxiMtKDl() {
        unwrap().retain();
        return this;
    }

    public boolean tV9jQB5() {
        return unwrap().release();
    }

    public int xAepMXB() {
        return unwrap().refCnt();
    }

    @Override // p269io.netty.util.JmXmcSi
    public final boolean release(int i10) {
        return elpzZmY(i10);
    }

    @Override // p269io.netty.util.JmXmcSi
    public final Bv3FS retain() {
        return rxiMtKDl();
    }

    @Override // p269io.netty.util.JmXmcSi
    public final Bv3FS touch() {
        return k85yoboL();
    }

    @Override // p269io.netty.util.JmXmcSi
    public final Bv3FS retain(int i10) {
        return jQ1un5PA(i10);
    }

    @Override // p269io.netty.util.JmXmcSi
    public final Bv3FS touch(Object obj) {
        return pjLCAo(obj);
    }
}
