package p440ob;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.time.Clock;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p470pb.JQAVH;
import p560sb.XbU7b;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = XbU7b.class)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001dB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\b¨\u0006\u001e"}, d2 = {"Lob/XR9Xco;", "", "Ljava/time/Instant;", "value", "<init>", "(Ljava/time/Instant;)V", "", "zPJpxWz", "()J", StateTabSnapshotBuilder.GROUP_OTHER, "", "dUI84", "(Lob/XR9Xco;)I", "", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "njNibPNp", "Ljava/time/Instant;", "rjljd6i", "()Ljava/time/Instant;", "oZ7qYn", "epochSeconds", "Companion", "MY3jR", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class XR9Xco implements Comparable<XR9Xco> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final XR9Xco gmzPK;
    public static final XR9Xco vo5p9AUA;
    public static final XR9Xco xINpNt2d;
    public static final XR9Xco zYD7SXW6;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Instant value;

    /* JADX INFO: renamed from: ob.XR9Xco$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ XR9Xco oZ7qYn(Companion companion, CharSequence charSequence, p470pb.SFMiYa sFMiYa, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                sFMiYa = JQAVH.AAnYcst.eszJ2B0a.eszJ2B0a();
            }
            return companion.dUI84(charSequence, sFMiYa);
        }

        public final XR9Xco aXYSYCVY(long j10, int i10) {
            return eLbhX59K(j10, i10);
        }

        public final XR9Xco dUI84(CharSequence input, p470pb.SFMiYa format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            try {
                return ((JQAVH) format.eszJ2B0a(input)).eLbhX59K();
            } catch (IllegalArgumentException e10) {
                throw new RFQ3AA8("Failed to parse an instant from '" + ((Object) input) + '\'', e10);
            }
        }

        public final XR9Xco eLbhX59K(long j10, long j11) throws Exception {
            try {
                Instant instantOfEpochSecond = Instant.ofEpochSecond(j10, j11);
                Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
                return new XR9Xco(instantOfEpochSecond);
            } catch (Exception e10) {
                if ((e10 instanceof ArithmeticException) || AXWzg4r.eszJ2B0a(e10)) {
                    return j10 > 0 ? zDWsfFRp() : ivfTYNl();
                }
                throw e10;
            }
        }

        public final XR9Xco eszJ2B0a(long j10) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(j10);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
            return new XR9Xco(instantOfEpochMilli);
        }

        public final XR9Xco ivfTYNl() {
            return XR9Xco.zYD7SXW6;
        }

        public final XR9Xco osx7Pl0E() {
            Instant instant = Clock.systemUTC().instant();
            Intrinsics.checkNotNullExpressionValue(instant, "instant(...)");
            return new XR9Xco(instant);
        }

        public final AAnYcst serializer() {
            return XbU7b.eszJ2B0a;
        }

        public final XR9Xco zDWsfFRp() {
            return XR9Xco.xINpNt2d;
        }

        public Companion() {
        }
    }

    static {
        Instant instantOfEpochSecond = Instant.ofEpochSecond(-3217862419201L, 999999999L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
        vo5p9AUA = new XR9Xco(instantOfEpochSecond);
        Instant instantOfEpochSecond2 = Instant.ofEpochSecond(3093527980800L, 0L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond2, "ofEpochSecond(...)");
        gmzPK = new XR9Xco(instantOfEpochSecond2);
        Instant MIN = Instant.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        zYD7SXW6 = new XR9Xco(MIN);
        Instant MAX = Instant.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        xINpNt2d = new XR9Xco(MAX);
    }

    public XR9Xco(Instant value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public int compareTo(XR9Xco other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof XR9Xco) && Intrinsics.areEqual(this.value, ((XR9Xco) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public final long oZ7qYn() {
        return this.value.getEpochSecond();
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final Instant getValue() {
        return this.value;
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final long zPJpxWz() {
        try {
            return this.value.toEpochMilli();
        } catch (ArithmeticException unused) {
            if (this.value.isAfter(Instant.EPOCH)) {
                return LongCompanionObject.MAX_VALUE;
            }
            return Long.MIN_VALUE;
        }
    }
}
