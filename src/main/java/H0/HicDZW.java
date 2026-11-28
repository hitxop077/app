package H0;

import android.content.Context;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.LU53BLP;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends B0.N1vNRFSd {
    public final B0.HicDZW aXYSYCVY;

    public HicDZW(B0.HicDZW hicDZW) {
        this.aXYSYCVY = hicDZW;
    }

    @Override // B0.N1vNRFSd
    public final /* bridge */ /* synthetic */ Object eszJ2B0a(Object obj) {
        D0.AAnYcst aAnYcst = (D0.AAnYcst) obj;
        Context contextAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        AYbzSm aYbzSmAXYSYCVY = LU53BLP.aXYSYCVY(AAnYcst.zDWsfFRp());
        return new Bv3FS(this.aXYSYCVY, aAnYcst, (U080F.eLbhX59K(contextAXYSYCVY) || uchv3v.XbU7b.oZ7qYn().aXYSYCVY(contextAXYSYCVY) >= 204500000) ? new U080F(contextAXYSYCVY, aAnYcst, aYbzSmAXYSYCVY) : new Gyx10a(contextAXYSYCVY, aAnYcst, aYbzSmAXYSYCVY), aYbzSmAXYSYCVY);
    }
}
