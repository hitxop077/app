package p269io.ktor.client.call;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.statement.RFQ3AA8;
import p269io.ktor.utils.io.AAnYcst;
import p269io.ktor.utils.io.LNd998w;
import p409na.IMpOqqn;
import p409na.PGzD6265;
import p409na.U080F;
import p590ta.GMTDate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends RFQ3AA8 {
    public final GMTDate fdmP9GD;
    public final PGzD6265 gmzPK;
    public final N1vNRFSd njNibPNp;
    public final CoroutineContext pz7TsV;
    public final byte[] vo5p9AUA;
    public final U080F vskcqLTQ;
    public final GMTDate xINpNt2d;
    public final IMpOqqn zYD7SXW6;

    public W7Cnq5(N1vNRFSd call, byte[] body, RFQ3AA8 origin) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.njNibPNp = call;
        this.vo5p9AUA = body;
        this.gmzPK = origin.ivfTYNl();
        this.zYD7SXW6 = origin.osx7Pl0E();
        this.xINpNt2d = origin.eLbhX59K();
        this.fdmP9GD = origin.zDWsfFRp();
        this.vskcqLTQ = origin.eszJ2B0a();
        this.pz7TsV = origin.getCoroutineContext();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public LNd998w aXYSYCVY() {
        return AAnYcst.eLbhX59K(this.vo5p9AUA, 0, 0, 6, null);
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd d2pAT() {
        return this.njNibPNp;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public GMTDate eLbhX59K() {
        return this.xINpNt2d;
    }

    @Override // p409na.XR9Xco
    public U080F eszJ2B0a() {
        return this.vskcqLTQ;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.pz7TsV;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public PGzD6265 ivfTYNl() {
        return this.gmzPK;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public IMpOqqn osx7Pl0E() {
        return this.zYD7SXW6;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public GMTDate zDWsfFRp() {
        return this.fdmP9GD;
    }
}
