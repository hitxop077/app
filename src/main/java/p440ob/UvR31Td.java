package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p470pb.IMpOqqn;
import p500qb.LNd998w;
import p560sb.W7Cnq5;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = W7Cnq5.class)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\"#B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010 \u001a\u00060\u001cj\u0002`\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lob/UvR31Td;", "", "Ljava/time/LocalDate;", "value", "<init>", "(Ljava/time/LocalDate;)V", "", "year", "monthNumber", "dayOfMonth", "(III)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "eszJ2B0a", "(Lob/UvR31Td;)I", "oZ7qYn", "njNibPNp", "Ljava/time/LocalDate;", "dUI84", "()Ljava/time/LocalDate;", "Ljava/time/DayOfWeek;", "Lkotlinx/datetime/DayOfWeek;", "osx7Pl0E", "()Ljava/time/DayOfWeek;", "dayOfWeek", "Companion", "MY3jR", "AAnYcst", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UvR31Td implements Comparable<UvR31Td> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final UvR31Td gmzPK;
    public static final UvR31Td vo5p9AUA;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LocalDate value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final p470pb.SFMiYa aXYSYCVY = IMpOqqn.eLbhX59K();

        public final p470pb.SFMiYa eszJ2B0a() {
            return IMpOqqn.aXYSYCVY();
        }
    }

    /* JADX INFO: renamed from: ob.UvR31Td$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ UvR31Td aXYSYCVY(Companion companion, CharSequence charSequence, p470pb.SFMiYa sFMiYa, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                sFMiYa = O0DWnU.eszJ2B0a();
            }
            return companion.eszJ2B0a(charSequence, sFMiYa);
        }

        public final UvR31Td eszJ2B0a(CharSequence input, p470pb.SFMiYa format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != AAnYcst.eszJ2B0a.eszJ2B0a()) {
                return (UvR31Td) format.eszJ2B0a(input);
            }
            try {
                return new UvR31Td(LocalDate.parse(input));
            } catch (DateTimeParseException e10) {
                throw new RFQ3AA8(e10);
            }
        }

        public final p739yb.AAnYcst serializer() {
            return W7Cnq5.eszJ2B0a;
        }

        public Companion() {
        }
    }

    static {
        LocalDate MIN = LocalDate.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        vo5p9AUA = new UvR31Td(MIN);
        LocalDate MAX = LocalDate.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        gmzPK = new UvR31Td(MAX);
    }

    public UvR31Td(LocalDate value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final LocalDate getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof UvR31Td) && Intrinsics.areEqual(this.value, ((UvR31Td) other).value);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(UvR31Td other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(AfGFIA.eszJ2B0a(other.value));
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public final int oZ7qYn() {
        return LNd998w.eszJ2B0a(this.value.toEpochDay());
    }

    public final DayOfWeek osx7Pl0E() {
        DayOfWeek dayOfWeek = this.value.getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
        return dayOfWeek;
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UvR31Td(int i10, int i11, int i12) {
        try {
            LocalDate localDateOf = LocalDate.of(i10, i11, i12);
            Intrinsics.checkNotNull(localDateOf);
            this(localDateOf);
        } catch (DateTimeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
