package androidx.databinding;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public List<N1vNRFSd> collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract String convertBrIdToString(int i10);

    public abstract VI3TfJlk getDataBinder(XbU7b xbU7b, View view, int i10);

    public abstract VI3TfJlk getDataBinder(XbU7b xbU7b, View[] viewArr, int i10);

    public abstract int getLayoutId(String str);
}
