package retrofit2;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends RuntimeException {
    private final int code;
    private final String message;
    private final transient ZKBAd<?> response;

    public NUIvmoc(ZKBAd<?> zKBAd) {
        super(getMessage(zKBAd));
        this.code = zKBAd.aXYSYCVY();
        this.message = zKBAd.ivfTYNl();
        this.response = zKBAd;
    }

    private static String getMessage(ZKBAd<?> zKBAd) {
        Objects.requireNonNull(zKBAd, "response == null");
        return "HTTP " + zKBAd.aXYSYCVY() + " " + zKBAd.ivfTYNl();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public ZKBAd<?> response() {
        return this.response;
    }
}
