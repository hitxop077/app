package p211gr;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class B7jyquGm extends InputStream {
    public final InputStream njNibPNp;
    public int vo5p9AUA;

    public B7jyquGm(InputStream inputStream, int i10) {
        this.njNibPNp = inputStream;
        this.vo5p9AUA = i10;
    }

    public int eszJ2B0a() {
        return this.vo5p9AUA;
    }

    public void ivfTYNl(boolean z10) {
        InputStream inputStream = this.njNibPNp;
        if (inputStream instanceof F2eIDhA8) {
            ((F2eIDhA8) inputStream).dUI84(z10);
        }
    }
}
