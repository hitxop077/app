package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p470pb.AliKj1I;
import p560sb.GU39Hcg;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = GU39Hcg.class)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002()B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BE\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0004\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b%\u0010\u001aR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010\u001a¨\u0006*"}, d2 = {"Lob/DrXCNOo9;", "", "Ljava/time/LocalDateTime;", "value", "<init>", "(Ljava/time/LocalDateTime;)V", "", "year", "monthNumber", "dayOfMonth", "hour", "minute", "second", "nanosecond", "(IIIIIII)V", "Lob/UvR31Td;", "date", "Lob/PNhZ1c;", PaytmDbTables$EventLogColumns.COLUMN_TIME, "(Lob/UvR31Td;Lob/PNhZ1c;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "eszJ2B0a", "(Lob/DrXCNOo9;)I", "njNibPNp", "Ljava/time/LocalDateTime;", "oZ7qYn", "()Ljava/time/LocalDateTime;", "rjljd6i", "dUI84", "osx7Pl0E", "Companion", "MY3jR", "AAnYcst", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DrXCNOo9 implements Comparable<DrXCNOo9> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final DrXCNOo9 gmzPK;
    public static final DrXCNOo9 vo5p9AUA;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LocalDateTime value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final p470pb.SFMiYa aXYSYCVY = AliKj1I.aXYSYCVY();

        public final p470pb.SFMiYa eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: renamed from: ob.DrXCNOo9$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ DrXCNOo9 aXYSYCVY(Companion companion, CharSequence charSequence, p470pb.SFMiYa sFMiYa, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                sFMiYa = B7egvu.eszJ2B0a();
            }
            return companion.eszJ2B0a(charSequence, sFMiYa);
        }

        public final DrXCNOo9 eszJ2B0a(CharSequence input, p470pb.SFMiYa format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != AAnYcst.eszJ2B0a.eszJ2B0a()) {
                return (DrXCNOo9) format.eszJ2B0a(input);
            }
            try {
                return new DrXCNOo9(LocalDateTime.parse(input));
            } catch (DateTimeParseException e10) {
                throw new RFQ3AA8(e10);
            }
        }

        public final p739yb.AAnYcst serializer() {
            return GU39Hcg.eszJ2B0a;
        }

        public Companion() {
        }
    }

    static {
        LocalDateTime MIN = LocalDateTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        vo5p9AUA = new DrXCNOo9(MIN);
        LocalDateTime MAX = LocalDateTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        gmzPK = new DrXCNOo9(MAX);
    }

    public DrXCNOo9(LocalDateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    public final int dUI84() {
        return this.value.getMonthValue();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof DrXCNOo9) && Intrinsics.areEqual(this.value, ((DrXCNOo9) other).value);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(DrXCNOo9 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo((ChronoLocalDateTime<?>) ZTkvew3.eszJ2B0a(other.value));
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final LocalDateTime getValue() {
        return this.value;
    }

    public final int osx7Pl0E() {
        return this.value.getDayOfMonth();
    }

    public final int rjljd6i() {
        return this.value.getYear();
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrXCNOo9(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        try {
            LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, i15, i16);
            Intrinsics.checkNotNull(localDateTimeOf);
            this(localDateTimeOf);
        } catch (DateTimeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrXCNOo9(UvR31Td date, PNhZ1c time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        LocalDateTime localDateTimeOf = LocalDateTime.of(date.getValue(), time.getValue());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
        this(localDateTimeOf);
    }
}
