package aa9a0;

import androidx.lifecycle.RkdvoZ;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements U080F, androidx.lifecycle.N1vNRFSd {
    public final androidx.lifecycle.VI3TfJlk njNibPNp;
    public final IDClkQ0 vo5p9AUA;

    public JQAVH(androidx.lifecycle.VI3TfJlk vI3TfJlk, IDClkQ0 iDClkQ0) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = iDClkQ0;
    }

    public void eszJ2B0a() {
        IDClkQ0.MY3jR.eszJ2B0a(this.vo5p9AUA, null, 1, null);
    }

    @Override // aa9a0.U080F
    public Object fk0tr(Continuation continuation) throws Throwable {
        Object objEszJ2B0a = coil3.util.Gyx10a.eszJ2B0a(this.njNibPNp, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    @Override // aa9a0.U080F
    public void ivfTYNl() {
        this.njNibPNp.zDWsfFRp(this);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(RkdvoZ rkdvoZ) {
        eszJ2B0a();
    }

    @Override // aa9a0.U080F
    public void start() {
        this.njNibPNp.eszJ2B0a(this);
    }
}
