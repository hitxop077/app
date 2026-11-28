package Ws;

import org.bouncycastle.crypto.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements JQAVH {
    public final int gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final AAnYcst zYD7SXW6;
    public static final LNd998w xINpNt2d = new LNd998w("lightsaberkem128r3", 2, 128, false, false);
    public static final LNd998w fdmP9GD = new LNd998w("saberkem128r3", 3, 128, false, false);
    public static final LNd998w vskcqLTQ = new LNd998w("firesaberkem128r3", 4, 128, false, false);
    public static final LNd998w pz7TsV = new LNd998w("lightsaberkem192r3", 2, 192, false, false);
    public static final LNd998w dNE3s = new LNd998w("saberkem192r3", 3, 192, false, false);
    public static final LNd998w i2VlO = new LNd998w("firesaberkem192r3", 4, 192, false, false);
    public static final LNd998w zigsCJW = new LNd998w("lightsaberkem256r3", 2, 256, false, false);
    public static final LNd998w ca3iT = new LNd998w("saberkem256r3", 3, 256, false, false);
    public static final LNd998w bBHqyf = new LNd998w("firesaberkem256r3", 4, 256, false, false);
    public static final LNd998w xnFvJEz = new LNd998w("lightsaberkem90sr3", 2, 256, true, false);
    public static final LNd998w cOkM2 = new LNd998w("saberkem90sr3", 3, 256, true, false);
    public static final LNd998w sRtu3PUY = new LNd998w("firesaberkem90sr3", 4, 256, true, false);
    public static final LNd998w ytgMq = new LNd998w("ulightsaberkemr3", 2, 256, false, true);
    public static final LNd998w lw3QOa = new LNd998w("usaberkemr3", 3, 256, false, true);
    public static final LNd998w qLTwSRg = new LNd998w("ufiresaberkemr3", 4, 256, false, true);
    public static final LNd998w kEFka3 = new LNd998w("ulightsaberkem90sr3", 2, 256, true, true);
    public static final LNd998w nhkrxQ = new LNd998w("usaberkem90sr3", 3, 256, true, true);
    public static final LNd998w gzG2nSGx = new LNd998w("ufiresaberkem90sr3", 4, 256, true, true);

    public LNd998w(String str, int i10, int i11, boolean z10, boolean z11) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = new AAnYcst(i10, i11, z10, z11);
    }
}
