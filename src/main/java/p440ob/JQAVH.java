package p440ob;

import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p560sb.N1vNRFSd;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = N1vNRFSd.class)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lob/JQAVH;", "Lob/Ctz0A;", "Lob/IGmZk;", "offset", "Ljava/time/ZoneId;", "zoneId", "<init>", "(Lob/IGmZk;Ljava/time/ZoneId;)V", "(Lob/IGmZk;)V", "eLbhX59K", "Lob/IGmZk;", "getOffset", "()Lob/IGmZk;", "Companion", "MY3jR", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JQAVH extends Ctz0A {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public final IGmZk offset;

    /* JADX INFO: renamed from: ob.JQAVH$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst serializer() {
            return N1vNRFSd.eszJ2B0a;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(IGmZk offset, ZoneId zoneId) {
        super(zoneId);
        Intrinsics.checkNotNullParameter(offset, "offset");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        this.offset = offset;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JQAVH(IGmZk offset) {
        this(offset, HicDZW.eszJ2B0a(offset.getZoneOffset()));
        Intrinsics.checkNotNullParameter(offset, "offset");
    }
}
