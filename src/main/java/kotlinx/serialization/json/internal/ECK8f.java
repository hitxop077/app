package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ECK8f {
    public static final Set eszJ2B0a = SetsKt.setOf((Object[]) new Ab.XbU7b[]{p768zb.MY3jR.jAM6dcNA(UInt.INSTANCE).getDescriptor(), p768zb.MY3jR.rtsRj(ULong.INSTANCE).getDescriptor(), p768zb.MY3jR.rJCQt16(UByte.INSTANCE).getDescriptor(), p768zb.MY3jR.oyaOvpOs(UShort.INSTANCE).getDescriptor()});

    public static final boolean aXYSYCVY(Ab.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return xbU7b.isInline() && eszJ2B0a.contains(xbU7b);
    }

    public static final boolean eszJ2B0a(Ab.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return xbU7b.isInline() && Intrinsics.areEqual(xbU7b, Db.JQAVH.rJCQt16());
    }
}
