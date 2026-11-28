package jcwfs78;

import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td extends qkwfhx.RFQ3AA8 {
    public final WeakReference njNibPNp;

    public UvR31Td(BgOcqi bgOcqi) {
        this.njNibPNp = new WeakReference(bgOcqi);
    }

    @Override // qkwfhx.N1vNRFSd
    public final void k85yoboL(zak zakVar) {
        BgOcqi bgOcqi = (BgOcqi) this.njNibPNp.get();
        if (bgOcqi == null) {
            return;
        }
        bgOcqi.eszJ2B0a.yxejkub(new QChIE25g(this, bgOcqi, bgOcqi, zakVar));
    }
}
