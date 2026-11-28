package Sa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends RuntimeException {
    public static final String DEFAULT_MESSAGE = "Could not emit value due to lack of requests";
    private static final long serialVersionUID = 8517344746016032542L;

    public RFQ3AA8() {
    }

    public static RFQ3AA8 createDefault() {
        return new RFQ3AA8(DEFAULT_MESSAGE);
    }

    public RFQ3AA8(String str) {
        super(str);
    }
}
