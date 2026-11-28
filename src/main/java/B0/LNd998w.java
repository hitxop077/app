package B0;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final Q.AAnYcst eszJ2B0a;

    public LNd998w(Q.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public Executor eszJ2B0a(Executor executor) {
        return executor != null ? executor : (Executor) this.eszJ2B0a.get();
    }
}
