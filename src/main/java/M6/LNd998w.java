package M6;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean aXYSYCVY();

        CWlPQz9u eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean aXYSYCVY();

        long eLbhX59K();

        CWlPQz9u eszJ2B0a();

        float zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum RFQ3AA8 {
        BARCODE_1D,
        BARCODE_2D,
        QR_CODE,
        TYPE_TEXT,
        ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    AAnYcst aXYSYCVY();

    RFQ3AA8 eszJ2B0a();

    MY3jR zDWsfFRp();
}
