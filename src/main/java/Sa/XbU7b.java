package Sa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends RuntimeException {
    private static final String DEFAULT_MESSAGE = "Queue overflow due to illegal concurrent onNext calls or a bug in an operator";
    private static final long serialVersionUID = 8517344746016032542L;

    public XbU7b() {
        this(DEFAULT_MESSAGE);
    }

    public XbU7b(String str) {
        super(str);
    }
}
