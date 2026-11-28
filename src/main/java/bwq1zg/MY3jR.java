package bwq1zg;

import azd8af.Lx1jI;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements AAnYcst {
    public final boolean eszJ2B0a;

    public MY3jR(boolean z10) {
        this.eszJ2B0a = z10;
    }

    @Override // bwq1zg.AAnYcst
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public String eszJ2B0a(File file, Lx1jI lx1jI) {
        if (!this.eszJ2B0a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
