package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p470pb.GMtmhHQ;
import p560sb.HicDZW;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = HicDZW.class)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001e\u001fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lob/PNhZ1c;", "", "Ljava/time/LocalTime;", "value", "<init>", "(Ljava/time/LocalTime;)V", "", "hour", "minute", "second", "nanosecond", "(IIII)V", "dUI84", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "eszJ2B0a", "(Lob/PNhZ1c;)I", "njNibPNp", "Ljava/time/LocalTime;", "osx7Pl0E", "()Ljava/time/LocalTime;", "Companion", "MY3jR", "AAnYcst", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PNhZ1c implements Comparable<PNhZ1c> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final PNhZ1c gmzPK;
    public static final PNhZ1c vo5p9AUA;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LocalTime value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public final p470pb.SFMiYa eszJ2B0a() {
            return GMtmhHQ.aXYSYCVY();
        }
    }

    /* JADX INFO: renamed from: ob.PNhZ1c$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PNhZ1c aXYSYCVY(Companion companion, CharSequence charSequence, p470pb.SFMiYa sFMiYa, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                sFMiYa = VaiTyLF.eszJ2B0a();
            }
            return companion.eszJ2B0a(charSequence, sFMiYa);
        }

        public final PNhZ1c eszJ2B0a(CharSequence input, p470pb.SFMiYa format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != AAnYcst.eszJ2B0a.eszJ2B0a()) {
                return (PNhZ1c) format.eszJ2B0a(input);
            }
            try {
                return new PNhZ1c(LocalTime.parse(input));
            } catch (DateTimeParseException e10) {
                throw new RFQ3AA8(e10);
            }
        }

        public final p739yb.AAnYcst serializer() {
            return HicDZW.eszJ2B0a;
        }

        public Companion() {
        }
    }

    static {
        LocalTime MIN = LocalTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        vo5p9AUA = new PNhZ1c(MIN);
        LocalTime MAX = LocalTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        gmzPK = new PNhZ1c(MAX);
    }

    public PNhZ1c(LocalTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    public final int dUI84() {
        return this.value.toSecondOfDay();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof PNhZ1c) && Intrinsics.areEqual(this.value, ((PNhZ1c) other).value);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PNhZ1c other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final LocalTime getValue() {
        return this.value;
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PNhZ1c(int i10, int i11, int i12, int i13) {
        try {
            LocalTime localTimeOf = LocalTime.of(i10, i11, i12, i13);
            Intrinsics.checkNotNull(localTimeOf);
            this(localTimeOf);
        } catch (DateTimeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
