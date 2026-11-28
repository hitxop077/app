package giabc;

import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.Qq2TyU2J;
import coil3.decode.AXWzg4r;
import coil3.util.JmXmcSi;
import coil3.util.ZKBAd;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: renamed from: giabc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1382MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (ZKBAd.dUI84(eY5bX)) {
                return new MY3jR(eY5bX, sFMiYa);
            }
            return null;
        }
    }

    public MY3jR(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.drop(Qq2TyU2J.osx7Pl0E(this.eszJ2B0a), 1), "/", null, null, 0, null, null, 62, null);
        return new U080F(AXWzg4r.eszJ2B0a(p090cr.ZKBAd.eLbhX59K(p090cr.ZKBAd.zPJpxWz(this.aXYSYCVY.eLbhX59K().getAssets().open(strJoinToString$default))), this.aXYSYCVY.dUI84(), new coil3.decode.MY3jR(strJoinToString$default)), JmXmcSi.eszJ2B0a.aXYSYCVY(strJoinToString$default), coil3.decode.XbU7b.DISK);
    }
}
