package p269io.ktor.client.statement;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.call.AAnYcst;
import p269io.ktor.utils.io.LNd998w;
import p317ka.GU39Hcg;
import p409na.IMpOqqn;
import p409na.PGzD6265;
import p409na.U080F;
import p590ta.GMTDate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends RFQ3AA8 {
    public final GMTDate fdmP9GD;
    public final PGzD6265 gmzPK;
    public final AAnYcst njNibPNp;
    public final U080F pz7TsV;
    public final CoroutineContext vo5p9AUA;
    public final LNd998w vskcqLTQ;
    public final GMTDate xINpNt2d;
    public final IMpOqqn zYD7SXW6;

    public MY3jR(AAnYcst call, GU39Hcg responseData) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        this.njNibPNp = call;
        this.vo5p9AUA = responseData.aXYSYCVY();
        this.gmzPK = responseData.osx7Pl0E();
        this.zYD7SXW6 = responseData.dUI84();
        this.xINpNt2d = responseData.zDWsfFRp();
        this.fdmP9GD = responseData.ivfTYNl();
        Object objEszJ2B0a = responseData.eszJ2B0a();
        LNd998w lNd998w = objEszJ2B0a instanceof LNd998w ? (LNd998w) objEszJ2B0a : null;
        this.vskcqLTQ = lNd998w == null ? LNd998w.eszJ2B0a.eszJ2B0a() : lNd998w;
        this.pz7TsV = responseData.eLbhX59K();
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public LNd998w aXYSYCVY() {
        return this.vskcqLTQ;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public AAnYcst d2pAT() {
        return this.njNibPNp;
    }

    @Override // p269io.ktor.client.statement.RFQ3AA8
    public GMTDate eLbhX59K() {
        return this.xINpNt2d;
    }

    @Override // p409na.XR9Xco
    public U080F eszJ2B0a() {
        return this.pz7TsV;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.vo5p9AUA;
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
