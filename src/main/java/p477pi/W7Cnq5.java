package p477pi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UTH_V1_DETAIL_URL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ W7Cnq5[] $VALUES;
    public static final MY3jR Companion;
    public static final W7Cnq5 UTH_DEFAULT_DETAIL_URL;
    public static final W7Cnq5 UTH_V1_DETAIL_URL;
    public static final W7Cnq5 UTH_V1_FROM_DATE;
    public static final W7Cnq5 UTH_V2_DETAIL_URL;
    private final String date;
    private final String url;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Long l10, Long l11) {
            if (l10 == null || l11 == null || l10.longValue() == 0 || l11.longValue() == 0) {
                return W7Cnq5.UTH_DEFAULT_DETAIL_URL;
            }
            return l10.longValue() <= l11.longValue() ? W7Cnq5.UTH_V2_DETAIL_URL : W7Cnq5.UTH_V1_DETAIL_URL;
        }

        public MY3jR() {
        }
    }

    private static final /* synthetic */ W7Cnq5[] $values() {
        return new W7Cnq5[]{UTH_V1_DETAIL_URL, UTH_V2_DETAIL_URL, UTH_DEFAULT_DETAIL_URL, UTH_V1_FROM_DATE};
    }

    static {
        String str = null;
        UTH_V1_DETAIL_URL = new W7Cnq5("UTH_V1_DETAIL_URL", 0, null, str, 3, null);
        UTH_V2_DETAIL_URL = new W7Cnq5("UTH_V2_DETAIL_URL", 1, str, null, 3, null);
        String str2 = null;
        UTH_DEFAULT_DETAIL_URL = new W7Cnq5("UTH_DEFAULT_DETAIL_URL", 2, GTMLoader.eszJ2B0a.vBYu1(), str2, 2, null);
        UTH_V1_FROM_DATE = new W7Cnq5("UTH_V1_FROM_DATE", 3, str2, "", 1, null);
        W7Cnq5[] w7Cnq5Arr$values = $values();
        $VALUES = w7Cnq5Arr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(w7Cnq5Arr$values);
        Companion = new MY3jR(null);
    }

    private W7Cnq5(String str, int i10, String str2, String str3) {
        super(str, i10);
        this.url = str2;
        this.date = str3;
    }

    public static EnumEntries<W7Cnq5> getEntries() {
        return $ENTRIES;
    }

    public static W7Cnq5 valueOf(String str) {
        return (W7Cnq5) Enum.valueOf(W7Cnq5.class, str);
    }

    public static W7Cnq5[] values() {
        return (W7Cnq5[]) $VALUES.clone();
    }

    public final String getDate() {
        return this.date;
    }

    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ W7Cnq5(String str, int i10, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i11 & 1) != 0 ? "" : str2, (i11 & 2) != 0 ? "" : str3);
    }
}
