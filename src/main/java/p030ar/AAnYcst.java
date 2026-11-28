package p030ar;

import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public abstract void onClosed(MY3jR mY3jR);

    public abstract void onEvent(MY3jR mY3jR, String str, String str2, String str3);

    public abstract void onFailure(MY3jR mY3jR, Throwable th2, Response response);

    public abstract void onOpen(MY3jR mY3jR, Response response);
}
