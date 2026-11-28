package net.one97.storefront.widgets.viewmodel;

import androidx.lifecycle.Q5YIo;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class InterStitialSharedViewModel extends Q5YIo {
    HashSet<String> interStitialIdMap = new HashSet<>();

    public boolean isUniqueWidget(String str) {
        return !this.interStitialIdMap.contains(str);
    }

    public void setItemId(String str) {
        this.interStitialIdMap.add(str);
    }
}
