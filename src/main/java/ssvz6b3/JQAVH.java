package ssvz6b3;

import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements Bv3FS {
    public final /* synthetic */ JmXmcSi aXYSYCVY;
    public final /* synthetic */ U080F eLbhX59K;
    public final /* synthetic */ Set eszJ2B0a;

    public JQAVH(U080F u080f, Set set, JmXmcSi jmXmcSi) {
        this.eLbhX59K = u080f;
        this.eszJ2B0a = set;
        this.aXYSYCVY = jmXmcSi;
    }

    @Override // ssvz6b3.Bv3FS
    public final void eszJ2B0a(ZipFile zipFile, Set set) {
        this.eszJ2B0a.addAll(U080F.eszJ2B0a(this.eLbhX59K, set, this.aXYSYCVY, zipFile));
    }
}
