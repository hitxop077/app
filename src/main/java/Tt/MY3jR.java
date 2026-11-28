package Tt;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends InputStream {
    public InputStream njNibPNp;
    public int vo5p9AUA = 0;

    public MY3jR(InputStream inputStream) {
        this.njNibPNp = inputStream;
    }

    public int eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = this.njNibPNp.read();
        if (i10 != -1) {
            this.vo5p9AUA++;
        }
        return i10;
    }
}
