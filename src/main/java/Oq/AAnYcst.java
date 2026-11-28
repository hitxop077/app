package Oq;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public enum AAnYcst {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    private final int httpCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(int i10) {
            for (AAnYcst aAnYcst : AAnYcst.values()) {
                if (aAnYcst.getHttpCode() == i10) {
                    return aAnYcst;
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    AAnYcst(int i10) {
        this.httpCode = i10;
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
