package a4dh7ol;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UvR31Td implements Runnable {
    public final /* synthetic */ QChIE25g njNibPNp;
    public final /* synthetic */ Callable vo5p9AUA;

    public UvR31Td(QChIE25g qChIE25g, Callable callable) {
        this.njNibPNp = qChIE25g;
        this.vo5p9AUA = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.njNibPNp.bsO5Vo(this.vo5p9AUA.call());
        } catch (Exception e10) {
            this.njNibPNp.n84TFkA9(e10);
        } catch (Throwable th2) {
            this.njNibPNp.n84TFkA9(new RuntimeException(th2));
        }
    }
}
