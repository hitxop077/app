package p369m0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F extends Bv3FS {
    private final int httpStatusCode;

    public U080F(int i10, String str) {
        super(str);
        this.httpStatusCode = i10;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public U080F(int i10, String str, Throwable th2) {
        super(str, th2);
        this.httpStatusCode = i10;
    }

    public U080F(String str, Bv3FS.MY3jR mY3jR) {
        super(str, mY3jR);
        this.httpStatusCode = -1;
    }

    public U080F(int i10, String str, Bv3FS.MY3jR mY3jR) {
        super(str, mY3jR);
        this.httpStatusCode = i10;
    }

    public U080F(String str, Throwable th2, Bv3FS.MY3jR mY3jR) {
        super(str, th2, mY3jR);
        this.httpStatusCode = -1;
    }

    public U080F(int i10, String str, Throwable th2, Bv3FS.MY3jR mY3jR) {
        super(str, th2, mY3jR);
        this.httpStatusCode = i10;
    }
}
