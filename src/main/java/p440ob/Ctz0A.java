package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p560sb.Bv3FS;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = Bv3FS.class)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0017"}, d2 = {"Lob/Ctz0A;", "", "Ljava/time/ZoneId;", "zoneId", "<init>", "(Ljava/time/ZoneId;)V", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "eszJ2B0a", "Ljava/time/ZoneId;", "aXYSYCVY", "()Ljava/time/ZoneId;", "id", "Companion", "MY3jR", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class Ctz0A {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final JQAVH aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final ZoneId zoneId;

    /* JADX INFO: renamed from: ob.Ctz0A$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Ctz0A aXYSYCVY(String zoneId) throws Exception {
            Intrinsics.checkNotNullParameter(zoneId, "zoneId");
            try {
                ZoneId zoneIdOf = ZoneId.of(zoneId);
                Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
                return eLbhX59K(zoneIdOf);
            } catch (Exception e10) {
                if (AXWzg4r.eszJ2B0a(e10)) {
                    throw new Lx1jI(e10);
                }
                throw e10;
            }
        }

        public final Ctz0A eLbhX59K(ZoneId zoneId) {
            Intrinsics.checkNotNullParameter(zoneId, "zoneId");
            if (Wg91SLQ.eszJ2B0a(zoneId)) {
                return new JQAVH(new IGmZk(ZIAa4n.eszJ2B0a(zoneId)));
            }
            if (!CpUzy.aXYSYCVY(zoneId)) {
                return new Ctz0A(zoneId);
            }
            ZoneId zoneIdNormalized = zoneId.normalized();
            Intrinsics.checkNotNull(zoneIdNormalized, "null cannot be cast to non-null type java.time.ZoneOffset");
            return new JQAVH(new IGmZk(ZIAa4n.eszJ2B0a(zoneIdNormalized)), zoneId);
        }

        public final Ctz0A eszJ2B0a() {
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
            return eLbhX59K(zoneIdSystemDefault);
        }

        public final AAnYcst serializer() {
            return Bv3FS.eszJ2B0a;
        }

        public Companion() {
        }
    }

    static {
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
        aXYSYCVY = B7jyquGm.eszJ2B0a(new IGmZk(UTC));
    }

    public Ctz0A(ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        this.zoneId = zoneId;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final ZoneId getZoneId() {
        return this.zoneId;
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof Ctz0A) && Intrinsics.areEqual(this.zoneId, ((Ctz0A) other).zoneId);
        }
        return true;
    }

    public final String eszJ2B0a() {
        String id2 = this.zoneId.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return id2;
    }

    public int hashCode() {
        return this.zoneId.hashCode();
    }

    public String toString() {
        String string = this.zoneId.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
