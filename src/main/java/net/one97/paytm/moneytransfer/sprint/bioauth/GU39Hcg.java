package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.paytm.sprint.sdk.SprintModel;
import java.util.NoSuchElementException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DARK_PATTERN' uses external variables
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
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GU39Hcg[] $VALUES;
    public static final GU39Hcg CHECK_BALANCE;
    public static final LNd998w Companion;
    public static final GU39Hcg DARK_PATTERN;
    public static final GU39Hcg INLINE;
    private final String cacheSlot;
    private final String logLabel;
    private final String resultKey;
    private final p168ff.MY3jR sheetVariant;
    private final Function1<String, SprintModel> sprintModelBuilder;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public AAnYcst(Object obj) {
            super(1, obj, net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.class, "buildInlineSprintModel", "buildInlineSprintModel(Ljava/lang/String;)Lcom/paytm/sprint/sdk/SprintModel;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final SprintModel invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR) this.receiver).eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a(p168ff.MY3jR sheetVariant) {
            Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
            for (GU39Hcg gU39Hcg : GU39Hcg.getEntries()) {
                if (gU39Hcg.getSheetVariant() == sheetVariant) {
                    return gU39Hcg;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.class, "buildSprintModel", "buildSprintModel(Ljava/lang/String;)Lcom/paytm/sprint/sdk/SprintModel;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final SprintModel invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR) this.receiver).zDWsfFRp(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public RFQ3AA8(Object obj) {
            super(1, obj, net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.class, "buildCheckBalanceSprintModel", "buildCheckBalanceSprintModel(Ljava/lang/String;)Lcom/paytm/sprint/sdk/SprintModel;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final SprintModel invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR) this.receiver).aXYSYCVY(p10);
        }
    }

    private static final /* synthetic */ GU39Hcg[] $values() {
        return new GU39Hcg[]{DARK_PATTERN, INLINE, CHECK_BALANCE};
    }

    static {
        p168ff.MY3jR mY3jR = p168ff.MY3jR.DARK_PATTERN;
        net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR mY3jR2 = net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.eszJ2B0a;
        DARK_PATTERN = new GU39Hcg("DARK_PATTERN", 0, mY3jR, "bioauthDarkFlowSheet", "Dark flow", "bioauthDark", new MY3jR(mY3jR2));
        INLINE = new GU39Hcg("INLINE", 1, p168ff.MY3jR.INLINE, "bioauthInlineFlowSheet", "Inline flow", "bioauthInline", new AAnYcst(mY3jR2));
        CHECK_BALANCE = new GU39Hcg("CHECK_BALANCE", 2, p168ff.MY3jR.CHECK_BALANCE, "bioauthCheckBalanceFlowSheet", "Check balance flow", "bioauthCheckBalance", new RFQ3AA8(mY3jR2));
        GU39Hcg[] gU39HcgArr$values = $values();
        $VALUES = gU39HcgArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(gU39HcgArr$values);
        Companion = new LNd998w(null);
    }

    private GU39Hcg(String str, int i10, p168ff.MY3jR mY3jR, String str2, String str3, String str4, Function1 function1) {
        super(str, i10);
        this.sheetVariant = mY3jR;
        this.resultKey = str2;
        this.logLabel = str3;
        this.cacheSlot = str4;
        this.sprintModelBuilder = function1;
    }

    public static /* synthetic */ SprintModel buildSprintModel$default(GU39Hcg gU39Hcg, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildSprintModel");
        }
        if ((i10 & 1) != 0) {
            str = gU39Hcg.cacheSlot;
        }
        return gU39Hcg.buildSprintModel(str);
    }

    public static EnumEntries<GU39Hcg> getEntries() {
        return $ENTRIES;
    }

    public static GU39Hcg valueOf(String str) {
        return (GU39Hcg) Enum.valueOf(GU39Hcg.class, str);
    }

    public static GU39Hcg[] values() {
        return (GU39Hcg[]) $VALUES.clone();
    }

    public final SprintModel buildSprintModel(String sheetSlot) {
        Intrinsics.checkNotNullParameter(sheetSlot, "sheetSlot");
        return this.sprintModelBuilder.invoke(sheetSlot);
    }

    public final String getCacheSlot() {
        return this.cacheSlot;
    }

    public final String getLogLabel() {
        return this.logLabel;
    }

    public final String getResultKey() {
        return this.resultKey;
    }

    public final p168ff.MY3jR getSheetVariant() {
        return this.sheetVariant;
    }
}
