package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface JmXmcSi {
    void Item(int i10, Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i11);

    default Object getContentType(int i10) {
        return null;
    }

    default int getIndex(Object obj) {
        return -1;
    }

    int getItemCount();

    Object getKey(int i10);
}
