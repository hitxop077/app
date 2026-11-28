package net.one97.storefront.navigator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface BaseNavigator<T> {
    void onFailed(Throwable th2);

    void onProgress();

    void onSuccess(T t10);
}
