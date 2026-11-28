package p269io.ktor.client.call;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p317ka.AAnYcst;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b implements AAnYcst {
    public final /* synthetic */ AAnYcst njNibPNp;
    public final N1vNRFSd vo5p9AUA;

    public XbU7b(N1vNRFSd call, AAnYcst origin) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.njNibPNp = origin;
        this.vo5p9AUA = call;
    }

    @Override // p317ka.AAnYcst
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd d2pAT() {
        return this.vo5p9AUA;
    }

    @Override // p409na.XR9Xco
    public U080F eszJ2B0a() {
        return this.njNibPNp.eszJ2B0a();
    }

    @Override // p317ka.AAnYcst, kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp.getCoroutineContext();
    }

    @Override // p317ka.AAnYcst
    public RkdvoZ getMethod() {
        return this.njNibPNp.getMethod();
    }

    @Override // p317ka.AAnYcst
    public TPlO3 getUrl() {
        return this.njNibPNp.getUrl();
    }

    @Override // p317ka.AAnYcst
    public p499qa.AAnYcst xh7Miikf() {
        return this.njNibPNp.xh7Miikf();
    }
}
