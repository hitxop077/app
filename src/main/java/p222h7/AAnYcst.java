package p222h7;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p253i7.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: h7.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public enum EnumC1393AAnYcst {
        TASK_LOGGING("Task-Logging"),
        TASK_ENQUEUE("Task-Enqueue");

        private final String stringValue;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: renamed from: h7.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EnumC1393AAnYcst eszJ2B0a(String stringValue) {
                Intrinsics.checkNotNullParameter(stringValue, "stringValue");
                for (EnumC1393AAnYcst enumC1393AAnYcst : EnumC1393AAnYcst.values()) {
                    if (Intrinsics.areEqual(enumC1393AAnYcst.stringValue, stringValue)) {
                        return enumC1393AAnYcst;
                    }
                }
                return null;
            }

            public MY3jR() {
            }
        }

        EnumC1393AAnYcst(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<EnumC1393AAnYcst> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, String str, String str2, String str3, int i10, long j10, String str4, String str5, RFQ3AA8 rfq3aa8, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logData");
            }
            aAnYcst.aXYSYCVY(str, str2, str3, i10, j10, str4, str5, (i11 & 128) != 0 ? null : rfq3aa8);
        }
    }

    void aXYSYCVY(String str, String str2, String str3, int i10, long j10, String str4, String str5, RFQ3AA8 rfq3aa8);

    void eszJ2B0a(String str, String str2, String str3, String str4, int i10, String str5);
}
