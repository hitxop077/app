package p317ka;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.U080F;
import p469pa.RFQ3AA8;
import p499qa.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements AAnYcst {
    public final AAnYcst fdmP9GD;
    public final TPlO3 gmzPK;
    public final p269io.ktor.client.call.AAnYcst njNibPNp;
    public final RkdvoZ vo5p9AUA;
    public final U080F xINpNt2d;
    public final RFQ3AA8 zYD7SXW6;

    public MY3jR(p269io.ktor.client.call.AAnYcst call, N1vNRFSd data) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        this.njNibPNp = call;
        this.vo5p9AUA = data.osx7Pl0E();
        this.gmzPK = data.oZ7qYn();
        this.zYD7SXW6 = data.aXYSYCVY();
        this.xINpNt2d = data.ivfTYNl();
        this.fdmP9GD = data.eszJ2B0a();
    }

    @Override // p317ka.AAnYcst
    public p269io.ktor.client.call.AAnYcst d2pAT() {
        return this.njNibPNp;
    }

    @Override // p409na.XR9Xco
    public U080F eszJ2B0a() {
        return this.xINpNt2d;
    }

    @Override // p317ka.AAnYcst, kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return d2pAT().getCoroutineContext();
    }

    @Override // p317ka.AAnYcst
    public RkdvoZ getMethod() {
        return this.vo5p9AUA;
    }

    @Override // p317ka.AAnYcst
    public TPlO3 getUrl() {
        return this.gmzPK;
    }

    @Override // p317ka.AAnYcst
    public AAnYcst xh7Miikf() {
        return this.fdmP9GD;
    }
}
