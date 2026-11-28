package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p470pb.CWlPQz9u;
import p560sb.VVpVRy;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = VVpVRy.class)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0018"}, d2 = {"Lob/IGmZk;", "", "Ljava/time/ZoneOffset;", "zoneOffset", "<init>", "(Ljava/time/ZoneOffset;)V", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "eszJ2B0a", "Ljava/time/ZoneOffset;", "aXYSYCVY", "()Ljava/time/ZoneOffset;", "totalSeconds", "Companion", "MY3jR", "AAnYcst", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IGmZk {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final IGmZk aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final ZoneOffset zoneOffset;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public final p470pb.SFMiYa aXYSYCVY() {
            return CWlPQz9u.eLbhX59K();
        }

        public final p470pb.SFMiYa eLbhX59K() {
            return CWlPQz9u.zDWsfFRp();
        }

        public final p470pb.SFMiYa eszJ2B0a() {
            return CWlPQz9u.aXYSYCVY();
        }
    }

    /* JADX INFO: renamed from: ob.IGmZk$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IGmZk aXYSYCVY(Companion companion, CharSequence charSequence, p470pb.SFMiYa sFMiYa, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                sFMiYa = B7jyquGm.aXYSYCVY();
            }
            return companion.eszJ2B0a(charSequence, sFMiYa);
        }

        public final IGmZk eszJ2B0a(CharSequence input, p470pb.SFMiYa format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            if (format == aAnYcst.aXYSYCVY()) {
                DateTimeFormatter dateTimeFormatterOZ7qYn = CadWAic.oZ7qYn();
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOZ7qYn, "access$getIsoFormat(...)");
                return CadWAic.rjljd6i(input, dateTimeFormatterOZ7qYn);
            }
            if (format == aAnYcst.eLbhX59K()) {
                DateTimeFormatter dateTimeFormatterDUI84 = CadWAic.dUI84();
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatterDUI84, "access$getIsoBasicFormat(...)");
                return CadWAic.rjljd6i(input, dateTimeFormatterDUI84);
            }
            if (format != aAnYcst.eszJ2B0a()) {
                return (IGmZk) format.eszJ2B0a(input);
            }
            DateTimeFormatter dateTimeFormatterOsx7Pl0E = CadWAic.osx7Pl0E();
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOsx7Pl0E, "access$getFourDigitsFormat(...)");
            return CadWAic.rjljd6i(input, dateTimeFormatterOsx7Pl0E);
        }

        public final p739yb.AAnYcst serializer() {
            return VVpVRy.eszJ2B0a;
        }

        public Companion() {
        }
    }

    static {
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
        aXYSYCVY = new IGmZk(UTC);
    }

    public IGmZk(ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(zoneOffset, "zoneOffset");
        this.zoneOffset = zoneOffset;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    public boolean equals(Object other) {
        return (other instanceof IGmZk) && Intrinsics.areEqual(this.zoneOffset, ((IGmZk) other).zoneOffset);
    }

    public final int eszJ2B0a() {
        return this.zoneOffset.getTotalSeconds();
    }

    public int hashCode() {
        return this.zoneOffset.hashCode();
    }

    public String toString() {
        String string = this.zoneOffset.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
