package p521r1;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends XbU7b {
    public AAnYcst(MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // p521r1.HicDZW
    public void oZ7qYn(StringBuilder sb2, int i10) {
        if (i10 < 10000) {
            sb2.append("(3202)");
        } else {
            sb2.append("(3203)");
        }
    }

    @Override // p521r1.HicDZW
    public int rjljd6i(int i10) {
        return i10 < 10000 ? i10 : i10 - ModuleDescriptor.MODULE_VERSION;
    }
}
