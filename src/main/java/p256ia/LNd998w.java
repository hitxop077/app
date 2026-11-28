package p256ia;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.call.AAnYcst;
import p269io.ktor.client.statement.RFQ3AA8;
import p409na.IMpOqqn;
import p409na.PGzD6265;
import p409na.U080F;
import p590ta.GMTDate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends RFQ3AA8 {
    public final RFQ3AA8 gmzPK;
    public final AAnYcst njNibPNp;
    public final Function0 vo5p9AUA;
    public final CoroutineContext xINpNt2d;
    public final U080F zYD7SXW6;

    public LNd998w(AAnYcst call, Function0 block, RFQ3AA8 origin, U080F headers) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.njNibPNp = call;
        this.vo5p9AUA = block;
        this.gmzPK = origin;
        this.zYD7SXW6 = headers;
        this.xINpNt2d = origin.getCoroutineContext();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public p269io.ktor.utils.io.LNd998w aXYSYCVY() {
        return (p269io.ktor.utils.io.LNd998w) this.vo5p9AUA.invoke();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public AAnYcst d2pAT() {
        return this.njNibPNp;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public GMTDate eLbhX59K() {
        return this.gmzPK.eLbhX59K();
    }

    @Override // p409na.XR9Xco
    public U080F eszJ2B0a() {
        return this.zYD7SXW6;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.xINpNt2d;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public PGzD6265 ivfTYNl() {
        return this.gmzPK.ivfTYNl();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public IMpOqqn osx7Pl0E() {
        return this.gmzPK.osx7Pl0E();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public GMTDate zDWsfFRp() {
        return this.gmzPK.zDWsfFRp();
    }
}
