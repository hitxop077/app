package ssvz6b3;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Bv3FS {
    public final /* synthetic */ Set aXYSYCVY;
    public final /* synthetic */ AtomicBoolean eLbhX59K;
    public final /* synthetic */ JmXmcSi eszJ2B0a;
    public final /* synthetic */ U080F zDWsfFRp;

    public HicDZW(U080F u080f, JmXmcSi jmXmcSi, Set set, AtomicBoolean atomicBoolean) {
        this.zDWsfFRp = u080f;
        this.eszJ2B0a = jmXmcSi;
        this.aXYSYCVY = set;
        this.eLbhX59K = atomicBoolean;
    }

    @Override // ssvz6b3.Bv3FS
    public final void eszJ2B0a(ZipFile zipFile, Set set) {
        this.zDWsfFRp.osx7Pl0E(this.eszJ2B0a, set, new GU39Hcg(this));
    }
}
